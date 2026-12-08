package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest015 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3500"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-3499").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3499"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3498"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-10494").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-13988"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-3497").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3496"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-3491").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3495"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3494"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-24458").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-27944"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-3493").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3492"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-3483").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3491"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3490"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-38390").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-41868"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-3489").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3488"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-3475").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3487"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3486"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-52290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-55760"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-3485").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3484"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-3467").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3483"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3482"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-66158").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-69620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-3481").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3480"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-3459").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3479"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3478"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-79994").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-83448"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-3477").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3476"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-3451").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3475"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3474"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-93798").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-97244"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-3473").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3472"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-3443").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3471"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3470"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-107570").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-111008"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-3469").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3468"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-3435").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3467"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3466"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-121310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-124740"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-3465").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3464"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-3427").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3463"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3462"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-135018").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-138440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-3461").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3460"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-3419").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3459"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3458"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-148694").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-152108"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-3457").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3456"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-3411").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3455"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3454"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-162338").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-165744"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-3453").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3452"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-3403").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3451"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3450"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-175950").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-179348"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-3449").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3448"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-3395").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3447"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3446"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-189530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-192920"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-3445").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3444"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-3387").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3443"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3442"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-203078").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-206460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-3441").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3440"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-3379").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3439"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3438"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-216594").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-219968"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-3437").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3436"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-3371").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3435"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3434"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-230078").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-233444"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-3433").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3432"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-3363").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3431"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3430"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-243530").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-246888"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-3429").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3428"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-3355").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3427"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3426"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-256950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-260300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-3425").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3424"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-3347").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3423"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3422"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-270338").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-273680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-3421").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3420"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-3339").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3419"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3418"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-283694").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-287028"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-3417").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3416"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-3331").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3415"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3414"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-297018").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-300344"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-3413").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3412"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-3323").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3411"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3410"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-310310").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-313628"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-3409").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3408"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-3315").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3407"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3406"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-323570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-326880"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-3405").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3404"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-3307").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3403"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-3501").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3402"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-336798").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-340100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-3401").compareTo(actual));
 }
}
