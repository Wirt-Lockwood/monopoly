package Monopoly.Model;

import Monopoly.DS.MyTree;

import static Monopoly.Model.PlayerStatus.Active;

public class Player {
    protected int PlayerID;
    protected String PlayerName;
    protected int Balance;
    protected PlayerStatus PlayerStatus;
    protected int CurrentPosition;
    protected int JailTurns;
    protected MyTree<Integer> myProperties;
    public Player(int PlayerID, String PlayerName, int Balance) {
        this.PlayerID = PlayerID;
        this.PlayerName = PlayerName;
        this.Balance = Balance;
        this.PlayerStatus = Active;
        this.CurrentPosition = 0;
        this.JailTurns = 0;
        this.myProperties = new MyTree<>(PlayerID);
    }
    public int getPlayerID() {
        return PlayerID;
    }
    public String getPlayerName() {
        return PlayerName;
    }
    public int getBalance() {
        return Balance;
    }
    public PlayerStatus getPlayerStatus() {
        return PlayerStatus;
    }
    public int getCurrentPosition() {
        return CurrentPosition;
    }
    public int getJailTurns() {
        return JailTurns;
    }
    public void setPlayerStatus(PlayerStatus PlayerStatus) {
        this.PlayerStatus = PlayerStatus;
    }
    public void setCurrentPosition(int CurrentPosition) {
        this.CurrentPosition = CurrentPosition;
    }
    public void incrementJailTurns() {
        this.JailTurns++;
    }
    public void resetJailTurns() {
        this.JailTurns=0;
    }
    public void increaseBalance(int Balance) {
        this.Balance += Balance;
    }
    public void decreaseBalance(int Balance) {
        this.Balance -= Balance;
    }
}
