package com.example.rviewpractice;

// Etape 03 : ProductAdapter.java
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    // Liste des produits à afficher
    private List<Product> productList;

    // Interface pour gérer le clic sur le bouton
    public interface OnAddToCartClickListener {
        void onAddToCartClick(int position);
    }

    private OnAddToCartClickListener listener;

    // Constructeur
    public ProductAdapter(List<Product> productList) {
        this.productList = productList;
    }

    // Setter pour le listener
    public void setOnAddToCartClickListener(OnAddToCartClickListener listener) {
        this.listener = listener;
    }

    // 1. Création du ViewHolder
    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate = Transformation XML -> Objet View
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    // 2. Remplissage des données
    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        // Récupère le produit à la position donnée
        Product product = productList.get(position);

        // Formate le prix (ex: 999.99 -> "999,99 €")
        NumberFormat format = NumberFormat.getCurrencyInstance(Locale.FRANCE);
        String formattedPrice = format.format(product.getPrice());

        // Remplit les vues avec les données
        holder.textViewName.setText(product.getName());
        holder.textViewPrice.setText(formattedPrice);
        holder.imageViewProduct.setImageResource(product.getImageResource());

        // Met à jour l'état du bouton selon isInCart
        if (product.isInCart()) {
            holder.buttonAddToCart.setText("✅ Ajouté");
            holder.buttonAddToCart.setEnabled(false);
            holder.buttonAddToCart.setBackgroundColor(0xFFE8F5E8); // Vert clair
        } else {
            holder.buttonAddToCart.setText("🛒 Ajouter");
            holder.buttonAddToCart.setEnabled(true);
            holder.buttonAddToCart.setBackgroundColor(0xFF2196F3); // Bleu
        }

        // Gestion du clic sur le bouton
        holder.buttonAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Vérifie que le listener est défini
                if (listener != null) {
                    // Utilise getAdapterPosition() pour la position actuelle
                    listener.onAddToCartClick(holder.getAdapterPosition());
                }
            }
        });

        // Bonus: Gestion du clic sur tout l'item
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Pour afficher les détails du produit
                // (À implémenter si besoin)
            }
        });
    }

    // 3. Nombre total d'éléments
    @Override
    public int getItemCount() {
        // Retourne la taille de la liste
        return productList.size();
    }

    // Classe ViewHolder interne
    public static class ProductViewHolder extends RecyclerView.ViewHolder {

        // Références aux vues du layout
        ImageView imageViewProduct;
        TextView textViewName;
        TextView textViewPrice;
        Button buttonAddToCart;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);

            // Initialise les références avec findViewById
            imageViewProduct = itemView.findViewById(R.id.imageViewProduct);
            textViewName = itemView.findViewById(R.id.textViewName);
            textViewPrice = itemView.findViewById(R.id.textViewPrice);
            buttonAddToCart = itemView.findViewById(R.id.buttonAddToCart);
        }
    }
}
