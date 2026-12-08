package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest080 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3000"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("3001").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3001"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3002"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("9006").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("12012"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("3003").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3004"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("3009").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3005"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3006"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("21042").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("24056"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("3007").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3008"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("3017").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3009"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3010"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("33110").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("36132"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("3011").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3012"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("3025").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3013"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3014"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("45210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("48240"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("3015").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3016"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("3033").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3017"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3018"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("57342").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("60380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("3019").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3020"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("3041").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3021"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3022"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("69506").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("72552"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("3023").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3024"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("3049").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3025"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3026"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("81702").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("84756"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("3027").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3028"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("3057").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3029"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3030"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("93930").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("96992"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("3031").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3032"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("3065").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3033"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3034"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("106190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("109260"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("3035").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3036"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("3073").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3037"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3038"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("118482").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("121560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("3039").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3040"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("3081").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3041"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3042"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("130806").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("133892"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("3043").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3044"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("3089").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3045"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3046"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("143162").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("146256"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("3047").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3048"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("3097").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3049"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3050"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("155550").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("158652"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("3051").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3052"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("3105").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3053"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3054"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("167970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("171080"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("3055").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3056"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("3113").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3057"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3058"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("180422").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("183540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("3059").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3060"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("3121").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3061"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3062"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("192906").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("196032"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("3063").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3064"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("3129").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3065"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3066"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("205422").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("208556"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("3067").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3068"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("3137").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3069"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3070"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("217970").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("221112"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("3071").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3072"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("3145").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3073"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3074"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("230550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("233700"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("3075").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3076"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("3153").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3077"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3078"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("243162").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("246320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("3079").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3080"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("3161").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3081"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3082"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("255806").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("258972"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("3083").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3084"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("3169").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3085"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3086"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("268482").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("271656"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("3087").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3088"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("3177").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3089"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3090"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("281190").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("284372"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("3091").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3092"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("3185").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3093"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3094"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("293930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("297120"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("3095").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3096"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("3193").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3097"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3098"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("306702").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("309900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("3099").compareTo(actual));
 }
}
