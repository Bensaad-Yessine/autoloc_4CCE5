package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.ClientResponseDto;
import tn.esprit.autolocapi.mapper.ClientMapper;
import tn.esprit.autolocapi.repository.ClientRepository;
import tn.esprit.autolocapi.repository.ReservationRepository;
import tn.esprit.autolocapi.web.dto.ReservationsParClientDTO;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.dto.ClientResponseDto ;
import tn.esprit.autolocapi.mapper.ClientMapper;
import tn.esprit.autolocapi.dto.ClientRequestDto;

import java.util.List;
@Service
@AllArgsConstructor
public class IClientImp implements IClientService{

    private final ClientRepository clientRepository;
    private final ReservationRepository reservationRepository;
    private final ClientMapper clientMapper;

    @Override
    public List<Client> listerClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client ajouterClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client modifierClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void supprimerClient(Long idclient) {
        clientRepository.deleteById(idclient);

    }

    @Override
    public Client getClientById(Long idclient) {
        return clientRepository.findById(idclient).orElse(null);
    }

    @Override
    public List<ReservationsParClientDTO> countReservationsByClient() {
        return reservationRepository.countReservationsByClient().stream()
                .map(row -> new ReservationsParClientDTO(
                        row[0] == null ? null : ((Number) row[0]).longValue(),
                        ((Number) row[1]).longValue()))
                .toList();
    }

    public ClientResponseDto  ajouterClient(ClientRequestDto dto) {

        Client client = clientMapper.toEntity(dto);

        Client savedClient = clientRepository.save(client);

        return clientMapper.toDto(savedClient);
    }

    // Consulter un client par son ID
    public ClientResponseDto consulterClient(Long id) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Client introuvable"));

        return clientMapper.toDto(client);
    }


}
