package zeev.fraiman.infofromnasa;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class MyDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "nasa_favorites.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_FAVORITES = "favorites";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_IMAGE_URL = "image_url";
    public static final String COLUMN_EXPLANATION = "explanation";
    public static final String COLUMN_IS_VIDEO = "is_video";

    private static final String TABLE_CREATE =
            "CREATE TABLE " + TABLE_FAVORITES + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_TITLE + " TEXT, " +
                    COLUMN_IMAGE_URL + " TEXT, " +
                    COLUMN_EXPLANATION + " TEXT, " +
                    COLUMN_IS_VIDEO + " INTEGER" +
                    ");";

    public MyDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FAVORITES);
        onCreate(db);
    }

    public void addFavorite(ApodData data) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, data.title);
        values.put(COLUMN_IMAGE_URL, data.imageUrl);
        values.put(COLUMN_EXPLANATION, data.explanation);
        values.put(COLUMN_IS_VIDEO, data.isVideo ? 1 : 0);

        db.insert(TABLE_FAVORITES, null, values);
        db.close();
    }

    @SuppressLint("Range")
    public List<ApodData> getAllFavorites() {
        List<ApodData> favoritesList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_FAVORITES + " ORDER BY " + COLUMN_ID + " DESC";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                ApodData data = new ApodData(
                        cursor.getString(cursor.getColumnIndex(COLUMN_TITLE)),
                        cursor.getString(cursor.getColumnIndex(COLUMN_IMAGE_URL)),
                        cursor.getString(cursor.getColumnIndex(COLUMN_EXPLANATION)),
                        cursor.getInt(cursor.getColumnIndex(COLUMN_IS_VIDEO)) == 1
                );
                favoritesList.add(data);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return favoritesList;
    }

    public boolean isFavorite(String title) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_FAVORITES, new String[]{COLUMN_ID},
                COLUMN_TITLE + "=?", new String[]{title}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    public void deleteAllFavorites() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_FAVORITES, null, null);
        db.close();
    }
}
