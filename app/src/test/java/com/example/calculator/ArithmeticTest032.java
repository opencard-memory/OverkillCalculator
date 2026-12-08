package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest032 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1800"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("-1799").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1799"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1798"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("-5394").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-7188"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("-1797").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1796"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("-1791").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1795"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1794"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("-12558").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-14344"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("-1793").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1792"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("-1783").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1791"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1790"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("-19690").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-21468"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("-1789").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1788"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("-1775").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1787"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1786"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("-26790").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-28560"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("-1785").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1784"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("-1767").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1783"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1782"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("-33858").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-35620"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("-1781").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1780"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("-1759").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1779"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1778"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("-40894").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-42648"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("-1777").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1776"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("-1751").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1775"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1774"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("-47898").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-49644"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("-1773").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1772"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("-1743").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1771"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1770"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("-54870").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-56608"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("-1769").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1768"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("-1735").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1767"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1766"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("-61810").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-63540"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("-1765").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1764"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("-1727").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1763"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1762"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("-68718").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-70440"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("-1761").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1760"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("-1719").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1759"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1758"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("-75594").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-77308"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("-1757").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1756"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("-1711").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1755"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1754"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("-82438").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-84144"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("-1753").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1752"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("-1703").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1751"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1750"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("-89250").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-90948"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("-1749").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1748"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("-1695").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1747"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1746"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("-96030").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-97720"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("-1745").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1744"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("-1687").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1743"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1742"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("-102778").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-104460"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("-1741").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1740"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("-1679").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1739"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1738"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("-109494").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-111168"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("-1737").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1736"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("-1671").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1735"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1734"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("-116178").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-117844"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("-1733").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1732"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("-1663").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1731"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1730"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("-122830").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-124488"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("-1729").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1728"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("-1655").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1727"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1726"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("-129450").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-131100"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("-1725").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1724"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("-1647").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1723"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1722"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("-136038").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-137680"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("-1721").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1720"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("-1639").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1719"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1718"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("-142594").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-144228"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("-1717").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1716"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("-1631").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1715"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1714"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("-149118").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-150744"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("-1713").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1712"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("-1623").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1711"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1710"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("-155610").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-157228"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("-1709").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1708"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("-1615").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1707"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1706"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("-162070").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-163680"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("-1705").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1704"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("-1607").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1703"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("-1801").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-1702"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("-168498").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("-170100"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("-1701").compareTo(actual));
 }
}
