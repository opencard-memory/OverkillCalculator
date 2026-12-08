package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest049 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-100"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-99").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-99"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-98"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-294").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-388"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-97").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-96"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-91").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-95"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-94"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-658").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-744"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-93").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-92"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-83").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-91"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-90"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-990").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1068"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-89").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-88"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-75").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-87"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-86"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-1290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1360"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-85").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-84"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-67").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-83"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-82"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-1558").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-81").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-80"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-59").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-79"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-78"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-1794").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1848"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-77").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-76"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-51").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-75"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-74"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-1998").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2044"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-73").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-72"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-43").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-71"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-70"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-2170").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2208"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-69").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-68"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-35").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-67"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-66"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-2310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2340"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-65").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-64"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-27").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-63"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-62"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-2418").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-61").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-60"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-19").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-59"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-58"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-2494").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2508"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-57").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-56"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-11").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-55"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-54"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-2538").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2544"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-53").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-52"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-3").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-51"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-50"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-2550").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2548"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-49").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-48"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("5").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-47"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-46"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-2530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2520"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-45").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-44"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("13").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-43"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-42"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-2478").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-41").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-40"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("21").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-39"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-38"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-2394").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2368"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-37").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-36"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("29").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-35"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-34"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-2278").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2244"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-33").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-32"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("37").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-31"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-30"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-2130").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2088"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-29").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-28"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("45").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-27"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-26"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-1950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-25").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-24"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("53").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-23"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-22"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-1738").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-21").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-20"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("61").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-19"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-18"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-1494").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1428"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-17").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-16"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("69").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-15"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-14"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-1218").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1144"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-13").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-12"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("77").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-11"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-10"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-910").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-828"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-9").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-8"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("85").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-7"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-6"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-480"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-5").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("93").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-198").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
}
