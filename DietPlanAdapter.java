package com.example.nutriplan;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DietPlanAdapter extends RecyclerView.Adapter<DietPlanAdapter.ViewHolder> {

    private List<Meal> mealList;
    private OnMealClickListener listener;
    private boolean showAddButton;
    private String category;

    public interface OnMealClickListener {
        void onMealClick(Meal meal);
    }

    public DietPlanAdapter(List<Meal> mealList, OnMealClickListener listener, boolean showAddButton, String category) {
        this.mealList = mealList;
        this.listener = listener;
        this.showAddButton = showAddButton;
        this.category = category;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_meal_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Meal meal = mealList.get(position);
        holder.name.setText(meal.getName());
        holder.details.setText(meal.getDetails());
        holder.kcal.setText(meal.getKcal());
        holder.img.setImageResource(meal.getImageRes());

        if (showAddButton) {
            holder.btnAddMeal.setVisibility(View.VISIBLE);
            holder.btnAddMeal.setOnClickListener(v -> {
                AlertDialog.Builder builder = new AlertDialog.Builder(v.getContext());
                builder.setTitle("Add Custom Meal");

                LinearLayout layout = new LinearLayout(v.getContext());
                layout.setOrientation(LinearLayout.VERTICAL);
                layout.setPadding(50, 20, 50, 20);

                final EditText inputName = new EditText(v.getContext());
                inputName.setHint("Food Name");
                layout.addView(inputName);

                final EditText inputDetails = new EditText(v.getContext());
                inputDetails.setHint("Ingredients");
                layout.addView(inputDetails);

                final EditText inputKcal = new EditText(v.getContext());
                inputKcal.setHint("Calories");
                layout.addView(inputKcal);

                builder.setView(layout);

                // Context yahan save kar lein
                final Context context = v.getContext();

                builder.setPositiveButton("Add", (dialog, which) -> {
                    String name = inputName.getText().toString();
                    String details = inputDetails.getText().toString();
                    String kcalString = inputKcal.getText().toString();
                    int kcal = Integer.parseInt(kcalString.isEmpty() ? "0" : kcalString);

                    // SharedPreferences logic (Jaise pehle tha)
                    SharedPreferences prefs = context.getSharedPreferences("UserRegistrationData", Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor = prefs.edit();
                    editor.putString(category.toUpperCase() + "_NAME", name);
                    editor.putString(category.toUpperCase() + "_DETAILS", details);
                    editor.putInt(category.toUpperCase() + "_KCAL", kcal);
                    editor.putInt("saved_calories", prefs.getInt("saved_calories", 0) + kcal);
                    editor.apply();

                    // Room Database Logic (New Addition)
                    new Thread(() -> {
                        AppDatabase db = androidx.room.Room.databaseBuilder(context.getApplicationContext(),
                                AppDatabase.class, "nutriplan-db").build();

                        String date = new java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault()).format(new java.util.Date());
                        MealEntity newMeal = new MealEntity(name, kcal + " kcal", date);
                        db.mealDao().insert(newMeal);

                        ((Activity) context).runOnUiThread(() -> {
                            Toast.makeText(context, "Added to History!", Toast.LENGTH_SHORT).show();
                            notifyDataSetChanged();
                        });
                    }).start();
                });
                builder.setNegativeButton("Cancel", null);
                builder.show();
            });
        } else {
            holder.btnAddMeal.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onMealClick(meal);
        });
    }

    @Override
    public int getItemCount() { return mealList.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, details, kcal;
        ImageView img, btnAddMeal;

        public ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.meal_name);
            details = itemView.findViewById(R.id.meal_details);
            kcal = itemView.findViewById(R.id.meal_kcal);
            img = itemView.findViewById(R.id.meal_image);
            btnAddMeal = itemView.findViewById(R.id.btn_add_meal);
        }
    }
}