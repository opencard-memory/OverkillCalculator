package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest082 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3200"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("3201").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3201"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3202"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("9606").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("12812"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("3203").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3204"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("3209").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3205"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3206"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("22442").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("25656"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("3207").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3208"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("3217").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3209"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3210"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("35310").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("38532"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("3211").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3212"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("3225").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3213"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3214"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("48210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("51440"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("3215").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3216"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("3233").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3217"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3218"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("61142").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("64380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("3219").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3220"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("3241").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3221"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3222"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("74106").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("77352"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("3223").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3224"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("3249").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3225"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3226"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("87102").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("90356"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("3227").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3228"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("3257").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3229"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3230"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("100130").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("103392"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("3231").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3232"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("3265").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3233"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3234"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("113190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("116460"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("3235").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3236"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("3273").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3237"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3238"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("126282").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("129560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("3239").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3240"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("3281").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3241"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3242"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("139406").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("142692"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("3243").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3244"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("3289").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3245"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3246"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("152562").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("155856"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("3247").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3248"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("3297").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3249"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3250"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("165750").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("169052"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("3251").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3252"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("3305").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3253"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3254"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("178970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("182280"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("3255").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3256"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("3313").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3257"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3258"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("192222").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("195540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("3259").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3260"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("3321").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3261"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3262"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("205506").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("208832"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("3263").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3264"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("3329").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3265"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3266"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("218822").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("222156"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("3267").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3268"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("3337").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3269"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3270"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("232170").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("235512"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("3271").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3272"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("3345").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3273"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3274"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("245550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("248900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("3275").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3276"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("3353").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3277"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3278"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("258962").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("262320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("3279").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3280"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("3361").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3281"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3282"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("272406").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("275772"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("3283").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3284"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("3369").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3285"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3286"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("285882").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("289256"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("3287").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3288"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("3377").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3289"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3290"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("299390").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("302772"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("3291").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3292"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("3385").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3293"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3294"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("312930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("316320"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("3295").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3296"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("3393").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3297"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("3199").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3298"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("326502").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("329900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("3299").compareTo(actual));
 }
}
