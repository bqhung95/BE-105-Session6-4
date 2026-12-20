package com.example.transactionservice.service;

import com.example.transactionservice.client.AccountClient;
import com.example.transactionservice.dto.AccountResponse;
import com.example.transactionservice.dto.TransferRequest;
import com.example.transactionservice.dto.TransferResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TransactionService {

    private static final Logger log = LoggerFactory.getLogger(TransactionService.class);

    private final AccountClient accountClient;

    public TransactionService(AccountClient accountClient) {
        this.accountClient = accountClient;
    }

    public TransferResponse transfer(TransferRequest request) {
        log.info("[TransactionService] Bắt đầu xử lý chuyển tiền: source={}, target={}, amount={}",
                request.getSourceAccountId(), request.getTargetAccountId(), request.getAmount());

        // Bước 1: Kiểm tra tài khoản nguồn tồn tại qua account-service
        AccountResponse sourceAccount = accountClient.getAccountById(request.getSourceAccountId());
        if (sourceAccount == null) {
            log.warn("[TransactionService] Tài khoản nguồn id={} không tồn tại",
                    request.getSourceAccountId());
            return new TransferResponse(
                    "FAILED",
                    "Tài khoản nguồn không tồn tại",
                    request.getSourceAccountId(),
                    request.getTargetAccountId(),
                    request.getAmount()
            );
        }
        log.info("[TransactionService] Tài khoản nguồn hợp lệ: number={}, balance={}",
                sourceAccount.getAccountNumber(), sourceAccount.getBalance());

        // Bước 2: Kiểm tra tài khoản đích tồn tại
        AccountResponse targetAccount = accountClient.getAccountById(request.getTargetAccountId());
        if (targetAccount == null) {
            log.warn("[TransactionService] Tài khoản đích id={} không tồn tại",
                    request.getTargetAccountId());
            return new TransferResponse(
                    "FAILED",
                    "Tài khoản đích không tồn tại",
                    request.getSourceAccountId(),
                    request.getTargetAccountId(),
                    request.getAmount()
            );
        }

        // Bước 3: Kiểm tra số dư
        if (sourceAccount.getBalance().compareTo(request.getAmount()) < 0) {
            log.warn("[TransactionService] Số dư không đủ. Balance={}, amount={}",
                    sourceAccount.getBalance(), request.getAmount());
            return new TransferResponse(
                    "FAILED",
                    "Số dư không đủ để thực hiện chuyển tiền",
                    request.getSourceAccountId(),
                    request.getTargetAccountId(),
                    request.getAmount()
            );
        }

        // Bước 4: (Trong phạm vi Bài 4) Xác nhận logic kiểm tra thành công
        // Việc trừ/cộng số dư thực sự sẽ được triển khai ở Bài 5 (transaction persistence)
        log.info("[TransactionService] Chuyển tiền hợp lệ (chưa trừ tiền thật ở bài này)");
        return new TransferResponse(
                "SUCCESS",
                "Chuyển tiền hợp lệ. Kiểm tra tài khoản nguồn/đích thành công.",
                request.getSourceAccountId(),
                request.getTargetAccountId(),
                request.getAmount()
        );
    }
}