/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

/**
 *
 * @author Vector
 */
public class FabDaoCampania {
    
     public static CampaniaDao getCampañaDao(String DB){
        if(DB.equalsIgnoreCase("POSTGRES")){
            return new CampaniaDaoPosgree();
        }else{
            if(DB.equalsIgnoreCase("MONGO")){
                return new CampaniaDaoMongo();
            }
        }
         return null;
    }
     
     
     public static CampaniaDao getCampañaDao() {
        String DB = System.getProperty(
                "DAO_BACKEND",
                System.getenv().getOrDefault("DAO_BACKEND", "POSTGRES")
        );
        return getCampañaDao(DB);
    }
}
    

