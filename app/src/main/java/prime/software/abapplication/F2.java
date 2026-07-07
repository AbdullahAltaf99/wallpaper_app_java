package prime.software.abapplication;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class F2 extends Fragment {
    private static final String TAG = "F2";;
    RecyclerView recyclerview;
    List<Recyclermodel> list = new ArrayList<>();
    Recycleradapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_f2, container, false);
        recyclerview = view.findViewById(R.id.recyclerview);

        // Set up RecyclerView
        adapter = new Recycleradapter(getContext(), list);
        recyclerview.setLayoutManager(new GridLayoutManager(getContext(), 3));
        recyclerview.setAdapter(adapter);
        fetchImagesFromFirebase();


        return view;
    }

    private void fetchImagesFromFirebase() {
        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference().child("User");

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list.clear(); // Clear the list to avoid duplication

                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    // Convert snapshot to Recyclermodel
                    Recyclermodel model = dataSnapshot.getValue(Recyclermodel.class);

                    if (model != null && model.getUrl() != null) {
                        list.add(model);
                    } else {
                        Log.w(TAG, "Recyclermodel object is null or URL is missing.");
                    }
                }
                adapter.notifyDataSetChanged(); // Notify adapter of data change
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e(TAG, "Firebase error: " + error.getMessage());
                Toast.makeText(getContext(), "Failed to load images: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}




