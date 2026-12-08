package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest067 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1700"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("1701").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1701"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1702"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("5106").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("6812"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("1703").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1704"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("1709").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1705"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1706"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("11942").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("13656"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("1707").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1708"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("1717").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1709"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1710"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("18810").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("20532"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("1711").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1712"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("1725").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1713"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1714"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("25710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("27440"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("1715").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1716"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("1733").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1717"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1718"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("32642").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("34380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("1719").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1720"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("1741").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1721"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1722"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("39606").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("41352"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("1723").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1724"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("1749").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1725"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1726"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("46602").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("48356"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("1727").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1728"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("1757").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1729"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1730"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("53630").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("55392"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("1731").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1732"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("1765").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1733"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1734"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("60690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("62460"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("1735").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1736"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("1773").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1737"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1738"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("67782").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("69560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("1739").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1740"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("1781").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1741"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1742"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("74906").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("76692"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("1743").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1744"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("1789").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1745"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1746"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("82062").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("83856"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("1747").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1748"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("1797").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1749"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1750"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("89250").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("91052"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("1751").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1752"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("1805").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1753"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1754"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("96470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("98280"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("1755").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1756"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("1813").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1757"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1758"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("103722").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("105540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("1759").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1760"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("1821").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1761"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1762"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("111006").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("112832"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("1763").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1764"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("1829").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1765"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1766"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("118322").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("120156"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("1767").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1768"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("1837").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1769"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1770"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("125670").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("127512"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("1771").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1772"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("1845").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1773"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1774"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("133050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("134900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("1775").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1776"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("1853").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1777"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1778"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("140462").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("142320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("1779").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1780"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("1861").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1781"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1782"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("147906").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("149772"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("1783").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1784"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("1869").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1785"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1786"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("155382").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("157256"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("1787").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1788"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("1877").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1789"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1790"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("162890").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("164772"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("1791").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1792"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("1885").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1793"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1794"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("170430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("172320"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("1795").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1796"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("1893").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1797"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("1699").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1798"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("178002").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("179900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
}
