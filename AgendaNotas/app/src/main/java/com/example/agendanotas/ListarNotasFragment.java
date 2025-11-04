package com.example.agendanotas;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class ListarNotasFragment extends Fragment {

    LinearLayout filaNotas;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_listar_notas, container, false);
        filaNotas = view.findViewById(R.id.filasNotas);

        RequestQueue rq = Volley.newRequestQueue(getActivity());
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET,
                "http://172.20.10.2:8080/agendaAPI/ListarNotas",
                null,
                response -> {
                        try {
                            for (int i = 0; i < response.length(); i++){
                                JSONObject jsonObject = response.getJSONObject(i);
                                String nombre = jsonObject.optString("nombre", null);
                                String descripcion = jsonObject.optString("descripcion", null);

                                System.out.println("Nombre: " + nombre);

                                agregarNota(nombre, descripcion,inflater);

                            }
        } catch (JSONException e) {

        }
    }, error -> System.out.println("Se ha producido un error" + error)
        );
        rq.add(jsonArrayRequest);
        return view;
    }


    public void agregarNota(String nombre, String descripcion, LayoutInflater layout){
        View notaView = layout.inflate(R.layout.nota_view,filaNotas, false);

        TextView nombreTv = notaView.findViewById(R.id.nombre);
        TextView descripcionTv = notaView.findViewById(R.id.descripcion);

        nombreTv.setText(nombre);
        descripcionTv.setText(descripcion);

        filaNotas.addView(notaView);
    }

}