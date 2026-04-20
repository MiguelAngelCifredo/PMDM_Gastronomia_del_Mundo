package dam.pmdm.gastronomiadelmundo;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EdgeToEdge.enable(this);

        ViewPager2 viewPager = findViewById(R.id.paginador);
        FragmentStateAdapter pagerAdapter = new ScreenSlidePagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        TabLayout tabLayout = findViewById(R.id.pestanias);
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    int texto = 0;
                    int icono = 0;
                    switch (position) {
                        case 0 -> { texto = R.string.txtTab1;
                                    icono = R.drawable.ic_globo;
                        }
                        case 1 -> { texto = R.string.txtTab2;
                                    icono = R.drawable.ic_planta;
                        }
                        case 2 -> { texto = R.string.txtTab3;
                                    icono = R.drawable.ic_cubiertos;
                        }
                    }
                    tab.setText(getString(texto));
                    tab.setIcon(ContextCompat.getDrawable(this, icono));
                }).attach();
    }

    private static class ScreenSlidePagerAdapter extends FragmentStateAdapter {

        public ScreenSlidePagerAdapter(FragmentActivity fa) {
            super(fa);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            Fragment fragment;
            switch (position) {
                case 0  -> fragment = new InternacionalFragment();
                case 1  -> fragment = new IngredientesExoticosFragment();
                case 2  -> fragment = new TradicionesFragment();
                default -> fragment = null;
            }
            return fragment;
        }

        @Override
        public int getItemCount() {
            return 3;
        }
    }
}