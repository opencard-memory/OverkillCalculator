package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest053 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("300"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("301").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("301"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("302"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("906").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1212"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("303").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("304"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("309").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("305"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("306"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("2142").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2456"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("307").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("308"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("317").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("309"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("310"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("3410").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3732"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("311").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("312"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("325").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("313"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("314"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("4710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("5040"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("315").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("316"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("333").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("317"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("318"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("6042").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("6380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("319").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("320"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("341").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("321"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("322"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("7406").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("7752"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("323").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("324"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("349").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("325"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("326"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("8802").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("9156"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("327").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("328"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("357").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("329"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("330"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("10230").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("10592"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("331").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("332"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("365").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("333"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("334"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("11690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("12060"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("335").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("336"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("373").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("337"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("338"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("13182").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("13560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("339").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("340"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("381").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("341"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("342"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("14706").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("15092"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("343").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("344"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("389").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("345"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("346"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("16262").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("16656"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("347").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("348"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("397").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("349"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("350"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("17850").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("18252"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("351").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("352"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("405").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("353"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("354"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("19470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("19880"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("355").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("356"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("413").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("357"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("358"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("21122").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("21540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("359").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("360"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("421").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("361"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("362"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("22806").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("23232"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("363").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("364"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("429").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("365"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("366"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("24522").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("24956"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("367").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("368"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("437").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("369"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("370"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("26270").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("26712"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("371").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("372"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("445").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("373"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("374"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("28050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("28500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("375").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("376"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("453").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("377"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("378"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("29862").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("30320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("379").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("380"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("461").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("381"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("382"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("31706").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("32172"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("383").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("384"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("469").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("385"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("386"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("33582").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("34056"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("387").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("388"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("477").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("389"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("390"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("35490").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("35972"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("391").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("392"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("485").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("393"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("394"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("37430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("37920"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("395").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("396"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("493").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("397"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("299").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("398"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("39402").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("39900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("399").compareTo(actual));
 }
}
