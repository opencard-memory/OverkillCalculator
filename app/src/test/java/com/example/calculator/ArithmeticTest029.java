package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest029 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2100"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-2099").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2099"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2098"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-6294").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-8388"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-2097").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2096"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-2091").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2095"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2094"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-14658").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-16744"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-2093").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2092"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-2083").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2091"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2090"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-22990").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-25068"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-2089").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2088"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-2075").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2087"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2086"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-31290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-33360"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-2085").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2084"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-2067").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2083"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2082"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-39558").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-41620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-2081").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2080"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-2059").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2079"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2078"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-47794").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-49848"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-2077").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2076"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-2051").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2075"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2074"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-55998").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-58044"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-2073").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2072"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-2043").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2071"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2070"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-64170").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-66208"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-2069").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2068"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-2035").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2067"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2066"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-72310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-74340"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-2065").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2064"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-2027").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2063"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2062"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-80418").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-82440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-2061").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2060"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-2019").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2059"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2058"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-88494").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-90508"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-2057").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2056"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-2011").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2055"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2054"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-96538").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-98544"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-2053").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2052"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-2003").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2051"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2050"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-104550").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-106548"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-2049").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2048"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-1995").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2047"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2046"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-112530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-114520"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-2045").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2044"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-1987").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2043"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2042"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-120478").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-122460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-2041").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2040"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-1979").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2039"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2038"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-128394").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-130368"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-2037").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2036"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-1971").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2035"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2034"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-136278").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-138244"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-2033").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2032"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-1963").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2031"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2030"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-144130").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-146088"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-2029").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2028"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-1955").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2027"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2026"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-151950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-153900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-2025").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2024"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-1947").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2023"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2022"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-159738").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-161680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-2021").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2020"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-1939").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2019"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2018"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-167494").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-169428"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-2017").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2016"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-1931").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2015"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2014"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-175218").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-177144"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-2013").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2012"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-1923").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2011"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2010"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-182910").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-184828"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-2009").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2008"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-1915").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2007"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2006"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-190570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-192480"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-2005").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2004"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-1907").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2003"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2002"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-198198").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-200100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-2001").compareTo(actual));
 }
}
