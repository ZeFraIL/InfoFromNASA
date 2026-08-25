package zeev.fraiman.infofromnasa;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FavoritesActivity extends AppCompatActivity {

    private MyDbHelper dbHelper;
    private RecyclerView recyclerView;
    private FavoritesAdapter adapter;
    private List<ApodData> favorites;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        Toolbar toolbar = findViewById(R.id.toolbarFavorites);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Favorite APODs");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        dbHelper = new MyDbHelper(this);
        recyclerView = findViewById(R.id.rvFavorites);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadFavorites();
    }

    private void loadFavorites() {
        favorites = dbHelper.getAllFavorites();
        adapter = new FavoritesAdapter(favorites, data -> {
            // Format explanation for dialog as well
            String formattedExplanation = data.explanation.replace(". ", ".\n\n");
            
            new AlertDialog.Builder(this)
                    .setTitle(data.title)
                    .setMessage(formattedExplanation)
                    .setPositiveButton("Close", null)
                    .show();
        });
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.favorites_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_clear_all) {
            new AlertDialog.Builder(this)
                    .setTitle("Clear All")
                    .setMessage("Are you sure you want to delete all favorites?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        dbHelper.deleteAllFavorites();
                        loadFavorites();
                        Toast.makeText(this, "All favorites deleted", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
            return true;
        } else if (item.getItemId() == R.id.action_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        } else if (item.getItemId() == R.id.action_main) {
            finish(); // Goes back to MainActivity
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
