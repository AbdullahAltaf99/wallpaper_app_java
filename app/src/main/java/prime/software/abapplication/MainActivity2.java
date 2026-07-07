package prime.software.abapplication;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager2.widget.ViewPager2;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import nl.joery.animatedbottombar.AnimatedBottomBar;

public class MainActivity2 extends AppCompatActivity {
    DrawerLayout drawerLayout;
    Toolbar toolbar;
    NavigationView navigationView;
    AnimatedBottomBar bottomnavigation;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        bottomnavigation = findViewById(R.id.bottomnevigation);
        drawerLayout = findViewById(R.id.drawerlayout);
        toolbar = findViewById(R.id.toolbar);
        navigationView = findViewById(R.id.navigationview);




        View drawerHeader = navigationView.getHeaderView(0);
        LottieAnimationView lottieAnimationView = drawerHeader.findViewById(R.id.lottieanimation);
        lottieAnimationView.setRepeatCount(LottieDrawable.INFINITE);
        lottieAnimationView.playAnimation();

        toolbar.setTitle("4K Wallpapers");
        toolbar.setNavigationOnClickListener(view1 -> drawerLayout.openDrawer(GravityCompat.START));


        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                Fragment selectedFragment = null;

                if (id == R.id.favorites) {
                    selectedFragment = new Favorite();
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.framelayout, selectedFragment)
                            .addToBackStack(null)
                            .commit();
                } else if (id == R.id.settings) {
                    Intent intent = new Intent(MainActivity2.this, MainActivity3.class);
                    startActivity(intent);
                    // Optionally, finish the current activity if you don't want to return to it
                    finish();
                } else if (id == R.id.anydoubts) {
                    selectedFragment = new Privacypolicy();
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.framelayout, selectedFragment)
                            .addToBackStack(null)
                            .commit();
                }

                // Close the drawer regardless of which item was selected
                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });



        if (savedInstanceState==null){
            getSupportFragmentManager().beginTransaction().replace(R.id.framelayout,new F2()).commit();
        }

        bottomnavigation.setOnTabSelectListener(new AnimatedBottomBar.OnTabSelectListener() {
            @Override
            public void onTabSelected(int i, @Nullable AnimatedBottomBar.Tab tab, int i1, @NonNull AnimatedBottomBar.Tab tab1) {
                int id = tab1.getId();
                Fragment fragment = null;
                if (id==R.id.btm_home){
                    fragment = new F2();
                }else if (id==R.id.btm_car) {
                    fragment = new F1();
                }


                if (fragment != null) {
                    FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();

                    // Determine direction of animation based on tab selection
                    if (i < i1) { // Moving to a right tab
                        transaction.setCustomAnimations(R.anim.abanim, R.anim.abanim2);
                    } else { // Moving to a left tab
                        transaction.setCustomAnimations(R.anim.abanim3, R.anim.abanim4);
                    }

                    transaction.replace(R.id.framelayout, fragment);
                    transaction.commit();
                }

            }

            @Override
            public void onTabReselected(int i, @NonNull AnimatedBottomBar.Tab tab) {

            }
        });

/*
        bottomnavigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id==R.id.btm_home){
                    getSupportFragmentManager().beginTransaction().replace(R.id.framelayout,new F1()).commit();
                } else if (id==R.id.btm_tyre) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.framelayout,new F2()).commit();
                } else if (id==R.id.btm_car) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.framelayout,new F3()).commit();
                } else if (id==R.id.btm_account) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.framelayout,new F4()).commit();
                }
                return true;
            }
        });
*/
    }
}