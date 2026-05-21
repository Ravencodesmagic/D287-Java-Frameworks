package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

            if (partRepository.count() == 0 && productRepository.count() == 0) {

            InhousePart graphicsCard = new InhousePart();
            graphicsCard.setName("Graphics Card");
            graphicsCard.setPrice(399.99);
            graphicsCard.setInv(10);
            graphicsCard.setMinInv(2);
            graphicsCard.setMaxInv(20);
            graphicsCard.setPartId(1001);
            partRepository.save(graphicsCard);

            InhousePart motherboard = new InhousePart();
            motherboard.setName("Motherboard");
            motherboard.setPrice(149.99);
            motherboard.setInv(12);
            motherboard.setMinInv(2);
            motherboard.setMaxInv(25);
            motherboard.setPartId(1002);
            partRepository.save(motherboard);

            InhousePart ramKit = new InhousePart();
            ramKit.setName("RAM Kit");
            ramKit.setPrice(89.99);
            ramKit.setInv(15);
            ramKit.setMinInv(3);
            ramKit.setMaxInv(30);
            ramKit.setPartId(1003);
            partRepository.save(ramKit);

            OutsourcedPart powerSupply = new OutsourcedPart();
            powerSupply.setName("Power Supply");
            powerSupply.setPrice(79.99);
            powerSupply.setInv(14);
            powerSupply.setMinInv(2);
            powerSupply.setMaxInv(25);
            powerSupply.setCompanyName("VoltSource Components");
            partRepository.save(powerSupply);

            OutsourcedPart cpuCooler = new OutsourcedPart();
            cpuCooler.setName("CPU Cooler");
            cpuCooler.setPrice(59.99);
            cpuCooler.setInv(18);
            cpuCooler.setMinInv(3);
            cpuCooler.setMaxInv(30);
            cpuCooler.setCompanyName("FrostTech Supply");
            partRepository.save(cpuCooler);

            Product gamingPc = new Product("Gaming PC", 1299.99, 5);
            productRepository.save(gamingPc);

            Product streamingPc = new Product("Streaming PC", 1099.99, 4);
            productRepository.save(streamingPc);

            Product workstationPc = new Product("Workstation PC", 1499.99, 3);
            productRepository.save(workstationPc);

            Product creatorPc = new Product("Creator PC", 1399.99, 2);
            productRepository.save(creatorPc);

            Product budgetPc = new Product("Budget PC", 799.99, 6);
            productRepository.save(budgetPc);

            System.out.println("Sample inventory added.");
        }

        List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for (OutsourcedPart part : outsourcedParts) {
            System.out.println(part.getName() + " " + part.getCompanyName());
        }

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products: " + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts: " + partRepository.count());
        System.out.println(partRepository.findAll());
        
    }
}
