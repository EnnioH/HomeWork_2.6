package com.example.homework_26;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        ArrayList<FoodModel> list = new ArrayList<>();
        list.add(new FoodModel(android.R.drawable.ic_menu_camera, "Salad Burger", 12));
        list.add(new FoodModel(android.R.drawable.ic_menu_gallery, "Cheese Pizza", 15));
        list.add(new FoodModel(android.R.drawable.ic_menu_crop, "French Fries", 9));

        recyclerView.setAdapter(new FoodAdapter(list));
    }
}
