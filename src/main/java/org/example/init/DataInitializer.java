package org.example.init;

import org.example.model.Item;
import org.example.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private ItemRepository itemRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Clear existing data
        itemRepository.deleteAll();
        
        // Add sample items
        itemRepository.save(new Item("Laptop", "High-performance laptop with 16GB RAM", 1299.99, 5));
        itemRepository.save(new Item("Mouse", "Wireless optical mouse", 29.99, 50));
        itemRepository.save(new Item("Keyboard", "Mechanical gaming keyboard", 99.99, 25));
        itemRepository.save(new Item("Monitor", "27-inch 4K monitor", 399.99, 10));
        itemRepository.save(new Item("Headphones", "Noise-cancelling headphones", 199.99, 15));
        itemRepository.save(new Item("USB Cable", "Type-C USB cable 2m", 12.99, 100));
        itemRepository.save(new Item("External SSD", "1TB external solid-state drive", 149.99, 8));
        itemRepository.save(new Item("Webcam", "1080p HD webcam", 59.99, 20));
        
        System.out.println("Sample items initialized successfully!");
    }
}

