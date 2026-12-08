package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest059 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("900"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("901").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("901"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("902"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("2706").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3612"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("903").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("904"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("909").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("905"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("906"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("6342").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("7256"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("907").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("908"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("917").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("909"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("910"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("10010").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("10932"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("911").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("912"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("925").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("913"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("914"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("13710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("14640"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("915").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("916"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("933").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("917"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("918"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("17442").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("18380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("919").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("920"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("941").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("921"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("922"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("21206").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("22152"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("923").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("924"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("949").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("925"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("926"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("25002").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("25956"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("927").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("928"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("957").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("929"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("930"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("28830").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("29792"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("931").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("932"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("965").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("933"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("934"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("32690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("33660"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("935").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("936"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("973").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("937"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("938"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("36582").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("37560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("939").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("940"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("981").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("941"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("942"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("40506").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("41492"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("943").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("944"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("989").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("945"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("946"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("44462").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("45456"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("947").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("948"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("997").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("949"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("950"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("48450").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("49452"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("951").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("952"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("1005").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("953"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("954"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("52470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("53480"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("955").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("956"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("1013").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("957"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("958"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("56522").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("57540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("959").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("960"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("1021").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("961"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("962"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("60606").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("61632"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("963").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("964"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("1029").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("965"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("966"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("64722").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("65756"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("967").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("968"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("1037").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("969"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("970"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("68870").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("69912"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("971").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("972"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("1045").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("973"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("974"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("73050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("74100"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("975").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("976"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("1053").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("977"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("978"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("77262").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("78320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("979").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("980"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("1061").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("981"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("982"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("81506").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("82572"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("983").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("984"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("1069").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("985"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("986"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("85782").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("86856"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("987").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("988"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("1077").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("989"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("990"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("90090").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("91172"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("991").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("992"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("1085").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("993"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("994"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("94430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("95520"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("995").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("996"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("1093").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("997"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("998"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("98802").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("99900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("999").compareTo(actual));
 }
}
