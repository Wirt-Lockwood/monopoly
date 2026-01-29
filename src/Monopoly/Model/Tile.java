package Monopoly.Model;

public abstract class Tile {
    protected int TileID;
    protected TileType TileType;
    protected Tile NextTile;
   // protected tile data
    public Tile(int TileID, TileType TileType) {
        this.TileID = TileID;
        this.TileType = TileType;
    }
    public TileType getTileType() {
        return TileType;
    }

}
