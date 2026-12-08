package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest039 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1100"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-1099").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1099"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1098"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-3294").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4388"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-1097").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1096"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-1091").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1095"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1094"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-7658").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-8744"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-1093").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1092"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-1083").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1091"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1090"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-11990").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-13068"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-1089").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1088"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-1075").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1087"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1086"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-16290").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-17360"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-1085").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1084"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-1067").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1083"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1082"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-20558").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-21620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-1081").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1080"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-1059").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1079"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1078"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-24794").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-25848"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-1077").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1076"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-1051").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1075"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1074"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-28998").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-30044"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-1073").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1072"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-1043").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1071"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1070"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-33170").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-34208"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-1069").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1068"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-1035").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1067"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1066"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-37310").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-38340"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-1065").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1064"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-1027").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1063"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1062"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-41418").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-42440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-1061").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1060"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-1019").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1059"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1058"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-45494").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-46508"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-1057").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1056"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-1011").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1055"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1054"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-49538").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-50544"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-1053").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1052"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-1003").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1051"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1050"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-53550").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-54548"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-1049").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1048"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-995").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1047"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1046"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-57530").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-58520"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-1045").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1044"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-987").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1043"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1042"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-61478").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-62460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-1041").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1040"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-979").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1039"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1038"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-65394").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-66368"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-1037").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1036"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-971").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1035"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1034"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-69278").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-70244"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-1033").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1032"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-963").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1031"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1030"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-73130").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-74088"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-1029").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1028"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-955").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1027"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1026"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-76950").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-77900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-1025").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1024"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-947").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1023"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1022"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-80738").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-81680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-1021").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1020"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-939").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1019"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1018"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-84494").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-85428"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-1017").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1016"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-931").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1015"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1014"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-88218").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-89144"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-1013").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1012"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-923").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1011"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1010"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-91910").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-92828"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-1009").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1008"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-915").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1007"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1006"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-95570").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-96480"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-1005").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1004"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-907").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1003"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1002"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-99198").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-100100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-1001").compareTo(actual));
 }
}
