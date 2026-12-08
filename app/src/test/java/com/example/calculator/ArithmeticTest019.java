package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest019 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3100"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-3099").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3099"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3098"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-9294").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-12388"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-3097").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3096"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-3091").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3095"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3094"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-21658").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-24744"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-3093").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3092"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-3083").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3091"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3090"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-33990").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-37068"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-3089").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3088"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-3075").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3087"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3086"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-46290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-49360"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-3085").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3084"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-3067").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3083"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3082"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-58558").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-61620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-3081").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3080"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-3059").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3079"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3078"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-70794").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-73848"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-3077").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3076"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-3051").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3075"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3074"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-82998").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-86044"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-3073").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3072"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-3043").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3071"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3070"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-95170").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-98208"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-3069").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3068"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-3035").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3067"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3066"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-107310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-110340"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-3065").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3064"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-3027").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3063"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3062"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-119418").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-122440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-3061").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3060"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-3019").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3059"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3058"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-131494").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-134508"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-3057").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3056"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-3011").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3055"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3054"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-143538").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-146544"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-3053").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3052"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-3003").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3051"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3050"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-155550").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-158548"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-3049").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3048"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-2995").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3047"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3046"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-167530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-170520"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-3045").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3044"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-2987").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3043"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3042"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-179478").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-182460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-3041").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3040"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-2979").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3039"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3038"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-191394").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-194368"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-3037").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3036"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-2971").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3035"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3034"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-203278").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-206244"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-3033").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3032"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-2963").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3031"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3030"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-215130").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-218088"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-3029").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3028"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-2955").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3027"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3026"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-226950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-229900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-3025").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3024"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-2947").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3023"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3022"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-238738").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-241680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-3021").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3020"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-2939").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3019"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3018"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-250494").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-253428"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-3017").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3016"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-2931").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3015"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3014"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-262218").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-265144"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-3013").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3012"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-2923").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3011"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3010"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-273910").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-276828"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-3009").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3008"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-2915").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3007"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3006"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-285570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-288480"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-3005").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3004"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-2907").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3003"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3002"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-297198").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-300100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
}
