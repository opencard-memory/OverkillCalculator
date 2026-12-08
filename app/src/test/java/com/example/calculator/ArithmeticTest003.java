package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest003 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4700"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-4699").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4699"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4698"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-14094").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-18788"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-4697").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4696"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-4691").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4695"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4694"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-32858").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-37544"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-4693").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4692"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-4683").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4691"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4690"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-51590").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-56268"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-4689").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4688"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-4675").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4687"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4686"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-70290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-74960"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-4685").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4684"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-4667").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4683"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4682"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-88958").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-93620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-4681").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4680"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-4659").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4679"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4678"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-107594").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-112248"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-4677").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4676"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-4651").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4675"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4674"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-126198").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-130844"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-4673").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4672"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-4643").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4671"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4670"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-144770").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-149408"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-4669").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4668"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-4635").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4667"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4666"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-163310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-167940"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-4665").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4664"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-4627").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4663"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4662"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-181818").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-186440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-4661").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4660"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-4619").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4659"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4658"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-200294").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-204908"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-4657").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4656"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-4611").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4655"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4654"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-218738").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-223344"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-4653").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4652"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-4603").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4651"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4650"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-237150").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-241748"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-4649").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4648"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-4595").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4647"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4646"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-255530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-260120"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-4645").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4644"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-4587").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4643"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4642"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-273878").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-278460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-4641").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4640"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-4579").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4639"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4638"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-292194").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-296768"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-4637").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4636"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-4571").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4635"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4634"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-310478").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-315044"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-4633").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4632"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-4563").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4631"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4630"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-328730").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-333288"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-4629").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4628"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-4555").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4627"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4626"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-346950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-351500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-4625").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4624"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-4547").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4623"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4622"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-365138").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-369680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-4621").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4620"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-4539").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4619"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4618"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-383294").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-387828"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-4617").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4616"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-4531").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4615"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4614"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-401418").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-405944"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-4613").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4612"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-4523").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4611"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4610"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-419510").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-424028"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-4609").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4608"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-4515").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4607"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4606"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-437570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-442080"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-4605").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4604"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-4507").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4603"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-4701").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4602"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-455598").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-460100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-4601").compareTo(actual));
 }
}
