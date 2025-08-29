package com.teste.unitario.junit.enus;

public enum StatusEmprestimos {

    ANDAMENTO("andamento"),
    ENCERRADA("encerrada"),
    ATRASO("atraso");

    private String status;

    StatusEmprestimos(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
