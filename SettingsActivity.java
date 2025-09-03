package com.aikeyboard;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class SettingsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        MobileAds.initialize(this, initializationStatus -> {});

        // Load test interstitial & rewarded
        AdsManager.loadInterstitial(this, "ca-app-pub-3940256099942544/1033173712");
        AdsManager.loadRewarded(this, "ca-app-pub-3940256099942544/5224354917");

        AdView adView = findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);

        Button btnMore = findViewById(R.id.btn_more);
        btnMore.setOnClickListener(v -> AdsManager.showInterstitial(this));

        Button btnWatch = findViewById(R.id.btn_watch_reward);
        btnWatch.setOnClickListener(v -> {
            AdsManager.showRewarded(this, new AdsManager.RewardedAdCallback() {
                @Override public void onReward() { /* unlock theme */ }
                @Override public void onFailed() { /* show message */ }
            });
        });
    }
}
