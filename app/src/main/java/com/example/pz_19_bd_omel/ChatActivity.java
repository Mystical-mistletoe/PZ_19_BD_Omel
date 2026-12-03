package com.example.pz_19_bd_omel;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

    private List<Message> messages = new ArrayList<>();
    private MessageAdapter adapter;
    private ListView listView;
    private EditText inputMessage;
    private Button btnSend;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        listView = findViewById(R.id.chatListView);
        inputMessage = findViewById(R.id.inputMessage);
        btnSend = findViewById(R.id.btnSend);
        // Тестовые сообщения
        messages.add(new Message("Привет!"));
        messages.add(new Message("Как дела?"));
        adapter = new MessageAdapter();
        listView.setAdapter(adapter);
        // Отправка нового сообщения
        btnSend.setOnClickListener(v -> {
            String text = inputMessage.getText().toString().trim();
            if (!text.isEmpty()) {
                Message msg = new Message(text);
                msg.setDelivered(true); // сразу доставлено
                messages.add(msg);
                inputMessage.setText("");
                adapter.notifyDataSetChanged();
            }
        });
        // Клик по сообщению - прочитано
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Message msg = messages.get(position);
            if (!msg.isRead()) {
                msg.setRead(true);
                adapter.notifyDataSetChanged();
            }
        });
    }

    private class MessageAdapter extends BaseAdapter {
        @Override
        public int getCount() { return messages.size(); }
        @Override
        public Message getItem(int position) { return messages.get(position); }
        @Override
        public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(ChatActivity.this)
                        .inflate(R.layout.item_message, parent, false);
            }

            Message msg = getItem(position);

            TextView textView = convertView.findViewById(R.id.messageText);
            TextView statusView = convertView.findViewById(R.id.messageStatus);

            textView.setText(msg.getText());
            statusView.setText(msg.getStatusText());

            return convertView;
        }
    }
}