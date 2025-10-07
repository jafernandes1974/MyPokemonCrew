package com.mycompany.mycrew;

import com.google.gson.annotations.SerializedName;

   
public class GenerationIV {

   @SerializedName("diamondPearl")
   DiamondPearl diamondPearl;

   @SerializedName("heartgoldSoulsilver")
   HeartgoldSoulsilver heartgoldSoulsilver;

   @SerializedName("platinum")
   Platinum platinum;


    public void setDiamondPearl(DiamondPearl diamondPearl) {
        this.diamondPearl = diamondPearl;
    }
    public DiamondPearl getDiamondPearl() {
        return diamondPearl;
    }
    
    public void setHeartgoldSoulsilver(HeartgoldSoulsilver heartgoldSoulsilver) {
        this.heartgoldSoulsilver = heartgoldSoulsilver;
    }
    public HeartgoldSoulsilver getHeartgoldSoulsilver() {
        return heartgoldSoulsilver;
    }
    
    public void setPlatinum(Platinum platinum) {
        this.platinum = platinum;
    }
    public Platinum getPlatinum() {
        return platinum;
    }
    
}