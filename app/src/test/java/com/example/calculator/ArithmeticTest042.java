package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest042 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-800"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-799").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-799"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-798"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-2394").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3188"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-797").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-796"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-791").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-795"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-794"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-5558").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-6344"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-793").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-792"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-783").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-791"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-790"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-8690").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9468"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-789").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-788"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-775").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-787"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-786"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-11790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-12560"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-785").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-784"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-767").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-783"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-782"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-14858").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-15620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-781").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-780"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-759").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-779"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-778"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-17894").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-18648"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-777").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-776"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-751").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-775"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-774"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-20898").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-21644"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-773").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-772"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-743").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-771"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-770"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-23870").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-24608"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-769").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-768"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-735").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-767"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-766"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-26810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-27540"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-765").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-764"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-727").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-763"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-762"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-29718").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-30440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-761").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-760"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-719").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-759"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-758"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-32594").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-33308"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-757").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-756"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-711").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-755"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-754"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-35438").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-36144"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-753").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-752"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-703").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-751"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-750"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-38250").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-38948"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-749").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-748"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-695").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-747"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-746"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-41030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-41720"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-745").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-744"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-687").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-743"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-742"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-43778").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-44460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-741").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-740"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-679").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-739"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-738"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-46494").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-47168"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-737").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-736"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-671").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-735"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-734"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-49178").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-49844"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-733").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-732"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-663").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-731"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-730"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-51830").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-52488"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-729").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-728"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-655").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-727"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-726"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-54450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-55100"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-725").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-724"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-647").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-723"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-722"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-57038").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-57680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-721").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-720"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-639").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-719"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-718"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-59594").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-60228"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-717").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-716"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-631").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-715"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-714"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-62118").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-62744"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-713").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-712"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-623").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-711"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-710"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-64610").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-65228"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-709").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-708"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-615").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-707"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-706"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-67070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-67680"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-705").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-704"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-607").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-703"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-801").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-702"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-69498").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-70100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-701").compareTo(actual));
 }
}
