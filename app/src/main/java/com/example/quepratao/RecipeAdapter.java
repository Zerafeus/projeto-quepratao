package com.example.quepratao;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {

    private Context context;
    private List<String> recipeList; // Em um app real, isso seria uma lista de objetos de Receita

    // O construtor recebe o contexto e a lista de dados
    public RecipeAdapter(Context context, List<String> recipeList) {
        this.context = context;
        this.recipeList = recipeList;
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Infla (cria) o layout de um item da lista a partir do XML
        View view = LayoutInflater.from(context).inflate(R.layout.list_item_recipe, parent, false);
        return new RecipeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        // Pega um item da lista e preenche a view com suas informações
        String recipeName = recipeList.get(position);
        holder.recipeNameTextView.setText(recipeName);

        // --- AQUI ACONTECE A COMUNICAÇÃO ---
        // Configura o listener de clique para o item inteiro
        holder.itemView.setOnClickListener(v -> {
            // Cria a "intenção" de navegar da tela atual para a RecipeDetailActivity
            Intent intent = new Intent(context, RecipeDetailActivity.class);

            // (Próximo passo seria enviar dados, ex: qual receita foi clicada)
            // intent.putExtra("NOME_RECEITA", recipeName);

            // Inicia a navegação para a nova tela
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        // Retorna o número total de itens na lista
        return recipeList.size();
    }

    // "ViewHolder" é uma classe que guarda as referências dos componentes de um item
    public static class RecipeViewHolder extends RecyclerView.ViewHolder {
        TextView recipeNameTextView;
        // Se você adicionar os outros componentes no list_item_recipe.xml com IDs,
        // você pode declará-los aqui também.
        // ImageView recipeImageView;

        public RecipeViewHolder(@NonNull View itemView) {
            super(itemView);
            // Conecta as variáveis com os IDs do XML list_item_recipe.xml
            recipeNameTextView = itemView.findViewById(R.id.textViewRecipeName);
        }
    }
}
