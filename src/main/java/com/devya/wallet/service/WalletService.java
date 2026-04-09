package com.devya.wallet.service;

import com.devya.wallet.model.User;
import com.devya.wallet.model.Wallet;
import com.devya.wallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WalletService {

private final WalletRepository walletRepository;

public List<Wallet> findAll() {
    return walletRepository.findAll();
}

public Wallet findById(UUID id) {
    return walletRepository.findById(id).orElseThrow();
}

public Wallet save(Wallet entity) {
    return walletRepository.save(entity);
}

public void delete(UUID id) {
    walletRepository.deleteById(id);
}


//on créer le wallet pour le user en l'initialisant à 0
public Wallet createWalletToUser(User user){
      Wallet wallet = Wallet.builder()
            .user(user)
            .balance(BigDecimal.ZERO)
            .build();
      return walletRepository.save(wallet);
}

//On récupère le wallet du User ou on sort en échec
public Wallet getWalletByUser(User user) {
    return walletRepository.findByUSer(user)
            .orElseThrow();
}

}