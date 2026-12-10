package com.example.basic_project;


import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "GlowUpPrefs";
    private static final String KEY_USER_ID = "user_uid";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // קריאה מה"פתק" המקומי בטלפון כדי לבדוק אם יש משתמש שמור
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String savedUid = prefs.getString(KEY_USER_ID, null);

        // דוגמה לשמירת מזהה משתמש בזיכרון המקומי
        if (savedUid == null) {
            prefs.edit().putString(KEY_USER_ID, "demo_user_123").apply();
        }

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        // טעינת מסך ברירת מחדל בפתיחה הראשונה
        if (savedInstanceState == null) {
            openFragment(new HomeFragment());
        }

        // האזנה ללחיצות בסרגל התחתון והחלפת ה-Fragment הפנימי
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                selectedFragment = new HomeFragment();
            } else if (id == R.id.nav_map) {
                selectedFragment = new MapFragment();
            } else if (id == R.id.nav_ai) {
                selectedFragment = new AiChatFragment();
            }

            if (selectedFragment != null) {
                openFragment(selectedFragment);
                return true;
            }
            return false;
        });
    }

    // פונקציית עזר שמחליפה את המסך הפנימי בתוך ה-FrameLayout
    private void openFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}