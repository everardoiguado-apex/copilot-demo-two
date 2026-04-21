package org.example;

import org.example.model.Item;
import org.example.repository.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ItemControllerTests {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ItemRepository itemRepository;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @BeforeEach
    public void setup() {
        itemRepository.deleteAll();
    }
    
    @Test
    public void testGetAllItems() throws Exception {
        Item item1 = new Item("Laptop", "High-performance laptop", 1299.99, 5);
        Item item2 = new Item("Mouse", "Wireless mouse", 29.99, 50);
        itemRepository.save(item1);
        itemRepository.save(item2);
        
        mockMvc.perform(get("/api/items")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }
    
    @Test
    public void testCreateItem() throws Exception {
        Item newItem = new Item("Keyboard", "Mechanical keyboard", 99.99, 20);
        
        mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newItem)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name", is("Keyboard")))
                .andExpect(jsonPath("$.price", is(99.99)));
    }
    
    @Test
    public void testGetItemById() throws Exception {
        Item item = new Item("Monitor", "4K monitor", 399.99, 10);
        Item savedItem = itemRepository.save(item);
        
        mockMvc.perform(get("/api/items/{id}", savedItem.getId())
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Monitor")))
                .andExpect(jsonPath("$.price", is(399.99)));
    }
    
    @Test
    public void testUpdateItem() throws Exception {
        Item item = new Item("Headphones", "Original headphones", 199.99, 15);
        Item savedItem = itemRepository.save(item);
        
        Item updatedItem = new Item("Premium Headphones", "Updated description", 249.99, 10);
        
        mockMvc.perform(put("/api/items/{id}", savedItem.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedItem)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Premium Headphones")))
                .andExpect(jsonPath("$.price", is(249.99)));
    }
    
    @Test
    public void testDeleteItem() throws Exception {
        Item item = new Item("USB Cable", "Type-C cable", 12.99, 100);
        Item savedItem = itemRepository.save(item);
        
        mockMvc.perform(delete("/api/items/{id}", savedItem.getId()))
                .andExpect(status().isNoContent());
    }
    
    @Test
    public void testSearchByName() throws Exception {
        itemRepository.save(new Item("Laptop", "High-performance laptop", 1299.99, 5));
        itemRepository.save(new Item("Laptop Bag", "Protective laptop bag", 49.99, 20));
        itemRepository.save(new Item("Mouse", "Wireless mouse", 29.99, 50));
        
        mockMvc.perform(get("/api/items/search?name=Laptop")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }
}

