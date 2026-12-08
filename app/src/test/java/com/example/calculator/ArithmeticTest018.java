package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest018 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3200"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-3199").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3199"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3198"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-9594").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-12788"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-3197").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3196"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-3191").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3195"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3194"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-22358").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-25544"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-3193").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3192"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-3183").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3191"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3190"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-35090").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-38268"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-3189").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3188"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-3175").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3187"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3186"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-47790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-50960"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-3185").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3184"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-3167").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3183"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3182"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-60458").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-63620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-3181").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3180"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-3159").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3179"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3178"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-73094").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-76248"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-3177").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3176"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-3151").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3175"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3174"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-85698").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-88844"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-3173").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3172"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-3143").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3171"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3170"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-98270").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-101408"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-3169").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3168"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-3135").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3167"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3166"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-110810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-113940"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-3165").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3164"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-3127").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3163"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3162"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-123318").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-126440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-3161").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3160"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-3119").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3159"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3158"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-135794").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-138908"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-3157").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3156"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-3111").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3155"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3154"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-148238").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-151344"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-3153").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3152"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-3103").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3151"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3150"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-160650").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-163748"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-3149").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3148"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-3095").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3147"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3146"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-173030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-176120"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-3145").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3144"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-3087").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3143"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3142"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-185378").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-188460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-3141").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3140"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-3079").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3139"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3138"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-197694").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-200768"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-3137").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3136"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-3071").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3135"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3134"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-209978").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-213044"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-3133").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3132"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-3063").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3131"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3130"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-222230").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-225288"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-3129").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3128"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-3055").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3127"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3126"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-234450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-237500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-3125").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3124"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-3047").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3123"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3122"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-246638").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-249680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-3121").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3120"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-3039").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3119"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3118"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-258794").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-261828"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-3117").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3116"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-3031").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3115"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3114"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-270918").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-273944"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-3113").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3112"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-3023").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3111"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3110"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-283010").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-286028"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-3109").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3108"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-3015").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3107"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3106"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-295070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-298080"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-3105").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3104"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-3007").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3103"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-3201").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3102"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-307098").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-310100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-3101").compareTo(actual));
 }
}
