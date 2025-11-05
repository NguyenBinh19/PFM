package vn.edu.fpt.pfm;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Calendar;

public class DashboardFragment extends Fragment {

    private TextView tvIncomeValue, tvExpenseValue, tvBalanceValue, tvSelectedDate;
    private LinearLayout datePickerContainer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        // Ánh xạ các thành phần giao diện
        tvIncomeValue = view.findViewById(R.id.tvIncomeValue);
        tvExpenseValue = view.findViewById(R.id.tvExpenseValue);
        tvBalanceValue = view.findViewById(R.id.tvBalanceValue);
        tvSelectedDate = view.findViewById(R.id.tvSelectedDate);
        datePickerContainer = view.findViewById(R.id.datePickerContainer);

        // Gán dữ liệu mẫu
        tvIncomeValue.setText("12.000.000đ");
        tvExpenseValue.setText("5.500.000đ");
        tvBalanceValue.setText("6.500.000đ");

        // Xử lý chọn ngày
        datePickerContainer.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(
                    getContext(),
                    (DatePicker view1, int selectedYear, int selectedMonth, int selectedDay) -> {
                        String formatted = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear);
                        tvSelectedDate.setText(formatted);

                        // TODO: Gọi hàm lọc dữ liệu theo ngày nếu cần
                    },
                    year, month, day
            );
            dialog.show();
        });

        return view;
    }
}
