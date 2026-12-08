package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest030 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2000"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-1999").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1999"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1998"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-5994").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-7988"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-1997").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1996"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-1991").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1995"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1994"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-13958").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-15944"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-1993").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1992"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-1983").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1991"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1990"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-21890").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-23868"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-1989").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1988"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-1975").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1987"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1986"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-29790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-31760"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-1985").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1984"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-1967").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1983"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1982"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-37658").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-39620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-1981").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1980"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-1959").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1979"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1978"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-45494").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-47448"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-1977").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1976"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-1951").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1975"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1974"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-53298").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-55244"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-1973").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1972"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-1943").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1971"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1970"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-61070").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-63008"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-1969").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1968"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-1935").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1967"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1966"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-68810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-70740"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-1965").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1964"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-1927").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1963"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1962"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-76518").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-78440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-1961").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1960"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-1919").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1959"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1958"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-84194").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-86108"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-1957").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1956"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-1911").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1955"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1954"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-91838").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-93744"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-1953").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1952"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-1903").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1951"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1950"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-99450").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-101348"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-1949").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1948"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-1895").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1947"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1946"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-107030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-108920"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-1945").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1944"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-1887").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1943"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1942"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-114578").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-116460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-1941").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1940"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-1879").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1939"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1938"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-122094").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-123968"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-1937").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1936"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-1871").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1935"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1934"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-129578").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-131444"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-1933").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1932"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-1863").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1931"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1930"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-137030").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-138888"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-1929").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1928"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-1855").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1927"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1926"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-144450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-146300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-1925").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1924"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-1847").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1923"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1922"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-151838").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-153680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-1921").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1920"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-1839").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1919"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1918"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-159194").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-161028"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-1917").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1916"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-1831").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1915"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1914"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-166518").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-168344"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-1913").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1912"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-1823").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1911"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1910"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-173810").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-175628"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-1909").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1908"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-1815").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1907"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1906"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-181070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-182880"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-1905").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1904"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-1807").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1903"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1902"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-188298").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-190100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-1901").compareTo(actual));
 }
}
