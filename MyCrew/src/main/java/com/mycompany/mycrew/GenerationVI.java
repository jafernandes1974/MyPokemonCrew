package com.mycompany.mycrew;

import com.google.gson.annotations.SerializedName;

   
public class GenerationVI {

   @SerializedName("omegarubyAlphasapphire")
   OmegarubyAlphasapphire omegarubyAlphasapphire;

   @SerializedName("XY")
   XY XY;


    public void setOmegarubyAlphasapphire(OmegarubyAlphasapphire omegarubyAlphasapphire) {
        this.omegarubyAlphasapphire = omegarubyAlphasapphire;
    }
    public OmegarubyAlphasapphire getOmegarubyAlphasapphire() {
        return omegarubyAlphasapphire;
    }
    
    public void setXY(XY XY) {
        this.XY = XY;
    }
    public XY getXY() {
        return XY;
    }
    
}