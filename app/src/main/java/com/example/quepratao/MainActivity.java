package com.example.quepratao;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
// ... outros imports

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewRecipes;
    private FloatingActionButton fabAddRecipe;
    private RecipeAdapter adapter;
    private List<String> recipeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // ... seu código EdgeToEdge ...
        setContentView(R.layout.activity_main);
        // ... seu listener do EdgeToEdge ...

        recyclerViewRecipes = findViewById(R.id.recyclerViewRecipes);
        fabAddRecipe = findViewById(R.id.fabAddRecipe);

        // Chama o método que configura a lista
        setupRecyclerView();

        fabAddRecipe.setOnClickListener(view -> {
            Toast.makeText(MainActivity.this, "Adicionar nova receita!", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupRecyclerView() {
        // 1. Crie dados de exemplo
        recipeList = new ArrayList<>();
        recipeList.add("Bolo de Cenoura");
        recipeList.add("Feijoada Completa");
        recipeList.add("Pão de Queijo Mineiro");
        recipeList.add("Lasanha à Bolonhesa");

        // 2. Crie a instância do seu novo adapter
        adapter = new RecipeAdapter(this, recipeList);

        // 3. Configure o RecyclerView para usar o adapter e um LayoutManager
        recyclerViewRecipes.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewRecipes.setAdapter(adapter);
    }
}