package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.repository.IAgenceRepository;
import tn.esprit.autoloc.domain.repository.IClientRepository;
import tn.esprit.autoloc.domain.repository.IEmployeRepository;
import tn.esprit.autoloc.domain.repository.IEquipementRepository;
import tn.esprit.autoloc.domain.repository.IMaintenanceRepository;
import tn.esprit.autoloc.domain.repository.IVehiculeRepository;
import tn.esprit.autoloc.domain.repository.IReservationRepository;
import tn.esprit.autoloc.domain.enums.role;
import tn.esprit.autoloc.domain.service.IAgenceService;
import tn.esprit.autoloc.domain.service.IClientService;
import tn.esprit.autoloc.domain.service.IContratService;
import tn.esprit.autoloc.domain.service.IEmployeService;
import tn.esprit.autoloc.domain.service.IEquipementService;
import tn.esprit.autoloc.domain.service.IVehiculeService;
import tn.esprit.autoloc.domain.web.dto.AgenceDTO;
import tn.esprit.autoloc.domain.web.dto.ClientDTO;
import tn.esprit.autoloc.domain.web.dto.ContratDTO;
import tn.esprit.autoloc.domain.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TpAutolocApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    private IAgenceRepository agenceRepository;

    @Autowired
    private IAgenceService agenceService;

    String nom = "John";
    String ville = "New York";
    String adresse = "123 Main St";
    String telephone = "555-1234";

    @Test
    void testCreateAgence() {
        Agence agence = new Agence();
        agence.setNom(nom);
        agence.setVille(ville);
        agence.setAdresse(adresse);
        agence.setTelephone(telephone);
        Agence saved = agenceRepository.save(agence);
        System.out.println("Agence enregistrée : " + saved.getNom() + " - " + saved.getVille());
        assertNotNull(saved);
        assertEquals(nom, saved.getNom());
    }

    @Test
    void testAgenceService() {
        Agence agence = new Agence();
        agence.setNom("Agence Service");
        agence.setVille("Tunis");
        agence.setAdresse("25 Rue de la Liberte");
        agence.setTelephone("71 000 111");

        AgenceDTO dto = new AgenceDTO(null, nom, ville, adresse, telephone);
        AgenceDTO saved = agenceService.creer(dto);
        System.out.println("Agence enregistree : " + saved);


        List<AgenceDTO> agences = agenceService.listerToutes();
        System.out.println("Toutes les agences : " + agences);


        AgenceDTO found = agenceService.obtenirParId(saved.getId());
        System.out.println("Agence retrouvee : " + found);


        long count = agenceService.count();
        System.out.println("Nombre d'agences : " + count);
        assertTrue(count > 0);

        agence.setVille("Sousse");
        dto.setVille("Sousse");
        AgenceDTO updated = agenceService.modifier(saved.getId(), dto);
        assertEquals("Sousse", updated.getVille());
        agenceService.deleteById(saved.getId());
        System.out.println("Agence supprimee avec l'ID : " + saved.getId());
        assertFalse(agenceRepository.existsById(saved.getId()));
    }

    @Test
    void testFindAgenceById() {
        long id = 2;

        Agence agence = agenceRepository.findById(id).orElse(null);
        if (agence != null) {
            System.out.println("Agence trouvée : " + agence.getNom());
        } else {
            System.out.println("Agence non trouvée.");
        }
        assertEquals(agence != null, agenceRepository.existsById(id));
    }

    @Test
    void testFindAllAgences() {
        List<Agence> agences = agenceRepository.findAll();
        System.out.println("Liste des agences :");
        for (Agence agence : agences) {
            System.out.println(agence.getNom() + " - " + agence.getVille());
        }
        assertNotNull(agences);
    }

    @Test
    void testexistbyId() {
        long id = 1;
        boolean exists = agenceRepository.existsById(id);
        if (exists) {
            System.out.println("L'agence avec l'ID " + id + " existe.");
        } else {
            System.out.println("L'agence avec l'ID " + id + " n'existe pas.");
        }
        assertEquals(exists, agenceRepository.findById(id).isPresent());
    }

    @Test
    void countAgences() {
        long count = agenceRepository.count();
        System.out.println("Nombre total d'agences : " + count);
        assertTrue(count >= 0);
    }

    @Test
    void testDeleteAgence() {
        Agence agence = new Agence();
        agence.setNom("AgenceASupprimer");
        agence.setVille("Tunis");
        agence.setAdresse("10 Rue Test");
        agence.setTelephone("555-0000");
        Agence saved = agenceRepository.save(agence);
        long id = saved.getIdAgence();

        assertTrue(agenceRepository.existsById(id));

        agenceRepository.deleteById(id);
        System.out.println("Agence avec l'ID " + id + " supprimée.");

        boolean exists = agenceRepository.existsById(id);
        if (exists) {
            System.out.println("L'agence avec l'ID " + id + " existe encore.");
        } else {
            System.out.println("L'agence avec l'ID " + id + " n'existe plus.");
        }
        assertFalse(exists);
    }

    @Autowired
    private IClientRepository clientRepository;

    @Autowired
    private IClientService clientService;

    @Autowired
    private IVehiculeService vehiculeService;

    @Autowired
    private IContratService contratService;

    @Autowired
    private IEmployeService employeService;

    @Autowired
    private IEquipementService equipementService;

    @Test
    void testClientService() {
        ClientDTO premier = new ClientDTO(null, "Service", "Client 1",
                "client.service.1@example.com", "71000001", 1001,
                java.sql.Date.valueOf(LocalDate.of(2026, 1, 10)));
        ClientDTO second = new ClientDTO(null, "Service", "Client 2",
                "client.service.2@example.com", "71000002", 1002,
                java.sql.Date.valueOf(LocalDate.of(2026, 1, 11)));

        ClientDTO savedFirst = clientService.create(premier);
        ClientDTO savedSecond = clientService.create(second);
        assertNotNull(savedFirst.getId());
        assertNotNull(savedSecond.getId());
        assertEquals(2, clientService.findAll().stream()
                .filter(client -> client.getId().equals(savedFirst.getId())
                        || client.getId().equals(savedSecond.getId()))
                .count());
        assertEquals(savedFirst.getId(), clientService.findById(savedFirst.getId()).getId());
        assertTrue(clientService.count() >= 2);

        premier.setTelephone("71000009");
        ClientDTO updated = clientService.update(savedFirst.getId(), premier);
        assertEquals("71000009", updated.getTelephone());
        clientService.deleteById(savedFirst.getId());
        clientService.deleteById(savedSecond.getId());
        assertFalse(clientRepository.existsById(savedFirst.getId()));
        assertFalse(clientRepository.existsById(savedSecond.getId()));
    }

    @Test
    void testCreateClient() {
        Client client = new Client();
        client.setNom("Doe");
        client.setPrenom("Jane");
        client.setEmail("Doe@gmail.com");
        client.setTelephone("555-5678");
        client.setNumPermis(123);
        client.setDateInscription(java.sql.Date.valueOf(LocalDate.of(2023, 1, 1)));

        Client saved = clientRepository.save(client);
        System.out.println("Client enregistré : " + saved.getNom() + " " + saved.getPrenom());
        assertNotNull(saved);
    }

    @Test
    void testCreateTwoClients() {
        Client client1 = new Client();
        client1.setNom("Ben Salah");
        client1.setPrenom("Ali");
        client1.setEmail("ali@gmail.com");
        client1.setTelephone("555-1111");
        client1.setNumPermis(456);
        client1.setDateInscription(java.sql.Date.valueOf(LocalDate.of(2024, 2, 10)));

        Client client2 = new Client();
        client2.setNom("Trabelsi");
        client2.setPrenom("Sara");
        client2.setEmail("sara@gmail.com");
        client2.setTelephone("555-2222");
        client2.setNumPermis(789);
        client2.setDateInscription(java.sql.Date.valueOf(LocalDate.of(2024, 5, 20)));

        Client saved1 = clientRepository.save(client1);
        Client saved2 = clientRepository.save(client2);
        System.out.println("Client 1 enregistré : " + saved1.getNom());
        System.out.println("Client 2 enregistré : " + saved2.getNom());
        assertNotNull(saved1);
        assertNotNull(saved2);
    }

    @Test
    void testFindAllClients() {
        List<Client> clients = clientRepository.findAll();
        System.out.println("Liste des clients :");
        for (Client client : clients) {
            System.out.println(client.getNom() + " - " + client.getPrenom());
        }
        assertNotNull(clients);
    }

    @Test
    void testFindClientById() {
        long id = 1;

        Client client = clientRepository.findById(id).orElse(null);
        if (client != null) {
            System.out.println("Client trouvé : " + client.getNom() + " " + client.getPrenom());
        } else {
            System.out.println("Client non trouvé.");
        }
        assertEquals(client != null, clientRepository.existsById(id));
    }

    @Test
    void testExistClientById() {
        long idExistant = 1;
        long idInexistant = 9999;

        boolean existe = clientRepository.existsById(idExistant);
        boolean inexistant = clientRepository.existsById(idInexistant);

        System.out.println("Client avec l'ID " + idExistant + " existe : " + existe);
        System.out.println("Client avec l'ID " + idInexistant + " existe : " + inexistant);
        assertFalse(inexistant);
    }

    @Test
    void countClients() {
        long count = clientRepository.count();
        System.out.println("Nombre total de clients : " + count);
        assertTrue(count >= 0);
    }

    @Autowired
    private IVehiculeRepository vehiculeRepository;

    @Autowired
    private IReservationRepository reservationRepository;

    @Test
    void testVehiculeService() {
        VehiculeDTO vehicule = new VehiculeDTO(null, "TEST-SERVICE-001", "Toyota",
                "Yaris", null, BigDecimal.valueOf(180), null, null);

        VehiculeDTO saved = vehiculeService.create(vehicule);
        assertNotNull(saved.getId());
        assertTrue(vehiculeService.findAll().stream()
                .anyMatch(item -> item.getId().equals(saved.getId())));
        assertEquals(saved.getId(), vehiculeService.findById(saved.getId()).getId());
        assertTrue(vehiculeService.count() > 0);

        vehicule.setTarifJournalier(BigDecimal.valueOf(200));
        VehiculeDTO updated = vehiculeService.update(saved.getId(), vehicule);
        assertEquals(BigDecimal.valueOf(200), updated.getTarifJournalier());
        vehiculeService.deleteById(saved.getId());
        assertFalse(vehiculeRepository.existsById(saved.getId()));
    }

    @Test
    void testContratService() {
        Reservation reservation = reservationRepository.save(new Reservation());
        ContratDTO contrat = new ContratDTO(null, null, 750, false, reservation.getId());
        ContratDTO saved = contratService.create(contrat);
        assertNotNull(saved.getId());
        assertTrue(contratService.findAll().stream()
                .anyMatch(item -> item.getId().equals(saved.getId())));
        assertNotNull(contratService.findById(saved.getId()));
        assertTrue(contratService.findById(saved.getId()).getId() != null);

        contratService.deleteById(saved.getId());
        assertThrows(RuntimeException.class, () -> contratService.findById(saved.getId()));
        reservationRepository.deleteById(reservation.getId());
    }

    @Test
    void testEmployeService() {
        Employe employe = new Employe();
        employe.setNom("Employe");
        employe.setPrenom("Service");
        employe.setRole(role.AGENT);

        Employe saved = employeService.create(employe);
        assertNotNull(saved.getId());
        assertTrue(employeService.findAll().stream()
                .anyMatch(item -> item.getId().equals(saved.getId())));
        assertNotNull(employeService.findById(saved.getId()));
        employeService.deleteById(saved.getId());
        assertFalse(employeService.findAll().stream()
                .anyMatch(item -> item.getId().equals(saved.getId())));
    }

    @Test
    void testEquipementService() {
        Equipement equipement = new Equipement();
        equipement.setLibelle("Equipement Service");

        Equipement saved = equipementService.create(equipement);
        assertNotNull(saved.getId());
        assertTrue(equipementService.findAll().stream()
                .anyMatch(item -> item.getId().equals(saved.getId())));
        assertNotNull(equipementService.findById(saved.getId()));
        equipementService.deleteById(saved.getId());
        assertFalse(equipementService.findAll().stream()
                .anyMatch(item -> item.getId().equals(saved.getId())));
    }

    @Test
    void testCreateVehicule() {
        Vehicule vehicule = new Vehicule();
        vehicule.setMarque("Renault");
        vehicule.setModele("Clio");
        vehicule.setImmatriculation("123 TUN 4567");
        vehicule.setTarifJournalier(BigDecimal.valueOf(150.0));

        Vehicule saved = vehiculeRepository.save(vehicule);
        System.out.println("Véhicule enregistré : " + saved.getMarque() + " " + saved.getModele());
        assertNotNull(saved);
    }

    @Test
    void testFindAllVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("Liste des véhicules :");
        for (Vehicule vehicule : vehicules) {
            System.out.println(vehicule.getMarque() + " - " + vehicule.getModele());
        }
        assertNotNull(vehicules);
    }

    @Test
    void countVehicules() {
        long count = vehiculeRepository.count();
        System.out.println("Nombre total de véhicules : " + count);
        assertTrue(count >= 0);
    }

    @Test
    void testUpdateVehicule() {
        Vehicule vehicule = new Vehicule();
        vehicule.setMarque("Peugeot");
        vehicule.setModele("208");
        vehicule.setImmatriculation("234 TUN 8910");
        vehicule.setTarifJournalier(BigDecimal.valueOf(200.0));
        Vehicule saved = vehiculeRepository.save(vehicule);

        saved.setTarifJournalier(BigDecimal.valueOf(250.0));
        Vehicule updated = vehiculeRepository.save(saved);

        System.out.println("Nouveau tarif journalier : " + updated.getTarifJournalier());
        assertEquals(BigDecimal.valueOf(250.0), updated.getTarifJournalier());
    }

    @Test
    void testDeleteVehicule() {
        Vehicule vehicule = new Vehicule();
        vehicule.setMarque("Kia");
        vehicule.setModele("Picanto");
        vehicule.setImmatriculation("345 TUN 1112");
        vehicule.setTarifJournalier(BigDecimal.valueOf(50.0));
        Vehicule saved = vehiculeRepository.save(vehicule);
        long id = saved.getIdVehicule();

        vehiculeRepository.deleteById(id);
        System.out.println("Véhicule avec l'ID " + id + " supprimé.");

        boolean exists = vehiculeRepository.existsById(id);
        if (exists) {
            System.out.println("Le véhicule avec l'ID " + id + " existe encore.");
        } else {
            System.out.println("Le véhicule avec l'ID " + id + " n'existe plus.");
        }
        assertFalse(exists);
    }

    @Autowired
    private IEmployeRepository employeRepository;

    @Test
    void testEmployeRepository() {
        Employe employe = new Employe();
        employe.setNom("Gharbi");
        employe.setPrenom("Mohamed");
        employe.setRole(role.AGENT);

        Employe saved = employeRepository.save(employe);
        System.out.println("Employé enregistré : " + saved.getNom() + " " + saved.getPrenom());
        assertNotNull(saved);

        List<Employe> employes = employeRepository.findAll();
        System.out.println("Liste des employés :");
        for (Employe e : employes) {
            System.out.println(e.getNom() + " - " + e.getPrenom());
        }

        long id = saved.getId();
        System.out.println("Employé " + id + " existe : " + employeRepository.existsById(id));
        assertTrue(employeRepository.existsById(id));

        employeRepository.deleteById(id);
        System.out.println("Employé " + id + " supprimé.");
        assertFalse(employeRepository.existsById(id));
    }

    @Autowired
    private IEquipementRepository equipementRepository;

    @Test
    void testEquipementRepository() {
        Equipement equipement = new Equipement();
        equipement.setLibelle("GPS");

        Equipement saved = equipementRepository.save(equipement);
        System.out.println("Équipement enregistré : " + saved.getLibelle());
        assertNotNull(saved);

        List<Equipement> equipements = equipementRepository.findAll();
        System.out.println("Liste des équipements :");
        for (Equipement e : equipements) {
            System.out.println(e.getLibelle());
        }

        long id = saved.getId();
        System.out.println("Équipement " + id + " existe : " + equipementRepository.existsById(id));
        assertTrue(equipementRepository.existsById(id));

        equipementRepository.deleteById(id);
        System.out.println("Équipement " + id + " supprimé.");
        assertFalse(equipementRepository.existsById(id));
    }

    @Autowired
    private IMaintenanceRepository maintenanceRepository;

    @Test
    void testMaintenanceRepository() {
        Maintenance maintenance = new Maintenance();
        maintenance.setDescription("Vidange et changement des filtres");
        maintenance.setDateDebut(LocalDate.of(2025, 3, 15));
        maintenance.setDateFin(LocalDate.of(2025, 3, 15));

        Maintenance saved = maintenanceRepository.save(maintenance);
        System.out.println("Maintenance enregistrée : " + saved.getDescription());
        assertNotNull(saved);

        List<Maintenance> maintenances = maintenanceRepository.findAll();
        System.out.println("Liste des maintenances :");
        for (Maintenance m : maintenances) {
            System.out.println(m.getDescription() + " - " + m.getDateDebut());
        }

        long id = saved.getIdMaintenance();
        System.out.println("Maintenance " + id + " existe : " + maintenanceRepository.existsById(id));
        assertTrue(maintenanceRepository.existsById(id));

        maintenanceRepository.deleteById(id);
        System.out.println("Maintenance " + id + " supprimée.");
        assertFalse(maintenanceRepository.existsById(id));
    }

}