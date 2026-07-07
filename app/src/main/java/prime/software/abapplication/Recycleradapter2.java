package prime.software.abapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class Recycleradapter2  extends RecyclerView.Adapter<Recycleradapter2.ViewHolder2> {

    Context context;
    List<Recyclermodel2> catalist = new ArrayList<>();

    public Recycleradapter2(Context context, List<Recyclermodel2> list) {
        this.context = context;
        this.catalist = catalist;
    }

    @NonNull
    @Override
    public Recycleradapter2.ViewHolder2 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.categories,parent,false);
        return new ViewHolder2(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Recycleradapter2.ViewHolder2 holder, int position) {
        Recyclermodel2 model = catalist.get(position);
        holder.cata_text.setText(model.getCata_text());
        Glide.with(context).load(model.getUrl2()).into(holder.cata_img);

        holder.cata_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

    }

    @Override
    public int getItemCount() {
        return catalist.size();
    }
    public class ViewHolder2 extends RecyclerView.ViewHolder {

        TextView cata_text;
        ImageView cata_img;
        CardView cata_card;
        public ViewHolder2(@NonNull View itemView) {
            super(itemView);
            cata_text =itemView.findViewById(R.id.cata_text);
            cata_img =itemView.findViewById(R.id.cata_img);
            cata_card = itemView.findViewById(R.id.cata_card);
        }
    }
}
