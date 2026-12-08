package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest020 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3000"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-2999").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2999"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2998"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-8994").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-11988"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-2997").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2996"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-2991").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2995"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2994"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-20958").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-23944"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-2993").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2992"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-2983").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2991"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2990"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-32890").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-35868"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-2989").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2988"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-2975").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2987"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2986"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-44790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-47760"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-2985").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2984"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-2967").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2983"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2982"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-56658").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-59620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-2981").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2980"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-2959").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2979"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2978"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-68494").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-71448"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-2977").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2976"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-2951").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2975"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2974"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-80298").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-83244"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-2973").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2972"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-2943").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2971"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2970"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-92070").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-95008"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-2969").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2968"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-2935").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2967"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2966"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-103810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-106740"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-2965").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2964"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-2927").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2963"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2962"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-115518").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-118440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-2961").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2960"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-2919").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2959"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2958"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-127194").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-130108"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-2957").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2956"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-2911").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2955"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2954"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-138838").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-141744"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-2953").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2952"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-2903").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2951"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2950"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-150450").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-153348"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-2949").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2948"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-2895").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2947"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2946"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-162030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-164920"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-2945").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2944"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-2887").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2943"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2942"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-173578").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-176460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-2941").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2940"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-2879").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2939"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2938"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-185094").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-187968"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-2937").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2936"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-2871").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2935"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2934"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-196578").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-199444"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-2933").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2932"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-2863").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2931"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2930"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-208030").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-210888"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-2929").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2928"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-2855").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2927"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2926"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-219450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-222300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-2925").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2924"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-2847").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2923"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2922"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-230838").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-233680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-2921").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2920"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-2839").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2919"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2918"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-242194").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-245028"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-2917").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2916"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-2831").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2915"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2914"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-253518").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-256344"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-2913").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2912"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-2823").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2911"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2910"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-264810").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-267628"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-2909").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2908"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-2815").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2907"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2906"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-276070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-278880"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-2905").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2904"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-2807").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2903"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-3001").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2902"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-287298").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-290100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-2901").compareTo(actual));
 }
}
