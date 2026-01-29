package Monopoly.Model;

import static Monopoly.Model.TileType.Card;

public class Cards{
    protected int CardID;
    protected CardType CardType;
    protected String Description;
    protected int EffectValue;
    protected String EffectType;
    public Cards( int CardID, CardType CardType, String Description, int EffectValue, String EffectType) {
        this.CardID = CardID;
        this.CardType = CardType;
        this.Description = Description;
        this.EffectValue = EffectValue;
        this.EffectType = EffectType;
    }
 public int getCardID() {
        return CardID;
 }
 public CardType getCardType() {
        return CardType;
 }
 public String getDescription() {
        return Description;
 }
 public int getEffectValue() {
        return EffectValue;
 }
 public String getEffectType() {
        return EffectType;
 }
}
