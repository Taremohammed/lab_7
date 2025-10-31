package com.example.lab7;

import android.app.Activity;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;

public class EmptyActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_empty);

        String json = getIntent().getStringExtra("character_json");
        DetailsFragment frag = new DetailsFragment();
        Bundle b = new Bundle();
        b.putString("character_json", json);
        frag.setArguments(b);

        FragmentManager fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.detail_frame, frag);
        ft.commit();
    }
}
