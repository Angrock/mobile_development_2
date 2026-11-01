package ru.mirea.goncharov.catcare.data.storage.network;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface TheCatApiService {

    @GET("v1/breeds")
    Call<List<TheCatApiBreedDto>> getBreeds(@Query("limit") int limit);
}
