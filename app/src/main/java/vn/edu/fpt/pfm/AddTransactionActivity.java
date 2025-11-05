package vn.edu.fpt.pfm;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddTransactionActivity extends AppCompatActivity {
    private EditText etAmount, etDescription;
    private Spinner spCategory;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        etAmount = findViewById(R.id.etAmount);
        etDescription = findViewById(R.id.etDescription);
        spCategory = findViewById(R.id.spCategory);
        btnSave = findViewById(R.id.btnSaveTransaction);
        ImageView ivBack = findViewById(R.id.ivBack);

        // Gán dữ liệu mẫu cho Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this, android.R.layout.simple_spinner_item,
            new String[]{"Ăn uống", "Hóa đơn", "Giải trí", "Khác"}
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategory.setAdapter(adapter);

        btnSave.setOnClickListener(v -> {
            String amount = etAmount.getText().toString();
            String description = etDescription.getText().toString();
            String category = spCategory.getSelectedItem().toString();

            Toast.makeText(this, "Đã lưu: " + category + " - " + amount + "đ", Toast.LENGTH_SHORT).show();
            finish();
        });

        ivBack.setOnClickListener(v -> {
            finish();
        });
    }
}
