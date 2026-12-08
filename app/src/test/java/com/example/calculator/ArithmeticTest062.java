package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest062 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1200"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("1201").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1201"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1202"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("3606").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("4812"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("1203").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1204"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("1209").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1205"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1206"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("8442").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("9656"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("1207").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1208"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("1217").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1209"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1210"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("13310").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("14532"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("1211").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1212"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("1225").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1213"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1214"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("18210").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("19440"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("1215").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1216"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("1233").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1217"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1218"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("23142").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("24380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("1219").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1220"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("1241").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1221"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1222"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("28106").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("29352"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("1223").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1224"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("1249").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1225"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1226"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("33102").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("34356"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("1227").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1228"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("1257").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1229"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1230"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("38130").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("39392"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("1231").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1232"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("1265").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1233"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1234"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("43190").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("44460"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("1235").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1236"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("1273").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1237"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1238"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("48282").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("49560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("1239").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1240"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("1281").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1241"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1242"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("53406").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("54692"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("1243").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1244"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("1289").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1245"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1246"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("58562").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("59856"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("1247").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1248"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("1297").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1249"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1250"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("63750").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("65052"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("1251").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1252"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("1305").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1253"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1254"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("68970").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("70280"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("1255").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1256"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("1313").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1257"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1258"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("74222").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("75540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("1259").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1260"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("1321").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1261"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1262"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("79506").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("80832"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("1263").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1264"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("1329").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1265"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1266"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("84822").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("86156"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("1267").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1268"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("1337").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1269"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1270"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("90170").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("91512"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("1271").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1272"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("1345").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1273"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1274"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("95550").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("96900"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("1275").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1276"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("1353").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1277"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1278"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("100962").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("102320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("1279").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1280"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("1361").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1281"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1282"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("106406").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("107772"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("1283").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1284"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("1369").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1285"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1286"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("111882").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("113256"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("1287").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1288"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("1377").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1289"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1290"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("117390").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("118772"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("1291").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1292"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("1385").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1293"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1294"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("122930").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("124320"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("1295").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1296"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("1393").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1297"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("1199").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("1298"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("128502").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("129900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("1299").compareTo(actual));
 }
}
