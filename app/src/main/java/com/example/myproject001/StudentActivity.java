package com.example.myproject001;

import android.os.Bundle;
import android.widget.TextView;

public class StudentActivity extends Commandmenu {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        TextView ty= new TextView(this);
        ty.setText("");
    }
}
