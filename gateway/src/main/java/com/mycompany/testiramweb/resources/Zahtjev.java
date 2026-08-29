/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.testiramweb.resources;

import java.util.List;

/**
 *
 * @author student
 */
public class Zahtjev {
    
    private int idZ;
    private List<String> stringLista;
    private List<Integer> intLista;
    
    

    public Zahtjev() {
    }

    public Zahtjev(int idZ, List<String> stringLista, List<Integer> intLista) {
        this.idZ = idZ;
        this.stringLista = stringLista;
        this.intLista = intLista;
    }

   

    public int getIdZ() {
        return idZ;
    }

    public void setIdZ(int idZ) {
        this.idZ = idZ;
    }

    public List<Integer> getIntLista() {
        return intLista;
    }

    public void setIntLista(List<Integer> intLista) {
        this.intLista = intLista;
    }

    public List<String> getStringLista() {
        return stringLista;
    }

    public void setStringLista(List<String> stringLista) {
        this.stringLista = stringLista;
    }
    
    
    
    
}
