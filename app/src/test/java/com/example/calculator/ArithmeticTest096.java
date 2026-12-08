package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest096 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4600"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("4601").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4601"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4602"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("13806").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("18412"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("4603").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4604"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("4609").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4605"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4606"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("32242").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("36856"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("4607").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4608"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("4617").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4609"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4610"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("50710").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("55332"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("4611").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4612"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("4625").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4613"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4614"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("69210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("73840"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("4615").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4616"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("4633").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4617"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4618"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("87742").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("92380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("4619").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4620"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("4641").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4621"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4622"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("106306").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("110952"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("4623").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4624"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("4649").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4625"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4626"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("124902").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("129556"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("4627").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4628"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("4657").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4629"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4630"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("143530").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("148192"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("4631").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4632"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("4665").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4633"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4634"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("162190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("166860"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("4635").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4636"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("4673").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4637"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4638"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("180882").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("185560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("4639").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4640"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("4681").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4641"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4642"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("199606").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("204292"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("4643").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4644"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("4689").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4645"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4646"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("218362").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("223056"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("4647").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4648"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("4697").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4649"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4650"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("237150").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("241852"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("4651").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4652"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("4705").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4653"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4654"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("255970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("260680"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("4655").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4656"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("4713").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4657"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4658"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("274822").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("279540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("4659").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4660"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("4721").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4661"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4662"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("293706").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("298432"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("4663").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4664"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("4729").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4665"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4666"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("312622").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("317356"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("4667").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4668"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("4737").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4669"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4670"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("331570").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("336312"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("4671").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4672"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("4745").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4673"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4674"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("350550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("355300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("4675").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4676"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("4753").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4677"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4678"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("369562").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("374320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("4679").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4680"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("4761").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4681"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4682"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("388606").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("393372"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("4683").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4684"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("4769").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4685"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4686"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("407682").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("412456"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("4687").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4688"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("4777").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4689"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4690"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("426790").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("431572"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("4691").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4692"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("4785").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4693"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4694"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("445930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("450720"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("4695").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4696"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("4793").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4697"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("4599").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4698"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("465102").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("469900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("4699").compareTo(actual));
 }
}
