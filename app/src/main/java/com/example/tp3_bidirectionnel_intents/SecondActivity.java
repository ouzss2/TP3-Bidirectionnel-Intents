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

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    LinearLayout chatContainer;
    EditText edtMessage;
    Button btnSend;
    ScrollView scrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        chatContainer = findViewById(R.id.chatContainer);
        edtMessage = findViewById(R.id.edtMessage);
        btnSend = findViewById(R.id.btnSend);
        scrollView = findViewById(R.id.scrollView);

        // 🔹 Récupérer message envoyé par MainActivity
        String received = getIntent().getStringExtra("message");

        if (received != null && !received.isEmpty()) {
            addMessage(received, false); // false = friend (gauche)
        }

        // 🔹 Bouton envoyer réponse
        btnSend.setOnClickListener(v -> {

            String reply = edtMessage.getText().toString();

            if (reply.isEmpty()) {
                Toast.makeText(this, "Message empty!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Affiche ma réponse en bulle droite
            addMessage(reply, true);

            // 🔁 Utiliser le même Intent pour retour
            Intent intent = getIntent();
            intent.putExtra("message", reply);

            setResult(RESULT_OK, intent);
            finish();
        });
    }

    // 🔥 Méthode pour ajouter une bulle
    private void addMessage(String text, boolean isMe) {

        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(16);
        tv.setPadding(20, 10, 20, 10);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);

        params.setMargins(10, 10, 10, 10);

        if (isMe) {
            params.gravity = Gravity.END;
            tv.setBackgroundResource(R.drawable.bubble_me);
        } else {
            params.gravity = Gravity.START;
            tv.setBackgroundResource(R.drawable.bubble_friend);
        }

        tv.setLayoutParams(params);
        chatContainer.addView(tv);

        // Scroll automatique vers le bas
        scrollView.post(() -> scrollView.fullScroll(View.FOCUS_DOWN));
    }
}