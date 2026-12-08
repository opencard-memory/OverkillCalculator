package com.example.calculator;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import android.view.Gravity;
import java.math.BigDecimal;
public class MainActivity extends Activity {
 private TextView display;
 private String value="0", op="";
 private BigDecimal left;
 private boolean fresh=true;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  LinearLayout root=new LinearLayout(this);
  root.setOrientation(LinearLayout.VERTICAL);
  display=new TextView(this); display.setTextSize(36); display.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
  root.addView(display,new LinearLayout.LayoutParams(-1,0,2));
  String[][] keys={{"C","±","⌫","÷"},{"7","8","9","×"},{"4","5","6","-"},{"1","2","3","+"},{"0",".","=","00"}};
  for(String[] line:keys){
   LinearLayout row=new LinearLayout(this);
   root.addView(row,new LinearLayout.LayoutParams(-1,0,1));
   for(final String key:line){ Button b=new Button(this); b.setText(key); b.setTextSize(22); row.addView(b,new LinearLayout.LayoutParams(0,-1,1)); b.setOnClickListener(v->press(key)); }
  }
  setContentView(root);
  if(state!=null){value=state.getString("value","0");op=state.getString("op","");String l=state.getString("left");left=l==null?null:new BigDecimal(l);fresh=state.getBoolean("fresh",true);}
  display.setText(value);
 }
 @Override protected void onSaveInstanceState(Bundle out){super.onSaveInstanceState(out);out.putString("value",value);out.putString("op",op);out.putString("left",left==null?null:left.toString());out.putBoolean("fresh",fresh);}
 private void reset(){value="0";op="";left=null;fresh=true;}
 private void evaluate(){if(left!=null&&!op.isEmpty()){value=Engine.calculate(left,new BigDecimal(value),op).stripTrailingZeros().toPlainString();left=null;op="";}}
 private void press(String k){
  try{
   if(value.equals("Error")) reset();
   if(k.equals("C")) reset();
   else if(k.equals("=")){if(!fresh)evaluate();fresh=true;}
   else if(k.equals("+")||k.equals("-")||k.equals("×")||k.equals("÷")){if(!fresh)evaluate();left=new BigDecimal(value);op=k;fresh=true;}
   else if(k.equals("±")){value=new BigDecimal(value).negate().toPlainString();fresh=false;}
   else if(k.equals("⌫")){if(!fresh&&value.length()>1)value=value.substring(0,value.length()-1);else value="0";if(value.equals("-"))value="0";}
   else {if(fresh){value="0";fresh=false;}if(k.equals(".")){if(!value.contains("."))value+=".";}else if(value.length()<100){value=value.equals("0")?(k.equals("00")?"0":k):value+k;}}
  }catch(ArithmeticException|NumberFormatException e){reset();value="Error";}
  display.setText(value);
 }
}
