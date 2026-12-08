package com.example.calculator;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class ArithmeticTest079 {
 @Test
 public void case000() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2900"), new BigDecimal("1"), "+");
  assertEquals(0, new BigDecimal("2901").compareTo(actual));
 }
 @Test
 public void case001() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2901"), new BigDecimal("2"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case002() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2902"), new BigDecimal("3"), "×");
  assertEquals(0, new BigDecimal("8706").compareTo(actual));
 }
 @Test
 public void case003() {
  BigDecimal actual = Engine.calculate(new BigDecimal("11612"), new BigDecimal("4"), "÷");
  assertEquals(0, new BigDecimal("2903").compareTo(actual));
 }
 @Test
 public void case004() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2904"), new BigDecimal("5"), "+");
  assertEquals(0, new BigDecimal("2909").compareTo(actual));
 }
 @Test
 public void case005() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2905"), new BigDecimal("6"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case006() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2906"), new BigDecimal("7"), "×");
  assertEquals(0, new BigDecimal("20342").compareTo(actual));
 }
 @Test
 public void case007() {
  BigDecimal actual = Engine.calculate(new BigDecimal("23256"), new BigDecimal("8"), "÷");
  assertEquals(0, new BigDecimal("2907").compareTo(actual));
 }
 @Test
 public void case008() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2908"), new BigDecimal("9"), "+");
  assertEquals(0, new BigDecimal("2917").compareTo(actual));
 }
 @Test
 public void case009() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2909"), new BigDecimal("10"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case010() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2910"), new BigDecimal("11"), "×");
  assertEquals(0, new BigDecimal("32010").compareTo(actual));
 }
 @Test
 public void case011() {
  BigDecimal actual = Engine.calculate(new BigDecimal("34932"), new BigDecimal("12"), "÷");
  assertEquals(0, new BigDecimal("2911").compareTo(actual));
 }
 @Test
 public void case012() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2912"), new BigDecimal("13"), "+");
  assertEquals(0, new BigDecimal("2925").compareTo(actual));
 }
 @Test
 public void case013() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2913"), new BigDecimal("14"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case014() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2914"), new BigDecimal("15"), "×");
  assertEquals(0, new BigDecimal("43710").compareTo(actual));
 }
 @Test
 public void case015() {
  BigDecimal actual = Engine.calculate(new BigDecimal("46640"), new BigDecimal("16"), "÷");
  assertEquals(0, new BigDecimal("2915").compareTo(actual));
 }
 @Test
 public void case016() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2916"), new BigDecimal("17"), "+");
  assertEquals(0, new BigDecimal("2933").compareTo(actual));
 }
 @Test
 public void case017() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2917"), new BigDecimal("18"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case018() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2918"), new BigDecimal("19"), "×");
  assertEquals(0, new BigDecimal("55442").compareTo(actual));
 }
 @Test
 public void case019() {
  BigDecimal actual = Engine.calculate(new BigDecimal("58380"), new BigDecimal("20"), "÷");
  assertEquals(0, new BigDecimal("2919").compareTo(actual));
 }
 @Test
 public void case020() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2920"), new BigDecimal("21"), "+");
  assertEquals(0, new BigDecimal("2941").compareTo(actual));
 }
 @Test
 public void case021() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2921"), new BigDecimal("22"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case022() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2922"), new BigDecimal("23"), "×");
  assertEquals(0, new BigDecimal("67206").compareTo(actual));
 }
 @Test
 public void case023() {
  BigDecimal actual = Engine.calculate(new BigDecimal("70152"), new BigDecimal("24"), "÷");
  assertEquals(0, new BigDecimal("2923").compareTo(actual));
 }
 @Test
 public void case024() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2924"), new BigDecimal("25"), "+");
  assertEquals(0, new BigDecimal("2949").compareTo(actual));
 }
 @Test
 public void case025() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2925"), new BigDecimal("26"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case026() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2926"), new BigDecimal("27"), "×");
  assertEquals(0, new BigDecimal("79002").compareTo(actual));
 }
 @Test
 public void case027() {
  BigDecimal actual = Engine.calculate(new BigDecimal("81956"), new BigDecimal("28"), "÷");
  assertEquals(0, new BigDecimal("2927").compareTo(actual));
 }
 @Test
 public void case028() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2928"), new BigDecimal("29"), "+");
  assertEquals(0, new BigDecimal("2957").compareTo(actual));
 }
 @Test
 public void case029() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2929"), new BigDecimal("30"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case030() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2930"), new BigDecimal("31"), "×");
  assertEquals(0, new BigDecimal("90830").compareTo(actual));
 }
 @Test
 public void case031() {
  BigDecimal actual = Engine.calculate(new BigDecimal("93792"), new BigDecimal("32"), "÷");
  assertEquals(0, new BigDecimal("2931").compareTo(actual));
 }
 @Test
 public void case032() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2932"), new BigDecimal("33"), "+");
  assertEquals(0, new BigDecimal("2965").compareTo(actual));
 }
 @Test
 public void case033() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2933"), new BigDecimal("34"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case034() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2934"), new BigDecimal("35"), "×");
  assertEquals(0, new BigDecimal("102690").compareTo(actual));
 }
 @Test
 public void case035() {
  BigDecimal actual = Engine.calculate(new BigDecimal("105660"), new BigDecimal("36"), "÷");
  assertEquals(0, new BigDecimal("2935").compareTo(actual));
 }
 @Test
 public void case036() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2936"), new BigDecimal("37"), "+");
  assertEquals(0, new BigDecimal("2973").compareTo(actual));
 }
 @Test
 public void case037() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2937"), new BigDecimal("38"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case038() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2938"), new BigDecimal("39"), "×");
  assertEquals(0, new BigDecimal("114582").compareTo(actual));
 }
 @Test
 public void case039() {
  BigDecimal actual = Engine.calculate(new BigDecimal("117560"), new BigDecimal("40"), "÷");
  assertEquals(0, new BigDecimal("2939").compareTo(actual));
 }
 @Test
 public void case040() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2940"), new BigDecimal("41"), "+");
  assertEquals(0, new BigDecimal("2981").compareTo(actual));
 }
 @Test
 public void case041() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2941"), new BigDecimal("42"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case042() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2942"), new BigDecimal("43"), "×");
  assertEquals(0, new BigDecimal("126506").compareTo(actual));
 }
 @Test
 public void case043() {
  BigDecimal actual = Engine.calculate(new BigDecimal("129492"), new BigDecimal("44"), "÷");
  assertEquals(0, new BigDecimal("2943").compareTo(actual));
 }
 @Test
 public void case044() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2944"), new BigDecimal("45"), "+");
  assertEquals(0, new BigDecimal("2989").compareTo(actual));
 }
 @Test
 public void case045() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2945"), new BigDecimal("46"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case046() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2946"), new BigDecimal("47"), "×");
  assertEquals(0, new BigDecimal("138462").compareTo(actual));
 }
 @Test
 public void case047() {
  BigDecimal actual = Engine.calculate(new BigDecimal("141456"), new BigDecimal("48"), "÷");
  assertEquals(0, new BigDecimal("2947").compareTo(actual));
 }
 @Test
 public void case048() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2948"), new BigDecimal("49"), "+");
  assertEquals(0, new BigDecimal("2997").compareTo(actual));
 }
 @Test
 public void case049() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2949"), new BigDecimal("50"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case050() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2950"), new BigDecimal("51"), "×");
  assertEquals(0, new BigDecimal("150450").compareTo(actual));
 }
 @Test
 public void case051() {
  BigDecimal actual = Engine.calculate(new BigDecimal("153452"), new BigDecimal("52"), "÷");
  assertEquals(0, new BigDecimal("2951").compareTo(actual));
 }
 @Test
 public void case052() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2952"), new BigDecimal("53"), "+");
  assertEquals(0, new BigDecimal("3005").compareTo(actual));
 }
 @Test
 public void case053() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2953"), new BigDecimal("54"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case054() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2954"), new BigDecimal("55"), "×");
  assertEquals(0, new BigDecimal("162470").compareTo(actual));
 }
 @Test
 public void case055() {
  BigDecimal actual = Engine.calculate(new BigDecimal("165480"), new BigDecimal("56"), "÷");
  assertEquals(0, new BigDecimal("2955").compareTo(actual));
 }
 @Test
 public void case056() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2956"), new BigDecimal("57"), "+");
  assertEquals(0, new BigDecimal("3013").compareTo(actual));
 }
 @Test
 public void case057() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2957"), new BigDecimal("58"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case058() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2958"), new BigDecimal("59"), "×");
  assertEquals(0, new BigDecimal("174522").compareTo(actual));
 }
 @Test
 public void case059() {
  BigDecimal actual = Engine.calculate(new BigDecimal("177540"), new BigDecimal("60"), "÷");
  assertEquals(0, new BigDecimal("2959").compareTo(actual));
 }
 @Test
 public void case060() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2960"), new BigDecimal("61"), "+");
  assertEquals(0, new BigDecimal("3021").compareTo(actual));
 }
 @Test
 public void case061() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2961"), new BigDecimal("62"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case062() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2962"), new BigDecimal("63"), "×");
  assertEquals(0, new BigDecimal("186606").compareTo(actual));
 }
 @Test
 public void case063() {
  BigDecimal actual = Engine.calculate(new BigDecimal("189632"), new BigDecimal("64"), "÷");
  assertEquals(0, new BigDecimal("2963").compareTo(actual));
 }
 @Test
 public void case064() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2964"), new BigDecimal("65"), "+");
  assertEquals(0, new BigDecimal("3029").compareTo(actual));
 }
 @Test
 public void case065() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2965"), new BigDecimal("66"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case066() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2966"), new BigDecimal("67"), "×");
  assertEquals(0, new BigDecimal("198722").compareTo(actual));
 }
 @Test
 public void case067() {
  BigDecimal actual = Engine.calculate(new BigDecimal("201756"), new BigDecimal("68"), "÷");
  assertEquals(0, new BigDecimal("2967").compareTo(actual));
 }
 @Test
 public void case068() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2968"), new BigDecimal("69"), "+");
  assertEquals(0, new BigDecimal("3037").compareTo(actual));
 }
 @Test
 public void case069() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2969"), new BigDecimal("70"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case070() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2970"), new BigDecimal("71"), "×");
  assertEquals(0, new BigDecimal("210870").compareTo(actual));
 }
 @Test
 public void case071() {
  BigDecimal actual = Engine.calculate(new BigDecimal("213912"), new BigDecimal("72"), "÷");
  assertEquals(0, new BigDecimal("2971").compareTo(actual));
 }
 @Test
 public void case072() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2972"), new BigDecimal("73"), "+");
  assertEquals(0, new BigDecimal("3045").compareTo(actual));
 }
 @Test
 public void case073() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2973"), new BigDecimal("74"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case074() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2974"), new BigDecimal("75"), "×");
  assertEquals(0, new BigDecimal("223050").compareTo(actual));
 }
 @Test
 public void case075() {
  BigDecimal actual = Engine.calculate(new BigDecimal("226100"), new BigDecimal("76"), "÷");
  assertEquals(0, new BigDecimal("2975").compareTo(actual));
 }
 @Test
 public void case076() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2976"), new BigDecimal("77"), "+");
  assertEquals(0, new BigDecimal("3053").compareTo(actual));
 }
 @Test
 public void case077() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2977"), new BigDecimal("78"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case078() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2978"), new BigDecimal("79"), "×");
  assertEquals(0, new BigDecimal("235262").compareTo(actual));
 }
 @Test
 public void case079() {
  BigDecimal actual = Engine.calculate(new BigDecimal("238320"), new BigDecimal("80"), "÷");
  assertEquals(0, new BigDecimal("2979").compareTo(actual));
 }
 @Test
 public void case080() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2980"), new BigDecimal("81"), "+");
  assertEquals(0, new BigDecimal("3061").compareTo(actual));
 }
 @Test
 public void case081() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2981"), new BigDecimal("82"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case082() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2982"), new BigDecimal("83"), "×");
  assertEquals(0, new BigDecimal("247506").compareTo(actual));
 }
 @Test
 public void case083() {
  BigDecimal actual = Engine.calculate(new BigDecimal("250572"), new BigDecimal("84"), "÷");
  assertEquals(0, new BigDecimal("2983").compareTo(actual));
 }
 @Test
 public void case084() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2984"), new BigDecimal("85"), "+");
  assertEquals(0, new BigDecimal("3069").compareTo(actual));
 }
 @Test
 public void case085() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2985"), new BigDecimal("86"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case086() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2986"), new BigDecimal("87"), "×");
  assertEquals(0, new BigDecimal("259782").compareTo(actual));
 }
 @Test
 public void case087() {
  BigDecimal actual = Engine.calculate(new BigDecimal("262856"), new BigDecimal("88"), "÷");
  assertEquals(0, new BigDecimal("2987").compareTo(actual));
 }
 @Test
 public void case088() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2988"), new BigDecimal("89"), "+");
  assertEquals(0, new BigDecimal("3077").compareTo(actual));
 }
 @Test
 public void case089() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2989"), new BigDecimal("90"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case090() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2990"), new BigDecimal("91"), "×");
  assertEquals(0, new BigDecimal("272090").compareTo(actual));
 }
 @Test
 public void case091() {
  BigDecimal actual = Engine.calculate(new BigDecimal("275172"), new BigDecimal("92"), "÷");
  assertEquals(0, new BigDecimal("2991").compareTo(actual));
 }
 @Test
 public void case092() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2992"), new BigDecimal("93"), "+");
  assertEquals(0, new BigDecimal("3085").compareTo(actual));
 }
 @Test
 public void case093() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2993"), new BigDecimal("94"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case094() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2994"), new BigDecimal("95"), "×");
  assertEquals(0, new BigDecimal("284430").compareTo(actual));
 }
 @Test
 public void case095() {
  BigDecimal actual = Engine.calculate(new BigDecimal("287520"), new BigDecimal("96"), "÷");
  assertEquals(0, new BigDecimal("2995").compareTo(actual));
 }
 @Test
 public void case096() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2996"), new BigDecimal("97"), "+");
  assertEquals(0, new BigDecimal("3093").compareTo(actual));
 }
 @Test
 public void case097() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2997"), new BigDecimal("98"), "-");
  assertEquals(0, new BigDecimal("2899").compareTo(actual));
 }
 @Test
 public void case098() {
  BigDecimal actual = Engine.calculate(new BigDecimal("2998"), new BigDecimal("99"), "×");
  assertEquals(0, new BigDecimal("296802").compareTo(actual));
 }
 @Test
 public void case099() {
  BigDecimal actual = Engine.calculate(new BigDecimal("299900"), new BigDecimal("100"), "÷");
  assertEquals(0, new BigDecimal("2999").compareTo(actual));
 }
}
