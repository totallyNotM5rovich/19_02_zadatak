package hr.java.spring.boot.Example.repository;

import hr.java.spring.boot.Example.domain.Hardware;
import hr.java.spring.boot.Example.domain.Tip;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class MockHardwareRepository implements HardwareRepository {
    private static List<Hardware> hardwareList;

    static {
        hardwareList = new ArrayList<>();

        hardwareList.add(new Hardware("AMD Ryzen 9 7900X", UUID.randomUUID().toString(), Tip.CPU, new BigDecimal("389.99"), 8));
        hardwareList.add(new Hardware("ASUS Prime X870-P", UUID.randomUUID().toString(), Tip.MBO, new BigDecimal("289.99"), 3));
        hardwareList.add(new Hardware("GIGABYTE AMD Radeon RX 9070 XT GAMING OC", UUID.randomUUID().toString(), Tip.GPU, new BigDecimal("929.99"), 2));
    }

    @Override
    public List<Hardware> getAllHardware() {
        return hardwareList;
    }

    @Override
    public List<Hardware> getHardwareByUUID(String uuid) {
        return hardwareList.stream().filter(hardware -> hardware.getSifra().toLowerCase().equals(uuid.toLowerCase())).collect(Collectors.toList());
    }
}
