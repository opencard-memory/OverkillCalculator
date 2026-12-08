package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest058 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("800"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("801").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("801"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("802"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("2406").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3212"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("803").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("804"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("809").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("805"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("806"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("5642").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("6456"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("807").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("808"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("817").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("809"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("810"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("8910").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("9732"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("811").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("812"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("825").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("813"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("814"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("12210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("13040"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("815").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("816"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("833").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("817"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("818"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("15542").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("16380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("819").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("820"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("841").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("821"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("822"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("18906").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("19752"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("823").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("824"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("849").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("825"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("826"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("22302").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("23156"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("827").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("828"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("857").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("829"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("830"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("25730").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("26592"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("831").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("832"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("865").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("833"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("834"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("29190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("30060"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("835").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("836"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("873").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("837"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("838"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("32682").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("33560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("839").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("840"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("881").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("841"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("842"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("36206").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("37092"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("843").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("844"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("889").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("845"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("846"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("39762").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("40656"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("847").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("848"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("897").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("849"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("850"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("43350").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("44252"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("851").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("852"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("905").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("853"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("854"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("46970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("47880"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("855").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("856"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("913").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("857"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("858"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("50622").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("51540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("859").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("860"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("921").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("861"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("862"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("54306").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("55232"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("863").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("864"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("929").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("865"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("866"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("58022").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("58956"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("867").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("868"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("937").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("869"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("870"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("61770").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("62712"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("871").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("872"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("945").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("873"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("874"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("65550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("66500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("875").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("876"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("953").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("877"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("878"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("69362").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("70320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("879").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("880"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("961").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("881"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("882"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("73206").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("74172"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("883").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("884"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("969").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("885"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("886"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("77082").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("78056"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("887").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("888"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("977").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("889"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("890"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("80990").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("81972"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("891").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("892"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("985").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("893"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("894"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("84930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("85920"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("895").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("896"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("993").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("897"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("799").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("898"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("88902").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("89900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("899").compareTo(actual));
 }
}
