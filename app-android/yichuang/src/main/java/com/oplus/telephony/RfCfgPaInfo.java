package com.oplus.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RfCfgPaInfo {
    public int addr0Range0;
    public int addr0Range1;
    public int addr0Range2;
    public int addr0Range3;
    public int addr1Range0;
    public int addr1Range1;
    public int addr1Range2;
    public int addr1Range3;
    public int addr2Range0;
    public int addr2Range1;
    public int addr2Range2;
    public int addr2Range3;
    public int band;
    public int onOff;
    public int regAddr0;
    public int regAddr1;
    public int regAddr2;
    public int rfMode;
    public int techType;

    public RfCfgPaInfo(int onOff, int techType, int band, int rfMode, int regAddr0, int regAddr1, int regAddr2, int addr0Range0, int addr0Range1, int addr0Range2, int addr0Range3, int addr1Range0, int addr1Range1, int addr1Range2, int addr1Range3, int addr2Range0, int addr2Range1, int addr2Range2, int addr2Range3) {
        this.onOff = onOff;
        this.techType = techType;
        this.band = band;
        this.rfMode = rfMode;
        this.regAddr0 = regAddr0;
        this.regAddr1 = regAddr1;
        this.regAddr2 = regAddr2;
        this.addr0Range0 = addr0Range0;
        this.addr0Range1 = addr0Range1;
        this.addr0Range2 = addr0Range2;
        this.addr0Range3 = addr0Range3;
        this.addr1Range0 = addr1Range0;
        this.addr1Range1 = addr1Range1;
        this.addr1Range2 = addr1Range2;
        this.addr1Range3 = addr1Range3;
        this.addr2Range0 = addr2Range0;
        this.addr2Range1 = addr2Range1;
        this.addr2Range2 = addr2Range2;
        this.addr2Range3 = addr2Range3;
    }

    public String toString() {
        return "[" + this.onOff + " " + this.techType + " " + this.band + " " + this.rfMode + " " + this.regAddr0 + " " + this.regAddr1 + " " + this.regAddr2 + " " + this.addr0Range0 + " " + this.addr0Range1 + " " + this.addr0Range2 + " " + this.addr0Range3 + " " + this.addr1Range0 + " " + this.addr1Range1 + " " + this.addr1Range2 + " " + this.addr1Range3 + " " + this.addr2Range0 + " " + this.addr2Range1 + " " + this.addr2Range2 + " " + this.addr2Range3 + "]";
    }
}
