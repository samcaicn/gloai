package com.oplus.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioPowerSavingInfo {
    public int cgType;
    public int delay;
    public int joinGap;
    public int op;
    public int prohibitTimer;
    public int uaiCount;
    public int uaiDl;
    public int uaiGap;
    public int uaiType;
    public int uaiUl;

    public RadioPowerSavingInfo(int cgType, int uaiType, int op, int uaiDl, int uaiUl, int delay, int prohibitTimer, int uaiCount, int uaiGap, int joinGap) {
        this.cgType = cgType;
        this.uaiType = uaiType;
        this.op = op;
        this.uaiDl = uaiDl;
        this.uaiUl = uaiUl;
        this.delay = delay;
        this.prohibitTimer = prohibitTimer;
        this.uaiCount = uaiCount;
        this.uaiGap = uaiGap;
        this.joinGap = joinGap;
    }

    public String toString() {
        return "[" + this.cgType + " " + this.uaiType + " " + this.op + " " + this.uaiDl + " " + this.uaiUl + " " + this.delay + " " + this.prohibitTimer + " " + this.uaiCount + " " + this.uaiGap + this.joinGap + "]";
    }
}
