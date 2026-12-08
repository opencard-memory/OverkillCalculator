package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest064 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1400"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("1401").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1401"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1402"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("4206").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("5612"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("1403").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1404"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("1409").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1405"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1406"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("9842").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("11256"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("1407").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1408"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("1417").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1409"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1410"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("15510").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("16932"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("1411").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1412"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("1425").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1413"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1414"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("21210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("22640"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("1415").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1416"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("1433").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1417"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1418"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("26942").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("28380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("1419").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1420"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("1441").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1421"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1422"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("32706").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("34152"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("1423").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1424"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("1449").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1425"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1426"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("38502").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("39956"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("1427").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1428"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("1457").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1429"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1430"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("44330").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("45792"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("1431").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1432"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("1465").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1433"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1434"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("50190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("51660"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("1435").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1436"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("1473").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1437"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1438"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("56082").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("57560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("1439").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1440"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("1481").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1441"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1442"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("62006").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("63492"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("1443").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1444"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("1489").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1445"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1446"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("67962").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("69456"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("1447").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1448"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("1497").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1449"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1450"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("73950").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("75452"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("1451").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1452"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("1505").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1453"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1454"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("79970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("81480"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("1455").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1456"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("1513").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1457"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1458"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("86022").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("87540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("1459").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1460"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("1521").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1461"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1462"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("92106").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("93632"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("1463").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1464"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("1529").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1465"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1466"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("98222").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("99756"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("1467").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1468"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("1537").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1469"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1470"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("104370").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("105912"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("1471").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1472"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("1545").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1473"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1474"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("110550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("112100"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("1475").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1476"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("1553").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1477"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1478"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("116762").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("118320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("1479").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1480"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("1561").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1481"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1482"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("123006").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("124572"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("1483").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1484"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("1569").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1485"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1486"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("129282").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("130856"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("1487").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1488"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("1577").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1489"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1490"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("135590").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("137172"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("1491").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1492"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("1585").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1493"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1494"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("141930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("143520"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("1495").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1496"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("1593").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1497"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("1399").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1498"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("148302").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("149900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("1499").compareTo(actual));
 }
}
