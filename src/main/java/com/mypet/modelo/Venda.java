package com.mypet.modelo;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Venda implements Serializable {
    
    private static final long serialVersionUID   = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String loja;
    private String valorTotal;
    private String valorItem;
    private String dataCompra;
    private String status;
    
    @Deprecated
    public Venda() {
    }

    public Venda(String loja, String valorTotal, String valorItem, String dataCompra, String status) {
        this.loja = loja;
        this.valorTotal = valorTotal;
        this.valorItem = valorItem;
        this.dataCompra = dataCompra;
        this.status = status;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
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

    @Override
    public String toString() {
        return "Venda [Id=" + Id + ", loja=" + loja + ", valorTotal=" + valorTotal + ", valorItem=" + valorItem
                + ", dataCompra=" + dataCompra + ", status=" + status + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((Id == null) ? 0 : Id.hashCode());
        result = prime * result + ((loja == null) ? 0 : loja.hashCode());
        result = prime * result + ((valorTotal == null) ? 0 : valorTotal.hashCode());
        result = prime * result + ((valorItem == null) ? 0 : valorItem.hashCode());
        result = prime * result + ((dataCompra == null) ? 0 : dataCompra.hashCode());
        result = prime * result + ((status == null) ? 0 : status.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Venda other = (Venda) obj;
        if (Id == null) {
            if (other.Id != null)
                return false;
        } else if (!Id.equals(other.Id))
            return false;
        if (loja == null) {
            if (other.loja != null)
                return false;
        } else if (!loja.equals(other.loja))
            return false;
        if (valorTotal == null) {
            if (other.valorTotal != null)
                return false;
        } else if (!valorTotal.equals(other.valorTotal))
            return false;
        if (valorItem == null) {
            if (other.valorItem != null)
                return false;
        } else if (!valorItem.equals(other.valorItem))
            return false;
        if (dataCompra == null) {
            if (other.dataCompra != null)
                return false;
        } else if (!dataCompra.equals(other.dataCompra))
            return false;
        if (status == null) {
            if (other.status != null)
                return false;
        } else if (!status.equals(other.status))
            return false;
        return true;
    }

   


    
}
