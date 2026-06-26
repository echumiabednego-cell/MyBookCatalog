package com.example.mybookcatalog;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {
    private static final String TAG = "DetailActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        // Handle window insets for EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detail_main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Book book;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            book = getIntent().getSerializableExtra("book", Book.class);
        } else {
            book = (Book) getIntent().getSerializableExtra("book");
        }

        Log.d(TAG, "onCreate: Displaying details for: " + (book != null ? book.getTitle() : "null"));

        if (book != null) {
            ImageView bookImageView = findViewById(R.id.image_detail_book);
            TextView titleTextView = findViewById(R.id.text_detail_title);
            TextView authorTextView = findViewById(R.id.text_detail_author);
            TextView genreTextView = findViewById(R.id.text_detail_genre);
            TextView descriptionTextView = findViewById(R.id.text_detail_description);
            Button purchaseButton = findViewById(R.id.button_purchase);

            bookImageView.setImageResource(book.getImageResourceId());
            titleTextView.setText(book.getTitle());
            authorTextView.setText(book.getAuthor());
            genreTextView.setText(book.getGenre());
            descriptionTextView.setText(book.getDescription());

            purchaseButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    simulateMobileMoneyPayment(book.getTitle());
                }
            });
        }
    }

    private void simulateMobileMoneyPayment(String bookTitle) {
        Log.d(TAG, "simulateMobileMoneyPayment: Started for: " + bookTitle);
        Toast.makeText(this, getString(R.string.payment_initiating, bookTitle), Toast.LENGTH_SHORT).show();
        // Simulate a delay
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (!isFinishing()) {
                    Log.d(TAG, "simulateMobileMoneyPayment: Payment successful for: " + bookTitle);
                    Toast.makeText(DetailActivity.this, getString(R.string.payment_successful, bookTitle), Toast.LENGTH_LONG).show();
                }
            }
        }, 2000);
    }
}
