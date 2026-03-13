package gob.osinergmin.scop3.inventarios.job.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Adjunto {
   private String fileName;
   private byte[] fileData;

   public String getFileName() {
      return this.fileName;
   }

   public void setFileName(String fileName) {
      this.fileName = fileName;
   }

   public byte[] getFileData() {
      return this.fileData;
   }

   public void setFileData(byte[] fileData) {
      this.fileData = fileData;
   }

   public void loadFile(String filePath) throws IOException {
      File file = new File(filePath);
      this.fileName = file.getName();
      FileInputStream inputStream = null;

      try {
         inputStream = new FileInputStream(file);
         ByteArrayOutputStream buffer = new ByteArrayOutputStream();
         byte[] tempBuffer = new byte[4096];

         int bytesRead;
         while((bytesRead = inputStream.read(tempBuffer)) != -1) {
            buffer.write(tempBuffer, 0, bytesRead);
         }

         this.fileData = buffer.toByteArray();
         inputStream.close();
      } catch (Exception var7) {
         if (inputStream != null) {
            inputStream.close();
         }
      }

   }
}