package com.mycompany.mycrew;

import com.google.gson.annotations.SerializedName;

   
public class GenerationIII {

   @SerializedName("emerald")
   Emerald emerald;

   @SerializedName("fireredLeafgreen")
   FireredLeafgreen fireredLeafgreen;

   @SerializedName("rubySapphire")
   RubySapphire rubySapphire;


    public void setEmerald(Emerald emerald) {
        this.emerald = emerald;
    }
    public Emerald getEmerald() {
        return emerald;
    }
    
    public void setFireredLeafgreen(FireredLeafgreen fireredLeafgreen) {
        this.fireredLeafgreen = fireredLeafgreen;
    }
    public FireredLeafgreen getFireredLeafgreen() {
        return fireredLeafgreen;
    }
    
    public void setRubySapphire(RubySapphire rubySapphire) {
        this.rubySapphire = rubySapphire;
    }
    public RubySapphire getRubySapphire() {
        return rubySapphire;
    }
    
}