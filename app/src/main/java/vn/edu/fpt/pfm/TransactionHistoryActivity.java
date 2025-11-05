package vn.edu.fpt.pfm;

import android.os.Bundle;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import vn.edu.fpt.pfm.model.Transaction;


public class TransactionHistoryActivity extends AppCompatActivity {

    private RecyclerView rvTransactions;
    private ImageButton btnBack; // thêm biến này
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_history);

        // Ánh xạ nút quay lại
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish()); // xử lý quay lại

        rvTransactions = findViewById(R.id.rvTransactions);

        List<Transaction> transactionList = new ArrayList<>();
        transactionList.add(new Transaction("Mua đồ ăn", 75000, "Ăn trưa", LocalDateTime.of(2025, 11, 5, 8, 30)));
        transactionList.add(new Transaction("Tiền điện", 250000, "Tháng 10", LocalDateTime.of(2025, 11, 2, 9, 15)));
        transactionList.add(new Transaction("Xem phim", 120000, "CGV", LocalDateTime.of(2025, 10, 30, 20, 0)));
        transactionList.add(new Transaction("Nạp điện thoại", 50000, "Viettel", LocalDateTime.of(2025, 10, 28, 14, 45)));


        TransactionAdapter adapter = new TransactionAdapter(transactionList);
        rvTransactions.setLayoutManager(new LinearLayoutManager(this));
        rvTransactions.setAdapter(adapter);
    }
}
