package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest078 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2800"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("2801").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2801"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2802"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("8406").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("11212"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("2803").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2804"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("2809").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2805"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2806"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("19642").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("22456"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("2807").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2808"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("2817").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2809"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2810"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("30910").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("33732"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("2811").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2812"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("2825").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2813"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2814"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("42210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("45040"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("2815").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2816"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("2833").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2817"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2818"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("53542").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("56380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("2819").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2820"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("2841").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2821"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2822"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("64906").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("67752"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("2823").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2824"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("2849").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2825"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2826"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("76302").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("79156"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("2827").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2828"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("2857").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2829"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2830"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("87730").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("90592"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("2831").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2832"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("2865").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2833"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2834"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("99190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("102060"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("2835").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2836"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("2873").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2837"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2838"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("110682").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("113560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("2839").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2840"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("2881").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2841"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2842"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("122206").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("125092"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("2843").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2844"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("2889").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2845"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2846"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("133762").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("136656"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("2847").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2848"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("2897").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2849"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2850"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("145350").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("148252"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("2851").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2852"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("2905").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2853"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2854"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("156970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("159880"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("2855").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2856"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("2913").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2857"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2858"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("168622").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("171540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("2859").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2860"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("2921").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2861"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2862"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("180306").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("183232"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("2863").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2864"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("2929").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2865"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2866"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("192022").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("194956"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("2867").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2868"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("2937").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2869"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2870"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("203770").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("206712"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("2871").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2872"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("2945").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2873"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2874"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("215550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("218500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("2875").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2876"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("2953").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2877"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2878"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("227362").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("230320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("2879").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2880"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("2961").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2881"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2882"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("239206").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("242172"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("2883").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2884"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("2969").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2885"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2886"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("251082").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("254056"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("2887").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2888"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("2977").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2889"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2890"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("262990").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("265972"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("2891").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2892"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("2985").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2893"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2894"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("274930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("277920"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("2895").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2896"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("2993").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2897"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("2799").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2898"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("286902").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("289900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
}
