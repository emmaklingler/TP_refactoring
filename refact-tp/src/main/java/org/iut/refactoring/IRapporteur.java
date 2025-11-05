package org.iut.refactoring;

import java.util.List;

public interface IRapporteur {
    String getType();
    void generer(List<Employe> employes, String filtre);
}
