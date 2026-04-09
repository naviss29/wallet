package com.devya.wallet.controller;

import com.devya.wallet.model.Wallet;
import com.devya.wallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @GetMapping
    public List<Wallet> getAll() {
        return walletService.findAll();
    }

    @GetMapping("/{id}")
    public Wallet getById(@PathVariable UUID id) {
        return walletService.findById(id);
    }

    @PostMapping
    public Wallet create(@RequestBody Wallet entity) {
        return walletService.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        walletService.delete(id);
    }

}