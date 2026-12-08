package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest087 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3700"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("3701").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3701"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3702"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("11106").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("14812"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("3703").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3704"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("3709").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3705"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3706"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("25942").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("29656"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("3707").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3708"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("3717").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3709"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3710"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("40810").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("44532"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("3711").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3712"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("3725").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3713"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3714"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("55710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("59440"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("3715").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3716"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("3733").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3717"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3718"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("70642").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("74380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("3719").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3720"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("3741").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3721"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3722"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("85606").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("89352"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("3723").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3724"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("3749").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3725"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3726"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("100602").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("104356"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("3727").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3728"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("3757").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3729"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3730"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("115630").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("119392"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("3731").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3732"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("3765").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3733"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3734"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("130690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("134460"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("3735").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3736"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("3773").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3737"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3738"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("145782").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("149560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("3739").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3740"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("3781").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3741"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3742"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("160906").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("164692"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("3743").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3744"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("3789").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3745"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3746"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("176062").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("179856"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("3747").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3748"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("3797").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3749"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3750"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("191250").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("195052"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("3751").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3752"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("3805").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3753"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3754"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("206470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("210280"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("3755").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3756"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("3813").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3757"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3758"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("221722").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("225540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("3759").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3760"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("3821").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3761"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3762"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("237006").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("240832"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("3763").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3764"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("3829").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3765"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3766"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("252322").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("256156"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("3767").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3768"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("3837").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3769"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3770"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("267670").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("271512"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("3771").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3772"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("3845").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3773"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3774"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("283050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("286900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("3775").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3776"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("3853").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3777"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3778"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("298462").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("302320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("3779").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3780"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("3861").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3781"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3782"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("313906").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("317772"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("3783").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3784"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("3869").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3785"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3786"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("329382").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("333256"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("3787").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3788"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("3877").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3789"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3790"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("344890").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("348772"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("3791").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3792"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("3885").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3793"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3794"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("360430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("364320"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("3795").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3796"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("3893").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3797"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("3699").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("3798"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("376002").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("379900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("3799").compareTo(actual));
 }
}
