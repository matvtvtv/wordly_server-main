package com.data.wordly_back.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;
    @Column(unique=true)
        private String login;
    private String password;

    private int level;

    // Wordly
    private int gamesWinWordly;
    private int maxSeriesWinsWordly;
    private int currentSeriesWinsWordly;

    // Endless / Speed / Time
    private int bestChainEndless;
    private int bestChainSpeed;
    private int bestChainTime;

    // Cryptograms
    private int cryptogramEasyWins;
    private int cryptogramMiddleWins;
    private int cryptogramHardWins;

    private int money;

    private String wordDay;

   
// собственный конструктор без userId:
    public User(String login, String password, int level,
                int gamesWinWordly, int maxSeriesWinsWordly, int currentSeriesWinsWordly,
                int bestChainEndless, int bestChainSpeed, int bestChainTime,
                int cryptogramEasyWins, int cryptogramMiddleWins, int cryptogramHardWins,
                int money, String wordDay) {

        this.login = login;
        this.password = password;
        this.level = level;

        this.gamesWinWordly = gamesWinWordly;
        this.maxSeriesWinsWordly = maxSeriesWinsWordly;
        this.currentSeriesWinsWordly = currentSeriesWinsWordly;

        this.bestChainEndless = bestChainEndless;
        this.bestChainSpeed = bestChainSpeed;
        this.bestChainTime = bestChainTime;

        this.cryptogramEasyWins = cryptogramEasyWins;
        this.cryptogramMiddleWins = cryptogramMiddleWins;
        this.cryptogramHardWins = cryptogramHardWins;

        this.money = money;
        this.wordDay = wordDay;
    }
}
