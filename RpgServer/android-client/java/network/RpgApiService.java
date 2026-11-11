package com.example.rpgapp.network;

import com.example.rpgapp.model.*;

import java.util.List;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.*;

public interface RpgApiService {

    // --- PERSONAGENS ---
    @GET("api/personagens")
    Call<List<Personagem>> listarPersonagens();

    @POST("api/personagens")
    Call<Personagem> criarPersonagem(@Body Personagem personagem);

    @DELETE("api/personagens/{id}")
    Call<String> deletarPersonagem(@Path("id") int id);

    // --- RAÇAS ---
    @GET("api/racas")
    Call<List<Raca>> listarRacas();

    @POST("api/racas")
    Call<Raca> criarRaca(@Body Raca raca);

    // --- CLASSES ---
    @GET("api/classes")
    Call<List<Classe>> listarClasses();

    @POST("api/classes")
    Call<Classe> criarClasse(@Body Classe classe);

    // --- ARMAS ---
    @GET("api/armas")
    Call<List<Arma>> listarArmas();

    @POST("api/armas")
    Call<Arma> criarArma(@Body Arma arma);

    // --- ARMADURAS ---
    @GET("api/armaduras")
    Call<List<Armadura>> listarArmaduras();

    @POST("api/armaduras")
    Call<Armadura> criarArmadura(@Body Armadura armadura);

    // --- ESCUDOS ---
    @GET("api/escudos")
    Call<List<Escudo>> listarEscudos();

    @POST("api/escudos")
    Call<Escudo> criarEscudo(@Body Escudo escudo);

    // --- DIVINDADES ---
    @GET("api/divindades")
    Call<List<Divindade>> listarDivindades();

    @POST("api/divindades")
    Call<Divindade> criarDivindade(@Body Divindade divindade);

    // --- PERÍCIAS ---
    @GET("api/pericias")
    Call<List<Pericia>> listarPericias();

    @POST("api/pericias")
    Call<Pericia> criarPericia(@Body Pericia pericia);

    // --- FEITIÇOS ---
    @GET("api/feiticos")
    Call<List<Feitico>> listarFeiticos();

    @POST("api/feiticos")
    Call<Feitico> criarFeitico(@Body Feitico feitico);

    // --- INVENTÁRIOS ---
    @GET("api/inventarios")
    Call<List<Inventario>> listarInventarios();

    @POST("api/inventarios")
    Call<Inventario> criarInventario(@Body Inventario inventario);

    class Factory {
        private static RpgApiService instance;

        public static RpgApiService getInstance() {
            if (instance == null) {
                OkHttpClient client = new OkHttpClient.Builder()
                        .connectTimeout(30, TimeUnit.SECONDS)
                        .readTimeout(30, TimeUnit.SECONDS)
                        .build();

                Retrofit retrofit = new Retrofit.Builder()
                        .baseUrl("http://localhost:8080/") // Funciona com adb reverse
                        .client(client)
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();

                instance = retrofit.create(RpgApiService.class);
            }
            return instance;
        }
    }
}
