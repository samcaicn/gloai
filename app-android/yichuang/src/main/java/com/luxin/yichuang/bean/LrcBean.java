package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LrcBean implements Comparable<LrcBean> {
    public String content;
    private String nextContent;
    public String strTime;
    public long time;
    private long timeCurSub;
    private long timeSub;

    public LrcBean(String str, String str2, long j2) {
        this.content = str;
        this.strTime = str2;
        this.time = j2;
    }

    @Override // java.lang.Comparable
    public int compareTo(LrcBean lrcBean) {
        return (int) (this.time - lrcBean.time);
    }

    public String getContent() {
        return this.content;
    }

    public String getNextContent() {
        return this.nextContent;
    }

    public String getStrTime() {
        return this.strTime;
    }

    public long getTime() {
        return this.time;
    }

    public long getTimeCurSub() {
        return this.timeCurSub;
    }

    public long getTimeSub() {
        return this.timeSub;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setNextContent(String str) {
        this.nextContent = str;
    }

    public void setStrTime(String str) {
        this.strTime = str;
    }

    public void setTime(long j2) {
        this.time = j2;
    }

    public void setTimeCurSub(long j2) {
        this.timeCurSub = j2;
    }

    public void setTimeSub(long j2) {
        this.timeSub = j2;
    }
}
