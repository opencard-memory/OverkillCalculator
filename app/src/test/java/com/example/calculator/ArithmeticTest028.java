package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest028 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2200"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-2199").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2199"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2198"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-6594").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-8788"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-2197").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2196"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-2191").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2195"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2194"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-15358").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-17544"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-2193").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2192"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-2183").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2191"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2190"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-24090").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-26268"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-2189").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2188"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-2175").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2187"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2186"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-32790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-34960"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-2185").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2184"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-2167").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2183"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2182"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-41458").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-43620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-2181").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2180"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-2159").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2179"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2178"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-50094").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-52248"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-2177").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2176"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-2151").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2175"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2174"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-58698").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-60844"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-2173").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2172"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-2143").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2171"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2170"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-67270").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-69408"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-2169").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2168"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-2135").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2167"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2166"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-75810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-77940"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-2165").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2164"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-2127").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2163"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2162"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-84318").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-86440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-2161").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2160"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-2119").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2159"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2158"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-92794").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-94908"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-2157").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2156"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-2111").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2155"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2154"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-101238").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-103344"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-2153").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2152"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-2103").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2151"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2150"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-109650").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-111748"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-2149").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2148"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-2095").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2147"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2146"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-118030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-120120"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-2145").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2144"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-2087").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2143"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2142"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-126378").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-128460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-2141").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2140"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-2079").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2139"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2138"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-134694").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-136768"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-2137").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2136"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-2071").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2135"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2134"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-142978").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-145044"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-2133").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2132"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-2063").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2131"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2130"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-151230").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-153288"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-2129").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2128"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-2055").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2127"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2126"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-159450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-161500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-2125").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2124"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-2047").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2123"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2122"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-167638").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-169680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-2121").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2120"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-2039").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2119"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2118"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-175794").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-177828"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-2117").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2116"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-2031").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2115"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2114"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-183918").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-185944"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-2113").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2112"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-2023").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2111"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2110"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-192010").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-194028"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-2109").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2108"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-2015").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2107"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2106"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-200070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-202080"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-2105").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2104"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-2007").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2103"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2102"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-208098").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-210100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-2101").compareTo(actual));
 }
}
