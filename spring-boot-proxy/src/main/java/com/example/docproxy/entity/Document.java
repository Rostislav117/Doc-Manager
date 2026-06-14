package com.example.docproxy.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "documentmanagement_document") // lsFusion обычно именует таблицы как модуль_класс в нижнем регистре
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long key0; // Стандартное первичного ключа имя в lsFusion

    @Column(name = "number_document")
    private String number;

    @Column(name = "date_document")
    private LocalDate date;

    @Column(name = "note_document")
    private String note;

    // Геттеры и сеттеры
    public Long getKey0() { return key0; }
    public void setKey0(Long key0) { this.key0 = key0; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}