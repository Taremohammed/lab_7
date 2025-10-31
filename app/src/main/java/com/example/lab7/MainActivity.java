package com.example.lab7;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.app.Activity;
import android.widget.ListView;
import android.widget.AdapterView;
import android.view.View;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends Activity {

    ListView listView;
    ArrayList<JSONObject> characters = new ArrayList<>();
    CharacterAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.list_characters);

        adapter = new CharacterAdapter(this, characters);
        listView.setAdapter(adapter);

        // fetch data
        new FetchCharactersTask().execute("https://swapi.dev/api/people/?format=json");

        // click listener
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                JSONObject charObj = characters.get(position);
                String jsonString = charObj.toString();

                // check for tablet frame
                View detailsFrame = findViewById(R.id.detail_frame);
                if (detailsFrame == null) {
                    // phone: start EmptyActivity and pass JSON
                    Intent intent = new Intent(MainActivity.this, EmptyActivity.class);
                    intent.putExtra("character_json", jsonString);
                    startActivity(intent);
                } else {
                    // tablet: create fragment and pass bundle, replace frame
                    DetailsFragment frag = new DetailsFragment();
                    Bundle b = new Bundle();
                    b.putString("character_json", jsonString);
                    frag.setArguments(b);
                    FragmentManager fm = getFragmentManager();
                    FragmentTransaction ft = fm.beginTransaction();
                    ft.replace(R.id.detail_frame, frag);
                    ft.commit();
                }
            }
        });
    }

    private class FetchCharactersTask extends AsyncTask<String, Void, JSONArray> {
        @Override
        protected JSONArray doInBackground(String... urls) {
            HttpURLConnection conn = null;
            BufferedReader reader = null;
            try {
                URL url = new URL(urls[0]);
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.connect();

                InputStream is = conn.getInputStream();
                reader = new BufferedReader(new InputStreamReader(is));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }

                JSONObject root = new JSONObject(sb.toString());
                return root.getJSONArray("results");
            } catch (Exception e) {
                Log.e("FetchTask", "Error", e);
                return null;
            } finally {
                try { if (reader != null) reader.close(); } catch (Exception ignored) {}
                if (conn != null) conn.disconnect();
            }
        }

        @Override
        protected void onPostExecute(JSONArray results) {
            if (results != null) {
                characters.clear();
                try {
                    for (int i = 0; i < results.length(); i++) {
                        characters.add(results.getJSONObject(i));
                    }
                } catch (Exception e) { e.printStackTrace(); }
                adapter.notifyDataSetChanged();
            }
        }
    }
}
