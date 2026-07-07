package prime.software.abapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.List;


public class F3 extends Fragment {
    TabLayout catatab;
    ViewPager2 viewpager2;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_f3, container, false);
        catatab = view.findViewById(R.id.catatab);
        viewpager2 = view.findViewById(R.id.viewpager2);

        Tabadaptor tabadaptor = new Tabadaptor(this);
        viewpager2.setAdapter(tabadaptor);

        String[] Tabtitles  ={"| Cars |","| Anime |","| Nature |","| Aniaml |"};
        new TabLayoutMediator(catatab,viewpager2,(tab, position) -> {
           tab.setText(Tabtitles[position]);
        }).attach();







        return view;
    }
    }