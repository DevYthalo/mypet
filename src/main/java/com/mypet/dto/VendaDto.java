package com.mypet.dto;

import com.mypet.modelo.Venda;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;



public class VendaDto {

    @NotBlank(message = "A loja não pode estar em branco.")
    @Size(max = 100, message = "A loja deve ter no máximo 100 caracteres.")
    private String loja;

    @NotBlank(message = "O valor total não pode estar em branco.")
    @Size(max = 20, message = "O valor total deve ter no máximo 20 caracteres.")
    private String valorTotal;

    @NotBlank(message = "O valor do item não pode estar em branco.")
    @Size(max = 20, message = "O valor do item deve ter no máximo 20 caracteres.")
    private String valorItem;

    @NotBlank(message = "A data da compra não pode estar em branco.")
    @Size(max = 20, message = "A data da compra deve ter no máximo 20 caracteres.")
    private String dataCompra;

    @NotBlank(message = "O status não pode estar em branco.")
    @Size(max = 50, message = "O status deve ter no máximo 50 caracteres.")
    private String status;

    @Deprecated
    public VendaDto() {
    }

    public VendaDto(String loja, String valorTotal, String valorItem, String dataCompra, String status) {
        this.loja = loja;
        this.valorTotal = valorTotal;
        this.valorItem = valorItem;
        this.dataCompra = dataCompra;
        this.status = status;
    }

    public String getLoja() {
        return loja;
    }

    public void setLoja(String loja) {
        this.loja = loja;
    }

    public String getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(String valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getValorItem() {
        return valorItem;
    }

    public void setValorItem(String valorItem) {
        this.valorItem = valorItem;
    }

    public String getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(String dataCompra) {
        this.dataCompra = dataCompra;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Venda novoVenda() {
        return new Venda(loja, valorItem, valorTotal, dataCompra, status);
    }
}
