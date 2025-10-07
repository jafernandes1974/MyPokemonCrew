package com.mycompany.mycrew;

import com.google.gson.annotations.SerializedName;

   
public class GenerationI {

   @SerializedName("red-blue")
   RedBlue redBlue;

   @SerializedName("yellow")
   Yellow yellow;


    public void setRedBlue(RedBlue redBlue) {
        this.redBlue = redBlue;
    }
    public RedBlue getRedBlue() {
        return redBlue;
    }
    
    public void setYellow(Yellow yellow) {
        this.yellow = yellow;
    }
    public Yellow getYellow() {
        return yellow;
    }
    
}