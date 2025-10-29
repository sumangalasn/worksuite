package com.worksuite.entity;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity public class Invoice { @Id @GeneratedValue private Long id; private BigDecimal amount; @ManyToOne private Client client; public Long getId(){return id;} public void setId(Long id){this.id=id;} public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal a){this.amount=a;} public Client getClient(){return client;} public void setClient(Client c){this.client=c;} }
