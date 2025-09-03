package com.aikeyboard;

import android.inputmethodservice.InputMethodService;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public class KeyboardService extends InputMethodService {

    private View keyboardView;
    private boolean isShift = false;
    private final Map<String, String[]> nextWord = new HashMap<>();

    @Override
    public View onCreateInputView() {
        keyboardView = LayoutInflater.from(this).inflate(R.layout.activity_settings, null);
        setupKeys(keyboardView);
        setupSuggestions();
        return keyboardView;
    }

    private void setupSuggestions() {
        nextWord.put("how", new String[]{"are","is","to"});
        nextWord.put("thank", new String[]{"you","you!","thanks"});
        updateSuggestions(""); // default suggestions
        TextView s1 = keyboardView.findViewById(R.id.suggestion1);
        TextView s2 = keyboardView.findViewById(R.id.suggestion2);
        TextView s3 = keyboardView.findViewById(R.id.suggestion3);
        View.OnClickListener pick = v -> {
            if (!(v instanceof TextView)) return;
            String t = ((TextView) v).getText().toString();
            commitText(" " + t);
            updateSuggestions(t);
        };
        s1.setOnClickListener(pick); s2.setOnClickListener(pick); s3.setOnClickListener(pick);
    }

    private void updateSuggestions(String last) {
        TextView t1 = keyboardView.findViewById(R.id.suggestion1);
        TextView t2 = keyboardView.findViewById(R.id.suggestion2);
        TextView t3 = keyboardView.findViewById(R.id.suggestion3);
        String key = last.toLowerCase();
        String[] arr = nextWord.getOrDefault(key, new String[]{"the","to","and"});
        t1.setText(arr[0]); t2.setText(arr[1]); t3.setText(arr[2]);
    }

    private void setupKeys(View root) {
        // simplified: real keyboard should inflate a keyboard layout
        Button bSpace = root.findViewById(R.id.key_space);
        if (bSpace!=null) bSpace.setOnClickListener(v -> commitText(" "));
    }

    private void commitText(String text) {
        InputConnection ic = getCurrentInputConnection();
        if (ic!=null) ic.commitText(text,1);
    }

    @Override
    public void onStartInput(android.view.inputmethod.EditorInfo attribute, boolean restarting) {
        super.onStartInput(attribute, restarting);
    }
}
