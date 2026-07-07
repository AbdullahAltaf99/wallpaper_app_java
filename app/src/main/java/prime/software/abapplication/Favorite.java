package prime.software.abapplication;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.List;

public class Favorite extends Fragment {

    RecyclerView recyclerView;
    Recycleradapter adapter;
    DatabaseHelper databaseHelper;
    List<Recyclermodel> favoriteList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_favorite, container, false);

        recyclerView = view.findViewById(R.id.recyclerview_favorite);
        databaseHelper = new DatabaseHelper(getContext());
        favoriteList = new ArrayList<>();

        // Set up RecyclerView
        adapter = new Recycleradapter(getContext(), favoriteList);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        recyclerView.setAdapter(adapter);

        fetchFavorites();

        return view;
    }

    private void fetchFavorites() {
        List<String> favoriteUrls = databaseHelper.getAllFavorites();

        for (String url : favoriteUrls) {
            Recyclermodel model = new Recyclermodel();
            model.setUrl(url);
            favoriteList.add(model);
        }

        adapter.notifyDataSetChanged();
    }
}
