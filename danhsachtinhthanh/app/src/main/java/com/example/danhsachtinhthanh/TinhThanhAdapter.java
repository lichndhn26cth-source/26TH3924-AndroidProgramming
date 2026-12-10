package com.example.danhsachtinhthanh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TinhThanhAdapter extends RecyclerView.Adapter<TinhThanhAdapter.ViewHolder> {
    private Context context;
    private List<TinhThanh> listTinhThanh;

    public TinhThanhAdapter(Context context, List<TinhThanh> listTinhThanh) {
        this.context = context;
        this.listTinhThanh = listTinhThanh;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_tinh_thanh, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TinhThanh tinh = listTinhThanh.get(position);
        holder.imgHinhAnh.setImageResource(tinh.getHinhAnh());
        holder.tvTenTinh.setText(tinh.getTenTinh());
        holder.tvMoTa.setText(tinh.getMoTa());

        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, "Ban chon: " + tinh.getTenTinh(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return listTinhThanh.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgHinhAnh;
        TextView tvTenTinh, tvMoTa;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgHinhAnh = itemView.findViewById(R.id.imgHinhAnh);
            tvTenTinh = itemView.findViewById(R.id.tvTenTinh);
            tvMoTa = itemView.findViewById(R.id.tvMoTa);
        }
    }
}