package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.repository.IAgenceRepository;
import tn.esprit.autoloc.domain.repository.IClientRepository;

import java.util.List;

@SpringBootTest
class TpAutolocApplicationTests {

	@Test
	void contextLoads() {
	}
    @Autowired
    private IAgenceRepository agenceRepository;

    String nom = "John";
    String ville = "New York";
    String adresse= "123 Main St";
     String telephone = "555-1234";
     @Test
    public void testCreateAgence() {
         Agence agence = new Agence();
        agence.setNom(nom);
        agence.setVille(ville);
        agence.setAdresse(adresse);
        agence.setTelephone(telephone);
        agenceRepository.save(agence);

}
@Test
    public void testFindAgenceById() {
         long id = 2;

        Agence agence = agenceRepository.findById(id).orElse(null);
        if (agence != null) {
            System.out.println("Agence trouvée : " + agence.getNom());
        } else {
            System.out.println("Agence non trouvée.");
        }

    }
   @Test
    public void testFindAllAgences() {
        List<Agence> agences = agenceRepository.findAll();
        System.out.println("Liste des agences :");
        for (Agence agence : agences) {
            System.out.println(agence.getNom() + " - " + agence.getVille());
        }
    }
    @Test
    public void testexistbyId() {
         long id = 1; // Remplacez par l'ID que vous souhaitez vérifier
        boolean exists = agenceRepository.existsById(id);
        if (exists) {
            System.out.println("L'agence avec l'ID " + id + " existe.");
        } else {
            System.out.println("L'agence avec l'ID " + id + " n'existe pas.");
        }
    }
    @Test
    public void countAgences() {
        long count = agenceRepository.count();
        System.out.println("Nombre total d'agences : " + count);
    }



   @Autowired
    private IClientRepository clientRepository;

    @Test
    public void testCreateClient() {
        Client client = new Client();
        client.setNom("Doe");
        client.setPrenom("Jane");
        client.setEmail("Doegmail.com");
        client.setTelephone("555-5678");
        client.numPermis("123");
        client.dateInscription("2023-01-01");

        clientRepository.save(client);
    }



}
