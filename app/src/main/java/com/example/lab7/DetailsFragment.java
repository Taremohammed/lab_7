package com.example.lab7;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.json.JSONObject;

public class DetailsFragment extends Fragment {

    TextView vName, vHeight, vMass, vBirth, vGender;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState){
        View root = inflater.inflate(R.layout.fragment_details, container, false);
        vName = root.findViewById(R.id.fill_name);
        vHeight = root.findViewById(R.id.fill_height);
        vMass = root.findViewById(R.id.fill_mass);
        vBirth = root.findViewById(R.id.fill_birth);
        vGender = root.findViewById(R.id.fill_gender);

        Bundle b = getArguments();
        if (b != null) {
            String json = b.getString("character_json");
            populateFromJson(json);
        }
        return root;
    }

    private void populateFromJson(String json) {
        if (json == null) return;
        try {
            JSONObject obj = new JSONObject(json);
            vName.setText(obj.optString("name", "N/A"));
            vHeight.setText(obj.optString("height", "N/A"));
            vMass.setText(obj.optString("mass", "N/A"));
            vBirth.setText(obj.optString("birth_year", "N/A"));
            vGender.setText(obj.optString("gender", "N/A"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

