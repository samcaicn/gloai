package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioVonrRollbackCfg implements Parcelable {
    public static final Parcelable.Creator<RadioVonrRollbackCfg> CREATOR = new Parcelable.Creator<RadioVonrRollbackCfg>() { // from class: com.oplus.telephony.RadioVonrRollbackCfg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioVonrRollbackCfg createFromParcel(Parcel in) {
            return new RadioVonrRollbackCfg(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioVonrRollbackCfg[] newArray(int size) {
            return new RadioVonrRollbackCfg[size];
        }
    };
    private int mBackoffDurTh;
    private int mBackoffLteRsrpTh;
    private int mBackoffLteRsrqTh;
    private int mBackoffLteSinrTh;
    private int mBackoffNrRsrpTh;
    private int mBackoffNrSinrTh;
    private int mFeatureSwitch;
    private int mMaxNum;
    private int mRollbackDurTh;
    private int mRollbackNrRsrpTh;
    private int mRollbackNrSinrTh;

    public RadioVonrRollbackCfg(int featureSwitch, int backoffNrRsrpTh, int backoffNrSinrTh, int backoffLteRsrpTh, int backoffLteRsrqTh, int backoffLteSinrTh, int backoffDurTh, int rollbackNrRsrpTh, int rollbackNrSinrTh, int rollbackDurTh, int maxNum) {
        this.mFeatureSwitch = featureSwitch;
        this.mBackoffNrRsrpTh = backoffNrRsrpTh;
        this.mBackoffNrSinrTh = backoffNrSinrTh;
        this.mBackoffLteRsrpTh = backoffLteRsrpTh;
        this.mBackoffLteRsrqTh = backoffLteRsrqTh;
        this.mBackoffLteSinrTh = backoffLteSinrTh;
        this.mBackoffDurTh = backoffDurTh;
        this.mRollbackNrRsrpTh = rollbackNrRsrpTh;
        this.mRollbackNrSinrTh = rollbackNrSinrTh;
        this.mRollbackDurTh = rollbackDurTh;
        this.mMaxNum = maxNum;
    }

    public RadioVonrRollbackCfg(Parcel in) {
        this.mFeatureSwitch = in.readInt();
        this.mBackoffNrRsrpTh = in.readInt();
        this.mBackoffNrSinrTh = in.readInt();
        this.mBackoffLteRsrpTh = in.readInt();
        this.mBackoffLteRsrqTh = in.readInt();
        this.mBackoffLteSinrTh = in.readInt();
        this.mBackoffDurTh = in.readInt();
        this.mRollbackNrRsrpTh = in.readInt();
        this.mRollbackNrSinrTh = in.readInt();
        this.mRollbackDurTh = in.readInt();
        this.mMaxNum = in.readInt();
    }

    public int getfeatureSwitch() {
        return this.mFeatureSwitch;
    }

    public int getBackoffNrRsrpTh() {
        return this.mBackoffNrRsrpTh;
    }

    public int getBackoffNrSinrTh() {
        return this.mBackoffNrSinrTh;
    }

    public int getBackoffLteRsrpTh() {
        return this.mBackoffLteRsrpTh;
    }

    public int getBackoffLteRsrqTh() {
        return this.mBackoffLteRsrqTh;
    }

    public int getBackoffLteSinrTh() {
        return this.mBackoffLteSinrTh;
    }

    public int getBackoffDurTh() {
        return this.mBackoffDurTh;
    }

    public int getRollbackNrRsrpTh() {
        return this.mRollbackNrRsrpTh;
    }

    public int getRollbackNrSinrTh() {
        return this.mRollbackNrSinrTh;
    }

    public int getRollbackDurTh() {
        return this.mRollbackDurTh;
    }

    public int getMaxNum() {
        return this.mMaxNum;
    }

    public String toString() {
        return "mFeatureSwitch:" + this.mFeatureSwitch;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mFeatureSwitch);
        parcel.writeInt(this.mBackoffNrRsrpTh);
        parcel.writeInt(this.mBackoffNrSinrTh);
        parcel.writeInt(this.mBackoffLteRsrpTh);
        parcel.writeInt(this.mBackoffLteRsrqTh);
        parcel.writeInt(this.mBackoffLteSinrTh);
        parcel.writeInt(this.mBackoffDurTh);
        parcel.writeInt(this.mRollbackNrRsrpTh);
        parcel.writeInt(this.mRollbackNrSinrTh);
        parcel.writeInt(this.mRollbackDurTh);
        parcel.writeInt(this.mMaxNum);
    }
}
