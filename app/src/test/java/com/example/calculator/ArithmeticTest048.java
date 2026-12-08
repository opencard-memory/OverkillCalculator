package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest048 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-200"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-199").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-199"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-198"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-594").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-788"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-197").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-196"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-191").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-195"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-194"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-1358").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1544"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-193").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-192"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-183").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-191"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-190"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-2090").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2268"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-189").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-188"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-175").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-187"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-186"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-2790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2960"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-185").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-184"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-167").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-183"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-182"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-3458").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-181").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-180"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-159").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-179"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-178"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-4094").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4248"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-177").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-176"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-151").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-175"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-174"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-4698").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4844"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-173").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-172"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-143").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-171"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-170"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-5270").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-5408"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-169").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-168"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-135").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-167"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-166"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-5810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-5940"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-165").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-164"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-127").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-163"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-162"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-6318").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-6440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-161").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-160"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-119").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-159"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-158"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-6794").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-6908"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-157").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-156"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-111").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-155"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-154"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-7238").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-7344"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-153").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-152"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-103").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-151"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-150"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-7650").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-7748"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-149").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-148"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-95").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-147"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-146"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-8030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-8120"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-145").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-144"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-87").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-143"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-142"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-8378").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-8460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-141").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-140"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-79").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-139"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-138"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-8694").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-8768"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-137").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-136"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-71").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-135"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-134"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-8978").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9044"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-133").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-132"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-63").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-131"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-130"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-9230").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9288"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-129").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-128"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-55").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-127"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-126"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-9450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-125").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-124"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-47").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-123"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-122"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-9638").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-121").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-120"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-39").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-119"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-118"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-9794").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9828"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-117").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-116"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-31").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-115"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-114"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-9918").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9944"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-113").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-112"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-23").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-111"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-110"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-10010").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-10028"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-109").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-108"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-15").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-107"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-106"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-10070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-10080"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-105").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-104"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-7").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-103"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-102"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-10098").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-10100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-101").compareTo(actual));
 }
}
