package com.mycompany.mycrew;

import com.google.gson.annotations.SerializedName;

   
public class GenerationVII {

   @SerializedName("icons")
   Icons icons;

   @SerializedName("ultraSunUltraMoon")
   UltraSunUltraMoon ultraSunUltraMoon;


    public void setIcons(Icons icons) {
        this.icons = icons;
    }
    public Icons getIcons() {
        return icons;
    }
    
    public void setUltraSunUltraMoon(UltraSunUltraMoon ultraSunUltraMoon) {
        this.ultraSunUltraMoon = ultraSunUltraMoon;
    }
    public UltraSunUltraMoon getUltraSunUltraMoon() {
        return ultraSunUltraMoon;
    }
    
}