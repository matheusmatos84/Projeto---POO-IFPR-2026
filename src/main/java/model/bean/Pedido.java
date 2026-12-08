/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;

/**
 *
 * @author Aluno
 */
public class Pedido {
    // Atributos
    private int idPedido;
    private String nomeProduto;
    private String statusPedido;
    private String dataHoraRetirada;
    private String observacoes;
    private int quantidade;
    private double precoKG;
    private double valorTotal;
    private Usuario usuario; //Associação com a classe Usuario
    private Cliente cliente; //Associação com a classe Cliente
    
    // Getter e Setter
    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getStatusPedido() {
        return statusPedido;
    }

    public void setStatusPedido(String statusPedido) {
        this.statusPedido = statusPedido;
    }
    
    public String getDataHoraRetirada() {
        return dataHoraRetirada;
    }

    public void setDataHoraRetirada(String dataHoraRetirada) {
        this.dataHoraRetirada = dataHoraRetirada;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoKG() {
        return precoKG;
    }

    public void setPrecoKG(double precoKG) {
        this.precoKG = precoKG;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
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
