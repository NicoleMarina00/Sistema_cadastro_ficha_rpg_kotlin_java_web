package com.example.rpgapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.rpgapp.model.*;
import com.example.rpgapp.network.RpgApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCategorias;
    private ListView listViewItens;
    private ArrayAdapter<String> adapter;
    private List<String> dadosExibidos = new ArrayList<>();

    private final String[] categorias = {
            "Personagens", "Raças", "Classes", "Armas",
            "Armaduras", "Escudos", "Divindades", "Perícias", "Feitiços", "Inventários"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCategorias = findViewById(R.id.spinnerCategorias);
        listViewItens = findViewById(R.id.listViewItens);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dadosExibidos);
        listViewItens.setAdapter(adapter);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categorias);
        spinnerCategorias.setAdapter(spinnerAdapter);

        spinnerCategorias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                carregarDadosCategoria(categorias[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void carregarDadosCategoria(String categoria) {
        RpgApiService api = RpgApiService.Factory.getInstance();

        switch (categoria) {
            case "Personagens":
                api.listarPersonagens().enqueue(new Callback<List<Personagem>>() {
                    @Override
                    public void onResponse(Call<List<Personagem>> call, Response<List<Personagem>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            dadosExibidos.clear();
                            for (Personagem p : response.body()) {
                                dadosExibidos.add(p.getNome() + " (For: " + p.getForca() + ", Int: " + p.getInteligencia() + ")");
                            }
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<List<Personagem>> call, Throwable t) { erroRede(t); }
                });
                break;

            case "Raças":
                api.listarRacas().enqueue(new Callback<List<Raca>>() {
                    @Override
                    public void onResponse(Call<List<Raca>> call, Response<List<Raca>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            dadosExibidos.clear();
                            for (Raca r : response.body()) {
                                dadosExibidos.add(r.getNome() + " - " + r.getHabilidade());
                            }
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<List<Raca>> call, Throwable t) { erroRede(t); }
                });
                break;

            case "Classes":
                api.listarClasses().enqueue(new Callback<List<Classe>>() {
                    @Override
                    public void onResponse(Call<List<Classe>> call, Response<List<Classe>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            dadosExibidos.clear();
                            for (Classe c : response.body()) {
                                dadosExibidos.add(c.getNome() + ": " + c.getDescricao());
                            }
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<List<Classe>> call, Throwable t) { erroRede(t); }
                });
                break;

            case "Armas":
                api.listarArmas().enqueue(new Callback<List<Arma>>() {
                    @Override
                    public void onResponse(Call<List<Arma>> call, Response<List<Arma>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            dadosExibidos.clear();
                            for (Arma a : response.body()) {
                                dadosExibidos.add(a.getNome() + " (Ataque: " + a.getValorAtaque() + ")");
                            }
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<List<Arma>> call, Throwable t) { erroRede(t); }
                });
                break;

            case "Armaduras":
                api.listarArmaduras().enqueue(new Callback<List<Armadura>>() {
                    @Override
                    public void onResponse(Call<List<Armadura>> call, Response<List<Armadura>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            dadosExibidos.clear();
                            for (Armadura a : response.body()) {
                                dadosExibidos.add(a.getNome() + " (Defesa: " + a.getValorDefesa() + ")");
                            }
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<List<Armadura>> call, Throwable t) { erroRede(t); }
                });
                break;

            case "Escudos":
                api.listarEscudos().enqueue(new Callback<List<Escudo>>() {
                    @Override
                    public void onResponse(Call<List<Escudo>> call, Response<List<Escudo>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            dadosExibidos.clear();
                            for (Escudo e : response.body()) {
                                dadosExibidos.add(e.getNome() + " (Defesa: " + e.getValorDefesa() + ")");
                            }
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<List<Escudo>> call, Throwable t) { erroRede(t); }
                });
                break;

            case "Divindades":
                api.listarDivindades().enqueue(new Callback<List<Divindade>>() {
                    @Override
                    public void onResponse(Call<List<Divindade>> call, Response<List<Divindade>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            dadosExibidos.clear();
                            for (Divindade d : response.body()) {
                                dadosExibidos.add(d.getNome() + " - " + d.getDescricao());
                            }
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<List<Divindade>> call, Throwable t) { erroRede(t); }
                });
                break;

            case "Perícias":
                api.listarPericias().enqueue(new Callback<List<Pericia>>() {
                    @Override
                    public void onResponse(Call<List<Pericia>> call, Response<List<Pericia>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            dadosExibidos.clear();
                            for (Pericia p : response.body()) {
                                dadosExibidos.add(p.getNome() + " - " + p.getDescricao());
                            }
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<List<Pericia>> call, Throwable t) { erroRede(t); }
                });
                break;

            case "Feitiços":
                api.listarFeiticos().enqueue(new Callback<List<Feitico>>() {
                    @Override
                    public void onResponse(Call<List<Feitico>> call, Response<List<Feitico>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            dadosExibidos.clear();
                            for (Feitico f : response.body()) {
                                dadosExibidos.add(f.getNome() + " - " + f.getDescricao());
                            }
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<List<Feitico>> call, Throwable t) { erroRede(t); }
                });
                break;

            case "Inventários":
                api.listarInventarios().enqueue(new Callback<List<Inventario>>() {
                    @Override
                    public void onResponse(Call<List<Inventario>> call, Response<List<Inventario>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            dadosExibidos.clear();
                            for (Inventario i : response.body()) {
                                dadosExibidos.add(i.getPersonagemNome() + " -> " + i.getNome() + " (Qtd: " + i.getQuantidade() + ")");
                            }
                            adapter.notifyDataSetChanged();
                        }
                    }
                    @Override public void onFailure(Call<List<Inventario>> call, Throwable t) { erroRede(t); }
                });
                break;
        }
    }

    private void erroRede(Throwable t) {
        Toast.makeText(this, "Erro: " + t.getMessage(), Toast.LENGTH_LONG).show();
    }
}
