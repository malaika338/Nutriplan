package com.example.nutriplan;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    // Ab hum sirf ek list use karenge jo database se aayegi
    private List<MealEntity> mealList;

    // Constructor: Sirf ek list lega
    public HistoryAdapter(List<MealEntity> mealList) {
        this.mealList = mealList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Database se data utha kar TextView mein set kar rahe hain
        MealEntity meal = mealList.get(position);
        holder.mealName.setText(meal.name);
        holder.mealCalories.setText(meal.calories);
        holder.mealDate.setText(meal.date);
    }

    @Override
    public int getItemCount() {
        return mealList.size(); // List ka size return karega
    }

    // ViewHolder class: UI elements ko link karti hai
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView mealName, mealCalories, mealDate;

        public ViewHolder(View itemView) {
            super(itemView);
            // ID check kar lein: Aapke XML (item_history.xml) mein yahi ID honi chahiye
            mealName = itemView.findViewById(R.id.tv_meal_name);
            mealCalories = itemView.findViewById(R.id.tv_meal_calories);
            mealDate = itemView.findViewById(R.id.tv_meal_date);
        }
    }
}