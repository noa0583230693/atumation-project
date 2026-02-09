package pageObjects.Enums;

public enum enumMenu {

     RIGHTS_USING("ctl00_Topmneu_BenefitsHyperLink"),
     BUDGETS("ctl00_Topmneu_HyperLink3"),
      BITUACH("ctl00_Topmneu_InsuranceHyperLink")  ,
      CONECT("ctl00_Topmneu_ContactsHyperLink");


        String enumMenu;

    enumMenu(String mainMenuItem) {
            this.enumMenu = mainMenuItem;
        }

        public String getMainMenuItem() {
            return enumMenu;
        }


}
