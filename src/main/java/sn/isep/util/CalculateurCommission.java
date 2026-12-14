
package sn.isep.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculateurCommission {

    public static BigDecimal calculer(BigDecimal montant, BigDecimal taux) {

        if (montant == null || taux == null
                || montant.compareTo(BigDecimal.ZERO) < 0
                || taux.compareTo(BigDecimal.ZERO) < 0
                || taux.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Valeurs invalides");
        }

        return montant.multiply(taux)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }
}
