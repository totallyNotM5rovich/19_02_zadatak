package hr.java.spring.boot.Example.service;

import hr.java.spring.boot.Example.domain.Hardware;
import hr.java.spring.boot.Example.dto.HardwareDTO;
import hr.java.spring.boot.Example.repository.HardwareRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HardwareServiceImpl implements HardwareService{
    private HardwareRepository hardwareRepository;

    public HardwareServiceImpl(HardwareRepository hardwareRepository) {
        this.hardwareRepository = hardwareRepository;
    }

    @Override
    public List<HardwareDTO> getAllHardware() {
        return hardwareRepository.getAllHardware().stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<HardwareDTO> getHardwareByUUID(String uuid) {
        return hardwareRepository.getHardwareByUUID(uuid).stream().map(this::convertToDTO).toList();
    }

    private HardwareDTO convertToDTO(Hardware hardware) {
        return new HardwareDTO(hardware.getNaziv(), hardware.getCijena(), hardware.getTip().getNaziv(), hardware.getSifra());
    }
}
