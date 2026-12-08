package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest055 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("500"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("501").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("501"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("502"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("1506").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2012"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("503").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("504"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("509").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("505"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("506"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("3542").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4056"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("507").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("508"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("517").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("509"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("510"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("5610").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("6132"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("511").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("512"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("525").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("513"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("514"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("7710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("8240"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("515").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("516"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("533").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("517"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("518"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("9842").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("10380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("519").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("520"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("541").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("521"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("522"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("12006").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("12552"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("523").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("524"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("549").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("525"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("526"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("14202").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("14756"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("527").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("528"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("557").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("529"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("530"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("16430").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("16992"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("531").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("532"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("565").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("533"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("534"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("18690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("19260"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("535").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("536"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("573").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("537"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("538"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("20982").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("21560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("539").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("540"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("581").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("541"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("542"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("23306").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("23892"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("543").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("544"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("589").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("545"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("546"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("25662").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("26256"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("547").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("548"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("597").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("549"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("550"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("28050").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("28652"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("551").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("552"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("605").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("553"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("554"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("30470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("31080"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("555").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("556"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("613").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("557"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("558"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("32922").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("33540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("559").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("560"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("621").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("561"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("562"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("35406").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("36032"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("563").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("564"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("629").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("565"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("566"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("37922").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("38556"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("567").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("568"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("637").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("569"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("570"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("40470").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("41112"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("571").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("572"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("645").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("573"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("574"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("43050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("43700"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("575").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("576"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("653").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("577"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("578"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("45662").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("46320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("579").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("580"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("661").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("581"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("582"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("48306").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("48972"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("583").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("584"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("669").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("585"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("586"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("50982").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("51656"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("587").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("588"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("677").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("589"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("590"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("53690").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("54372"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("591").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("592"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("685").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("593"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("594"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("56430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("57120"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("595").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("596"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("693").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("597"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("499").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("598"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("59202").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("59900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("599").compareTo(actual));
 }
}
