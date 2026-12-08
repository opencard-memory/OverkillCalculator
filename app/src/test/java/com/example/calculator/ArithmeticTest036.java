package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest036 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1400"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-1399").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1399"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1398"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-4194").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-5588"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-1397").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1396"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-1391").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1395"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1394"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-9758").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-11144"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-1393").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1392"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-1383").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1391"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1390"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-15290").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-16668"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-1389").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1388"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-1375").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1387"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1386"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-20790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-22160"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-1385").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1384"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-1367").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1383"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1382"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-26258").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-27620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-1381").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1380"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-1359").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1379"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1378"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-31694").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-33048"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-1377").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1376"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-1351").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1375"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1374"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-37098").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-38444"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-1373").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1372"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-1343").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1371"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1370"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-42470").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-43808"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-1369").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1368"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-1335").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1367"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1366"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-47810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-49140"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-1365").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1364"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-1327").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1363"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1362"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-53118").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-54440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-1361").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1360"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-1319").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1359"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1358"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-58394").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-59708"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-1357").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1356"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-1311").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1355"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1354"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-63638").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-64944"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-1353").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1352"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-1303").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1351"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1350"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-68850").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-70148"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-1349").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1348"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-1295").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1347"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1346"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-74030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-75320"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-1345").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1344"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-1287").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1343"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1342"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-79178").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-80460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-1341").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1340"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-1279").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1339"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1338"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-84294").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-85568"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-1337").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1336"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-1271").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1335"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1334"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-89378").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-90644"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-1333").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1332"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-1263").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1331"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1330"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-94430").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-95688"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-1329").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1328"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-1255").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1327"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1326"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-99450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-100700"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-1325").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1324"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-1247").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1323"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1322"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-104438").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-105680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-1321").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1320"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-1239").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1319"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1318"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-109394").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-110628"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-1317").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1316"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-1231").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1315"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1314"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-114318").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-115544"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-1313").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1312"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-1223").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1311"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1310"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-119210").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-120428"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-1309").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1308"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-1215").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1307"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1306"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-124070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-125280"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-1305").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1304"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-1207").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1303"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-1401").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1302"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-128898").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-130100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-1301").compareTo(actual));
 }
}
