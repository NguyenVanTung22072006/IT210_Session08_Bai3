package com.example.it210_session08_bai3.dto;

import com.example.it210_session08_bai3.validation.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;

public class WithdrawRequestDto {

    @NotNull(message = "Không được để trống số tiền")
    @MultipleOfTenThousand
    private Long withdrawAmount;
    public Long getWithdrawAmount() {
        return withdrawAmount;
    }
    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}