package com.liona.cods; // تأكد أن هذا الاسم يطابق اسم الحزمة في مشروعك

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView tvCodeDisplay;
    private List<String> historyList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // 1. إعداد الواجهة برمجياً (شاشة بيضاء)
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setBackgroundColor(Color.WHITE);
        mainLayout.setPadding(50, 50, 50, 50);

        // 2. اسم التطبيق (ليونا) أعلى اليسار
        TextView tvTitle = new TextView(this);
        tvTitle.setText("ليونا");
        tvTitle.setTextColor(Color.BLACK);
        tvTitle.setTextSize(24);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvTitle.setGravity(Gravity.START);
        mainLayout.addView(tvTitle);

        // 3. مكان عرض الكود
        tvCodeDisplay = new TextView(this);
        tvCodeDisplay.setText("اضغط لتوليد كود");
        tvCodeDisplay.setTextColor(Color.DKGRAY);
        tvCodeDisplay.setTextSize(32);
        tvCodeDisplay.setTypeface(null, android.graphics.Typeface.BOLD);
        tvCodeDisplay.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1.0f);
        tvCodeDisplay.setLayoutParams(params);
        mainLayout.addView(tvCodeDisplay);

        // 4. زر الأكواد
        Button btnCodes = new Button(this);
        btnCodes.setText("اكواد");
        btnCodes.setTextSize(18);
        mainLayout.addView(btnCodes);

        // 5. زر السجل
        Button btnHistory = new Button(this);
        btnHistory.setText("السجل");
        btnHistory.setTextSize(18);
        mainLayout.addView(btnHistory);

        // 6. زر التحديث
        Button btnUpdate = new Button(this);
        btnUpdate.setText("تحديث");
        btnUpdate.setTextSize(18);
        mainLayout.addView(btnUpdate);

        // تفعيل التصميم
        setContentView(mainLayout);

        // --- العمليات (Logic) ---

        // زر الأكواد
        btnCodes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newCode = generateRandomCode();
                tvCodeDisplay.setText(newCode);
                historyList.add(newCode);
                Toast.makeText(MainActivity.this, "تم توليد كود", Toast.LENGTH_SHORT).show();
            }
        });

        // زر السجل
        btnHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (historyList.isEmpty()) {
                    Toast.makeText(MainActivity.this, "السجل فارغ", Toast.LENGTH_SHORT).show();
                    return;
                }
                StringBuilder sb = new StringBuilder();
                for (String code : historyList) {
                    sb.append(code).append("\n");
                }
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("الأكواد السابقة")
                        .setMessage(sb.toString())
                        .setPositiveButton("حسناً", null)
                        .show();
            }
        });

        // زر التحديث
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newCode = generateRandomCode();
                tvCodeDisplay.setText(newCode);
                historyList.add(newCode);
                Toast.makeText(MainActivity.this, "تم التحديث", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // دالة توليد الكود (يبدأ بـ 99 + 7 أرقام عشوائية)
    private String generateRandomCode() {
        StringBuilder code = new StringBuilder("99");
        Random random = new Random();
        for (int i = 0; i < 7; i++) {
            code.append(random.nextInt(10));
        }
        return code.toString();
    }
}