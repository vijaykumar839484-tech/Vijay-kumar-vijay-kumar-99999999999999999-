package com.aikeyboard;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class FirestoreService {
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    // Only sync non-sensitive prefs when user opts in
    public void syncPreference(String key, String value) {
        Map<String,Object> data = new HashMap<>();
        data.put("key", key);
        data.put("value", value);
        db.collection("users_prefs").add(data);
    }
}
