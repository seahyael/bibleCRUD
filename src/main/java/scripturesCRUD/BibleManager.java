package scripturesCRUD;

import java.util.Scanner;

public class BibleManager {
    Scanner s = new Scanner(System.in);
    BibleCRUD bibleCRUD = new BibleCRUD(s);

    public void start(){
        while(true){
            System.out.println("BIBLE CRUD");
            System.out.print("1)add 2)list 3)favorite 4)delete 0)exit");
            int menu = s.nextInt();
            s.nextLine();

            if(menu == 0) {
                bibleCRUD.exit();
                break;
            }

            if(menu == 2){
                bibleCRUD.listAll();
            }
            else if(menu == 1){
                bibleCRUD.addScripture();
            }
            else if (menu == 3){
                bibleCRUD.updateFavorite();
            }
            else if(menu == 4){
                bibleCRUD.deleteScripture();
            }
        }
    }
}
