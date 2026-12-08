package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest068 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1800"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("1801").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1801"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1802"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("5406").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("7212"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("1803").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1804"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("1809").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1805"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1806"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("12642").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("14456"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("1807").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1808"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("1817").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1809"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1810"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("19910").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("21732"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("1811").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1812"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("1825").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1813"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1814"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("27210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("29040"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("1815").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1816"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("1833").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1817"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1818"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("34542").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("36380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("1819").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1820"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("1841").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1821"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1822"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("41906").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("43752"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("1823").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1824"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("1849").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1825"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1826"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("49302").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("51156"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("1827").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1828"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("1857").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1829"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1830"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("56730").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("58592"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("1831").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1832"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("1865").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1833"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1834"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("64190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("66060"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("1835").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1836"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("1873").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1837"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1838"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("71682").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("73560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("1839").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1840"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("1881").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1841"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1842"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("79206").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("81092"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("1843").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1844"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("1889").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1845"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1846"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("86762").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("88656"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("1847").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1848"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("1897").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1849"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1850"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("94350").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("96252"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("1851").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1852"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("1905").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1853"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1854"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("101970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("103880"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("1855").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1856"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("1913").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1857"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1858"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("109622").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("111540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("1859").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1860"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("1921").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1861"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1862"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("117306").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("119232"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("1863").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1864"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("1929").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1865"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1866"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("125022").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("126956"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("1867").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1868"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("1937").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1869"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1870"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("132770").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("134712"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("1871").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1872"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("1945").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1873"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1874"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("140550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("142500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("1875").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1876"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("1953").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1877"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1878"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("148362").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("150320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("1879").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1880"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("1961").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1881"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1882"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("156206").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("158172"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("1883").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1884"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("1969").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1885"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1886"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("164082").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("166056"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("1887").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1888"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("1977").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1889"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1890"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("171990").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("173972"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("1891").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1892"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("1985").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1893"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1894"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("179930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("181920"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("1895").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1896"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("1993").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1897"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("1799").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1898"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("187902").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("189900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("1899").compareTo(actual));
 }
}
