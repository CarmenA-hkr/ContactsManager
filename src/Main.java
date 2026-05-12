public class Main {
}
public class Main {


    public static void main(String[] args) {

        // 1. Créer un objet ContactsManager
        ContactsManager myContactsManager = new ContactsManager();

        // 2-5. Premier contact
        Contact contact1 = new Contact();
        contact1.name = "Alice Koffi";
        contact1.phoneNumber = "+225 07 01 02 03 04";
        myContactsManager.addContact(contact1);

        // Contact 2
        Contact contact2 = new Contact();
        contact2.name = "Bruno Koné";
        contact2.phoneNumber = "+225 05 11 22 33 44";
        myContactsManager.addContact(contact2);

        // Contact 3
        Contact contact3 = new Contact();
        contact3.name = "Chloé Yao";
        contact3.phoneNumber = "+225 01 55 66 77 88";
        myContactsManager.addContact(contact3);

        // Contact 4
        Contact contact4 = new Contact();
        contact4.name = "David Traoré";
        contact4.phoneNumber = "+225 07 99 00 11 22";
        myContactsManager.addContact(contact4);

        // Contact 5
        Contact contact5 = new Contact();
        contact5.name = "Eva Mensah";
        contact5.phoneNumber = "+225 05 33 44 55 66";
        myContactsManager.addContact(contact5);

        // 7. Rechercher un contact et afficher son numéro
        String searchName = "Chloé Yao";
        Contact found = myContactsManager.searchContact(searchName);

        if (found != null) {
            System.out.println("Contact trouvé : " + found.name);
            System.out.println("Numéro de téléphone : " + found.phoneNumber);
        } else {
            System.out.println("Contact \"" + searchName + "\" introuvable.");
        }
    }
}




