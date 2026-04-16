package com.example.numberbook;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    // ⚠️ IMPORTANT : Remplacez cette IP par celle de votre machine
    // Pour tester sur émulateur : 10.0.2.2
    // Pour tester sur téléphone réel : l'IP de votre PC (ex: 192.168.1.xx)
    private static final String BASE_URL = "http://192.168.0.162/numberbook-api/api/";

    private static Retrofit retrofit = null;
    private static ContactApi contactApi = null;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    public static ContactApi getContactApi() {
        if (contactApi == null) {
            contactApi = getClient().create(ContactApi.class);
        }
        return contactApi;
    }
}