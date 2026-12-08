package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest016 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3400"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-3399").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3399"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3398"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-10194").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-13588"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-3397").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3396"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-3391").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3395"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3394"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-23758").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-27144"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-3393").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3392"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-3383").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3391"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3390"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-37290").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-40668"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-3389").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3388"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-3375").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3387"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3386"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-50790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-54160"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-3385").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3384"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-3367").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3383"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3382"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-64258").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-67620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-3381").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3380"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-3359").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3379"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3378"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-77694").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-81048"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-3377").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3376"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-3351").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3375"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3374"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-91098").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-94444"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-3373").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3372"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-3343").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3371"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3370"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-104470").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-107808"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-3369").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3368"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-3335").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3367"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3366"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-117810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-121140"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-3365").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3364"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-3327").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3363"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3362"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-131118").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-134440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-3361").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3360"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-3319").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3359"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3358"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-144394").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-147708"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-3357").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3356"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-3311").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3355"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3354"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-157638").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-160944"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-3353").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3352"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-3303").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3351"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3350"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-170850").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-174148"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-3349").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3348"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-3295").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3347"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3346"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-184030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-187320"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-3345").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3344"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-3287").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3343"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3342"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-197178").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-200460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-3341").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3340"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-3279").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3339"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3338"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-210294").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-213568"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-3337").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3336"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-3271").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3335"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3334"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-223378").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-226644"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-3333").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3332"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-3263").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3331"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3330"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-236430").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-239688"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-3329").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3328"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-3255").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3327"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3326"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-249450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-252700"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-3325").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3324"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-3247").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3323"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3322"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-262438").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-265680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-3321").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3320"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-3239").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3319"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3318"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-275394").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-278628"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-3317").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3316"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-3231").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3315"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3314"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-288318").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-291544"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-3313").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3312"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-3223").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3311"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3310"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-301210").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-304428"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-3309").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3308"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-3215").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3307"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3306"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-314070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-317280"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-3305").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3304"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-3207").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3303"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3302"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-326898").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-330100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-3301").compareTo(actual));
 }
}
