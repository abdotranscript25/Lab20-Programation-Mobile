package com.example.numberbook;

import android.Manifest;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    // Composants UI
    private Button btnLoadContacts, btnSyncContacts, btnSearch, btnAddContact;
    private EditText etKeyword;
    private TextView tvResultCount;
    private RecyclerView recyclerViewContacts;

    // Adapter et données
    private ContactAdapter adapter;
    private List<Contact> contactList = new ArrayList<>();
    private List<Contact> localContacts = new ArrayList<>(); // Stockage des contacts locaux

    // API
    private ContactApi contactApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation des vues
        initViews();

        // Configuration du RecyclerView
        setupRecyclerView();

        // Initialisation de l'API Retrofit
        contactApi = RetrofitClient.getContactApi();

        // Configuration des listeners
        setupListeners();
    }

    private void initViews() {
        btnLoadContacts = findViewById(R.id.btnLoadContacts);
        btnSyncContacts = findViewById(R.id.btnSyncContacts);
        btnSearch = findViewById(R.id.btnSearch);
        btnAddContact = findViewById(R.id.btnAddContact);
        etKeyword = findViewById(R.id.etKeyword);
        tvResultCount = findViewById(R.id.tvResultCount);
        recyclerViewContacts = findViewById(R.id.recyclerViewContacts);
    }

    private void setupRecyclerView() {
        recyclerViewContacts.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ContactAdapter(contactList);
        recyclerViewContacts.setAdapter(adapter);
    }

    private void setupListeners() {
        btnLoadContacts.setOnClickListener(v -> checkPermissionAndLoadContacts());
        btnSyncContacts.setOnClickListener(v -> syncContactsToServer());
        btnSearch.setOnClickListener(v -> searchContacts());
        btnAddContact.setOnClickListener(v -> showAddContactDialog());
    }

    // ==================== PERMISSION ====================

    private void checkPermissionAndLoadContacts() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS)
                == PackageManager.PERMISSION_GRANTED) {
            loadContacts();
        } else {
            requestPermissionLauncher.launch(Manifest.permission.READ_CONTACTS);
        }
    }

    private final androidx.activity.result.ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    loadContacts();
                } else {
                    Toast.makeText(this, "Permission refusée. Impossible de lire les contacts.", Toast.LENGTH_LONG).show();
                }
            });

    // ==================== LECTURE DES CONTACTS ====================

    private void loadContacts() {
        localContacts.clear();
        contactList.clear();

        Cursor cursor = getContentResolver().query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                null,
                null,
                null,
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
        );

        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                String name = cursor.getString(
                        cursor.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
                );

                String phone = cursor.getString(
                        cursor.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER)
                );

                // Nettoyer le numéro (enlever les espaces, tirets, etc.)
                phone = phone.replaceAll("[\\s\\-\\+\\(\\)]", "");

                Contact contact = new Contact(name, phone);
                localContacts.add(contact);
                contactList.add(contact);
            }
            cursor.close();

            adapter.updateData(contactList);
            tvResultCount.setText(contactList.size() + " contact(s) chargé(s)");
            Toast.makeText(this, "Contacts chargés : " + contactList.size(), Toast.LENGTH_SHORT).show();
        } else {
            if (cursor != null) cursor.close();
            Toast.makeText(this, "Aucun contact trouvé sur le téléphone", Toast.LENGTH_SHORT).show();
            tvResultCount.setText("0 contact");
        }
    }

    // ==================== SYNCHRONISATION VERS SERVEUR ====================

    private void syncContactsToServer() {
        if (localContacts.isEmpty()) {
            Toast.makeText(this, "Aucun contact à synchroniser. Chargez d'abord les contacts.", Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(this, "Synchronisation en cours...", Toast.LENGTH_SHORT).show();

        // Envoyer chaque contact un par un
        for (Contact contact : localContacts) {
            contactApi.insertContact(contact).enqueue(new Callback<ApiResponse>() {
                @Override
                public void onResponse(@NonNull Call<ApiResponse> call, @NonNull Response<ApiResponse> response) {
                    if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                        // Succès silencieux pour éviter trop de toasts
                    } else {
                        Toast.makeText(MainActivity.this, "Erreur lors de l'envoi", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(@NonNull Call<ApiResponse> call, @NonNull Throwable t) {
                    Toast.makeText(MainActivity.this, "Erreur réseau: " + t.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }

        Toast.makeText(this, "Synchronisation lancée pour " + localContacts.size() + " contact(s)", Toast.LENGTH_SHORT).show();
    }

    // ==================== RECHERCHE DISTANTE ====================

    private void searchContacts() {
        String keyword = etKeyword.getText().toString().trim();

        if (keyword.isEmpty()) {
            Toast.makeText(this, "Saisissez un nom ou un numéro", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Recherche en cours...", Toast.LENGTH_SHORT).show();

        contactApi.searchContacts(keyword).enqueue(new Callback<List<Contact>>() {
            @Override
            public void onResponse(@NonNull Call<List<Contact>> call, @NonNull Response<List<Contact>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Contact> results = response.body();
                    adapter.updateData(results);
                    tvResultCount.setText(results.size() + " résultat(s) trouvé(s)");

                    if (results.isEmpty()) {
                        Toast.makeText(MainActivity.this, "Aucun contact trouvé", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Erreur de réponse du serveur", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Contact>> call, @NonNull Throwable t) {
                Toast.makeText(MainActivity.this, "Erreur réseau: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    // ==================== AJOUT MANUEL D'UN CONTACT ====================

    private void showAddContactDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("➕ Nouveau contact");

        // Layout personnalisé pour le dialogue
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 20);

        EditText etName = new EditText(this);
        etName.setHint("Nom complet");
        layout.addView(etName);

        EditText etPhone = new EditText(this);
        etPhone.setHint("Numéro de téléphone");
        layout.addView(etPhone);

        builder.setView(layout);

        builder.setPositiveButton("Ajouter", (dialog, which) -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            addContactToServer(name, phone);
        });

        builder.setNegativeButton("Annuler", null);
        builder.show();
    }

    private void addContactToServer(String name, String phone) {
        Contact newContact = new Contact(name, phone);

        contactApi.insertContact(newContact).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(@NonNull Call<ApiResponse> call, @NonNull Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Toast.makeText(MainActivity.this, "✅ Contact ajouté avec succès", Toast.LENGTH_SHORT).show();

                    // Ajouter le contact à la liste locale
                    Contact addedContact = new Contact(name, phone);
                    addedContact.setSource("mobile");
                    contactList.add(addedContact);
                    localContacts.add(addedContact);
                    adapter.updateData(contactList);
                    tvResultCount.setText(contactList.size() + " contact(s)");
                } else {
                    Toast.makeText(MainActivity.this, "❌ Erreur lors de l'ajout", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ApiResponse> call, @NonNull Throwable t) {
                Toast.makeText(MainActivity.this, "Erreur réseau: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}