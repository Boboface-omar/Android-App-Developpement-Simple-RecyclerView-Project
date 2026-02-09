package com.example.rviewpractice;

// Etape 04 : MainActivity.java

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private List<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialise le RecyclerView
        recyclerView = findViewById(R.id.recyclerView);

        // Initialise la liste de produits
        productList = new ArrayList<>();

        // Ajoute des produits d'exemple
        // Note: Vous devez créer ces drawables dans res/drawable/
        productList.add(new Product("iPhone 14", 999.99, R.drawable.circle, false));
        productList.add(new Product("Samsung Galaxy", 899.99, R.drawable.circle, false));
        productList.add(new Product("MacBook Pro", 1999.99, R.drawable.circle, false));
        productList.add(new Product("AirPods Pro", 249.99, R.drawable.circle, false));
        productList.add(new Product("iPad Air", 749.99, R.drawable.circle, false));
        productList.add(new Product("Apple Watch", 399.99, R.drawable.circle, false));
        productList.add(new Product("Sony Headphones", 299.99, R.drawable.circle, false));
        productList.add(new Product("Google Pixel", 799.99, R.drawable.circle, false));

        // Configure le LayoutManager
        // LinearLayoutManager pour une liste verticale
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        // Crée et configure l'adapter
        adapter = new ProductAdapter(productList);

        // Gère le clic sur "Ajouter au panier"
        adapter.setOnAddToCartClickListener(new ProductAdapter.OnAddToCartClickListener() {
            @Override
            public void onAddToCartClick(int position) {
                // Récupère le produit cliqué
                Product product = productList.get(position);

                // Met à jour l'état du produit
                product.setInCart(true);

                // Notifie l'adapter du changement à cette position
                adapter.notifyItemChanged(position);

                // Affiche un message à l'utilisateur
                Toast.makeText(MainActivity.this,
                        product.getName() + " ajouté au panier!",
                        Toast.LENGTH_SHORT).show();

                // Bonus: Compter les produits dans le panier
                int cartCount = countProductsInCart();
                Toast.makeText(MainActivity.this,
                        "Panier: " + cartCount + " produit(s)",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Ajoute une décoration (séparateur entre les items)
        DividerItemDecoration divider = new DividerItemDecoration(
                recyclerView.getContext(),
                layoutManager.getOrientation());
        recyclerView.addItemDecoration(divider);

        // Définit l'adapter sur le RecyclerView
        recyclerView.setAdapter(adapter);
    }

    // Méthode utilitaire pour compter les produits dans le panier
    private int countProductsInCart() {
        int count = 0;
        for (Product product : productList) {
            if (product.isInCart()) {
                count++;
            }
        }
        return count;
    }
}