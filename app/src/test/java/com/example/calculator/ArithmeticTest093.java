package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest093 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4300"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("4301").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4301"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4302"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("12906").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("17212"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("4303").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4304"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("4309").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4305"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4306"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("30142").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("34456"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("4307").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4308"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("4317").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4309"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4310"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("47410").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("51732"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("4311").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4312"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("4325").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4313"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4314"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("64710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("69040"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("4315").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4316"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("4333").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4317"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4318"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("82042").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("86380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("4319").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4320"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("4341").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4321"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4322"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("99406").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("103752"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("4323").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4324"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("4349").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4325"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4326"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("116802").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("121156"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("4327").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4328"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("4357").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4329"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4330"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("134230").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("138592"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("4331").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4332"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("4365").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4333"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4334"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("151690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("156060"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("4335").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4336"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("4373").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4337"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4338"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("169182").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("173560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("4339").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4340"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("4381").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4341"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4342"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("186706").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("191092"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("4343").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4344"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("4389").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4345"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4346"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("204262").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("208656"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("4347").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4348"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("4397").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4349"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4350"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("221850").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("226252"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("4351").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4352"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("4405").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4353"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4354"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("239470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("243880"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("4355").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4356"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("4413").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4357"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4358"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("257122").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("261540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("4359").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4360"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("4421").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4361"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4362"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("274806").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("279232"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("4363").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4364"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("4429").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4365"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4366"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("292522").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("296956"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("4367").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4368"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("4437").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4369"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4370"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("310270").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("314712"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("4371").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4372"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("4445").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4373"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4374"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("328050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("332500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("4375").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4376"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("4453").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4377"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4378"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("345862").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("350320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("4379").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4380"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("4461").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4381"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4382"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("363706").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("368172"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("4383").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4384"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("4469").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4385"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4386"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("381582").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("386056"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("4387").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4388"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("4477").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4389"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4390"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("399490").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("403972"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("4391").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4392"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("4485").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4393"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4394"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("417430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("421920"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("4395").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4396"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("4493").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4397"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("4299").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4398"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("435402").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("439900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("4399").compareTo(actual));
 }
}
