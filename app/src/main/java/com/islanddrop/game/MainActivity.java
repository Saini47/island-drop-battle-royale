
package com.islanddrop.game;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.graphics.Color;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(
            5894 | 1024 | 512
        );

        TextView screen = new TextView(this);
        screen.setTextColor(Color.WHITE);
        screen.setBackgroundColor(Color.rgb(16, 32, 43));
        screen.setTextSize(22);
        screen.setGravity(17);
        screen.setText(
            "ISLAND DROP\n\n" +
            "BATTLE ROYALE\n\n" +
            "Android test build\n\n" +
            "Game server connection will be added next."
        );

        setContentView(screen);
    }
}
