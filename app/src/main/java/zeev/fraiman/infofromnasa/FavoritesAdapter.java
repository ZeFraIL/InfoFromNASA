package zeev.fraiman.infofromnasa;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class FavoritesAdapter extends RecyclerView.Adapter<FavoritesAdapter.ViewHolder> {

    private final List<ApodData> favorites;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(ApodData data);
    }

    public FavoritesAdapter(List<ApodData> favorites, OnItemClickListener listener) {
        this.favorites = favorites;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_favorite, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ApodData data = favorites.get(position);
        holder.tvTitle.setText(data.title);
        
        if (data.isVideo) {
            holder.ivImage.setImageResource(android.R.drawable.ic_media_play);
        } else {
            Glide.with(holder.itemView.getContext()).load(data.imageUrl).into(holder.ivImage);
        }

        holder.itemView.setOnClickListener(v -> listener.onItemClick(data));
    }

    @Override
    public int getItemCount() {
        return favorites.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvTitle;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.ivFavImage);
            tvTitle = itemView.findViewById(R.id.tvFavTitle);
        }
    }
}
