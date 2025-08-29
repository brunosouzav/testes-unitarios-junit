package com.teste.unitario.junit.enus;

public enum StatusBook {

    DISPONIVEL("disponivel"),
    INDISPONIVEL("indisponivel");

    private String status;

    StatusBook(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
