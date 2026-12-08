package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest012 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3800"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-3799").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3799"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3798"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-11394").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-15188"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-3797").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3796"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-3791").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3795"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3794"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-26558").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-30344"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-3793").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3792"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-3783").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3791"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3790"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-41690").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-45468"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-3789").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3788"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-3775").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3787"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3786"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-56790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-60560"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-3785").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3784"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-3767").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3783"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3782"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-71858").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-75620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-3781").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3780"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-3759").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3779"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3778"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-86894").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-90648"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-3777").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3776"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-3751").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3775"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3774"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-101898").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-105644"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-3773").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3772"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-3743").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3771"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3770"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-116870").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-120608"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-3769").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3768"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-3735").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3767"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3766"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-131810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-135540"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-3765").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3764"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-3727").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3763"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3762"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-146718").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-150440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-3761").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3760"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-3719").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3759"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3758"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-161594").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-165308"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-3757").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3756"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-3711").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3755"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3754"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-176438").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-180144"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-3753").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3752"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-3703").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3751"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3750"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-191250").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-194948"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-3749").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3748"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-3695").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3747"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3746"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-206030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-209720"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-3745").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3744"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-3687").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3743"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3742"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-220778").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-224460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-3741").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3740"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-3679").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3739"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3738"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-235494").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-239168"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-3737").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3736"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-3671").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3735"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3734"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-250178").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-253844"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-3733").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3732"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-3663").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3731"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3730"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-264830").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-268488"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-3729").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3728"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-3655").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3727"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3726"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-279450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-283100"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-3725").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3724"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-3647").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3723"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3722"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-294038").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-297680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-3721").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3720"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-3639").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3719"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3718"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-308594").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-312228"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-3717").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3716"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-3631").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3715"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3714"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-323118").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-326744"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-3713").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3712"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-3623").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3711"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3710"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-337610").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-341228"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-3709").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3708"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-3615").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3707"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3706"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-352070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-355680"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-3705").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3704"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-3607").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3703"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-3801").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3702"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-366498").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-370100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-3701").compareTo(actual));
 }
}
