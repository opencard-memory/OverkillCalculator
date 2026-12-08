package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest027 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2300"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-2299").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2299"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2298"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-6894").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9188"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-2297").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2296"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-2291").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2295"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2294"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-16058").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-18344"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-2293").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2292"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-2283").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2291"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2290"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-25190").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-27468"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-2289").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2288"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-2275").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2287"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2286"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-34290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-36560"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-2285").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2284"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-2267").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2283"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2282"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-43358").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-45620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-2281").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2280"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-2259").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2279"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2278"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-52394").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-54648"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-2277").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2276"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-2251").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2275"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2274"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-61398").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-63644"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-2273").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2272"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-2243").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2271"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2270"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-70370").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-72608"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-2269").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2268"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-2235").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2267"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2266"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-79310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-81540"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-2265").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2264"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-2227").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2263"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2262"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-88218").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-90440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-2261").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2260"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-2219").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2259"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2258"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-97094").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-99308"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-2257").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2256"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-2211").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2255"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2254"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-105938").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-108144"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-2253").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2252"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-2203").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2251"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2250"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-114750").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-116948"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-2249").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2248"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-2195").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2247"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2246"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-123530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-125720"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-2245").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2244"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-2187").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2243"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2242"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-132278").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-134460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-2241").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2240"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-2179").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2239"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2238"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-140994").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-143168"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-2237").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2236"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-2171").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2235"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2234"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-149678").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-151844"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-2233").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2232"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-2163").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2231"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2230"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-158330").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-160488"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-2229").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2228"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-2155").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2227"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2226"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-166950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-169100"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-2225").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2224"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-2147").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2223"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2222"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-175538").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-177680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-2221").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2220"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-2139").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2219"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2218"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-184094").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-186228"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-2217").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2216"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-2131").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2215"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2214"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-192618").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-194744"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-2213").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2212"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-2123").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2211"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2210"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-201110").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-203228"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-2209").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2208"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-2115").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2207"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2206"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-209570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-211680"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-2205").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2204"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-2107").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2203"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2202"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-217998").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-220100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-2201").compareTo(actual));
 }
}
