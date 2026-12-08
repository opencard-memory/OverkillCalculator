package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest034 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1600"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-1599").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1599"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1598"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-4794").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-6388"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-1597").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1596"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-1591").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1595"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1594"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-11158").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-12744"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-1593").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1592"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-1583").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1591"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1590"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-17490").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-19068"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-1589").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1588"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-1575").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1587"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1586"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-23790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-25360"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-1585").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1584"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-1567").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1583"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1582"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-30058").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-31620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-1581").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1580"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-1559").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1579"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1578"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-36294").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-37848"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-1577").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1576"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-1551").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1575"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1574"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-42498").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-44044"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-1573").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1572"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-1543").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1571"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1570"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-48670").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-50208"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-1569").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1568"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-1535").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1567"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1566"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-54810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-56340"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-1565").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1564"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-1527").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1563"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1562"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-60918").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-62440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-1561").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1560"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-1519").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1559"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1558"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-66994").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-68508"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-1557").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1556"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-1511").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1555"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1554"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-73038").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-74544"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-1553").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1552"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-1503").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1551"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1550"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-79050").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-80548"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-1549").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1548"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-1495").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1547"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1546"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-85030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-86520"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-1545").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1544"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-1487").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1543"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1542"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-90978").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-92460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-1541").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1540"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-1479").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1539"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1538"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-96894").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-98368"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-1537").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1536"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-1471").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1535"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1534"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-102778").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-104244"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-1533").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1532"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-1463").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1531"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1530"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-108630").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-110088"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-1529").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1528"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-1455").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1527"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1526"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-114450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-115900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-1525").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1524"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-1447").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1523"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1522"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-120238").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-121680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-1521").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1520"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-1439").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1519"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1518"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-125994").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-127428"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-1517").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1516"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-1431").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1515"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1514"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-131718").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-133144"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-1513").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1512"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-1423").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1511"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1510"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-137410").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-138828"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-1509").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1508"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-1415").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1507"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1506"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-143070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-144480"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-1505").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1504"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-1407").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1503"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-1601").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1502"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-148698").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-150100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-1501").compareTo(actual));
 }
}
