package com.example.danhsachtinhthanh;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    TinhThanhAdapter adapter;
    List<TinhThanh> dsTinhThanh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewTinhThanh);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dsTinhThanh = new ArrayList<>();
        dsTinhThanh.add(new TinhThanh(R.drawable.hanoi, "Ha Noi", "Thu do Viet Nam"));
        dsTinhThanh.add(new TinhThanh(R.drawable.haiphong, "Hai Phong", "Thanh pho Hoa Phuong Do"));
        dsTinhThanh.add(new TinhThanh(R.drawable.cantho, "Can Tho", "Vung Dong bang song Cuu Long"));
        dsTinhThanh.add(new TinhThanh(R.drawable.sonla, "Son La", "Vung Tay Bac Bo"));

        adapter = new TinhThanhAdapter(this, dsTinhThanh);
        recyclerView.setAdapter(adapter);
    }
}