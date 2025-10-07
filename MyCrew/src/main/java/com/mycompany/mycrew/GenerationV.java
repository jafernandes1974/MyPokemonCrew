package com.mycompany.mycrew;

import com.google.gson.annotations.SerializedName;

   
public class GenerationV {

   @SerializedName("blackWhite")
   BlackWhite blackWhite;


    public void setBlackWhite(BlackWhite blackWhite) {
        this.blackWhite = blackWhite;
    }
    public BlackWhite getBlackWhite() {
        return blackWhite;
    }
    
}