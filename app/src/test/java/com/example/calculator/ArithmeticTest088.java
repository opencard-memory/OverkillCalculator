package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest088 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3800"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("3801").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3801"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3802"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("11406").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("15212"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("3803").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3804"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("3809").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3805"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3806"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("26642").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("30456"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("3807").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3808"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("3817").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3809"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3810"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("41910").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("45732"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("3811").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3812"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("3825").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3813"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3814"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("57210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("61040"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("3815").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3816"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("3833").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3817"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3818"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("72542").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("76380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("3819").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3820"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("3841").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3821"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3822"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("87906").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("91752"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("3823").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3824"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("3849").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3825"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3826"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("103302").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("107156"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("3827").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3828"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("3857").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3829"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3830"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("118730").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("122592"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("3831").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3832"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("3865").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3833"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3834"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("134190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("138060"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("3835").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3836"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("3873").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3837"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3838"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("149682").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("153560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("3839").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3840"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("3881").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3841"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3842"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("165206").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("169092"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("3843").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3844"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("3889").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3845"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3846"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("180762").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("184656"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("3847").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3848"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("3897").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3849"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3850"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("196350").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("200252"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("3851").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3852"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("3905").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3853"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3854"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("211970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("215880"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("3855").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3856"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("3913").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3857"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3858"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("227622").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("231540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("3859").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3860"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("3921").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3861"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3862"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("243306").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("247232"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("3863").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3864"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("3929").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3865"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3866"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("259022").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("262956"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("3867").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3868"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("3937").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3869"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3870"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("274770").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("278712"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("3871").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3872"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("3945").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3873"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3874"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("290550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("294500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("3875").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3876"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("3953").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3877"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3878"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("306362").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("310320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("3879").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3880"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("3961").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3881"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3882"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("322206").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("326172"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("3883").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3884"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("3969").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3885"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3886"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("338082").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("342056"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("3887").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3888"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("3977").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3889"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3890"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("353990").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("357972"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("3891").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3892"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("3985").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3893"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3894"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("369930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("373920"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("3895").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3896"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("3993").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3897"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3898"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("385902").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("389900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("3899").compareTo(actual));
 }
}
