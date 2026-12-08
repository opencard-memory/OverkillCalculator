package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest005 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4500"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-4499").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4499"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4498"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-13494").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-17988"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-4497").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4496"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-4491").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4495"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4494"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-31458").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-35944"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-4493").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4492"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-4483").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4491"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4490"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-49390").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-53868"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-4489").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4488"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-4475").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4487"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4486"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-67290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-71760"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-4485").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4484"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-4467").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4483"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4482"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-85158").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-89620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-4481").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4480"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-4459").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4479"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4478"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-102994").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-107448"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-4477").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4476"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-4451").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4475"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4474"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-120798").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-125244"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-4473").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4472"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-4443").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4471"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4470"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-138570").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-143008"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-4469").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4468"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-4435").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4467"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4466"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-156310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-160740"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-4465").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4464"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-4427").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4463"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4462"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-174018").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-178440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-4461").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4460"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-4419").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4459"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4458"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-191694").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-196108"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-4457").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4456"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-4411").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4455"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4454"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-209338").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-213744"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-4453").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4452"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-4403").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4451"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4450"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-226950").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-231348"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-4449").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4448"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-4395").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4447"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4446"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-244530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-248920"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-4445").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4444"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-4387").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4443"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4442"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-262078").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-266460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-4441").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4440"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-4379").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4439"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4438"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-279594").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-283968"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-4437").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4436"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-4371").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4435"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4434"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-297078").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-301444"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-4433").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4432"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-4363").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4431"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4430"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-314530").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-318888"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-4429").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4428"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-4355").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4427"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4426"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-331950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-336300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-4425").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4424"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-4347").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4423"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4422"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-349338").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-353680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-4421").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4420"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-4339").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4419"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4418"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-366694").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-371028"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-4417").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4416"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-4331").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4415"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4414"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-384018").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-388344"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-4413").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4412"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-4323").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4411"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4410"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-401310").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-405628"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-4409").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4408"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-4315").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4407"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4406"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-418570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-422880"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-4405").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4404"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-4307").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4403"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-4501").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4402"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-435798").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-440100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-4401").compareTo(actual));
 }
}
