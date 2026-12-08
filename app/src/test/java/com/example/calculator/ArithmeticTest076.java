package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest076 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2600"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("2601").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2601"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2602"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("7806").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("10412"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("2603").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2604"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("2609").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2605"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2606"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("18242").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("20856"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("2607").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2608"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("2617").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2609"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2610"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("28710").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("31332"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("2611").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2612"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("2625").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2613"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2614"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("39210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("41840"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("2615").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2616"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("2633").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2617"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2618"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("49742").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("52380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("2619").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2620"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("2641").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2621"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2622"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("60306").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("62952"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("2623").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2624"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("2649").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2625"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2626"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("70902").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("73556"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("2627").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2628"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("2657").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2629"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2630"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("81530").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("84192"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("2631").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2632"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("2665").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2633"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2634"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("92190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("94860"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("2635").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2636"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("2673").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2637"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2638"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("102882").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("105560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("2639").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2640"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("2681").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2641"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2642"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("113606").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("116292"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("2643").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2644"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("2689").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2645"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2646"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("124362").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("127056"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("2647").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2648"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("2697").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2649"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2650"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("135150").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("137852"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("2651").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2652"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("2705").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2653"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2654"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("145970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("148680"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("2655").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2656"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("2713").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2657"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2658"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("156822").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("159540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("2659").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2660"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("2721").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2661"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2662"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("167706").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("170432"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("2663").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2664"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("2729").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2665"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2666"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("178622").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("181356"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("2667").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2668"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("2737").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2669"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2670"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("189570").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("192312"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("2671").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2672"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("2745").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2673"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2674"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("200550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("203300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("2675").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2676"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("2753").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2677"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2678"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("211562").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("214320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("2679").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2680"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("2761").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2681"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2682"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("222606").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("225372"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("2683").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2684"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("2769").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2685"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2686"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("233682").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("236456"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("2687").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2688"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("2777").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2689"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2690"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("244790").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("247572"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("2691").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2692"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("2785").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2693"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2694"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("255930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("258720"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("2695").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2696"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("2793").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2697"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("2599").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2698"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("267102").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("269900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
}
