package fpt.edu.vn.pe_template;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.List;

import fpt.edu.vn.pe_template.database.AppDatabase;
import fpt.edu.vn.pe_template.databinding.ActivityMainBinding;
import fpt.edu.vn.pe_template.model.Item;
import fpt.edu.vn.pe_template.view.ItemAdapter;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ItemAdapter adapter;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        db = AppDatabase.getInstance(this);

        // Add sample data if database is empty
        List<Item> items = db.itemDao().getAll();
        if (items.isEmpty()) {
            addSampleData();
            items = db.itemDao().getAll();
        }

        adapter = new ItemAdapter(items, new ItemAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Item item) {
                Intent intent = new Intent(MainActivity.this, ItemDetailActivity.class);
                intent.putExtra("item_id", item.getId());
                startActivity(intent);
            }

            @Override
            public void onEditClick(Item item) {
                Intent intent = new Intent(MainActivity.this, ItemFormActivity.class);
                intent.putExtra("item_id", item.getId());
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(Item item) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Delete Item")
                        .setMessage("Are you sure you want to delete this item?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            db.itemDao().delete(item);
                            adapter.updateData(db.itemDao().getAll());
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });

        binding.itemRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.itemRecyclerView.setAdapter(adapter);

        binding.addButton.setOnClickListener(v ->
                startActivity(new Intent(this, ItemFormActivity.class))
        );

        // Search functionality
        binding.searchEditText.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                List<Item> results = db.itemDao().searchItems("%" + s + "%");
                adapter.updateData(results);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.updateData(db.itemDao().getAll());
    }

    private void addSampleData() {
        // Insert sample items (10 items như Recipe)
        db.itemDao().insert(new Item("Sample Item 1", "This is a sample description for item 1"));
        db.itemDao().insert(new Item("Sample Item 2", "This is a sample description for item 2"));
        db.itemDao().insert(new Item("Test Product", "Test product for demonstration purposes"));
        db.itemDao().insert(new Item("Demo Entry", "Demo entry with detailed information"));
        db.itemDao().insert(new Item("Example Item", "Example item for learning Android development"));
        db.itemDao().insert(new Item("Practice Data", "Practice data for Room database"));
        db.itemDao().insert(new Item("Learning Sample", "Learning sample for RecyclerView"));
        db.itemDao().insert(new Item("Template Item", "Template item for project structure"));
        db.itemDao().insert(new Item("Code Example", "Code example for MVP architecture"));
        db.itemDao().insert(new Item("Final Sample", "Final sample to complete the dataset"));
    }
}