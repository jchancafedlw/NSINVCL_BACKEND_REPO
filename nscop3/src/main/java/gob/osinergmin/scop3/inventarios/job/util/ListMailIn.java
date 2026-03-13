package gob.osinergmin.scop3.inventarios.job.util;

import java.util.ArrayList;
import java.util.List;

public class ListMailIn {
   private List<Mail> listMail;

   public List<Mail> getListMail() {
      return this.listMail;
   }

   public void setListMail(List<Mail> listMail) {
      this.listMail = listMail;
   }

   public void init() {
      this.listMail = new ArrayList<Mail>();
   }

   public void addMail(Mail mail) {
      this.listMail.add(mail);
   }
}
    