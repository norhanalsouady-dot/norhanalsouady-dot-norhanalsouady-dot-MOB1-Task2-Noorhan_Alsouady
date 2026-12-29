package com.example.daydream;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.TopicViewHolder> {

    private final Context context;
    private final List<Topic> dataset;

    public TopicAdapter(Context context, List<Topic> dataset) {
        this.context = context;
        this.dataset = dataset;
    }

    public static class TopicViewHolder extends RecyclerView.ViewHolder {
        public ImageView imageView;
        public TextView nameTextView;
        public TextView countTextView;

        public TopicViewHolder(@NonNull View view) {
            super(view);
            imageView = view.findViewById(R.id.topic_image);
            nameTextView = view.findViewById(R.id.topic_name);
            countTextView = view.findViewById(R.id.topic_count);
        }
    }

    @NonNull
    @Override
    public TopicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_topic, parent, false);
        return new TopicViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TopicViewHolder holder, int position) {
        Topic item = dataset.get(position);
        holder.nameTextView.setText(item.getName());
        holder.countTextView.setText(String.valueOf(item.getCourseCount()));
        holder.imageView.setImageResource(item.getImageResourceId());
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }
}
