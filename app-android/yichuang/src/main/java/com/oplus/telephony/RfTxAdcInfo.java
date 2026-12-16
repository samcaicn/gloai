package com.oplus.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RfTxAdcInfo {
    public int ant;
    public int band;
    public int bandwidth;
    public int dbm;
    public int dlChannel;
    public int paIndex;
    public int radioTech;
    public int subband;
    public int ulChannel;

    public RfTxAdcInfo(int radioTech, int band, int bandwidth, int ulChannel, int dlChannel, int dbm, int ant, int subband, int paIndex) {
        this.radioTech = radioTech;
        this.band = band;
        this.bandwidth = bandwidth;
        this.ulChannel = ulChannel;
        this.dlChannel = dlChannel;
        this.dbm = dbm;
        this.ant = ant;
        this.subband = subband;
        this.paIndex = paIndex;
    }

    public String toString() {
        return "[" + this.radioTech + " " + this.band + " " + this.bandwidth + " " + this.ulChannel + " " + this.dlChannel + " " + this.dbm + " " + this.ant + " " + this.subband + " " + this.paIndex + "]";
    }
}
