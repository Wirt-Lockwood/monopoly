package Monopoly.Model;

import static Monopoly.Model.TileType.property;

public class Properties  extends Tile{
     protected int PropertyID;
     protected String PropertyName;
     protected int ColorGroup;
     protected int PurchasePrice;
     protected int BaseRent;
     protected int HouseCount;
     protected boolean hasHotel;
     protected boolean isMortgaged;
     protected int OwnerID;
    public Properties(int TileID, int propertyID, String propertyName, int ColorGroup,int PurchasePrice,int BaseRent) {
        super(TileID, property);
        this.PropertyID = propertyID;
        this.PropertyName = propertyName;
        this.ColorGroup = ColorGroup;
        this.PurchasePrice = PurchasePrice;
        this.OwnerID = 0;
        this.isMortgaged = false;
        this.hasHotel = false;
        this.BaseRent = BaseRent;
        this.HouseCount = 0;
    }
    public int getPropertyID() {
        return PropertyID;
    }
    public String getPropertyName() {
        return PropertyName;
    }
    public int getColorGroup() {
        return ColorGroup;
    }
    public int getPurchasePrice() {
        return PurchasePrice;
    }
    public int getBaseRent() {
        if(isMortgaged){
            return 0;
        }
        if(hasHotel){
            return BaseRent+(HouseCount*2)+4;
        }
        return BaseRent+(HouseCount*2);
    }
    public int getHouseCount() {
        return HouseCount;
    }
    public boolean isMortgaged() {
        return isMortgaged;
    }
    public boolean HasHotel() {
        return hasHotel;
    }
    public void setHasHotel(boolean hasHotel) {
        this.hasHotel = hasHotel;
    }
    public void setIsMortgaged(boolean isMortgaged) {
        this.isMortgaged = isMortgaged;
    }
    public void setOwnerID(int OwnerID) {
        this.OwnerID = OwnerID;
    }
    public int getOwnerID() {
        return OwnerID;
    }
   public   void setHouseCount(int HouseCount) {
        this.HouseCount = HouseCount;
   }
}
