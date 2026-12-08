package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest077 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2700"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("2701").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2701"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2702"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("8106").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("10812"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("2703").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2704"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("2709").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2705"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2706"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("18942").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("21656"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("2707").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2708"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("2717").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2709"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2710"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("29810").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("32532"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("2711").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2712"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("2725").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2713"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2714"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("40710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("43440"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("2715").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2716"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("2733").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2717"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2718"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("51642").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("54380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("2719").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2720"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("2741").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2721"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2722"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("62606").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("65352"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("2723").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2724"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("2749").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2725"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2726"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("73602").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("76356"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("2727").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2728"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("2757").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2729"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2730"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("84630").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("87392"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("2731").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2732"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("2765").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2733"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2734"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("95690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("98460"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("2735").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2736"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("2773").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2737"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2738"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("106782").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("109560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("2739").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2740"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("2781").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2741"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2742"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("117906").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("120692"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("2743").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2744"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("2789").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2745"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2746"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("129062").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("131856"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("2747").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2748"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("2797").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2749"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2750"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("140250").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("143052"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("2751").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2752"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("2805").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2753"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2754"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("151470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("154280"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("2755").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2756"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("2813").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2757"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2758"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("162722").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("165540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("2759").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2760"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("2821").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2761"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2762"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("174006").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("176832"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("2763").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2764"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("2829").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2765"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2766"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("185322").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("188156"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("2767").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2768"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("2837").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2769"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2770"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("196670").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("199512"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("2771").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2772"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("2845").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2773"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2774"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("208050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("210900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("2775").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2776"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("2853").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2777"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2778"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("219462").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("222320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("2779").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2780"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("2861").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2781"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2782"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("230906").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("233772"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("2783").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2784"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("2869").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2785"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2786"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("242382").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("245256"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("2787").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2788"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("2877").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2789"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2790"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("253890").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("256772"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("2791").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2792"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("2885").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2793"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2794"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("265430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("268320"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("2795").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2796"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("2893").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2797"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("2699").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2798"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("277002").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("279900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
}
