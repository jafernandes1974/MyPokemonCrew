package com.mycompany.mycrew;

import com.google.gson.annotations.SerializedName;

   
public class Abilities {

   @SerializedName("ability")
   String ability;

   @SerializedName("is_hidden")
   boolean isHidden;

   @SerializedName("slot")
   int slot;


    public void setAbility(String ability) {
        this.ability = ability;
    }
    public String getAbility() {
        return ability;
    }
    
    public void setIsHidden(boolean isHidden) {
        this.isHidden = isHidden;
    }
    public boolean getIsHidden() {
        return isHidden;
    }
    
    public void setSlot(int slot) {
        this.slot = slot;
    }
    public int getSlot() {
        return slot;
    }
    
}