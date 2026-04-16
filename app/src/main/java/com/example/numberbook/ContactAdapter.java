package com.example.numberbook;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private List<Contact> contacts;
    private List<Contact> contactsFull; // Pour la recherche locale (optionnel)

    public ContactAdapter(List<Contact> contacts) {
        this.contacts = contacts;
        this.contactsFull = new ArrayList<>(contacts);
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Utilisation de notre layout personnalisé item_contact.xml
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contacts.get(position);

        holder.tvName.setText(contact.getName());
        holder.tvPhone.setText(contact.getPhone());

        // Afficher la source (mobile ou serveur)
        if (contact.getSource() != null && !contact.getSource().isEmpty()) {
            holder.tvSource.setText(contact.getSource());
            holder.tvSource.setVisibility(View.VISIBLE);
        } else {
            holder.tvSource.setVisibility(View.GONE);
        }

        // Avatar : première lettre du nom
        String firstLetter = contact.getName().substring(0, 1).toUpperCase();
        holder.tvAvatar.setText(firstLetter);
    }

    @Override
    public int getItemCount() {
        return contacts == null ? 0 : contacts.size();
    }

    // Mettre à jour toute la liste
    public void updateData(List<Contact> newContacts) {
        this.contacts = newContacts;
        this.contactsFull = new ArrayList<>(newContacts);
        notifyDataSetChanged();
    }

    // Ajouter un contact à la liste
    public void addContact(Contact contact) {
        if (this.contacts == null) {
            this.contacts = new ArrayList<>();
        }
        this.contacts.add(contact);
        this.contactsFull.add(contact);
        notifyItemInserted(contacts.size() - 1);
    }

    // Filtrer la liste (recherche locale)
    public void filter(String text) {
        if (text == null || text.isEmpty()) {
            contacts = new ArrayList<>(contactsFull);
        } else {
            List<Contact> filtered = new ArrayList<>();
            String lowerCase = text.toLowerCase();
            for (Contact contact : contactsFull) {
                if (contact.getName().toLowerCase().contains(lowerCase) ||
                        contact.getPhone().contains(lowerCase)) {
                    filtered.add(contact);
                }
            }
            contacts = filtered;
        }
        notifyDataSetChanged();
    }

    // ViewHolder : contient les références des vues d'une ligne
    static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatar;
        TextView tvName;
        TextView tvPhone;
        TextView tvSource;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAvatar = itemView.findViewById(R.id.tvAvatar);
            tvName = itemView.findViewById(R.id.tvName);
            tvPhone = itemView.findViewById(R.id.tvPhone);
            tvSource = itemView.findViewById(R.id.tvSource);
        }
    }
}