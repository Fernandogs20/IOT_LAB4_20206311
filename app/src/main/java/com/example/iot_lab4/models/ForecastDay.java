package com.example.iot_lab4.models;

import com.google.gson.annotations.SerializedName;

public class ForecastDay {

    @SerializedName("date")
    private String date;

    @SerializedName("date_epoch")
    private long dateEpoch;

    @SerializedName("day")
    private Day day;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public long getDateEpoch() {
        return dateEpoch;
    }

    public void setDateEpoch(long dateEpoch) {
        this.dateEpoch = dateEpoch;
    }

    public Day getDay() {
        return day;
    }

    public void setDay(Day day) {
        this.day = day;
    }

    public static class Day {
        @SerializedName("maxtemp_c")
        private double maxTempC;

        @SerializedName("mintemp_c")
        private double minTempC;

        @SerializedName("avgtemp_c")
        private double avgTempC;

        @SerializedName("maxwind_kph")
        private double maxWindKph;

        @SerializedName("totalprecip_mm")
        private double totalPrecipMm;

        @SerializedName("avghumidity")
        private double avgHumidity;

        @SerializedName("condition")
        private Condition condition;

        public double getMaxTempC() {
            return maxTempC;
        }

        public void setMaxTempC(double maxTempC) {
            this.maxTempC = maxTempC;
        }

        public double getMinTempC() {
            return minTempC;
        }

        public void setMinTempC(double minTempC) {
            this.minTempC = minTempC;
        }

        public double getAvgTempC() {
            return avgTempC;
        }

        public void setAvgTempC(double avgTempC) {
            this.avgTempC = avgTempC;
        }

        public double getMaxWindKph() {
            return maxWindKph;
        }

        public void setMaxWindKph(double maxWindKph) {
            this.maxWindKph = maxWindKph;
        }

        public double getTotalPrecipMm() {
            return totalPrecipMm;
        }

        public void setTotalPrecipMm(double totalPrecipMm) {
            this.totalPrecipMm = totalPrecipMm;
        }

        public double getAvgHumidity() {
            return avgHumidity;
        }

        public void setAvgHumidity(double avgHumidity) {
            this.avgHumidity = avgHumidity;
        }

        public Condition getCondition() {
            return condition;
        }

        public void setCondition(Condition condition) {
            this.condition = condition;
        }
    }

    public static class Condition {
        @SerializedName("text")
        private String text;

        @SerializedName("icon")
        private String icon;

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }
    }
}