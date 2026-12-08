package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest013 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3700"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-3699").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3699"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3698"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-11094").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-14788"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-3697").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3696"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-3691").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3695"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3694"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-25858").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-29544"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-3693").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3692"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-3683").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3691"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3690"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-40590").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-44268"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-3689").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3688"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-3675").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3687"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3686"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-55290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-58960"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-3685").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3684"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-3667").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3683"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3682"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-69958").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-73620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-3681").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3680"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-3659").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3679"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3678"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-84594").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-88248"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-3677").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3676"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-3651").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3675"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3674"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-99198").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-102844"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-3673").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3672"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-3643").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3671"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3670"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-113770").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-117408"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-3669").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3668"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-3635").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3667"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3666"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-128310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-131940"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-3665").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3664"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-3627").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3663"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3662"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-142818").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-146440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-3661").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3660"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-3619").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3659"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3658"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-157294").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-160908"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-3657").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3656"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-3611").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3655"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3654"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-171738").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-175344"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-3653").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3652"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-3603").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3651"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3650"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-186150").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-189748"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-3649").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3648"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-3595").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3647"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3646"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-200530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-204120"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-3645").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3644"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-3587").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3643"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3642"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-214878").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-218460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-3641").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3640"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-3579").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3639"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3638"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-229194").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-232768"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-3637").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3636"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-3571").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3635"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3634"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-243478").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-247044"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-3633").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3632"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-3563").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3631"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3630"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-257730").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-261288"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-3629").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3628"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-3555").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3627"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3626"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-271950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-275500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-3625").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3624"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-3547").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3623"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3622"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-286138").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-289680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-3621").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3620"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-3539").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3619"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3618"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-300294").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-303828"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-3617").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3616"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-3531").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3615"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3614"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-314418").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-317944"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-3613").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3612"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-3523").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3611"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3610"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-328510").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-332028"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-3609").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3608"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-3515").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3607"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3606"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-342570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-346080"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-3605").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3604"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-3507").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3603"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3602"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-356598").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-360100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-3601").compareTo(actual));
 }
}
