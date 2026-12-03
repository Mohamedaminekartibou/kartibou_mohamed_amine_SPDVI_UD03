/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package cat.paucasesnovescifp.ifc32a.componentes;

import java.util.EventListener;

/**
 *
 * @author Usuario
 */


public interface AlarmaListener extends EventListener {

    void alarmaActivada(AlarmaEvent evento);
}