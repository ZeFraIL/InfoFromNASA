package zeev.fraiman.infofromnasa;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.google.android.material.snackbar.Snackbar;

import java.io.IOException;
import java.util.Calendar;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private Button btnPickDate, btnWatchVideo, btnSaveFavorite;
    private ProgressBar progressBar;
    private TextView tvTitle, tvExplanation;
    private ImageView ivApod;
    private Toolbar toolbar;

    private MyDbHelper dbHelper;
    private ApodData currentData;

    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new MyDbHelper(this);
        initViews();
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("NASA APOD");
        }

        btnPickDate.setOnClickListener(v -> showDatePicker());
        btnSaveFavorite.setOnClickListener(v -> saveToFavorites());

        // Inform user about the menu
        mainHandler.postDelayed(() -> 
            Snackbar.make(findViewById(R.id.main), "Instructions in the menu", Snackbar.LENGTH_LONG)
                    .setAction("OK", v -> {})
                    .show(), 1000);
    }

    private void initViews() {
        btnPickDate = findViewById(R.id.btnPickDate);
        btnWatchVideo = findViewById(R.id.btnWatchVideo);
        btnSaveFavorite = findViewById(R.id.btnSaveFavorite);
        progressBar = findViewById(R.id.progressBar);
        tvTitle = findViewById(R.id.tvTitle);
        tvExplanation = findViewById(R.id.tvExplanation);
        ivApod = findViewById(R.id.ivApod);
        toolbar = findViewById(R.id.toolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        } else if (item.getItemId() == R.id.action_favorites) {
            startActivity(new Intent(this, FavoritesActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, y, m, d) -> {
            String dateUrl = formatUrl(y, m + 1, d);
            loadApod(dateUrl);
        }, year, month, day);

        // Limit dates: from June 16, 1995 to today
        Calendar minDate = Calendar.getInstance();
        minDate.set(1995, Calendar.JUNE, 16);
        datePickerDialog.getDatePicker().setMinDate(minDate.getTimeInMillis());
        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());

        datePickerDialog.show();
    }

    private String formatUrl(int year, int month, int day) {
        String yy = String.valueOf(year).substring(2);
        String mm = String.format("%02d", month);
        String dd = String.format("%02d", day);
        return "https://apod.nasa.gov/apod/ap" + yy + mm + dd + ".html";
    }

    private void loadApod(String url) {
        progressBar.setVisibility(View.VISIBLE);
        btnSaveFavorite.setVisibility(View.GONE);
        executorService.execute(() -> {
            try {
                currentData = ApodParser.parse(url);
                mainHandler.post(() -> updateUI(currentData));
            } catch (IOException e) {
                mainHandler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(MainActivity.this, "Error loading or no data", Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void updateUI(ApodData data) {
        if (data != null) {
            btnSaveFavorite.setVisibility(View.VISIBLE);
            tvTitle.setText(data.title);
            
            // Format explanation: new line after each sentence
            String formattedExplanation = data.explanation.replace(". ", ".\n\n");
            tvExplanation.setText(formattedExplanation);

            if (data.imageUrl != null && !data.isVideo) {
                btnWatchVideo.setVisibility(View.GONE);
                ivApod.setVisibility(View.VISIBLE);
                
                // Keep progress bar until image is loaded
                Glide.with(this)
                        .load(data.imageUrl)
                        .listener(new RequestListener<android.graphics.drawable.Drawable>() {
                            @Override
                            public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<android.graphics.drawable.Drawable> target, boolean isFirstResource) {
                                progressBar.setVisibility(View.GONE);
                                return false;
                            }

                            @Override
                            public boolean onResourceReady(android.graphics.drawable.Drawable resource, Object model, Target<android.graphics.drawable.Drawable> target, DataSource dataSource, boolean isFirstResource) {
                                progressBar.setVisibility(View.GONE);
                                return false;
                            }
                        })
                        .into(ivApod);
            } else if (data.isVideo) {
                progressBar.setVisibility(View.GONE);
                ivApod.setVisibility(View.VISIBLE);
                ivApod.setImageResource(android.R.drawable.ic_media_play);
                btnWatchVideo.setVisibility(View.VISIBLE);
                btnWatchVideo.setOnClickListener(v -> {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(data.imageUrl));
                    startActivity(intent);
                });
                Toast.makeText(this, "It is a video", Toast.LENGTH_SHORT).show();
            } else {
                progressBar.setVisibility(View.GONE);
                ivApod.setVisibility(View.GONE);
                btnWatchVideo.setVisibility(View.GONE);
            }
        } else {
            progressBar.setVisibility(View.GONE);
        }
    }

    private void saveToFavorites() {
        if (currentData != null) {
            if (!dbHelper.isFavorite(currentData.title)) {
                dbHelper.addFavorite(currentData);
                Toast.makeText(this, "Added to favorites", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Already in favorites", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
