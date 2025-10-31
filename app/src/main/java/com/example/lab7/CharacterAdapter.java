package com.example.lab7;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import android.widget.TextView;

import org.json.JSONObject;

import java.util.ArrayList;

public class CharacterAdapter extends BaseAdapter {
    private Context ctx;
    private ArrayList<JSONObject> list;
    private LayoutInflater inflater;

    public CharacterAdapter(Context c, ArrayList<JSONObject> l) {
        ctx = c;
        list = l;
        inflater = LayoutInflater.from(c);
    }

    @Override
    public int getCount() { return list.size(); }

    @Override
    public Object getItem(int position) { return list.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.list_item_character, parent, false);
        }
        TextView tv = convertView.findViewById(R.id.tv_name);
        try {
            JSONObject obj = list.get(position);
            String name = obj.optString("name", "N/A");
            tv.setText(name);
        } catch (Exception e) {
            tv.setText("Error");
        }
        return convertView;
    }
}
