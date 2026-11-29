/**
 * MoroccoTrip
 *
 * @author Bilal Zouine, Ikram Elkhayloufi
 * @project MoroccoTrip
 */
package com.moroccotrip.app.assistant;

import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;

public class AiAssistantActivity extends AppCompatActivity {

    private static final int[] PROMPT_BUTTONS = {
            R.id.btnPrompt1, R.id.btnPrompt2, R.id.btnPrompt3,
            R.id.btnPrompt4, R.id.btnPrompt5
    };

    private ScrollView scrollChat;
    private LinearLayout messages;
    private EditText messageInput;

    // =====================================================
    // LIFECYCLE
    // =====================================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_assistant);

        scrollChat = findViewById(R.id.scrollAiChat);
        messages = findViewById(R.id.containerAiMessages);
        messageInput = findViewById(R.id.etAiMessage);

        setupToolbar();
        setupPrompts();
        setupInput();
        showSampleConversation();
    }

    // =====================================================
    // SETUP
    // =====================================================

    private void setupToolbar() {
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void setupPrompts() {
        for (int id : PROMPT_BUTTONS) {
            TextView button = findViewById(id);
            button.setOnClickListener(v ->
                    sendQuestion(button.getText().toString()));
        }
    }

    private void setupInput() {
        findViewById(R.id.btnSendAiMessage).setOnClickListener(v -> sendTypedQuestion());

        messageInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId != EditorInfo.IME_ACTION_SEND) {
                return false;
            }
            sendTypedQuestion();
            return true;
        });
    }

    // =====================================================
    // CHAT
    // =====================================================

    private void showSampleConversation() {
        addUserMessage(getString(R.string.ai_sample_question));
        addAiMessage(R.string.ai_reply_default);
    }

    private void sendTypedQuestion() {
        String question = messageInput.getText().toString().trim();

        if (question.isEmpty()) {
            Toast.makeText(this, R.string.ai_empty_question, Toast.LENGTH_SHORT).show();
            return;
        }

        messageInput.setText("");
        sendQuestion(question);
    }

    private void sendQuestion(String question) {
        addUserMessage(question);
        addAiMessage(AiReplyService.replyFor(question));
        scrollToBottom();
    }

    private void addUserMessage(String text) {
        TextView bubble = (TextView) inflateMessage(R.layout.item_ai_user_message);
        bubble.setText(text);
        messages.addView(bubble);
    }

    private void addAiMessage(@StringRes int reply) {
        View message = inflateMessage(R.layout.item_ai_reply);
        TextView text = message.findViewById(R.id.tvAiMessage);
        text.setText(reply);
        messages.addView(message);
    }

    private View inflateMessage(int layout) {
        return getLayoutInflater().inflate(layout, messages, false);
    }

    private void scrollToBottom() {
        scrollChat.post(() -> scrollChat.fullScroll(View.FOCUS_DOWN));
    }
}