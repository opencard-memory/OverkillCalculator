package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest038 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1200"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-1199").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1199"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1198"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-3594").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-4788"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-1197").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1196"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-1191").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1195"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1194"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-8358").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-9544"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-1193").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1192"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-1183").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1191"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1190"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-13090").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-14268"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-1189").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1188"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-1175").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1187"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1186"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-17790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-18960"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-1185").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1184"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-1167").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1183"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1182"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-22458").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-23620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-1181").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1180"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-1159").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1179"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1178"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-27094").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-28248"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-1177").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1176"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-1151").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1175"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1174"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-31698").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-32844"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-1173").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1172"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-1143").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1171"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1170"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-36270").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-37408"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-1169").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1168"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-1135").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1167"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1166"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-40810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-41940"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-1165").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1164"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-1127").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1163"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1162"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-45318").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-46440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-1161").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1160"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-1119").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1159"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1158"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-49794").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-50908"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-1157").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1156"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-1111").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1155"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1154"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-54238").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-55344"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-1153").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1152"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-1103").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1151"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1150"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-58650").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-59748"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-1149").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1148"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-1095").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1147"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1146"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-63030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-64120"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-1145").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1144"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-1087").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1143"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1142"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-67378").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-68460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-1141").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1140"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-1079").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1139"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1138"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-71694").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-72768"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-1137").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1136"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-1071").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1135"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1134"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-75978").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-77044"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-1133").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1132"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-1063").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1131"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1130"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-80230").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-81288"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-1129").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1128"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-1055").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1127"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1126"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-84450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-85500"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-1125").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1124"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-1047").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1123"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1122"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-88638").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-89680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-1121").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1120"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-1039").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1119"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1118"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-92794").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-93828"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-1117").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1116"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-1031").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1115"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1114"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-96918").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-97944"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-1113").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1112"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-1023").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1111"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1110"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-101010").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-102028"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-1109").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1108"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-1015").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1107"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1106"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-105070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-106080"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-1105").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1104"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-1007").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1103"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-1201").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1102"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-109098").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-110100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-1101").compareTo(actual));
 }
}
