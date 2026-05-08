package com.example.majavaplaylist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Example of how to start FullMusic from another Activity
        Button BtnEbi = findViewById(R.id.BtnEbi);
        Button BtnAref = findViewById(R.id.BtnAref);
        Button BtnMoien = findViewById(R.id.BtnMoien);
        Button BtnSiavash = findViewById(R.id.BtnSiavash);
        Button BtnDavood = findViewById(R.id.BtnDavood);
        Button BtnShahram = findViewById(R.id.BtnShahram);
        Button BtnVigen = findViewById(R.id.BtnVigen);
        BtnEbi.setOnClickListener(v->{
            Intent intent = new Intent(this, FullMusic.class);
            intent.putExtra("TITLE", "EBI - Hamdam");
            intent.putExtra("SONG_RESOURCE_ID", R.raw.ebihamdam);
            intent.putExtra("IMAGE_RESOURCE_ID", R.drawable.ebi);
            startActivity(intent);
        });
        BtnAref.setOnClickListener(v->{
            Intent intent = new Intent(this, FullMusic.class);
            intent.putExtra("TITLE", "Aref Gole GolKhone");
            intent.putExtra("SONG_RESOURCE_ID", R.raw.arefgolegolkhooneh);
            intent.putExtra("IMAGE_RESOURCE_ID", R.drawable.aref);
            startActivity(intent);
        });
        BtnMoien.setOnClickListener(v->{
            Intent intent = new Intent(this, FullMusic.class);
            intent.putExtra("TITLE", "Moien Bi Bi Gol");
            intent.putExtra("SONG_RESOURCE_ID", R.raw.moienbibigol);
            intent.putExtra("IMAGE_RESOURCE_ID", R.drawable.moien);
            startActivity(intent);
        });
        BtnSiavash.setOnClickListener(v->{
            Intent intent = new Intent(this, FullMusic.class);
            intent.putExtra("TITLE", "Siavash Ghomeshi - Age Beri Ze Pisham");
            intent.putExtra("SONG_RESOURCE_ID", R.raw.siavashghomasiage);
            intent.putExtra("IMAGE_RESOURCE_ID", R.drawable.siavashghomyshi);
            startActivity(intent);
        });
        BtnDavood.setOnClickListener(v->{
            Intent intent = new Intent(this, FullMusic.class);
            intent.putExtra("TITLE", "Davood Behbodi - Asal");
            intent.putExtra("SONG_RESOURCE_ID", R.raw.davoodbehbodiasal);
            intent.putExtra("IMAGE_RESOURCE_ID", R.drawable.davoodbehbodi);
            startActivity(intent);
        });
        BtnShahram.setOnClickListener(v->{
            Intent intent = new Intent(this, FullMusic.class);
            intent.putExtra("TITLE", "Shahram Shabpare - Gorg O Bare");
            intent.putExtra("SONG_RESOURCE_ID", R.raw.shahramshabparegorgobarreh);
            intent.putExtra("IMAGE_RESOURCE_ID", R.drawable.shahramshabpare);
            startActivity(intent);
        });
        BtnShahram.setOnClickListener(v->{
            Intent intent = new Intent(this, FullMusic.class);
            intent.putExtra("TITLE", "Vigen - Avaze Khan");
            intent.putExtra("SONG_RESOURCE_ID", R.raw.vigenavazekhan);
            intent.putExtra("IMAGE_RESOURCE_ID", R.drawable.vigen);
            startActivity(intent);
        });
    }
}