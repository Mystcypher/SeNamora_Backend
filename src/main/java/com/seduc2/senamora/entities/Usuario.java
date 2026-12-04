package com.seduc2.senamora.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Usuario {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "O nome é obrigatório")
    private String nome;
    @NotNull(message = "A data de nascimento é obrigatória")
    private LocalDate dataNascimento;
    @NotNull(message = "O gênero é obrigatório")
    @Enumerated(EnumType.STRING)
    private Genero genero;
    private String sexualidade;
    private String pronome;
    @NotBlank(message = "O e-mail institucional SENAI é obrigatório")
    private String emailSenai;
    @NotBlank(message = "O campus SENAI é obrigatório")
    private String campusSenai;
    private String cursoCargo;
    private String bio;
    private String fotoPrincipal;
    private String hobbies;
    @NotNull(message = "O gênero de interesse é obrigatório")
    @Enumerated(EnumType.STRING)
    private GeneroInteresse generoInteresse;
    private boolean mostrarPerfil = true;
    private boolean focoCampusSenai = true;
    private boolean modoIncognito = false;
    private String raMatricula;
    private String validadeVinculo;
    private boolean notifNovosMatches = true;
    private boolean notifNovasMensagens = true;
    private boolean notifCurtidasRecebidas = true;
    private boolean notifSuperLikes = true;
    private boolean notifEventosCampus = true;
    private boolean notifNovidadesGold = false;
    private boolean notifPushCelular = true;
    private boolean notifResumoEmail = false;
    private boolean mostrarGenero = true;
    private boolean mostrarOrientacao = true;
    private boolean mostrarPronomes = true;

    public Usuario() {}

    public Usuario(String nome, LocalDate dataNascimento, Genero genero, String sexualidade, String pronome, String emailSenai, String campusSenai, String cursoCargo, String bio, String fotoPrincipal, String hobbies, GeneroInteresse generoInteresse, boolean mostrarPerfil, boolean focoCampusSenai, boolean modoIncognito, String raMatricula, String validadeVinculo, boolean notifNovosMatches, boolean notifNovasMensagens, boolean notifCurtidasRecebidas, boolean notifSuperLikes, boolean notifEventosCampus, boolean notifNovidadesGold, boolean notifPushCelular, boolean notifResumoEmail, boolean mostrarGenero, boolean mostrarOrientacao, boolean mostrarPronomes) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.genero = genero;
        this.sexualidade = sexualidade;
        this.pronome = pronome;
        this.emailSenai = emailSenai;
        this.campusSenai = campusSenai;
        this.cursoCargo = cursoCargo;
        this.bio = bio;
        this.fotoPrincipal = fotoPrincipal;
        this.hobbies = hobbies;
        this.generoInteresse = generoInteresse;
        this.mostrarPerfil = mostrarPerfil;
        this.focoCampusSenai = focoCampusSenai;
        this.modoIncognito = modoIncognito;
        this.raMatricula = raMatricula;
        this.validadeVinculo = validadeVinculo;
        this.notifNovosMatches = notifNovosMatches;
        this.notifNovasMensagens = notifNovasMensagens;
        this.notifCurtidasRecebidas = notifCurtidasRecebidas;
        this.notifSuperLikes = notifSuperLikes;
        this.notifEventosCampus = notifEventosCampus;
        this.notifNovidadesGold = notifNovidadesGold;
        this.notifPushCelular = notifPushCelular;
        this.notifResumoEmail = notifResumoEmail;
        this.mostrarGenero = mostrarGenero;
        this.mostrarOrientacao = mostrarOrientacao;
        this.mostrarPronomes = mostrarPronomes;
    }

    public Usuario(Long id, String nome, LocalDate dataNascimento, Genero genero, String sexualidade, String pronome, String emailSenai, String campusSenai, String cursoCargo, String bio, String fotoPrincipal, String hobbies, GeneroInteresse generoInteresse, boolean mostrarPerfil, boolean focoCampusSenai, boolean modoIncognito, String raMatricula, String validadeVinculo, boolean notifNovosMatches, boolean notifNovasMensagens, boolean notifCurtidasRecebidas, boolean notifSuperLikes, boolean notifEventosCampus, boolean notifNovidadesGold, boolean notifPushCelular, boolean notifResumoEmail, boolean mostrarGenero, boolean mostrarOrientacao, boolean mostrarPronomes) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.genero = genero;
        this.sexualidade = sexualidade;
        this.pronome = pronome;
        this.emailSenai = emailSenai;
        this.campusSenai = campusSenai;
        this.cursoCargo = cursoCargo;
        this.bio = bio;
        this.fotoPrincipal = fotoPrincipal;
        this.hobbies = hobbies;
        this.generoInteresse = generoInteresse;
        this.mostrarPerfil = mostrarPerfil;
        this.focoCampusSenai = focoCampusSenai;
        this.modoIncognito = modoIncognito;
        this.raMatricula = raMatricula;
        this.validadeVinculo = validadeVinculo;
        this.notifNovosMatches = notifNovosMatches;
        this.notifNovasMensagens = notifNovasMensagens;
        this.notifCurtidasRecebidas = notifCurtidasRecebidas;
        this.notifSuperLikes = notifSuperLikes;
        this.notifEventosCampus = notifEventosCampus;
        this.notifNovidadesGold = notifNovidadesGold;
        this.notifPushCelular = notifPushCelular;
        this.notifResumoEmail = notifResumoEmail;
        this.mostrarGenero = mostrarGenero;
        this.mostrarOrientacao = mostrarOrientacao;
        this.mostrarPronomes = mostrarPronomes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public String getSexualidade() {
        return sexualidade;
    }

    public void setSexualidade(String sexualidade) {
        this.sexualidade = sexualidade;
    }

    public String getPronome() {
        return pronome;
    }

    public void setPronome(String pronome) {
        this.pronome = pronome;
    }

    public String getEmailSenai() {
        return emailSenai;
    }

    public void setEmailSenai(String emailSenai) {
        this.emailSenai = emailSenai;
    }

    public String getCampusSenai() {
        return campusSenai;
    }

    public void setCampusSenai(String campusSenai) {
        this.campusSenai = campusSenai;
    }

    public String getCursoCargo() {
        return cursoCargo;
    }

    public void setCursoCargo(String cursoCargo) {
        this.cursoCargo = cursoCargo;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getFotoPrincipal() {
        return fotoPrincipal;
    }

    public void setFotoPrincipal(String fotoPrincipal) {
        this.fotoPrincipal = fotoPrincipal;
    }

    public String getHobbies() {
        return hobbies;
    }

    public void setHobbies(String hobbies) {
        this.hobbies = hobbies;
    }

    public GeneroInteresse getGeneroInteresse() {
        return generoInteresse;
    }

    public void setGeneroInteresse(GeneroInteresse generoInteresse) {
        this.generoInteresse = generoInteresse;
    }

    public boolean isMostrarPerfil() {
        return mostrarPerfil;
    }

    public void setMostrarPerfil(boolean mostrarPerfil) {
        this.mostrarPerfil = mostrarPerfil;
    }

    public boolean isFocoCampusSenai() {
        return focoCampusSenai;
    }

    public void setFocoCampusSenai(boolean focoCampusSenai) {
        this.focoCampusSenai = focoCampusSenai;
    }

    public boolean isModoIncognito() {
        return modoIncognito;
    }

    public void setModoIncognito(boolean modoIncognito) {
        this.modoIncognito = modoIncognito;
    }

    public String getRaMatricula() {
        return raMatricula;
    }

    public void setRaMatricula(String raMatricula) {
        this.raMatricula = raMatricula;
    }

    public String getValidadeVinculo() {
        return validadeVinculo;
    }

    public void setValidadeVinculo(String validadeVinculo) {
        this.validadeVinculo = validadeVinculo;
    }

    public boolean isNotifNovosMatches() {
        return notifNovosMatches;
    }

    public void setNotifNovosMatches(boolean notifNovosMatches) {
        this.notifNovosMatches = notifNovosMatches;
    }

    public boolean isNotifNovasMensagens() {
        return notifNovasMensagens;
    }

    public void setNotifNovasMensagens(boolean notifNovasMensagens) {
        this.notifNovasMensagens = notifNovasMensagens;
    }

    public boolean isNotifCurtidasRecebidas() {
        return notifCurtidasRecebidas;
    }

    public void setNotifCurtidasRecebidas(boolean notifCurtidasRecebidas) {
        this.notifCurtidasRecebidas = notifCurtidasRecebidas;
    }

    public boolean isNotifSuperLikes() {
        return notifSuperLikes;
    }

    public void setNotifSuperLikes(boolean notifSuperLikes) {
        this.notifSuperLikes = notifSuperLikes;
    }

    public boolean isNotifEventosCampus() {
        return notifEventosCampus;
    }

    public void setNotifEventosCampus(boolean notifEventosCampus) {
        this.notifEventosCampus = notifEventosCampus;
    }

    public boolean isNotifNovidadesGold() {
        return notifNovidadesGold;
    }

    public void setNotifNovidadesGold(boolean notifNovidadesGold) {
        this.notifNovidadesGold = notifNovidadesGold;
    }

    public boolean isNotifPushCelular() {
        return notifPushCelular;
    }

    public void setNotifPushCelular(boolean notifPushCelular) {
        this.notifPushCelular = notifPushCelular;
    }

    public boolean isNotifResumoEmail() {
        return notifResumoEmail;
    }

    public void setNotifResumoEmail(boolean notifResumoEmail) {
        this.notifResumoEmail = notifResumoEmail;
    }

    public boolean isMostrarGenero() {
        return mostrarGenero;
    }

    public void setMostrarGenero(boolean mostrarGenero) {
        this.mostrarGenero = mostrarGenero;
    }

    public boolean isMostrarOrientacao() {
        return mostrarOrientacao;
    }

    public void setMostrarOrientacao(boolean mostrarOrientacao) {
        this.mostrarOrientacao = mostrarOrientacao;
    }

    public boolean isMostrarPronomes() {
        return mostrarPronomes;
    }

    public void setMostrarPronomes(boolean mostrarPronomes) {
        this.mostrarPronomes = mostrarPronomes;
    }
}
