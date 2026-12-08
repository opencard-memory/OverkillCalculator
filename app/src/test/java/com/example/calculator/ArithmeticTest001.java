package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest001 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4900"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-4899").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4899"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4898"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-14694").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-19588"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-4897").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4896"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-4891").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4895"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4894"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-34258").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-39144"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-4893").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4892"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-4883").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4891"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4890"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-53790").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-58668"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-4889").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4888"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-4875").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4887"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4886"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-73290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-78160"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-4885").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4884"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-4867").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4883"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4882"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-92758").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-97620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-4881").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4880"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-4859").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4879"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4878"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-112194").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-117048"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-4877").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4876"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-4851").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4875"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4874"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-131598").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-136444"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-4873").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4872"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-4843").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4871"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4870"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-150970").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-155808"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-4869").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4868"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-4835").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4867"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4866"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-170310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-175140"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-4865").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4864"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-4827").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4863"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4862"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-189618").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-194440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-4861").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4860"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-4819").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4859"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4858"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-208894").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-213708"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-4857").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4856"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-4811").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4855"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4854"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-228138").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-232944"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-4853").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4852"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-4803").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4851"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4850"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-247350").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-252148"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-4849").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4848"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-4795").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4847"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4846"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-266530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-271320"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-4845").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4844"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-4787").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4843"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4842"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-285678").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-290460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-4841").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4840"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-4779").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4839"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4838"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-304794").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-309568"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-4837").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4836"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-4771").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4835"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4834"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-323878").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-328644"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-4833").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4832"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-4763").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4831"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4830"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-342930").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-347688"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-4829").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4828"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-4755").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4827"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4826"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-361950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-366700"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-4825").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4824"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-4747").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4823"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4822"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-380938").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-385680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-4821").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4820"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-4739").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4819"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4818"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-399894").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-404628"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-4817").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4816"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-4731").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4815"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4814"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-418818").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-423544"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-4813").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4812"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-4723").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4811"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4810"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-437710").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-442428"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-4809").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4808"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-4715").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4807"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4806"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-456570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-461280"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-4805").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4804"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-4707").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4803"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4802"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-475398").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-480100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
}
