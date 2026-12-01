/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;

import java.time.LocalDateTime;

/**
 *
 * @author Aluno
 */
public class Pedido {
    // Atributos
    private int idPedido;
    private String statusPedido;
    private String dataHoraRetirada;
    private String observacoes;
    private Usuario usuario; //Associação com a classe Usuario
    private Cliente cliente; //Associação com a classe Cliente
    
    // Getter e Setter
    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getStatusPedido() {
        return statusPedido;
    }

    public void setStatusPedido(String statusPedido) {
        this.statusPedido = statusPedido;
    }
    
    public String getDataHoraRetirada() {
        return statusPedido;
    }

    public void setDataHoraRetirada(String dataHoraRetirada) {
        this.statusPedido = statusPedido;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
    // Getter e Setter do atributo da associação
    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
}
