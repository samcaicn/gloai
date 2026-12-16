package com.oplus.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class DownLoadTime {
    private final String TAG = "DownLoadTime";
    private int intervalHours;
    private int intervalMinutes;
    private String name;
    private int time;
    private int totalMaxTimes;

    public DownLoadTime() {
    }

    public DownLoadTime(String name, int time, int intervalHours, int intervalMinutes, int totalMaxTimes) {
        this.name = name;
        this.time = time;
        this.intervalHours = intervalHours;
        this.intervalMinutes = intervalMinutes;
        this.totalMaxTimes = totalMaxTimes;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTime() {
        return this.time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public int getIntervalHours() {
        return this.intervalHours;
    }

    public void setIntervalHours(int intervalHours) {
        this.intervalHours = intervalHours;
    }

    public int getIntervalMinutes() {
        return this.intervalMinutes;
    }

    public void setIntervalMinutes(int intervalMinutes) {
        this.intervalMinutes = intervalMinutes;
    }

    public int getTotalMaxTimes() {
        return this.totalMaxTimes;
    }

    public void setTotalMaxTimes(int totalMaxTimes) {
        this.totalMaxTimes = totalMaxTimes;
    }

    public String toString() {
        return "DownLoadTime{ name=" + this.name + " time=" + this.time + " intervalHours=" + this.intervalHours + " intervalMinutes=" + this.intervalMinutes + " totalMaxTimes=" + this.totalMaxTimes + "}";
    }
}
