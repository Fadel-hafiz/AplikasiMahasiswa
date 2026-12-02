/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Java;

import view.MahasiswaView;
import controller.MahasiswaController;

/**
 *
 * @author Fadel
 */
public class Main {
    public static void main(String[] args) {
        // 1. Instansiasi jendela GUI View
        MahasiswaView view = new MahasiswaView();

        // 2. Hubungkan View ke Controller (otak logika CRUD di RAM)
        new MahasiswaController(view);

        // 3. Tampilkan jendela GUI ke layar komputer
        view.tampilkan();
    };
};
