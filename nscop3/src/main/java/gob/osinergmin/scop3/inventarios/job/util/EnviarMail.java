package gob.osinergmin.scop3.inventarios.job.util;


import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class EnviarMail {

   private String url;
   private String token;
   private String asunto;
   private String mensaje;
   private List<String> correos;

//   public EnviarMail() {
//
//      this.url = "http://srvtestgfhl01.osinerg.gob.pe/rhows/remote/complemento/enviarCorreo";
//      
//      this.token = "
//   }

   public void send() {
      Mail mail = new Mail();
      mail.setMensaje(this.mensaje);
      mail.setAsunto(this.asunto);
      mail.setCorreos(this.correos);
      ListMailIn listEmail = new ListMailIn();
      listEmail.init();
      listEmail.addMail(mail);

      try {
         ObjectMapper objectMapper = new ObjectMapper();
         String json = objectMapper.writeValueAsString(listEmail);
         System.out.println("Mandando correo desde: " + this.url);
         URL url = new URL(this.url);
         HttpURLConnection conn = (HttpURLConnection)url.openConnection();
         conn.setRequestMethod("POST");
         conn.setRequestProperty("Content-Type", "application/json");
         conn.setRequestProperty("Authorization", this.token);
         conn.setDoOutput(true);
         OutputStream os = null;

         try {
            os = conn.getOutputStream();
            byte[] input = json.getBytes("utf-8");
            os.write(input, 0, input.length);
            os.close();
         } catch (Exception var13) {
            var13.printStackTrace();
            if (os != null) {
               os.close();
            }
         }

         int responseCode = conn.getResponseCode();
         if (responseCode != 200) {
            System.out.println("Error en la solicitud: " + responseCode);
         } else {
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();

            String inputLine;
            while((inputLine = in.readLine()) != null) {
               response.append(inputLine);
            }

            in.close();
            String responseString = response.toString();
            System.out.println("Respuesta del API: " + responseString);
         }

         conn.disconnect();
      } catch (Exception var14) {
         var14.printStackTrace();
      }

   }

   public String getAsunto() {
      return this.asunto;
   }

   public void setAsunto(String asunto) {
      this.asunto = asunto;
   }

   public String getMensaje() {
      return this.mensaje;
   }

   public void setMensaje(String mensaje) {
      this.mensaje = mensaje;
   }

   public List<String> getCorreos() {
      return this.correos;
   }

   public void setCorreos(List<String> correos) {
      this.correos = correos;
   }
   
   public void setUrl(String url) {
	    this.url = url;
	}

	public void setToken(String token) {
	    this.token = token;
	}
}