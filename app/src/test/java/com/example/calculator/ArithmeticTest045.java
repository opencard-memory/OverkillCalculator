package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest045 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-500"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-499").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-499"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-498"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-1494").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1988"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-497").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-496"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-491").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-495"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-494"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-3458").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3944"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-493").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-492"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-483").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-491"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-490"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-5390").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-5868"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-489").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-488"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-475").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-487"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-486"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-7290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-7760"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-485").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-484"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-467").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-483"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-482"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-9158").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-481").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-480"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-459").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-479"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-478"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-10994").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-11448"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-477").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-476"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-451").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-475"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-474"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-12798").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-13244"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-473").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-472"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-443").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-471"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-470"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-14570").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-15008"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-469").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-468"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-435").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-467"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-466"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-16310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-16740"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-465").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-464"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-427").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-463"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-462"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-18018").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-18440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-461").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-460"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-419").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-459"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-458"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-19694").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-20108"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-457").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-456"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-411").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-455"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-454"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-21338").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-21744"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-453").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-452"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-403").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-451"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-450"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-22950").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-23348"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-449").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-448"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-395").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-447"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-446"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-24530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-24920"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-445").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-444"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-387").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-443"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-442"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-26078").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-26460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-441").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-440"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-379").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-439"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-438"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-27594").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-27968"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-437").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-436"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-371").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-435"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-434"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-29078").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-29444"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-433").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-432"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-363").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-431"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-430"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-30530").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-30888"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-429").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-428"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-355").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-427"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-426"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-31950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-32300"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-425").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-424"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-347").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-423"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-422"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-33338").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-33680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-421").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-420"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-339").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-419"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-418"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-34694").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-35028"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-417").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-416"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-331").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-415"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-414"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-36018").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-36344"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-413").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-412"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-323").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-411"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-410"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-37310").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-37628"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-409").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-408"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-315").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-407"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-406"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-38570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-38880"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-405").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-404"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-307").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-403"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-402"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-39798").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-40100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-401").compareTo(actual));
 }
}
