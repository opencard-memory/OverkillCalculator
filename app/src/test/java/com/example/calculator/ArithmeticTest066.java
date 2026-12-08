package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest066 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1600"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("1601").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1601"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1602"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("4806").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("6412"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("1603").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1604"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("1609").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1605"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1606"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("11242").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("12856"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("1607").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1608"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("1617").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1609"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1610"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("17710").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("19332"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("1611").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1612"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("1625").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1613"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1614"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("24210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("25840"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("1615").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1616"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("1633").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1617"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1618"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("30742").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("32380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("1619").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1620"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("1641").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1621"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1622"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("37306").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("38952"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("1623").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1624"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("1649").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1625"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1626"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("43902").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("45556"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("1627").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1628"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("1657").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1629"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1630"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("50530").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("52192"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("1631").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1632"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("1665").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1633"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1634"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("57190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("58860"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("1635").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1636"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("1673").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1637"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1638"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("63882").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("65560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("1639").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1640"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("1681").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1641"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1642"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("70606").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("72292"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("1643").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1644"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("1689").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1645"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1646"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("77362").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("79056"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("1647").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1648"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("1697").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1649"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1650"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("84150").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("85852"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("1651").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1652"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("1705").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1653"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1654"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("90970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("92680"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("1655").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1656"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("1713").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1657"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1658"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("97822").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("99540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("1659").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1660"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("1721").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1661"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1662"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("104706").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("106432"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("1663").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1664"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("1729").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1665"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1666"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("111622").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("113356"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("1667").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1668"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("1737").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1669"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1670"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("118570").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("120312"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("1671").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1672"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("1745").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1673"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1674"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("125550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("127300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("1675").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1676"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("1753").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1677"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1678"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("132562").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("134320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("1679").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1680"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("1761").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1681"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1682"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("139606").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("141372"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("1683").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1684"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("1769").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1685"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1686"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("146682").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("148456"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("1687").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1688"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("1777").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1689"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1690"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("153790").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("155572"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("1691").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1692"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("1785").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1693"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1694"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("160930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("162720"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("1695").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1696"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("1793").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1697"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("1599").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1698"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("168102").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("169900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
}
