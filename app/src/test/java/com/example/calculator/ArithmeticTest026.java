package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest026 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2400"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-2399").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2399"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2398"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-7194").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9588"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-2397").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2396"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-2391").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2395"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2394"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-16758").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-19144"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-2393").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2392"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-2383").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2391"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2390"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-26290").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-28668"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-2389").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2388"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-2375").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2387"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2386"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-35790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-38160"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-2385").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2384"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-2367").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2383"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2382"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-45258").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-47620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-2381").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2380"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-2359").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2379"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2378"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-54694").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-57048"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-2377").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2376"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-2351").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2375"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2374"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-64098").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-66444"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-2373").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2372"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-2343").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2371"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2370"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-73470").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-75808"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-2369").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2368"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-2335").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2367"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2366"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-82810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-85140"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-2365").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2364"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-2327").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2363"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2362"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-92118").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-94440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-2361").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2360"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-2319").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2359"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2358"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-101394").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-103708"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-2357").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2356"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-2311").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2355"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2354"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-110638").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-112944"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-2353").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2352"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-2303").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2351"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2350"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-119850").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-122148"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-2349").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2348"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-2295").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2347"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2346"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-129030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-131320"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-2345").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2344"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-2287").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2343"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2342"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-138178").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-140460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-2341").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2340"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-2279").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2339"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2338"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-147294").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-149568"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-2337").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2336"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-2271").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2335"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2334"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-156378").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-158644"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-2333").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2332"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-2263").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2331"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2330"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-165430").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-167688"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-2329").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2328"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-2255").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2327"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2326"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-174450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-176700"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-2325").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2324"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-2247").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2323"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2322"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-183438").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-185680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-2321").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2320"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-2239").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2319"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2318"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-192394").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-194628"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-2317").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2316"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-2231").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2315"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2314"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-201318").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-203544"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-2313").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2312"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-2223").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2311"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2310"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-210210").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-212428"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-2309").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2308"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-2215").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2307"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2306"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-219070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-221280"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-2305").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2304"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-2207").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2303"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2302"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-227898").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-230100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-2301").compareTo(actual));
 }
}
