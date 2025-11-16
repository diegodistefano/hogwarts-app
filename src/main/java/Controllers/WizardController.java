package Controllers;

import Models.Wizard;
import Models.WizardDAO;

import java.sql.SQLException;
import java.util.List;

public class WizardController {
    private WizardDAO wizardDAO;

    public WizardController(){
        wizardDAO = new WizardDAO();
    }

    //CREATE
    public void addWizard(String name, int age, int house_id, int wand_id){
        //Comprobar permisos
        //Copmprobar parametros (Verificacion en servidor)
        try {
            Wizard wizard = new Wizard(name, age, house_id, wand_id);
            wizardDAO.create(wizard);
            System.out.println("✅ Mago creado con exito");
        } catch (SQLException e) {
            System.out.println("❌ Error al crear mago: " + e.getMessage());
        }
    }

    public void addWizard(String name, int age){
        //Comprobar permisos
        //Copmprobar parametros (Verificacion en servidor)
        try {
            Wizard wizard = new Wizard(name, age);
            wizardDAO.create2(wizard);
            System.out.println("✅ Mago creado con exito");
        } catch (SQLException e) {
            System.out.println("❌ Error al crear mago: " + e.getMessage());
        }
    }

    //READ
    public List<Wizard> listWizard() throws SQLException{
        List<Wizard> wizards = wizardDAO.getAll();
        return wizards;
    }

    public void updateWizard(int id, String name, int age, int houseId, int wandId){
        try {
            Wizard wizard = new Wizard(name, age, houseId, wandId);
            wizard.setId(id);
            wizardDAO.update(wizard);
            System.out.println("✅ Mago actualizado con exito");
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar mago: " + e.getMessage());
        }
    }
    public void updateWizard(int id, String name, int age){
        try {
            Wizard wizard = new Wizard(name, age);
            wizard.setId(id);
            wizardDAO.update2(wizard);
            System.out.println("✅ Mago actualizado con exito");
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar mago: " + e.getMessage());
        }
    }

    public void deleteWizard(int id){
        //Comprobar permisos
        //Copmprobar parametros (Verificacion en servidor)
        try {
            wizardDAO.delete(id);
            System.out.println("✅ Mago eliminado con exito");
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar mago: " + e.getMessage());
        }
    }

    public List<Wizard> getAllWizards(){
        try{
            return wizardDAO.getAll();
        } catch (SQLException e) {
            System.out.println("❌ Error al obtener magos: " + e.getMessage());
            return null;
        }
    }

}
