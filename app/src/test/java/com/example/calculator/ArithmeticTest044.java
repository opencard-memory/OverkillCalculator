package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest044 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-600"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-599").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-599"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-598"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-1794").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2388"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-597").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-596"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-591").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-595"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-594"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-4158").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4744"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-593").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-592"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-583").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-591"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-590"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-6490").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-7068"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-589").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-588"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-575").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-587"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-586"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-8790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9360"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-585").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-584"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-567").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-583"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-582"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-11058").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-11620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-581").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-580"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-559").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-579"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-578"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-13294").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-13848"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-577").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-576"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-551").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-575"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-574"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-15498").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-16044"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-573").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-572"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-543").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-571"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-570"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-17670").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-18208"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-569").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-568"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-535").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-567"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-566"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-19810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-20340"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-565").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-564"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-527").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-563"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-562"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-21918").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-22440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-561").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-560"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-519").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-559"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-558"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-23994").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-24508"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-557").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-556"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-511").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-555"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-554"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-26038").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-26544"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-553").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-552"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-503").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-551"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-550"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-28050").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-28548"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-549").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-548"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-495").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-547"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-546"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-30030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-30520"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-545").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-544"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-487").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-543"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-542"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-31978").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-32460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-541").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-540"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-479").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-539"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-538"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-33894").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-34368"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-537").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-536"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-471").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-535"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-534"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-35778").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-36244"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-533").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-532"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-463").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-531"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-530"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-37630").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-38088"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-529").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-528"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-455").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-527"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-526"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-39450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-39900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-525").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-524"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-447").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-523"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-522"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-41238").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-41680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-521").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-520"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-439").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-519"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-518"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-42994").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-43428"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-517").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-516"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-431").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-515"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-514"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-44718").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-45144"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-513").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-512"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-423").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-511"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-510"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-46410").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-46828"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-509").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-508"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-415").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-507"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-506"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-48070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-48480"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-505").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-504"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-407").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-503"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-601").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-502"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-49698").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-50100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-501").compareTo(actual));
 }
}
