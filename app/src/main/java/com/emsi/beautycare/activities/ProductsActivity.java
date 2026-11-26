/*
 * Projet : beautyCare - Application mobile de parapharmacie
 * Fichier : ProductsActivity.java
 * Description : Écran catalogue : affiche les produits dans un RecyclerView avec options de tri
 * Responsable(s) :
 * - Oubaha Fatima Zahra
 * - Malak Bouras
 * - Hiba El Khatabi
 */

package com.emsi.beautycare.activities;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.emsi.beautycare.R;
import com.emsi.beautycare.adapters.ProductAdapter;
import com.emsi.beautycare.models.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductsActivity extends AppCompatActivity {

    private static final String TAG = "CycleVie";
    private static final String KEY_SORT_POSITION = "sort_position";
    private static final String KEY_SEARCH_TEXT = "search_text";

    private final List<Product> allProducts = new ArrayList<>();
    private final List<Product> displayedProducts = new ArrayList<>();
    private ProductAdapter adapter;
    private Spinner spSort;
    private EditText etSearch;
    private int sortPosition = 0;
    private String categoryFilter;

    // Appelée à la création de l'activité : première fois ou après recréation (rotation, retour système...)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, getString(R.string.cycle_event, "onCreate"));
        setContentView(R.layout.activity_products);

        // ActionBar avec le titre de l'écran
        androidx.appcompat.widget.Toolbar toolbar =
                findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.title_products);
        }

        // Catégorie éventuellement transmise par CategoriesActivity
        categoryFilter = getIntent().getStringExtra("category");

        allProducts.add(new Product("Crème hydratante", "Peau sèche", 129,
                getString(R.string.category_face)));
        allProducts.add(new Product("Gel nettoyant", "Nettoyage visage", 75,
                getString(R.string.category_face)));
        allProducts.add(new Product("Écran solaire SPF 50", "Protection solaire", 159,
                getString(R.string.category_face)));
        allProducts.add(new Product("Shampooing doux", "Tous types de cheveux", 89,
                getString(R.string.category_hair)));
        allProducts.add(new Product("Après-shampooing", "Brillance et nutrition", 95,
                getString(R.string.category_hair)));
        allProducts.add(new Product("Lait corps hydratant", "Hydratation 24h", 110,
                getString(R.string.category_body)));
        displayedProducts.addAll(allProducts);

        RecyclerView rv = findViewById(R.id.recyclerProducts);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(this, displayedProducts);
        rv.setAdapter(adapter);

        etSearch = findViewById(R.id.etSearch);
        // Texte de recherche éventuellement transmis par HomeActivity
        String searchExtra = getIntent().getStringExtra("search");
        if (searchExtra != null && !searchExtra.trim().isEmpty()) {
            etSearch.setText(searchExtra.trim());
        }
        etSearch.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                applyFilterAndSort();
            }

            @Override
            public void afterTextChanged(android.text.Editable s) { }
        });

        spSort = findViewById(R.id.spSort);
        String[] options = getResources().getStringArray(R.array.sort_options);
        spSort.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, options));

        spSort.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                sortPosition = position;
                applyFilterAndSort();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        // Restauration de l'état après rotation : position du tri + texte de recherche
        if (savedInstanceState != null) {
            sortPosition = savedInstanceState.getInt(KEY_SORT_POSITION, 0);
            String savedSearch = savedInstanceState.getString(KEY_SEARCH_TEXT, "");
            etSearch.setText(savedSearch);
            spSort.setSelection(sortPosition);
        }

        // Applique le filtre catégorie + recherche + tri initiaux
        applyFilterAndSort();
    }

    // Filtre la liste selon le texte de recherche puis applique le tri choisi
    private void applyFilterAndSort() {
        String query = etSearch.getText().toString().trim().toLowerCase(Locale.ROOT);
        displayedProducts.clear();
        for (Product p : allProducts) {
            boolean categoryOk = categoryFilter == null
                    || categoryFilter.equals(p.getCategory());
            if (categoryOk && (query.isEmpty()
                    || p.getName().toLowerCase(Locale.ROOT).contains(query)
                    || p.getDescription().toLowerCase(Locale.ROOT).contains(query))) {
                displayedProducts.add(p);
            }
        }
        switch (sortPosition) {
            case 1:
                displayedProducts.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));
                break;
            case 2:
                displayedProducts.sort((a, b) -> Double.compare(b.getPrice(), a.getPrice()));
                break;
            case 3:
                displayedProducts.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
                break;
            default:
                break;
        }
        adapter.notifyDataSetChanged();
    }

    // Appelée avant onStop() quand l'activité est sur le point d'être détruite ou recréée : sauvegarde l'état
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_SORT_POSITION, spSort.getSelectedItemPosition());
        outState.putString(KEY_SEARCH_TEXT, etSearch.getText().toString());
    }

    private void logLifeCycle(String method) {
        String message = getString(R.string.cycle_event, method);
        Log.d(TAG, message);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    // Appelée quand l'activité redevient visible après être passée en arrière-plan (ex : retour de l'écran Home)
    @Override
    protected void onRestart() {
        super.onRestart();
        logLifeCycle("onRestart");
    }

    // Appelée quand l'activité redevient visible (après onCreate ou onRestart)
    @Override
    protected void onStart() {
        super.onStart();
        logLifeCycle("onStart");
    }

    // Appelée quand l'activité passe au premier plan et peut interagir avec l'utilisateur
    @Override
    protected void onResume() {
        super.onResume();
        logLifeCycle("onResume");
    }

    // Appelée quand l'activité perd le focus (dialog, autre activité partiellement visible)
    @Override
    protected void onPause() {
        super.onPause();
        logLifeCycle("onPause");
    }

    // Appelée quand l'activité n'est plus visible (ex : appui sur Home)
    @Override
    protected void onStop() {
        super.onStop();
        logLifeCycle("onStop");
    }

    // Appelée quand l'activité est détruite (finish() ou rotation avec recréation)
    @Override
    protected void onDestroy() {
        super.onDestroy();
        logLifeCycle("onDestroy");
    }
}
