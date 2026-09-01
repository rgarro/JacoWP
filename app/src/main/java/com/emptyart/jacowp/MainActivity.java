package com.emptyart.jacowp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.TextView;
import android.util.Log;
/**
 *            |    |    |
 *           )_)  )_)  )_)
 *          )___))___))___)\
 *         )____)____)_____)\\
 *      _____|____|____|____\\\__
 * -------\                   /---------
 *     ^^^^^ ^^^^^^^^^^^^^^^^^^^^^
 *     ^^^^      ^^^^     ^^^    ^^
 *           ^^^^      ^^^
 * Sir Henry Morgan is de Lord of Talamanca
 *
 *
 *
 * @author Rolando <rgarro@gmail.com>
 */
public class MainActivity extends AppCompatActivity {

    private String apikey = "eb14dce993b74ae2b63170217263008";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickFindBeach(View view){
        Spinner beaches = (Spinner) findViewById(R.id.beach);
        String beach_name = beaches.getSelectedItem().toString();
        Log.i("spot_id:",beach_name);
        String weather_url = "https://api-windfinder-pro.p.rapidapi.com/spots/"+beach_name+"/forecasts";
        Log.i("weather_url:",weather_url);
        //WindfinderRepository wf = new WindfinderRepository();
        //wf.fetchWeatherData(beach_name, this.apiKey, WindfinderRepository.WeatherCallback callback)
    }
}