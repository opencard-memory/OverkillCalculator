package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest091 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4100"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("4101").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4101"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4102"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("12306").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("16412"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("4103").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4104"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("4109").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4105"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4106"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("28742").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("32856"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("4107").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4108"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("4117").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4109"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4110"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("45210").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("49332"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("4111").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4112"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("4125").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4113"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4114"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("61710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("65840"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("4115").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4116"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("4133").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4117"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4118"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("78242").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("82380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("4119").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4120"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("4141").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4121"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4122"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("94806").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("98952"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("4123").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4124"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("4149").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4125"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4126"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("111402").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("115556"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("4127").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4128"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("4157").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4129"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4130"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("128030").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("132192"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("4131").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4132"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("4165").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4133"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4134"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("144690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("148860"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("4135").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4136"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("4173").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4137"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4138"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("161382").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("165560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("4139").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4140"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("4181").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4141"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4142"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("178106").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("182292"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("4143").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4144"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("4189").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4145"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4146"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("194862").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("199056"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("4147").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4148"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("4197").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4149"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4150"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("211650").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("215852"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("4151").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4152"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("4205").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4153"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4154"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("228470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("232680"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("4155").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4156"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("4213").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4157"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4158"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("245322").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("249540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("4159").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4160"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("4221").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4161"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4162"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("262206").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("266432"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("4163").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4164"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("4229").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4165"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4166"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("279122").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("283356"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("4167").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4168"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("4237").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4169"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4170"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("296070").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("300312"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("4171").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4172"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("4245").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4173"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4174"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("313050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("317300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("4175").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4176"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("4253").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4177"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4178"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("330062").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("334320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("4179").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4180"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("4261").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4181"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4182"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("347106").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("351372"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("4183").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4184"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("4269").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4185"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4186"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("364182").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("368456"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("4187").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4188"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("4277").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4189"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4190"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("381290").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("385572"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("4191").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4192"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("4285").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4193"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4194"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("398430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("402720"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("4195").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4196"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("4293").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4197"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4198"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("415602").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("419900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("4199").compareTo(actual));
 }
}
