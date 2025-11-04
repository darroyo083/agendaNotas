package com.example.agendanotas;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class AgregarNotaFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_agregar_nota, container, false);;

        EditText nombre = view.findViewById(R.id.nombreA);
        EditText descripcion = view.findViewById(R.id.descripcionA);


        Button enviar = view.findViewById(R.id.enviar);
        enviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombreS = String.valueOf(nombre.getText());
                String descripcionS = String.valueOf(descripcion.getText());

                Map<String,String> parametros = new HashMap<String, String>();
                parametros.put("nombre", nombreS);
                parametros.put("descripcion", descripcionS);

                realizarPost(parametros);

                nombre.setText("");
                descripcion.setText("");           }
        });
        return view;
    }

    public void realizarPost(Map<String,String> parametros){
        //String URL = "http://192.168.72.36:8080/agendaAPI/AgregarNota";
        String URL = "http://172.20.10.2:8080/agendaAPI/AgregarNota";

        StringRequest postRequest = new StringRequest(Request.Method.POST, URL, new Response.Listener<String>() {
            @Override
            public void onResponse(String s) {
                Toast.makeText(getActivity(),"Contenido añadido!",Toast.LENGTH_SHORT).show();
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                Toast.makeText(getActivity(),"Algo ha salido mal!",Toast.LENGTH_SHORT).show();
                volleyError.printStackTrace();
            }
        }) {
          @Nullable
          @Override
          protected  Map<String, String> getParams(){
              return parametros;
          }
        };

        Volley.newRequestQueue(getActivity()).add(postRequest);
    }
}