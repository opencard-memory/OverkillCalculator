package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest047 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-300"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-299").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-299"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-298"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-894").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1188"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-297").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-296"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-291").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-295"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-294"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-2058").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-2344"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-293").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-292"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-283").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-291"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-290"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-3190").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-3468"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-289").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-288"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-275").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-287"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-286"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-4290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4560"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-285").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-284"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-267").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-283"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-282"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-5358").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-5620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-281").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-280"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-259").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-279"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-278"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-6394").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-6648"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-277").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-276"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-251").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-275"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-274"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-7398").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-7644"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-273").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-272"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-243").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-271"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-270"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-8370").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-8608"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-269").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-268"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-235").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-267"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-266"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-9310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9540"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-265").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-264"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-227").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-263"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-262"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-10218").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-10440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-261").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-260"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-219").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-259"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-258"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-11094").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-11308"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-257").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-256"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-211").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-255"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-254"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-11938").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-12144"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-253").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-252"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-203").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-251"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-250"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-12750").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-12948"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-249").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-248"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-195").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-247"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-246"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-13530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-13720"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-245").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-244"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-187").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-243"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-242"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-14278").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-14460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-241").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-240"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-179").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-239"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-238"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-14994").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-15168"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-237").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-236"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-171").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-235"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-234"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-15678").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-15844"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-233").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-232"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-163").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-231"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-230"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-16330").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-16488"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-229").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-228"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-155").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-227"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-226"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-16950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-17100"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-225").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-224"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-147").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-223"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-222"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-17538").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-17680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-221").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-220"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-139").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-219"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-218"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-18094").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-18228"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-217").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-216"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-131").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-215"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-214"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-18618").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-18744"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-213").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-212"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-123").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-211"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-210"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-19110").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-19228"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-209").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-208"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-115").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-207"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-206"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-19570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-19680"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-205").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-204"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-107").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-203"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-301").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-202"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-19998").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-20100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-201").compareTo(actual));
 }
}
