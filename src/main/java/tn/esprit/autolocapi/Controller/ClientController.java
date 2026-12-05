package tn.esprit.autolocapi.Controller;

import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.service.IClientService;
import tn.esprit.autolocapi.web.dto.ReservationsParClientDTO;

import java.util.List;

@RestController
@RequestMapping({"/Client", "/api/clients"})
@AllArgsConstructor
@Tag(name = "Clients", description = "Opérations sur les clients et leurs réservations")
public class ClientController {
    private final IClientService clientService;

    @PostMapping("/add")
    public Client addClient(@RequestBody Client client) {
        return clientService.ajouterClient(client);
    }

    @PutMapping("/update")
    public Client updateClient(@RequestBody Client client) {
        return clientService.modifierClient(client);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.supprimerClient(id);
    }

    @GetMapping("/{id}")
    public Client getClient(@PathVariable Long id) {
        return clientService.getClientById(id);
    }

    @GetMapping("/all")
    public List<Client> getAllClients() {
        return clientService.listerClients();
    }

    @GetMapping("/reservations/count")
    @Operation(summary = "Compter les réservations par client")
    public List<ReservationsParClientDTO> countReservationsByClient() {
        return clientService.countReservationsByClient();
    }
}