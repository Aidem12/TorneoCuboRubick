package com.example.torneocubo;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.bumptech.glide.Glide;

public class HomeFragment extends Fragment {

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        ImageView rubikGif = view.findViewById(R.id.cubo_rubik_gif);
        Glide.with(this).asGif().load(R.drawable.cuborubick).into(rubikGif);

        // Listeners para redes sociales
        view.findViewById(R.id.btn_facebook).setOnClickListener(v -> openUrl("https://www.facebook.com"));
        view.findViewById(R.id.btn_twitter).setOnClickListener(v -> openUrl("https://www.twitter.com"));
        view.findViewById(R.id.btn_instagram).setOnClickListener(v -> openUrl("https://www.instagram.com"));
        view.findViewById(R.id.btn_youtube).setOnClickListener(v -> openUrl("https://www.youtube.com"));

        return view;
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}