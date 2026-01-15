//package hu.szamalk;
package test.java;

import idomok.FaIdom;
import idomok.Gomb;
import idomok.Hasab;
import org.example.FaIdomok;
import org.example.Main;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProgramTest {
    static FaIdomok program;
    @BeforeAll
    static void programIni(){
        Class<?> clazz = FaIdomok.class;
        String pkg = clazz.getPackageName();
        assertEquals("hu.szamalk", pkg, "a csomag 'hu.szamalk' legyen.");

        program = new FaIdomok();
        program.ujIdom(new Gomb(1));
        program.ujIdom(new Hasab(1,1,1));
    }

    @Test
    void testLista(){
        ArrayList<FaIdom> lista = program.getLista();
        Assertions.assertEquals(2, lista.size());

        lista.add(new Gomb(1));
        Assertions.assertEquals(3, program.getLista().size());
    }

    @Test
    void testSzamolasok(){
        Assertions.assertEquals(4.16, program.osszSuly(), 0.01);
        Assertions.assertEquals(3.36, program.gombokOsszSuly(), 0.01);

        Hasab hasab = new Hasab(1.0, 1.0, 1.0);
        Assertions.assertEquals(hasab.terfogat(), program.minV().terfogat());
        Gomb gomb = new Gomb(1.0);
        Assertions.assertEquals(gomb.terfogat(), program.maxV().terfogat());
    }
}
