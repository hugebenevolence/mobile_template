package fpt.edu.vn.pe_template;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import fpt.edu.vn.pe_template.database.AppDatabase;
import fpt.edu.vn.pe_template.databinding.ActivityItemFormBinding;
import fpt.edu.vn.pe_template.model.Item;

public class ItemFormActivity extends AppCompatActivity {
    private ActivityItemFormBinding binding;
    private AppDatabase db;
    private int itemId = -1; // -1 = add new

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityItemFormBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        db = AppDatabase.getInstance(this);

        // Setup toolbar navigation
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Check if editing existing item
        itemId = getIntent().getIntExtra("item_id", -1);
        if (itemId != -1) {
            Item item = db.itemDao().getAll().stream()
                    .filter(i -> i.getId() == itemId)
                    .findFirst()
                    .orElse(null);
            if (item != null) {
                binding.inputName.setText(item.getName());
                binding.inputDescription.setText(item.getDescription());
            }
        }

        // Save button click listener
        binding.saveButton.setOnClickListener(v -> {
            String name = binding.inputName.getText().toString().trim();
            String description = binding.inputDescription.getText().toString().trim();

            // Validate input fields
            if (name.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (itemId == -1) {
                // Add new item
                db.itemDao().insert(new Item(name, description));
                Toast.makeText(this, "Item added successfully!", Toast.LENGTH_SHORT).show();
            } else {
                // Update existing item
                Item updated = new Item(name, description);
                updated.setId(itemId);
                db.itemDao().update(updated);
                Toast.makeText(this, "Item updated successfully!", Toast.LENGTH_SHORT).show();
            }
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}