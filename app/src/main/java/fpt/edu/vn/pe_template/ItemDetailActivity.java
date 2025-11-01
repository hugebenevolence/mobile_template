package fpt.edu.vn.pe_template;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import fpt.edu.vn.pe_template.database.AppDatabase;
import fpt.edu.vn.pe_template.databinding.ActivityItemDetailBinding;
import fpt.edu.vn.pe_template.model.Item;

public class ItemDetailActivity extends AppCompatActivity {
    private ActivityItemDetailBinding binding;
    private AppDatabase db;
    private int itemId;
    private Item currentItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityItemDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        db = AppDatabase.getInstance(this);

        // Get item ID from Intent
        itemId = getIntent().getIntExtra("item_id", -1);

        if (itemId != -1) {
            loadItemDetails();
        } else {
            finish();
        }

        // Setup toolbar navigation
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Edit button click listener
        binding.editItemButton.setOnClickListener(v -> {
            Intent intent = new Intent(ItemDetailActivity.this, ItemFormActivity.class);
            intent.putExtra("item_id", itemId);
            startActivity(intent);
        });
    }

    private void loadItemDetails() {
        // Find item by ID
        currentItem = db.itemDao().getAll().stream()
                .filter(i -> i.getId() == itemId)
                .findFirst()
                .orElse(null);

        if (currentItem != null) {
            binding.detailName.setText(currentItem.getName());
            binding.detailDescription.setText(currentItem.getDescription());
        } else {
            finish();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (itemId != -1) {
            loadItemDetails();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}