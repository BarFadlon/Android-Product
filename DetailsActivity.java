package il.ac.pac.weatherapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        // חיבור הווידגטים מה-XML למשתנים ב-Java
        TextView tvMinMax = findViewById(R.id.tvMinMax);
        TextView tvClouds = findViewById(R.id.tvClouds);
        TextView tvPressure = findViewById(R.id.tvPressure);
        TextView tvHumidity = findViewById(R.id.tvHumidity);
        Button btnBack = findViewById(R.id.btnBack);

        // קבלת ה"חבילה" (Intent) שנשלחה מהמסך הראשון
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            // שליפת הנתונים לפי השמות שנתתי להם ב-MainActivity
            tvMinMax.setText(extras.getString("MIN_MAX"));
            tvClouds.setText(extras.getString("CLOUDS"));
            tvPressure.setText(extras.getString("PRESSURE"));
            tvHumidity.setText(extras.getString("HUMIDITY"));
        }

        // הגדרת פעולה לכפתור החזרה
        btnBack.setOnClickListener(v -> finish()); // finish פשוט סוגר את המסך הנוכחי
    }
}