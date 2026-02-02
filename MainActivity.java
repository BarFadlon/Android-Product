package il.ac.pac.weatherapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    private EditText etCityName;
    private Button btnGetWeather, btnGoToDetails;
    private TextView tvTemperature;

    // משתנים לנתונים הנוספים של המסך השני
    private String minMax = "--", clouds = "--", pressure = "--", humidity = "--";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCityName = findViewById(R.id.etCityName);
        btnGetWeather = findViewById(R.id.btnGetWeather);
        tvTemperature = findViewById(R.id.tvTemperature);
        btnGoToDetails = findViewById(R.id.btnGoToDetails);

        btnGetWeather.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String city = etCityName.getText().toString();  // הAPI KEY בתוך בנוסף השתמשתי בMETRIC כדי לקבל את הטמפרטורה בצלזיוס ולא בפרנהיט
                String url = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=66213b87c7b17e75581a0c6df827627d&units=metric";

                RequestQueue queue = Volley.newRequestQueue(MainActivity.this);

                JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                        response -> {
                            try {
                                JSONObject main = response.getJSONObject("main"); //כדי להיכנס לתוך האובייקט שבו יש את הנתונים של הלחות והטמפרטורה
                                double temp = main.getDouble("temp");

                                // חילוץ הנתונים הנוספים
                                minMax = main.getDouble("temp_min") + "° / " + main.getDouble("temp_max") + "°";
                                pressure = main.getString("pressure") + " hPa";
                                humidity = main.getString("humidity") + "%";
                                clouds = response.getJSONObject("clouds").getString("all") + "%";

                                tvTemperature.setText(temp + "°C");

                            } catch (JSONException e) {
                                tvTemperature.setText("Error reading data");
                            }
                        },
                        error -> tvTemperature.setText("City not found!"));

                queue.add(request);
            }
        });

        btnGoToDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // מעבר למסך השני והעברת הנתונים בINTENT
                Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
                intent.putExtra("MIN_MAX", minMax);
                intent.putExtra("CLOUDS", clouds);
                intent.putExtra("PRESSURE", pressure);
                intent.putExtra("HUMIDITY", humidity);
                startActivity(intent);
            }    // השתמשתי בהעברת נתונים ב-INTENT שחוסכת קריאת אינטרנט
        });
    }
}