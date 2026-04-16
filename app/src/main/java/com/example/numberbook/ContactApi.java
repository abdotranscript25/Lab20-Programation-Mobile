package com.example.numberbook;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ContactApi {

    // Insertion d'un seul contact
    @POST("insertContact.php")
    Call<ApiResponse> insertContact(@Body Contact contact);

    // Récupération de tous les contacts
    @GET("getAllContacts.php")
    Call<List<Contact>> getAllContacts();

    // Recherche de contacts par mot-clé
    @GET("searchContact.php")
    Call<List<Contact>> searchContacts(@Query("keyword") String keyword);
}