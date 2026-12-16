package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioBlackBandList implements Parcelable {
    public static final Parcelable.Creator<RadioBlackBandList> CREATOR = new Parcelable.Creator<RadioBlackBandList>() { // from class: com.oplus.telephony.RadioBlackBandList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioBlackBandList createFromParcel(Parcel in) {
            return new RadioBlackBandList(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioBlackBandList[] newArray(int size) {
            return new RadioBlackBandList[size];
        }
    };
    public int[] mLteBandList;
    public int[] mNrBandList;

    public RadioBlackBandList(int[] lteBandList, int[] nrBandList) {
        this.mLteBandList = lteBandList;
        this.mNrBandList = nrBandList;
    }

    protected RadioBlackBandList(Parcel in) {
        this.mLteBandList = in.createIntArray();
        this.mNrBandList = in.createIntArray();
    }

    public String toString() {
        return "[" + Arrays.toString(this.mLteBandList) + " " + Arrays.toString(this.mNrBandList) + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.mLteBandList);
        parcel.writeIntArray(this.mNrBandList);
    }
}
