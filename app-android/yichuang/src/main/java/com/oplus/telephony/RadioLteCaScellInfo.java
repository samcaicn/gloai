package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioLteCaScellInfo implements Parcelable {
    public static final Parcelable.Creator<RadioLteCaScellInfo> CREATOR = new Parcelable.Creator<RadioLteCaScellInfo>() { // from class: com.oplus.telephony.RadioLteCaScellInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioLteCaScellInfo createFromParcel(Parcel in) {
            return new RadioLteCaScellInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioLteCaScellInfo[] newArray(int size) {
            return new RadioLteCaScellInfo[size];
        }
    };
    private int mScellId;
    private RadioScellInfo mScellInfo;

    public RadioLteCaScellInfo(RadioScellInfo mScellInfo, int mScellId) {
        this.mScellInfo = mScellInfo;
        this.mScellId = mScellId;
    }

    protected RadioLteCaScellInfo(Parcel in) {
        this.mScellInfo = (RadioScellInfo) in.readParcelable(RadioScellInfo.class.getClassLoader());
        this.mScellId = in.readInt();
    }

    public RadioScellInfo getScellInfo() {
        return this.mScellInfo;
    }

    public int getScellId() {
        return this.mScellId;
    }

    public String toString() {
        return "mScellInfo=" + this.mScellInfo.toString() + ", mScellId=" + this.mScellId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mScellInfo, i);
        parcel.writeInt(this.mScellId);
    }
}
