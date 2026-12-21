package com.freeai.app;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.*;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class Main extends Activity {
    private static final String BACKEND = "http://10.0.2.2:8000";
    private EditText input;
    private TextView output;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 24, 24, 24);

        TextView title = new TextView(this);
        title.setText("الذكاء الحر — تطبيق بدون قيود");
        title.setTextSize(20);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        root.addView(title);

        input = new EditText(this);
        input.setHint("أدخل طلبك هنا...");
        input.setTextSize(16);
        root.addView(input);

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);

        String[] labels = {"نص", "صورة", "كود", "بوت", "ملف", "PDF", "ZIP"};
        String[] endpoints = {"/generate/text", "/generate/image", "/generate/code", "/generate/bot", "/modify/file", "/convert/pdf", "/zip/create"};

        for (int i = 0; i < labels.length; i++) {
            Button btn = new Button(this);
            btn.setText(labels[i]);
            final String ep = endpoints[i];
            btn.setOnClickListener(v -> request(ep));
            row.addView(btn);
        }
        root.addView(row);

        ScrollView sv = new ScrollView(this);
        output = new TextView(this);
        output.setTextSize(15);
        sv.addView(output);
        root.addView(sv);

        setContentView(root);
    }

    private void request(String endpoint) {
        String body = "prompt=" + input.getText().toString();
        new Thread(() -> {
            try {
                URL url = new URL(BACKEND + endpoint);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                OutputStream os = conn.getOutputStream();
                os.write(body.getBytes("UTF-8"));
                os.flush();
                os.close();

                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) sb.append(line);
                br.close();

                final String res = sb.toString();
                new Handler(Looper.getMainLooper()).post(() -> output.setText(res));
            } catch (Exception e) {
                new Handler(Looper.getMainLooper()).post(() -> output.setText("خطأ: " + e.getMessage()));
            }
        }).start();
    }
}