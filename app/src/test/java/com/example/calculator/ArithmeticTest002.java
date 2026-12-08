package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest002 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4800"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-4799").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4799"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4798"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-14394").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-19188"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-4797").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4796"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-4791").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4795"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4794"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-33558").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-38344"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-4793").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4792"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-4783").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4791"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4790"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-52690").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-57468"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-4789").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4788"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-4775").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4787"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4786"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-71790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-76560"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-4785").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4784"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-4767").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4783"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4782"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-90858").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-95620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-4781").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4780"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-4759").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4779"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4778"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-109894").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-114648"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-4777").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4776"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-4751").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4775"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4774"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-128898").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-133644"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-4773").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4772"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-4743").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4771"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4770"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-147870").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-152608"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-4769").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4768"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-4735").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4767"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4766"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-166810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-171540"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-4765").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4764"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-4727").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4763"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4762"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-185718").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-190440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-4761").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4760"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-4719").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4759"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4758"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-204594").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-209308"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-4757").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4756"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-4711").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4755"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4754"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-223438").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-228144"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-4753").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4752"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-4703").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4751"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4750"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-242250").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-246948"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-4749").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4748"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-4695").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4747"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4746"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-261030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-265720"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-4745").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4744"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-4687").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4743"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4742"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-279778").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-284460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-4741").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4740"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-4679").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4739"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4738"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-298494").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-303168"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-4737").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4736"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-4671").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4735"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4734"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-317178").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-321844"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-4733").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4732"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-4663").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4731"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4730"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-335830").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-340488"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-4729").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4728"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-4655").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4727"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4726"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-354450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-359100"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-4725").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4724"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-4647").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4723"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4722"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-373038").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-377680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-4721").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4720"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-4639").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4719"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4718"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-391594").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-396228"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-4717").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4716"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-4631").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4715"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4714"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-410118").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-414744"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-4713").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4712"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-4623").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4711"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4710"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-428610").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-433228"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-4709").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4708"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-4615").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4707"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4706"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-447070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-451680"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-4705").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4704"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-4607").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4703"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-4801").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4702"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-465498").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-470100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
}
