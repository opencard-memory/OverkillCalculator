package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest050 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("0"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("1").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("6").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("12"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("3").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("9").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("5"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("6"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("42").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("56"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("7").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("8"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("17").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("9"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("10"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("110").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("132"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("11").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("12"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("25").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("13"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("14"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("240"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("15").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("16"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("33").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("17"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("18"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("342").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("19").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("20"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("41").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("21"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("22"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("506").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("552"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("23").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("24"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("49").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("25"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("26"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("702").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("756"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("27").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("28"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("57").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("29"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("30"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("930").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("992"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("31").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("32"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("65").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("33"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("34"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("1190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1260"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("35").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("36"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("73").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("37"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("38"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("1482").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("39").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("40"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("81").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("41"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("42"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("1806").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1892"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("43").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("44"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("89").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("45"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("46"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("2162").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2256"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("47").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("48"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("97").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("49"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("50"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("2550").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2652"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("51").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("52"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("105").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("53"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("54"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("2970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3080"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("55").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("56"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("113").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("57"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("58"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("3422").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("59").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("60"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("121").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("61"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("62"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("3906").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4032"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("63").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("64"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("129").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("65"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("66"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("4422").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4556"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("67").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("68"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("137").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("69"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("70"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("4970").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("5112"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("71").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("72"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("145").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("73"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("74"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("5550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("5700"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("75").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("76"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("153").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("77"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("78"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("6162").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("6320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("79").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("80"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("161").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("81"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("82"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("6806").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("6972"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("83").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("84"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("169").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("85"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("86"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("7482").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("7656"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("87").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("88"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("177").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("89"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("90"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("8190").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("8372"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("91").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("92"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("185").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("93"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("94"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("8930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("9120"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("95").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("96"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("193").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("97"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-1").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("98"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("9702").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("9900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("99").compareTo(actual));
 }
}
