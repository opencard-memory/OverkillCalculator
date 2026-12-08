package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest092 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4200"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("4201").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4201"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4202"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("12606").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("16812"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("4203").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4204"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("4209").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4205"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4206"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("29442").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("33656"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("4207").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4208"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("4217").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4209"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4210"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("46310").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("50532"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("4211").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4212"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("4225").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4213"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4214"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("63210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("67440"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("4215").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4216"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("4233").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4217"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4218"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("80142").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("84380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("4219").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4220"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("4241").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4221"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4222"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("97106").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("101352"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("4223").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4224"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("4249").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4225"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4226"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("114102").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("118356"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("4227").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4228"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("4257").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4229"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4230"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("131130").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("135392"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("4231").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4232"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("4265").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4233"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4234"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("148190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("152460"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("4235").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4236"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("4273").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4237"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4238"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("165282").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("169560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("4239").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4240"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("4281").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4241"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4242"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("182406").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("186692"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("4243").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4244"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("4289").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4245"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4246"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("199562").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("203856"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("4247").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4248"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("4297").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4249"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4250"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("216750").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("221052"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("4251").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4252"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("4305").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4253"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4254"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("233970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("238280"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("4255").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4256"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("4313").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4257"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4258"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("251222").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("255540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("4259").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4260"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("4321").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4261"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4262"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("268506").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("272832"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("4263").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4264"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("4329").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4265"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4266"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("285822").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("290156"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("4267").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4268"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("4337").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4269"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4270"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("303170").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("307512"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("4271").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4272"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("4345").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4273"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4274"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("320550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("324900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("4275").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4276"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("4353").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4277"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4278"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("337962").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("342320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("4279").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4280"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("4361").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4281"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4282"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("355406").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("359772"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("4283").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4284"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("4369").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4285"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4286"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("372882").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("377256"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("4287").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4288"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("4377").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4289"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4290"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("390390").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("394772"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("4291").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4292"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("4385").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4293"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4294"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("407930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("412320"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("4295").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4296"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("4393").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4297"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4298"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("425502").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("429900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
}
