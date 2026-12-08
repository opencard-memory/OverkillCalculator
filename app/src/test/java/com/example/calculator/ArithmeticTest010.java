package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest010 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4000"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-3999").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3999"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3998"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-11994").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-15988"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-3997").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3996"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-3991").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3995"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3994"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-27958").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-31944"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-3993").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3992"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-3983").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3991"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3990"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-43890").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-47868"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-3989").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3988"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-3975").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3987"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3986"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-59790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-63760"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-3985").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3984"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-3967").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3983"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3982"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-75658").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-79620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-3981").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3980"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-3959").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3979"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3978"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-91494").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-95448"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-3977").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3976"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-3951").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3975"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3974"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-107298").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-111244"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-3973").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3972"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-3943").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3971"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3970"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-123070").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-127008"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-3969").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3968"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-3935").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3967"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3966"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-138810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-142740"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-3965").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3964"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-3927").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3963"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3962"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-154518").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-158440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-3961").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3960"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-3919").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3959"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3958"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-170194").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-174108"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-3957").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3956"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-3911").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3955"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3954"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-185838").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-189744"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-3953").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3952"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-3903").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3951"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3950"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-201450").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-205348"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-3949").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3948"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-3895").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3947"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3946"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-217030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-220920"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-3945").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3944"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-3887").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3943"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3942"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-232578").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-236460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-3941").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3940"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-3879").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3939"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3938"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-248094").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-251968"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-3937").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3936"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-3871").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3935"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3934"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-263578").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-267444"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-3933").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3932"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-3863").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3931"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3930"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-279030").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-282888"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-3929").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3928"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-3855").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3927"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3926"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-294450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-298300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-3925").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3924"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-3847").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3923"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3922"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-309838").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-313680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-3921").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3920"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-3839").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3919"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3918"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-325194").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-329028"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-3917").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3916"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-3831").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3915"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3914"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-340518").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-344344"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-3913").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3912"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-3823").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3911"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3910"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-355810").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-359628"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-3909").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3908"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-3815").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3907"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3906"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-371070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-374880"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-3905").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3904"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-3807").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3903"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-4001").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3902"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-386298").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-390100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-3901").compareTo(actual));
 }
}
