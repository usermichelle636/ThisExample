package com.example.thisisexample.usersesion;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.example.thisisexample.MainActivity;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;


public class BackgroundWorker extends AsyncTask<String, Void, String> {
    Context context;
    AlertDialog alertDialog;

    public BackgroundWorker(Context ctx) {
        this.context = ctx;
    }

    @Override
    protected String doInBackground(String... params) {
        String type = params[0];
        String login_url = "http://192.168.1.7/mi_api/login.php";
        String register_url = "http://192.168.1.7/mi_api/register.php";
        HttpURLConnection httpURLConnection = null;
        BufferedReader bufferedReader = null;

        try {
            URL url;
            String post_data;

            if (type.equals("login")) {
                String email = params[1];
                String password = params[2];
                url = new URL(login_url);
                post_data = URLEncoder.encode("email", "UTF-8") + "=" + URLEncoder.encode(email, "UTF-8") + "&"
                        + URLEncoder.encode("password", "UTF-8") + "=" + URLEncoder.encode(password, "UTF-8");
            } else if (type.equals("register")) {
                String name = params[1];
                String lastname = params[2];
                String phone = params[3];
                String email = params[4];
                String password = params[5];
                url = new URL(register_url);
                post_data = URLEncoder.encode("name", "UTF-8") + "=" + URLEncoder.encode(name, "UTF-8") + "&"
                        + URLEncoder.encode("lastname", "UTF-8") + "=" + URLEncoder.encode(lastname, "UTF-8") + "&"
                        + URLEncoder.encode("phone", "UTF-8") + "=" + URLEncoder.encode(phone, "UTF-8") + "&"
                        + URLEncoder.encode("email", "UTF-8") + "=" + URLEncoder.encode(email, "UTF-8") + "&"
                        + URLEncoder.encode("password", "UTF-8") + "=" + URLEncoder.encode(password, "UTF-8");
            } else {
                return "Error: Tipo de operación no válido.";
            }

            httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);

            // Enviar los datos
            OutputStream outputStream = httpURLConnection.getOutputStream();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
            bufferedWriter.write(post_data);
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStream.close();

            // ---- CAMBIO IMPORTANTE: LEER LA RESPUESTA ----
            int responseCode = httpURLConnection.getResponseCode();
            InputStream inputStream;

            // Si la respuesta es exitosa (código 2xx), lee el inputStream normal
            if (responseCode >= 200 && responseCode < 300) {
                inputStream = httpURLConnection.getInputStream();
            } else {
                // Si NO es exitosa (códigos 4xx, 5xx), lee el errorStream
                // Aquí es donde obtendrás "wrong password" o errores similares de tu API
                inputStream = httpURLConnection.getErrorStream();
            }

            // Si inputStream es nulo, significa que no hubo cuerpo en la respuesta
            if (inputStream == null) {
                return "Error: No se recibió respuesta del servidor (código: " + responseCode + ")";
            }

            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder result = new StringBuilder();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                result.append(line);
            }

            return result.toString(); // Devuelve lo que el PHP imprimió ("login success", "wrong password", etc.)

        } catch (Exception e) {
            // Este catch ahora es para errores de red más graves (ej. no hay conexión)
            e.printStackTrace(); // Imprime el error en Logcat para depuración
            return "Error de Conexión: " + e.getMessage();
        } finally {
            // Asegúrate de cerrar siempre la conexión y el reader
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            try {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    @Override
    protected void onPreExecute() {
        alertDialog = new AlertDialog.Builder(context).create();
        alertDialog.setTitle("Login Status");
    }

    @Override
    protected void onPostExecute(String result) {
        if (result != null && (result.trim().equalsIgnoreCase("login success"))) {
            Intent intent = new Intent(context, MainActivity.class);
            MainActivity.isLoggedIn = true;
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            Toast.makeText(context, "login success", Toast.LENGTH_SHORT).show();
            context.startActivity(intent);
        } else if (result != null && (result.trim().equalsIgnoreCase("register success"))) {
            Intent intent2 = new Intent(context, MainActivity.class);
            intent2.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            Toast.makeText(context, "register success", Toast.LENGTH_SHORT).show();
            context.startActivity(intent2);
        } else {
            alertDialog.setMessage(result);
            alertDialog.show();
        }
    }
}
