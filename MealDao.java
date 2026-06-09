package com.example.nutriplan;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface MealDao {
    @Insert
    void insert(MealEntity meal);

    @Query("SELECT * FROM history_table ORDER BY id DESC")
    List<MealEntity> getAllHistory();
}