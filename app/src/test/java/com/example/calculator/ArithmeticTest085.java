package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest085 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3500"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("3501").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3501"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3502"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("10506").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("14012"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("3503").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3504"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("3509").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3505"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3506"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("24542").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("28056"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("3507").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3508"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("3517").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3509"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3510"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("38610").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("42132"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("3511").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3512"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("3525").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3513"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3514"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("52710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("56240"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("3515").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3516"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("3533").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3517"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3518"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("66842").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("70380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("3519").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3520"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("3541").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3521"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3522"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("81006").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("84552"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("3523").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3524"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("3549").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3525"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3526"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("95202").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("98756"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("3527").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3528"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("3557").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3529"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3530"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("109430").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("112992"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("3531").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3532"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("3565").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3533"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3534"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("123690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("127260"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("3535").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3536"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("3573").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3537"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3538"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("137982").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("141560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("3539").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3540"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("3581").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3541"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3542"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("152306").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("155892"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("3543").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3544"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("3589").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3545"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3546"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("166662").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("170256"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("3547").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3548"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("3597").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3549"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3550"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("181050").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("184652"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("3551").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3552"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("3605").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3553"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3554"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("195470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("199080"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("3555").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3556"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("3613").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3557"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3558"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("209922").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("213540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("3559").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3560"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("3621").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3561"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3562"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("224406").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("228032"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("3563").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3564"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("3629").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3565"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3566"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("238922").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("242556"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("3567").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3568"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("3637").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3569"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3570"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("253470").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("257112"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("3571").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3572"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("3645").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3573"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3574"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("268050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("271700"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("3575").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3576"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("3653").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3577"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3578"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("282662").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("286320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("3579").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3580"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("3661").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3581"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3582"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("297306").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("300972"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("3583").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3584"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("3669").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3585"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3586"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("311982").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("315656"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("3587").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3588"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("3677").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3589"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3590"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("326690").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("330372"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("3591").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3592"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("3685").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3593"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3594"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("341430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("345120"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("3595").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3596"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("3693").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3597"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("3499").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3598"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("356202").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("359900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("3599").compareTo(actual));
 }
}
