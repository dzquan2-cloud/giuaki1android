package com.example.giuaki1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText edtnum1, edtnum2;
    Button btnplus, btnchialaydu;
    TextView txtresult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edtnum1 = findViewById(R.id.edtnum1);
        edtnum2 = findViewById(R.id.edtnum2);
        btnplus = findViewById(R.id.btnplus);
        btnchialaydu = findViewById(R.id.btnchialaydu);
        txtresult = findViewById(R.id.txtresult);

        btnplus.setOnClickListener(v -> tinh('+'));
        btnchialaydu.setOnClickListener(v -> tinh('%'));
    }

    private void tinh(char phep) {
        String s1 = edtnum1.getText().toString();
        String s2 = edtnum2.getText().toString();
        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            int num1 = Integer.parseInt(s1);
            int num2 = Integer.parseInt(s2);
            int result ;
            if (phep == '+') {
                result = num1 + num2;
                txtresult.setText(String.valueOf(result));

            } else if (phep == '%') {
                if (num2 == 0) {
                    txtresult.setText("Không thể chia cho 0");
                } else {
                    result = num1 % num2;
                    txtresult.setText(String.valueOf(result));
                }
            }


        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số", Toast.LENGTH_SHORT).show();

        }


    }
}
