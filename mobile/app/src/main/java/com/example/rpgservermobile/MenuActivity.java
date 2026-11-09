package com.example.rpgservermobile;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    private final String[] secoes = {
            "Personagens", "Raças", "Classes", "Armas",
            "Armaduras", "Escudos", "Divindades", "Perícias", "Feitiços", "Inventários"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        ListView listView = findViewById(R.id.listViewMenu);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, secoes);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            String categoriaEscolhida = secoes[position];
            Intent intent = new Intent(MenuActivity.this, CatalogoActivity.class);
            intent.putExtra("CATEGORIA", categoriaEscolhida);
            startActivity(intent);
        });
    }
}
