package com.oplus.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioNcellInfo {
    private int mArfcn;
    private int mRat;
    private int mRssi;

    public RadioNcellInfo(int rat, int arfcn, int rssi) {
        this.mRat = -1;
        this.mRat = rat;
        this.mArfcn = arfcn;
        this.mRssi = rssi;
    }

    public int getRat() {
        return this.mRat;
    }

    public int getArfcn() {
        return this.mArfcn;
    }

    public int getRssi() {
        return this.mRssi;
    }

    public String toString() {
        return "[" + this.mRat + " " + this.mArfcn + " " + this.mRssi + "]";
    }
}
