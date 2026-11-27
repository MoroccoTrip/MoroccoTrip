package com.moroccotrip.app.assistant;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.moroccotrip.app.R;

public class AiAssistantActivity extends AppCompatActivity {

    private LinearLayout containerMessages;
    private ScrollView scrollChat;
    private EditText etMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_assistant);

        containerMessages = findViewById(R.id.containerAiMessages);
        scrollChat = findViewById(R.id.scrollAiChat);
        etMessage = findViewById(R.id.etAiMessage);

        ImageButton btnBack = findViewById(R.id.btnBackAi);
        btnBack.setOnClickListener(v -> finish());

        Button btnPrompt1 = findViewById(R.id.btnPrompt1);
        Button btnPrompt2 = findViewById(R.id.btnPrompt2);
        Button btnPrompt3 = findViewById(R.id.btnPrompt3);
        Button btnPrompt4 = findViewById(R.id.btnPrompt4);
        Button btnPrompt5 = findViewById(R.id.btnPrompt5);

        btnPrompt1.setOnClickListener(v -> sendQuestion(btnPrompt1.getText().toString()));
        btnPrompt2.setOnClickListener(v -> sendQuestion(btnPrompt2.getText().toString()));
        btnPrompt3.setOnClickListener(v -> sendQuestion(btnPrompt3.getText().toString()));
        btnPrompt4.setOnClickListener(v -> sendQuestion(btnPrompt4.getText().toString()));
        btnPrompt5.setOnClickListener(v -> sendQuestion(btnPrompt5.getText().toString()));

        ImageButton btnSend = findViewById(R.id.btnSendAiMessage);
        btnSend.setOnClickListener(v -> {
            String text = etMessage.getText().toString().trim();
            if (text.isEmpty()) {
                Toast.makeText(this, "Please type a question", Toast.LENGTH_SHORT).show();
                return;
            }
            etMessage.setText("");
            sendQuestion(text);
        });
    }

    private void sendQuestion(String question) {
        TextView userBubble = new TextView(this);
        userBubble.setText(question);
        userBubble.setTextColor(Color.WHITE);
        userBubble.setTextSize(14);
        userBubble.setBackgroundColor(Color.parseColor("#102A43"));
        userBubble.setPadding(36, 28, 36, 28);

        LinearLayout.LayoutParams userParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        userParams.gravity = Gravity.END;
        userParams.topMargin = 28;
        containerMessages.addView(userBubble, userParams);

        TextView aiTitle = new TextView(this);
        aiTitle.setText("MoroccoTrip AI");
        aiTitle.setTextColor(Color.parseColor("#102A43"));
        aiTitle.setTextSize(14);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        titleParams.topMargin = 24;
        containerMessages.addView(aiTitle, titleParams);

        TextView aiReply = new TextView(this);
        aiReply.setText(getSimpleReply(question));
        aiReply.setTextColor(Color.parseColor("#627D98"));
        aiReply.setTextSize(14);
        LinearLayout.LayoutParams replyParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        replyParams.topMargin = 10;
        containerMessages.addView(aiReply, replyParams);

        scrollChat.post(() -> scrollChat.fullScroll(ScrollView.FOCUS_DOWN));
    }

    private String getSimpleReply(String question) {
        String lower = question.toLowerCase();
        if (lower.contains("marrakech")) {
            return "Visit Jardin Majorelle, Bahia Palace, and Koutoubia Mosque.";
        } else if (lower.contains("300")) {
            return "You can visit Ben Youssef Madrasa (70 DH) and explore the souks.";
        } else if (lower.contains("day 2")) {
            return "Day 2 can start with Atlas Mountains in the morning and a traditional dinner.";
        } else if (lower.contains("eat") || lower.contains("food")) {
            return "Try traditional tagine, couscous, and mint tea in the medina.";
        }
        return "Here are 3 activities that match your budget. Together, they cost 450 DH.";
    }
}