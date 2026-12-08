package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest043 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-700"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-699").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-699"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-698"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-2094").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2788"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-697").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-696"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-691").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-695"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-694"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-4858").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-5544"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-693").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-692"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-683").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-691"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-690"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-7590").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-8268"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-689").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-688"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-675").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-687"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-686"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-10290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-10960"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-685").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-684"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-667").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-683"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-682"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-12958").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-13620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-681").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-680"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-659").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-679"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-678"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-15594").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-16248"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-677").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-676"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-651").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-675"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-674"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-18198").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-18844"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-673").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-672"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-643").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-671"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-670"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-20770").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-21408"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-669").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-668"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-635").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-667"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-666"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-23310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-23940"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-665").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-664"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-627").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-663"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-662"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-25818").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-26440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-661").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-660"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-619").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-659"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-658"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-28294").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-28908"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-657").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-656"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-611").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-655"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-654"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-30738").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-31344"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-653").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-652"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-603").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-651"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-650"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-33150").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-33748"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-649").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-648"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-595").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-647"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-646"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-35530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-36120"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-645").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-644"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-587").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-643"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-642"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-37878").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-38460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-641").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-640"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-579").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-639"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-638"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-40194").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-40768"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-637").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-636"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-571").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-635"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-634"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-42478").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-43044"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-633").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-632"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-563").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-631"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-630"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-44730").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-45288"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-629").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-628"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-555").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-627"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-626"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-46950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-47500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-625").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-624"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-547").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-623"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-622"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-49138").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-49680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-621").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-620"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-539").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-619"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-618"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-51294").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-51828"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-617").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-616"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-531").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-615"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-614"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-53418").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-53944"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-613").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-612"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-523").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-611"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-610"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-55510").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-56028"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-609").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-608"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-515").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-607"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-606"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-57570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-58080"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-605").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-604"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-507").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-603"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-602"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-59598").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-60100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
}
