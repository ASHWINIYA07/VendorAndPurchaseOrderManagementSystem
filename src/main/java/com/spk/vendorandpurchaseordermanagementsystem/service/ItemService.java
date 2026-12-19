package com.spk.vendorandpurchaseordermanagementsystem.service;

import com.spk.vendorandpurchaseordermanagementsystem.entity.Item;
import com.spk.vendorandpurchaseordermanagementsystem.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    public Item createItem(Item item) {
        return itemRepository.save(item);
    }

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }

    public Item getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
    }

    public Item updateItem(Long id, Item item) {
        Item existing = getItemById(id);
        existing.setItemName(item.getItemName());
        existing.setDescription(item.getDescription());
        existing.setUnitPrice(item.getUnitPrice());
        existing.setStockQty(item.getStockQty());
        return itemRepository.save(existing);
    }
}