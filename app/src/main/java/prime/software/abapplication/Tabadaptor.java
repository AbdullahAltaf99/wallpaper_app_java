package prime.software.abapplication;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class Tabadaptor extends FragmentStateAdapter {
    public Tabadaptor(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    public Tabadaptor(@NonNull Fragment fragment) {
        super(fragment);
    }

    public Tabadaptor(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 0:
                return new Cars();
            case 1:
                return new Anime();
            case 2:
                return new Nature();
            case 3:
                return new Space();
            default:
                return new Cars();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
