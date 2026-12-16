package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioLteCaInfo implements Parcelable {
    public static final Parcelable.Creator<RadioLteCaInfo> CREATOR = new Parcelable.Creator<RadioLteCaInfo>() { // from class: com.oplus.telephony.RadioLteCaInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioLteCaInfo createFromParcel(Parcel in) {
            return new RadioLteCaInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioLteCaInfo[] newArray(int size) {
            return new RadioLteCaInfo[size];
        }
    };
    private RadioLteCaScellInfo[] mScellInfoList;
    private int mScellNum;

    public RadioLteCaInfo(int mScellNum, RadioLteCaScellInfo[] mScellInfoList) {
        this.mScellNum = mScellNum;
        this.mScellInfoList = mScellInfoList;
    }

    protected RadioLteCaInfo(Parcel in) {
        this.mScellNum = in.readInt();
        this.mScellInfoList = (RadioLteCaScellInfo[]) in.readParcelableArray(RadioLteCaScellInfo.class.getClassLoader(), RadioLteCaScellInfo.class);
    }

    public int getScellNum() {
        return this.mScellNum;
    }

    public RadioLteCaScellInfo[] getScellInfoList() {
        return this.mScellInfoList;
    }

    public String toString() {
        return "mScellNum=" + this.mScellNum + ", mScellInfoList={" + Arrays.toString(this.mScellInfoList) + "}";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mScellNum);
        parcel.writeParcelableArray(this.mScellInfoList, i);
    }
}
