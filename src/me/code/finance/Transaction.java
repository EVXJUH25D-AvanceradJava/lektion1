package me.code.finance;

import java.util.Date;

// Modeller (data som sparas i repository) brukar ansvara för själva datan bara, individuellt
public class Transaction {
    private double amount;
    private Date date;
    private String comment;
}
