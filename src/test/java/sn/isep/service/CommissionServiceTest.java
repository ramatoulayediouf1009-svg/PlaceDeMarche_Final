package sn.isep.service;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
class CommissionServiceTest {
 @Test void calculeCommissionAvecDeuxDecimales(){
  var s=new CommissionService();
  assertEquals(new BigDecimal("20000.00"),s.calculer(new BigDecimal("100000"),2,new BigDecimal("0.10")));
  assertEquals(new BigDecimal("180000.00"),s.netVendeur(new BigDecimal("200000"),new BigDecimal("20000")));
 }
}
