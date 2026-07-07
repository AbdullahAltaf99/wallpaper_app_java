package prime.software.abapplication;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.sackcentury.shinebuttonlib.ShineButton;

import java.util.ArrayList;
import java.util.List;

public class Recycleradapter extends RecyclerView.Adapter<Recycleradapter.ViewHolder> {

    Context context;
    List<Recyclermodel> list;
    DatabaseHelper databaseHelper;

    public Recycleradapter() {
    }

    public Recycleradapter(Context context, List<Recyclermodel> list) {
        this.context = context;
        this.list = list;
        this.databaseHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public Recycleradapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.walpapers, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Recycleradapter.ViewHolder holder, int position) {

        Recyclermodel model = list.get(position);
        Glide.with(context).load(model.getUrl())
                .thumbnail(Glide.with(context).load(R.drawable.loading3))
                .into(holder.walpapers);

        holder.favButton.setChecked(databaseHelper.isFavorite(model.getUrl()));

        holder.walpapers.setOnClickListener(v -> {
            Intent intent = new Intent(context, Imagepager.class);
            ArrayList<String> imageUrls = new ArrayList<>();
            for (Recyclermodel item : list) {
                imageUrls.add(item.getUrl());
            }
            intent.putStringArrayListExtra("imageUrls", imageUrls);
            intent.putExtra("position", position);
            context.startActivity(intent);
        });

        holder.favButton.setOnClickListener(v -> {
            if (databaseHelper.isFavorite(model.getUrl())) {
                databaseHelper.removeFavorite(model.getUrl());
                holder.favButton.setChecked(false);
            } else {
                databaseHelper.addFavorite(model.getUrl());
                holder.favButton.setChecked(true);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView walpapers;
        ShineButton favButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            walpapers = itemView.findViewById(R.id.walpapers);
            favButton = itemView.findViewById(R.id.fav_button);
        }
    }
}

