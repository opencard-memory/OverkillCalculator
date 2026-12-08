package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest090 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4000"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("4001").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4001"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4002"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("12006").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("16012"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("4003").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4004"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("4009").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4005"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4006"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("28042").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("32056"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("4007").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4008"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("4017").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4009"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4010"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("44110").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("48132"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("4011").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4012"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("4025").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4013"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4014"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("60210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("64240"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("4015").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4016"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("4033").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4017"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4018"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("76342").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("80380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("4019").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4020"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("4041").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4021"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4022"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("92506").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("96552"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("4023").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4024"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("4049").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4025"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4026"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("108702").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("112756"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("4027").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4028"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("4057").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4029"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4030"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("124930").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("128992"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("4031").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4032"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("4065").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4033"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4034"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("141190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("145260"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("4035").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4036"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("4073").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4037"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4038"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("157482").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("161560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("4039").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4040"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("4081").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4041"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4042"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("173806").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("177892"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("4043").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4044"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("4089").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4045"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4046"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("190162").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("194256"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("4047").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4048"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("4097").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4049"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4050"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("206550").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("210652"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("4051").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4052"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("4105").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4053"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4054"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("222970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("227080"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("4055").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4056"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("4113").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4057"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4058"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("239422").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("243540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("4059").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4060"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("4121").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4061"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4062"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("255906").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("260032"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("4063").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4064"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("4129").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4065"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4066"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("272422").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("276556"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("4067").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4068"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("4137").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4069"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4070"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("288970").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("293112"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("4071").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4072"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("4145").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4073"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4074"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("305550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("309700"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("4075").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4076"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("4153").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4077"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4078"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("322162").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("326320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("4079").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4080"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("4161").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4081"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4082"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("338806").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("342972"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("4083").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4084"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("4169").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4085"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4086"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("355482").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("359656"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("4087").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4088"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("4177").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4089"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4090"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("372190").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("376372"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("4091").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4092"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("4185").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4093"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4094"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("388930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("393120"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("4095").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4096"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("4193").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4097"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4098"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("405702").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("409900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("4099").compareTo(actual));
 }
}
