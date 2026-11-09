package com.example.rpgservermobile.network;

import com.example.rpgservermobile.model.Arma;
import com.example.rpgservermobile.model.Armadura;
import com.example.rpgservermobile.model.Classe;
import com.example.rpgservermobile.model.Divindade;
import com.example.rpgservermobile.model.Escudo;
import com.example.rpgservermobile.model.Feitico;
import com.example.rpgservermobile.model.Inventario;
import com.example.rpgservermobile.model.Pericia;
import com.example.rpgservermobile.model.Personagem;
import com.example.rpgservermobile.model.Raca;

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
    Call<Void> deletarPersonagem(@Path("id") int id);

    // --- RAÇAS ---
    @GET("api/racas")
    Call<List<Raca>> listarRacas();

    @POST("api/racas")
    Call<Raca> criarRaca(@Body Raca raca);

    @DELETE("api/racas/{id}")
    Call<Void> deletarRaca(@Path("id") int id);

    // --- CLASSES ---
    @GET("api/classes")
    Call<List<Classe>> listarClasses();

    @POST("api/classes")
    Call<Classe> criarClasse(@Body Classe classe);

    @DELETE("api/classes/{id}")
    Call<Void> deletarClasse(@Path("id") int id);

    // --- ARMAS ---
    @GET("api/armas")
    Call<List<Arma>> listarArmas();

    @POST("api/armas")
    Call<Arma> criarArma(@Body Arma arma);

    @DELETE("api/armas/{id}")
    Call<Void> deletarArma(@Path("id") int id);

    // --- ARMADURAS ---
    @GET("api/armaduras")
    Call<List<Armadura>> listarArmaduras();

    @POST("api/armaduras")
    Call<Armadura> criarArmadura(@Body Armadura armadura);

    @DELETE("api/armaduras/{id}")
    Call<Void> deletarArmadura(@Path("id") int id);

    // --- ESCUDOS ---
    @GET("api/escudos")
    Call<List<Escudo>> listarEscudos();

    @POST("api/escudos")
    Call<Escudo> criarEscudo(@Body Escudo escudo);

    @DELETE("api/escudos/{id}")
    Call<Void> deletarEscudo(@Path("id") int id);

    // --- DIVINDADES ---
    @GET("api/divindades")
    Call<List<Divindade>> listarDivindades();

    @POST("api/divindades")
    Call<Divindade> criarDivindade(@Body Divindade divindade);

    @DELETE("api/divindades/{id}")
    Call<Void> deletarDivindade(@Path("id") int id);

    // --- PERÍCIAS ---
    @GET("api/pericias")
    Call<List<Pericia>> listarPericias();

    @POST("api/pericias")
    Call<Pericia> criarPericia(@Body Pericia pericia);

    @DELETE("api/pericias/{id}")
    Call<Void> deletarPericia(@Path("id") int id);

    // --- FEITIÇOS ---
    @GET("api/feiticos")
    Call<List<Feitico>> listarFeiticos();

    @POST("api/feiticos")
    Call<Feitico> criarFeitico(@Body Feitico feitico);

    @DELETE("api/feiticos/{id}")
    Call<Void> deletarFeitico(@Path("id") int id);

    // --- INVENTÁRIOS ---
    @GET("api/inventarios")
    Call<List<Inventario>> listarInventarios();

    @POST("api/inventarios")
    Call<Inventario> criarInventario(@Body Inventario inventario);

    @DELETE("api/inventarios/{id}")
    Call<Void> deletarInventario(@Path("id") int id);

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
