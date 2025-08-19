package com.example.maishasafe21;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.maishasafe22.R;


public class MainActivity extends AppCompatActivity {

    private LinearLayout chatLayout;
    private EditText userInput;
    private Button sendButton;
    private ScrollView scrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link UI elements
        chatLayout = findViewById(com.example.maishasafe22.R.id.chatRecyclerView);
        userInput = findViewById(R.id.messageInput);
        sendButton = findViewById(R.id.sendButton);
        scrollView = findViewById(R.id.scrollView);

        // When user clicks "Send"
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = userInput.getText().toString().trim();
                if (!message.isEmpty()) {
                    addMessage("You: " + message);
                    userInput.setText("");

                    // Get chatbot response
                    String reply = getBotResponse(message);
                    addMessage("Bot: " + reply);

                    // Scroll to bottom
                    scrollView.post(new Runnable() {
                        @Override
                        public void run() {
                            scrollView.fullScroll(View.FOCUS_DOWN);
                        }
                    });
                }
            }
        });
    }

    // Add chat messages dynamically
    private void addMessage(String message) {
        TextView textView = new TextView(this);
        textView.setText(message);
        textView.setTextSize(16);
        textView.setPadding(10, 10, 10, 10);
        chatLayout.addView(textView);
    }

    // Simple AI-like responses
    private String getBotResponse(String userMessage) {
        userMessage = userMessage.toLowerCase();

        if (userMessage.contains("unataka wapi") || userMessage.contains("come to my place") || userMessage.contains("nude")) {
            return "⚠️ MaishaSafe Alert: This message looks unsafe. Please be cautious.";
        } else if (userMessage.contains("hello") || userMessage.contains("hi") || userMessage.contains("mambo")) {
            return "Hello! 👋 I’m MaishaSafe, your safety assistant. How can I help you?";
        } else if (userMessage.contains("help") || userMessage.contains("msaada")) {
            return "If you need urgent help, please call 1195 (GBV Helpline in Kenya). Stay safe 💙.";
        }

        return "I’m here to listen. Can you tell me more?";
    }
}
