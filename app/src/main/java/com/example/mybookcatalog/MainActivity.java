package com.example.mybookcatalog;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Initializing MainActivity");
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.recycler_view_books);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Book> bookList = new ArrayList<>();
        // Adding books using string resources to avoid duplication and potential bugs
        bookList.add(new Book(getString(R.string.title_startup_savage), getString(R.string.author_nicole_vega), "Business / Entrepreneurship", "A brutally honest guide to launching a tech startup in the real world, full of failures, pivots, and unexpected wins.", R.drawable.startup_savage));
        bookList.add(new Book(getString(R.string.title_neon_ghosts), getString(R.string.author_khalid_jones), "Urban Fantasy / Mystery", "A private investigator with the ability to see spirits uncovers a supernatural conspiracy beneath the city's neon lights.", R.drawable.neon_ghosts));
        bookList.add(new Book(getString(R.string.title_eat_green), getString(R.string.author_sanjay_patel), "Health & Wellness", "A practical guide to plant-based nutrition and detox living, backed by science and easy recipes.", R.drawable.eat_green));
        bookList.add(new Book(getString(R.string.title_crimson_skies), getString(R.string.author_tomasz_novak), "Historical Fiction / WWII", "The intertwined lives of resistance fighters, spies, and survivors during the Nazi occupation of Warsaw.", R.drawable.crimson_skies));
        bookList.add(new Book(getString(R.string.title_art_stillness), getString(R.string.author_tara_bell), "Self-Help / Mindfulness", "Learn how to find peace in a chaotic world by mastering the ancient wisdom of stillness.", R.drawable.art_stillness));
        bookList.add(new Book(getString(R.string.title_last_ember), getString(R.string.author_daniel_roth), "Historical Thriller", "A former archaeologist is pulled into a deadly conspiracy when ancient secrets buried beneath Rome resurface.", R.drawable.img_1));
        bookList.add(new Book(getString(R.string.title_quantum_mirage), getString(R.string.author_lila_chen), "Science Fiction", "In a future where time travel is illegal, a rogue physicist must choose between saving the world or saving her daughter.", R.drawable.quantum_mirage));
        bookList.add(new Book(getString(R.string.title_roots_wings), getString(R.string.author_maria_esteban), "Literary Fiction", "A moving generational story of a Cuban-American family searching for identity, belonging, and redemption.", R.drawable.roots_wings));
        bookList.add(new Book(getString(R.string.title_mind_sculptor), getString(R.string.author_evan_shaw), "Psychology / Non-Fiction", "A groundbreaking look at neuroplasticity and how you can rewire your brain for success and happiness.", R.drawable.mind_sculptor));
        bookList.add(new Book(getString(R.string.title_chronicles_library), getString(R.string.author_faulkner), "Fantasy / Adventure", "A young librarian discovers that ancient books can open portals to other worlds—but not all stories have happy endings.", R.drawable.chronicles_library));

        Log.d(TAG, "onCreate: Book list size: " + bookList.size());

        BookAdapter adapter = new BookAdapter(bookList, book -> {
            Log.d(TAG, "onBookClick: Navigating to detail for: " + book.getTitle());
            openDetail(book);
        });

        recyclerView.setAdapter(adapter);

        // Featured card click listeners
        setupFeaturedClick(R.id.card_featured, getString(R.string.title_last_ember), bookList);
        setupFeaturedClick(R.id.card_featured_quantum, getString(R.string.title_quantum_mirage), bookList);
        setupFeaturedClick(R.id.card_featured_roots, getString(R.string.title_roots_wings), bookList);
        setupFeaturedClick(R.id.card_featured_mind, getString(R.string.title_mind_sculptor), bookList);
        setupFeaturedClick(R.id.card_featured_library, getString(R.string.title_chronicles_library), bookList);
    }

    private void setupFeaturedClick(int viewId, String bookTitle, List<Book> bookList) {
        findViewById(viewId).setOnClickListener(v -> {
            for (Book book : bookList) {
                if (book.getTitle().equals(bookTitle)) {
                    openDetail(book);
                    break;
                }
            }
        });
    }

    private void openDetail(Book book) {
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra("book", book);
        startActivity(intent);
    }
}
