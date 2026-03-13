package gob.osinergmin.scop3.inventarios.job.util;

import java.util.List;

public class Mail {
   private String mensaje;
   private String asunto;
   private List<String> correos;
   private List<Adjunto> adjuntos;

   public String getMensaje() {
      return this.mensaje;
   }

   public void setMensaje(String mensaje) {
      this.mensaje = mensaje;
   }

   public String getAsunto() {
      return this.asunto;
   }

   public void setAsunto(String asunto) {
      this.asunto = asunto;
   }

   public List<String> getCorreos() {
      return this.correos;
   }

   public void setCorreos(List<String> correos) {
      this.correos = correos;
   }

   public List<Adjunto> getAdjuntos() {
      return this.adjuntos;
   }

   public void setAdjuntos(List<Adjunto> adjuntos) {
      this.adjuntos = adjuntos;
   }
}