package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class SystemSelectionPreferenceInfo implements Parcelable {
    public static final Parcelable.Creator<SystemSelectionPreferenceInfo> CREATOR = new Parcelable.Creator<SystemSelectionPreferenceInfo>() { // from class: com.oplus.telephony.SystemSelectionPreferenceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SystemSelectionPreferenceInfo createFromParcel(Parcel in) {
            return new SystemSelectionPreferenceInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SystemSelectionPreferenceInfo[] newArray(int size) {
            return new SystemSelectionPreferenceInfo[size];
        }
    };
    private int[] mAcqOrder;
    private int mAcqOrderLen;
    private long mBandPref;
    private long mLteBandPref_129_192;
    private long mLteBandPref_193_256;
    private long mLteBandPref_1_64;
    private long mLteBandPref_65_128;
    private int mModePref;

    public SystemSelectionPreferenceInfo(int modePref, long lteBandPref_1_64, long lteBandPref_65_128, long lteBandPref_129_192, long lteBandPref_193_256, long bandPref, int acqOrderLen, int[] acqOrder) {
        this.mAcqOrder = new int[10];
        this.mModePref = modePref;
        this.mLteBandPref_1_64 = lteBandPref_1_64;
        this.mLteBandPref_65_128 = lteBandPref_65_128;
        this.mLteBandPref_129_192 = lteBandPref_129_192;
        this.mLteBandPref_193_256 = lteBandPref_193_256;
        this.mBandPref = bandPref;
        this.mAcqOrderLen = acqOrderLen;
        this.mAcqOrder = acqOrder;
    }

    protected SystemSelectionPreferenceInfo(Parcel in) {
        this.mAcqOrder = new int[10];
        this.mModePref = in.readInt();
        this.mLteBandPref_1_64 = in.readLong();
        this.mLteBandPref_65_128 = in.readLong();
        this.mLteBandPref_129_192 = in.readLong();
        this.mLteBandPref_193_256 = in.readLong();
        this.mBandPref = in.readLong();
        this.mAcqOrderLen = in.readInt();
        for (int i = 0; i < this.mAcqOrderLen; i++) {
            this.mAcqOrder[i] = in.readInt();
        }
    }

    public int getModePref() {
        return this.mModePref;
    }

    public long getLteBandPref_1_64() {
        return this.mLteBandPref_1_64;
    }

    public long getLteBandPref_65_128() {
        return this.mLteBandPref_65_128;
    }

    public long getLteBandPref_129_192() {
        return this.mLteBandPref_129_192;
    }

    public long getLteBandPref_193_256() {
        return this.mLteBandPref_193_256;
    }

    public long getBandPref() {
        return this.mBandPref;
    }

    public int getAcqOrderLen() {
        return this.mAcqOrderLen;
    }

    public int[] getAcqOrder() {
        return this.mAcqOrder;
    }

    public String toString() {
        return "mModePref: " + this.mModePref + ", mLteBandPref_1_64: " + this.mLteBandPref_1_64 + ", mLteBandPref_65_128: " + this.mLteBandPref_65_128 + ", mLteBandPref_129_192: " + this.mLteBandPref_129_192 + ", mLteBandPref_193_256: " + this.mLteBandPref_193_256 + ", mBandPref: " + this.mBandPref + ", mAcqOrderLen: " + this.mAcqOrderLen + ", mAcqOrder: " + this.mAcqOrder;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mModePref);
        parcel.writeLong(this.mLteBandPref_1_64);
        parcel.writeLong(this.mLteBandPref_65_128);
        parcel.writeLong(this.mLteBandPref_129_192);
        parcel.writeLong(this.mLteBandPref_193_256);
        parcel.writeLong(this.mBandPref);
        parcel.writeInt(this.mAcqOrderLen);
        for (int index = 0; index < this.mAcqOrderLen; index++) {
            parcel.writeInt(this.mAcqOrder[index]);
        }
    }
}
