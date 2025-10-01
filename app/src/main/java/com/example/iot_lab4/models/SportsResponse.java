package com.example.iot_lab4.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SportsResponse {

    @SerializedName("football")
    private List<Football> football;

    @SerializedName("cricket")
    private List<Object> cricket;

    @SerializedName("golf")
    private List<Object> golf;

    public List<Football> getFootball() {
        return football;
    }

    public void setFootball(List<Football> football) {
        this.football = football;
    }

    public List<Object> getCricket() {
        return cricket;
    }

    public void setCricket(List<Object> cricket) {
        this.cricket = cricket;
    }

    public List<Object> getGolf() {
        return golf;
    }

    public void setGolf(List<Object> golf) {
        this.golf = golf;
    }

    public static class Football {
        @SerializedName("stadium")
        private String stadium;

        @SerializedName("country")
        private String country;

        @SerializedName("region")
        private String region;

        @SerializedName("tournament")
        private String tournament;

        @SerializedName("start")
        private String start;

        @SerializedName("match")
        private String match;

        public String getStadium() {
            return stadium;
        }

        public void setStadium(String stadium) {
            this.stadium = stadium;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public String getRegion() {
            return region;
        }

        public void setRegion(String region) {
            this.region = region;
        }

        public String getTournament() {
            return tournament;
        }

        public void setTournament(String tournament) {
            this.tournament = tournament;
        }

        public String getStart() {
            return start;
        }

        public void setStart(String start) {
            this.start = start;
        }

        public String getMatch() {
            return match;
        }

        public void setMatch(String match) {
            this.match = match;
        }
    }
}