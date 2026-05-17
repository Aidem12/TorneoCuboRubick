package com.example.torneocubo;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class ReviewsFragment extends Fragment {

    public ReviewsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reviews, container, false);

        FloatingActionButton fab = view.findViewById(R.id.fab_add_review);
        View formContainer = view.findViewById(R.id.form_container);
        EditText etName = view.findViewById(R.id.et_review_name);
        EditText etDesc = view.findViewById(R.id.et_review_desc);
        Spinner spinner = view.findViewById(R.id.spinner_tournaments);
        Button btnSend = view.findViewById(R.id.btn_send_review);
        Button btnCancel = view.findViewById(R.id.btn_cancel_review);
        LinearLayout dynamicContainer = view.findViewById(R.id.dynamic_reviews_container);

        // Configurar Spinner (Torneo 2020 a 2025)
        String[] tournaments = {"Torneo 2020", "Torneo 2021", "Torneo 2022", "Torneo 2023", "Torneo 2024", "Torneo 2025"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, tournaments);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        // Mostrar formulario al pulsar el lápiz
        fab.setOnClickListener(v -> {
            formContainer.setVisibility(View.VISIBLE);
            fab.setVisibility(View.GONE);
        });

        // Lógica para enviar reseña
        btnSend.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String desc = etDesc.getText().toString();
            String tournament = spinner.getSelectedItem().toString();

            if (!name.isEmpty() && !desc.isEmpty()) {
                // Crear nueva tarjeta de reseña
                MaterialCardView card = new MaterialCardView(getContext());
                LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                cardParams.setMargins(0, (int)(12 * getResources().getDisplayMetrics().density), 0, 0);
                card.setLayoutParams(cardParams);
                card.setRadius(0); // Bordes rectos
                card.setCardElevation((int)(4 * getResources().getDisplayMetrics().density));

                LinearLayout innerLayout = new LinearLayout(getContext());
                innerLayout.setOrientation(LinearLayout.VERTICAL);
                innerLayout.setPadding(40, 40, 40, 40);

                TextView tvDesc = new TextView(getContext());
                tvDesc.setText("\"" + desc + "\"");
                tvDesc.setTextColor(getResources().getColor(R.color.dark_grey));
                tvDesc.setTypeface(null, android.graphics.Typeface.ITALIC);

                TextView tvMeta = new TextView(getContext());
                tvMeta.setText("- " + name + ", " + tournament);
                tvMeta.setTextColor(getResources().getColor(R.color.ruby_red));
                tvMeta.setTypeface(null, android.graphics.Typeface.BOLD);
                tvMeta.setPadding(0, 20, 0, 0);

                innerLayout.addView(tvDesc);
                innerLayout.addView(tvMeta);
                card.addView(innerLayout);

                // Añadir al contenedor dinámico
                dynamicContainer.addView(card);

                // Cerrar formulario y limpiar
                formContainer.setVisibility(View.GONE);
                etName.setText("");
                etDesc.setText("");
                fab.setVisibility(View.VISIBLE);
            }
        });

        // Lógica para cancelar
        btnCancel.setOnClickListener(v -> {
            formContainer.setVisibility(View.GONE);
            fab.setVisibility(View.VISIBLE);
        });

        return view;
    }
}