package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest089 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3900"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("3901").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3901"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3902"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("11706").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("15612"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("3903").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3904"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("3909").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3905"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3906"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("27342").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("31256"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("3907").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3908"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("3917").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3909"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3910"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("43010").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("46932"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("3911").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3912"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("3925").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3913"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3914"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("58710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("62640"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("3915").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3916"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("3933").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3917"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3918"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("74442").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("78380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("3919").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3920"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("3941").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3921"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3922"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("90206").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("94152"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("3923").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3924"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("3949").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3925"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3926"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("106002").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("109956"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("3927").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3928"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("3957").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3929"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3930"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("121830").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("125792"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("3931").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3932"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("3965").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3933"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3934"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("137690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("141660"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("3935").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3936"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("3973").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3937"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3938"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("153582").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("157560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("3939").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3940"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("3981").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3941"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3942"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("169506").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("173492"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("3943").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3944"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("3989").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3945"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3946"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("185462").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("189456"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("3947").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3948"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("3997").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3949"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3950"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("201450").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("205452"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("3951").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3952"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("4005").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3953"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3954"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("217470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("221480"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("3955").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3956"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("4013").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3957"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3958"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("233522").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("237540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("3959").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3960"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("4021").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3961"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3962"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("249606").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("253632"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("3963").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3964"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("4029").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3965"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3966"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("265722").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("269756"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("3967").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3968"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("4037").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3969"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3970"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("281870").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("285912"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("3971").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3972"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("4045").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3973"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3974"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("298050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("302100"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("3975").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3976"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("4053").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3977"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3978"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("314262").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("318320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("3979").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3980"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("4061").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3981"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3982"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("330506").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("334572"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("3983").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3984"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("4069").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3985"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3986"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("346782").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("350856"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("3987").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3988"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("4077").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3989"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3990"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("363090").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("367172"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("3991").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3992"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("4085").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3993"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3994"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("379430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("383520"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("3995").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3996"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("4093").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3997"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3998"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("395802").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("399900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("3999").compareTo(actual));
 }
}
