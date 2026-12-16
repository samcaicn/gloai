package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class Nr5gDrxInfo implements Parcelable {
    public static final Parcelable.Creator<Nr5gDrxInfo> CREATOR = new Parcelable.Creator<Nr5gDrxInfo>() { // from class: com.oplus.telephony.Nr5gDrxInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Nr5gDrxInfo createFromParcel(Parcel in) {
            return new Nr5gDrxInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Nr5gDrxInfo[] newArray(int size) {
            return null;
        }
    };
    public int mDrxInactivityTimer;
    public int mDrxLongCycle;
    public int mDrxShortCycle;

    public Nr5gDrxInfo(int drxInactivityTimer, int drxLongCycle, int drxShortCycle) {
        this.mDrxInactivityTimer = drxInactivityTimer;
        this.mDrxLongCycle = drxLongCycle;
        this.mDrxShortCycle = drxShortCycle;
    }

    protected Nr5gDrxInfo(Parcel in) {
        this.mDrxInactivityTimer = in.readInt();
        this.mDrxLongCycle = in.readInt();
        this.mDrxShortCycle = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flag) {
        dest.writeInt(this.mDrxInactivityTimer);
        dest.writeInt(this.mDrxLongCycle);
        dest.writeInt(this.mDrxShortCycle);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "[" + this.mDrxInactivityTimer + " " + this.mDrxLongCycle + " " + this.mDrxShortCycle + "]";
    }
}
