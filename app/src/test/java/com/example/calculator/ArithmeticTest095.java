package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest095 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4500"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("4501").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4501"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4502"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("13506").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("18012"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("4503").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4504"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("4509").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4505"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4506"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("31542").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("36056"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("4507").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4508"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("4517").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4509"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4510"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("49610").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("54132"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("4511").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4512"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("4525").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4513"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4514"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("67710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("72240"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("4515").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4516"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("4533").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4517"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4518"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("85842").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("90380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("4519").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4520"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("4541").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4521"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4522"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("104006").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("108552"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("4523").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4524"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("4549").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4525"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4526"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("122202").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("126756"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("4527").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4528"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("4557").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4529"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4530"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("140430").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("144992"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("4531").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4532"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("4565").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4533"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4534"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("158690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("163260"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("4535").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4536"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("4573").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4537"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4538"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("176982").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("181560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("4539").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4540"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("4581").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4541"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4542"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("195306").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("199892"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("4543").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4544"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("4589").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4545"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4546"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("213662").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("218256"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("4547").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4548"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("4597").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4549"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4550"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("232050").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("236652"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("4551").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4552"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("4605").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4553"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4554"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("250470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("255080"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("4555").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4556"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("4613").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4557"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4558"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("268922").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("273540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("4559").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4560"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("4621").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4561"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4562"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("287406").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("292032"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("4563").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4564"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("4629").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4565"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4566"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("305922").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("310556"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("4567").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4568"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("4637").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4569"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4570"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("324470").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("329112"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("4571").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4572"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("4645").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4573"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4574"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("343050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("347700"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("4575").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4576"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("4653").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4577"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4578"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("361662").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("366320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("4579").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4580"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("4661").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4581"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4582"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("380306").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("384972"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("4583").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4584"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("4669").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4585"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4586"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("398982").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("403656"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("4587").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4588"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("4677").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4589"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4590"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("417690").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("422372"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("4591").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4592"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("4685").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4593"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4594"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("436430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("441120"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("4595").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4596"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("4693").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4597"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("4499").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4598"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("455202").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("459900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
}
