package fpt.edu.vn.pe_template.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import fpt.edu.vn.pe_template.model.Item;

@Dao
public interface ItemDao {
    @Insert
    void insert(Item item);

    @Update
    void update(Item item);

    @Delete
    void delete(Item item);

    @Query("SELECT * FROM items")
    List<Item> getAll();

    @Query("SELECT * FROM items WHERE name LIKE '%' || :keyword || '%'")
    List<Item> searchItems(String keyword);

    @Query("DELETE FROM items")
    void deleteAll();
}