package com.example.tp3_bidirectionnel_intents;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {

    LinearLayout chatContainer;
    EditText edtMessage;
    Button btnSend;
    ScrollView scrollView;

    ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chatContainer = findViewById(R.id.chatContainer);
        edtMessage = findViewById(R.id.edtMessage);
        btnSend = findViewById(R.id.btnSend);
        scrollView = findViewById(R.id.scrollView);

        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        String reply = result.getData().getStringExtra("message");

                        if (reply.isEmpty()) {
                            Toast.makeText(this, "Empty reply!", Toast.LENGTH_SHORT).show();
                        } else {
                            addMessage(reply, false);
                        }
                    }
                }
        );

        btnSend.setOnClickListener(v -> {
            String message = edtMessage.getText().toString();

            if (message.isEmpty()) {
                Toast.makeText(this, "Message empty!", Toast.LENGTH_SHORT).show();
                return;
            }

            addMessage(message, true);

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("message", message);
            launcher.launch(intent);

            edtMessage.setText("");
        });
    }

    private void addMessage(String text, boolean isMe) {

        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(16);
        tv.setPadding(20,10,20,10);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);

        params.setMargins(10,10,10,10);

        if (isMe) {
            params.gravity = Gravity.START;
            tv.setBackgroundResource(R.drawable.bubble_me);
        } else {
            params.gravity = Gravity.END;
            tv.setBackgroundResource(R.drawable.bubble_friend);
        }

        tv.setLayoutParams(params);
        chatContainer.addView(tv);

        scrollView.post(() -> scrollView.fullScroll(View.FOCUS_DOWN));
    }
}