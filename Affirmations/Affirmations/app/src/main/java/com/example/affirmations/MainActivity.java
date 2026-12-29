package com.example.affirmations;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<Affirmation> myDataset = new ArrayList<>();
        myDataset.add(new Affirmation(R.string.affirmation1, R.drawable.image1));
        myDataset.add(new Affirmation(R.string.affirmation2, R.drawable.image2));
        myDataset.add(new Affirmation(R.string.affirmation3, R.drawable.image3));
        myDataset.add(new Affirmation(R.string.affirmation4, R.drawable.image4));
        myDataset.add(new Affirmation(R.string.affirmation5, R.drawable.image5));

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new ItemAdapter(this, myDataset));
        recyclerView.setHasFixedSize(true);
    }
}