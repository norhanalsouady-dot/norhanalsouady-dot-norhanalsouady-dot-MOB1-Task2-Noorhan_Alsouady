package com.example.daydream;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<Topic> myDataset = new ArrayList<>();
        myDataset.add(new Topic("Architecture", 58, R.drawable.architecture));
        myDataset.add(new Topic("Automotive", 30, R.drawable.automotive));
        myDataset.add(new Topic("Biology", 90, R.drawable.biology));
        myDataset.add(new Topic("Crafts", 121, R.drawable.crafts));
        myDataset.add(new Topic("Business", 78, R.drawable.business));
        myDataset.add(new Topic("Culinary", 118, R.drawable.culinary));
        myDataset.add(new Topic("Design", 423, R.drawable.design));
        myDataset.add(new Topic("Ecology", 28, R.drawable.ecology));
        myDataset.add(new Topic("Engineering", 67, R.drawable.engineering));
        myDataset.add(new Topic("Fashion", 92, R.drawable.fashion));
        myDataset.add(new Topic("Finance", 100, R.drawable.finance));
        myDataset.add(new Topic("Film", 165, R.drawable.film));
        myDataset.add(new Topic("Gaming", 37, R.drawable.gaming));
        myDataset.add(new Topic("Geology", 290, R.drawable.geology));


        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(new TopicAdapter(this, myDataset));
        recyclerView.setHasFixedSize(true);
    }
}