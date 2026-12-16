package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class LteCaInfo implements Parcelable {
    public static final Parcelable.Creator<LteCaInfo> CREATOR = new Parcelable.Creator<LteCaInfo>() { // from class: com.oplus.telephony.LteCaInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LteCaInfo createFromParcel(Parcel in) {
            return new LteCaInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LteCaInfo[] newArray(int size) {
            return new LteCaInfo[size];
        }
    };
    private static final int MAX_LTE_CELL_INFO_LEN = 54;
    private int[] mLteCaInfo;
    private int mLteCaInfoLen;

    public LteCaInfo(int[] lteCaInfo, int lteCaInfoLen) {
        this.mLteCaInfo = new int[54];
        this.mLteCaInfo = lteCaInfo;
        this.mLteCaInfoLen = lteCaInfoLen;
    }

    protected LteCaInfo(Parcel in) {
        this.mLteCaInfo = new int[54];
        this.mLteCaInfoLen = in.readInt();
        for (int i = 0; i < this.mLteCaInfoLen; i++) {
            this.mLteCaInfo[i] = in.readInt();
        }
    }

    public int[] getLteCaInfo() {
        return this.mLteCaInfo;
    }

    public int getLteCaInfoLen() {
        return this.mLteCaInfoLen;
    }

    public String toString() {
        return "mLteCaInfo: " + this.mLteCaInfo + ", mLteCaInfoLen: " + this.mLteCaInfoLen;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mLteCaInfoLen);
        for (int index = 0; index < this.mLteCaInfoLen; index++) {
            parcel.writeInt(this.mLteCaInfo[index]);
        }
    }
}
