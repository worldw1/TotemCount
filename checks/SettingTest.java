package dev.worldw1.totemcount;

public class SettingTest {
  public static void main(String[] args) {
    assert Setting.parse(" 008 ",5,0,10)==8;
    assert Setting.parse("True",0,0,1)==1;
    assert Setting.parse("false",1,0,1)==0;
    assert Setting.parse("0xff00cc",0,0,0xffffff)==0xff00cc;
    assert Setting.parse("-99",1,-10,10)==-10;
    assert Setting.parse("999",1,-10,10)==10;
    assert Setting.parse(null,8,0,10)==8;
    assert Setting.parse("999999999999999999",3,0,10)==3;
  }
}
