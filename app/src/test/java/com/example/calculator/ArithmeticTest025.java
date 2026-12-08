package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest025 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2500"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-2499").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2499"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2498"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-7494").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9988"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-2497").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2496"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-2491").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2495"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2494"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-17458").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-19944"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-2493").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2492"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-2483").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2491"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2490"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-27390").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-29868"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-2489").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2488"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-2475").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2487"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2486"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-37290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-39760"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-2485").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2484"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-2467").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2483"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2482"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-47158").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-49620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-2481").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2480"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-2459").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2479"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2478"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-56994").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-59448"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-2477").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2476"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-2451").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2475"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2474"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-66798").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-69244"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-2473").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2472"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-2443").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2471"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2470"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-76570").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-79008"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-2469").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2468"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-2435").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2467"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2466"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-86310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-88740"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-2465").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2464"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-2427").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2463"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2462"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-96018").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-98440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-2461").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2460"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-2419").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2459"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2458"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-105694").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-108108"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-2457").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2456"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-2411").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2455"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2454"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-115338").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-117744"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-2453").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2452"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-2403").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2451"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2450"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-124950").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-127348"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-2449").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2448"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-2395").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2447"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2446"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-134530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-136920"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-2445").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2444"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-2387").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2443"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2442"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-144078").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-146460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-2441").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2440"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-2379").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2439"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2438"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-153594").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-155968"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-2437").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2436"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-2371").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2435"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2434"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-163078").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-165444"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-2433").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2432"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-2363").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2431"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2430"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-172530").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-174888"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-2429").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2428"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-2355").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2427"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2426"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-181950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-184300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-2425").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2424"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-2347").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2423"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2422"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-191338").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-193680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-2421").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2420"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-2339").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2419"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2418"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-200694").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-203028"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-2417").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2416"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-2331").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2415"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2414"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-210018").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-212344"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-2413").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2412"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-2323").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2411"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2410"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-219310").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-221628"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-2409").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2408"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-2315").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2407"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2406"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-228570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-230880"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-2405").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2404"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-2307").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2403"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2402"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-237798").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-240100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-2401").compareTo(actual));
 }
}
