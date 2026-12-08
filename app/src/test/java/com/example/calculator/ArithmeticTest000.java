package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest000 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-5000"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-4999").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4999"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4998"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-14994").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-19988"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-4997").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4996"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-4991").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4995"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4994"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-34958").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-39944"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-4993").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4992"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-4983").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4991"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4990"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-54890").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-59868"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-4989").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4988"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-4975").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4987"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4986"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-74790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-79760"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-4985").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4984"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-4967").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4983"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4982"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-94658").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-99620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-4981").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4980"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-4959").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4979"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4978"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-114494").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-119448"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-4977").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4976"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-4951").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4975"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4974"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-134298").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-139244"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-4973").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4972"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-4943").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4971"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4970"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-154070").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-159008"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-4969").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4968"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-4935").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4967"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4966"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-173810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-178740"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-4965").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4964"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-4927").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4963"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4962"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-193518").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-198440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-4961").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4960"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-4919").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4959"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4958"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-213194").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-218108"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-4957").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4956"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-4911").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4955"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4954"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-232838").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-237744"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-4953").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4952"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-4903").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4951"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4950"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-252450").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-257348"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-4949").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4948"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-4895").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4947"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4946"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-272030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-276920"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-4945").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4944"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-4887").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4943"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4942"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-291578").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-296460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-4941").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4940"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-4879").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4939"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4938"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-311094").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-315968"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-4937").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4936"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-4871").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4935"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4934"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-330578").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-335444"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-4933").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4932"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-4863").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4931"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4930"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-350030").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-354888"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-4929").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4928"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-4855").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4927"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4926"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-369450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-374300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-4925").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4924"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-4847").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4923"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4922"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-388838").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-393680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-4921").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4920"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-4839").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4919"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4918"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-408194").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-413028"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-4917").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4916"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-4831").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4915"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4914"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-427518").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-432344"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-4913").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4912"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-4823").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4911"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4910"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-446810").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-451628"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-4909").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4908"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-4815").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4907"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4906"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-466070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-470880"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-4905").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4904"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-4807").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4903"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-5001").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4902"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-485298").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-490100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-4901").compareTo(actual));
 }
}
