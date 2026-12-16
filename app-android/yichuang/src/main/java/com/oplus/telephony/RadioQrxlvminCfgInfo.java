package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioQrxlvminCfgInfo implements Parcelable {
    public static final Parcelable.Creator<RadioQrxlvminCfgInfo> CREATOR = new Parcelable.Creator<RadioQrxlvminCfgInfo>() { // from class: com.oplus.telephony.RadioQrxlvminCfgInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioQrxlvminCfgInfo createFromParcel(Parcel in) {
            return new RadioQrxlvminCfgInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioQrxlvminCfgInfo[] newArray(int size) {
            return new RadioQrxlvminCfgInfo[size];
        }
    };
    private int mCfgOption;
    private int mLteQrxlevBad;
    private int mLteQrxlevGood;
    private int mLteQrxlevVal;
    private int mNrQqualBad;
    private int mNrQqualGood;
    private int mNrQqualVal;
    private int mNrQrxlevBad;
    private int mNrQrxlevGood;
    private int mNrQrxlevVal;
    private boolean mSbpEnable;

    public RadioQrxlvminCfgInfo(boolean enable, int cfgOption) {
        this.mSbpEnable = enable;
        this.mCfgOption = cfgOption;
    }

    public RadioQrxlvminCfgInfo(int cfgOption, int lteQrxlevGood, int lteQrxlevBad, int lteQrxlevVal) {
        this.mCfgOption = cfgOption;
        this.mLteQrxlevGood = lteQrxlevGood;
        this.mLteQrxlevBad = lteQrxlevBad;
        this.mLteQrxlevVal = lteQrxlevVal;
    }

    public RadioQrxlvminCfgInfo(int cfgOption, int nrQrxlevVal, int nrQrxlevGood, int nrQrxlevBad, int nrQqualVal, int nrQqualGood, int nrQqualBad) {
        this.mCfgOption = cfgOption;
        this.mNrQrxlevVal = nrQrxlevVal;
        this.mNrQrxlevGood = nrQrxlevGood;
        this.mNrQrxlevBad = nrQrxlevBad;
        this.mNrQqualVal = nrQqualVal;
        this.mNrQqualGood = nrQqualGood;
        this.mNrQqualBad = nrQqualBad;
    }

    public void setLteQrxlvminCfg(int lteQrxlevGood, int lteQrxlevBad, int lteQrxlevVal) {
        this.mLteQrxlevGood = lteQrxlevGood;
        this.mLteQrxlevBad = lteQrxlevBad;
        this.mLteQrxlevVal = lteQrxlevVal;
    }

    public void setNrQrxlvminCfg(int nrQrxlevVal, int nrQrxlevGood, int nrQrxlevBad, int nrQqualVal, int nrQqualGood, int nrQqualBad) {
        this.mNrQrxlevVal = nrQrxlevVal;
        this.mNrQrxlevGood = nrQrxlevGood;
        this.mNrQrxlevBad = nrQrxlevBad;
        this.mNrQqualVal = nrQqualVal;
        this.mNrQqualGood = nrQqualGood;
        this.mNrQqualBad = nrQqualBad;
    }

    public boolean getSbpEnable() {
        return this.mSbpEnable;
    }

    public void setSbpEnable(boolean enable) {
        this.mSbpEnable = enable;
    }

    public int getOption() {
        return this.mCfgOption;
    }

    public void setOption(int cfgOption) {
        this.mCfgOption = cfgOption;
    }

    public int getLteQrxlevGood() {
        return this.mLteQrxlevGood;
    }

    public int getLteQrxlevBad() {
        return this.mLteQrxlevBad;
    }

    public int getLteQrxlevVal() {
        return this.mLteQrxlevVal;
    }

    public int getNrQrxlevVal() {
        return this.mNrQrxlevVal;
    }

    public int getNrQrxlevGood() {
        return this.mNrQrxlevGood;
    }

    public int getNrQrxlevBad() {
        return this.mNrQrxlevBad;
    }

    public int getNrQqualVal() {
        return this.mNrQqualVal;
    }

    public int getNrQqualGood() {
        return this.mNrQqualGood;
    }

    public int getNrQqualBad() {
        return this.mNrQqualBad;
    }

    public RadioQrxlvminCfgInfo(Parcel in) {
        this.mSbpEnable = in.readBoolean();
        this.mCfgOption = in.readInt();
        this.mLteQrxlevGood = in.readInt();
        this.mLteQrxlevBad = in.readInt();
        this.mLteQrxlevVal = in.readInt();
        this.mNrQrxlevVal = in.readInt();
        this.mNrQrxlevGood = in.readInt();
        this.mNrQrxlevBad = in.readInt();
        this.mNrQqualVal = in.readInt();
        this.mNrQqualGood = in.readInt();
        this.mNrQqualBad = in.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBoolean(this.mSbpEnable);
        parcel.writeInt(this.mCfgOption);
        parcel.writeInt(this.mLteQrxlevGood);
        parcel.writeInt(this.mLteQrxlevBad);
        parcel.writeInt(this.mLteQrxlevVal);
        parcel.writeInt(this.mNrQrxlevVal);
        parcel.writeInt(this.mNrQrxlevGood);
        parcel.writeInt(this.mNrQrxlevBad);
        parcel.writeInt(this.mNrQqualVal);
        parcel.writeInt(this.mNrQqualGood);
        parcel.writeInt(this.mNrQqualBad);
    }

    public String toString() {
        return "mSbpEnable = " + this.mSbpEnable + "mCfgOption = " + this.mCfgOption + "mLteQrxlevGood = " + this.mLteQrxlevGood + "mLteQrxlevBad = " + this.mLteQrxlevBad + "mLteQrxlevVal = " + this.mLteQrxlevVal + "mLteQrxlevVal = " + this.mNrQrxlevVal + "mNrQrxlevVal = " + this.mNrQrxlevGood + "mNrQrxlevGood = " + this.mNrQrxlevBad + "mNrQqualVal = " + this.mNrQqualVal + "mNrQqualGood = " + this.mNrQqualGood + "mNrQqualBad = " + this.mNrQqualBad;
    }
}
