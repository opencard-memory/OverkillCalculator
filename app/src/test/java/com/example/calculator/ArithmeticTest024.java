package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest024 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2600"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-2599").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2599"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2598"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-7794").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-10388"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-2597").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2596"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-2591").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2595"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2594"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-18158").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-20744"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-2593").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2592"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-2583").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2591"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2590"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-28490").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-31068"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-2589").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2588"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-2575").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2587"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2586"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-38790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-41360"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-2585").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2584"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-2567").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2583"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2582"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-49058").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-51620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-2581").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2580"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-2559").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2579"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2578"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-59294").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-61848"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-2577").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2576"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-2551").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2575"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2574"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-69498").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-72044"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-2573").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2572"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-2543").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2571"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2570"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-79670").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-82208"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-2569").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2568"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-2535").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2567"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2566"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-89810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-92340"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-2565").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2564"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-2527").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2563"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2562"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-99918").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-102440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-2561").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2560"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-2519").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2559"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2558"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-109994").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-112508"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-2557").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2556"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-2511").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2555"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2554"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-120038").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-122544"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-2553").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2552"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-2503").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2551"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2550"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-130050").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-132548"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-2549").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2548"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-2495").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2547"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2546"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-140030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-142520"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-2545").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2544"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-2487").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2543"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2542"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-149978").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-152460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-2541").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2540"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-2479").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2539"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2538"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-159894").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-162368"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-2537").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2536"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-2471").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2535"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2534"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-169778").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-172244"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-2533").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2532"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-2463").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2531"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2530"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-179630").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-182088"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-2529").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2528"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-2455").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2527"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2526"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-189450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-191900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-2525").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2524"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-2447").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2523"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2522"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-199238").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-201680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-2521").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2520"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-2439").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2519"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2518"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-208994").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-211428"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-2517").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2516"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-2431").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2515"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2514"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-218718").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-221144"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-2513").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2512"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-2423").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2511"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2510"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-228410").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-230828"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-2509").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2508"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-2415").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2507"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2506"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-238070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-240480"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-2505").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2504"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-2407").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2503"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-2601").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2502"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-247698").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-250100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-2501").compareTo(actual));
 }
}
