package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioPlmnRatInfo implements Parcelable {
    public static final Parcelable.Creator<RadioPlmnRatInfo> CREATOR = new Parcelable.Creator<RadioPlmnRatInfo>() { // from class: com.oplus.telephony.RadioPlmnRatInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPlmnRatInfo createFromParcel(Parcel in) {
            return new RadioPlmnRatInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPlmnRatInfo[] newArray(int size) {
            return new RadioPlmnRatInfo[size];
        }
    };
    public int mcc;
    public int mnc;
    public int netSelMode;
    public boolean psc;
    public int rat;
    public int regPref;

    public RadioPlmnRatInfo(int mcc, int mnc, boolean psc, int rat, int regPref, int netSelMode) {
        this.mcc = mcc;
        this.mnc = mnc;
        this.psc = psc;
        this.rat = rat;
        this.regPref = regPref;
        this.netSelMode = netSelMode;
    }

    public RadioPlmnRatInfo(Parcel in) {
        this.mcc = in.readInt();
        this.mnc = in.readInt();
        this.psc = in.readBoolean();
        this.rat = in.readInt();
        this.regPref = in.readInt();
        this.netSelMode = in.readInt();
    }

    public String toString() {
        return "[" + this.mcc + " " + this.mnc + " " + this.psc + " " + this.rat + " " + this.regPref + " " + this.netSelMode + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mcc);
        parcel.writeInt(this.mnc);
        parcel.writeBoolean(this.psc);
        parcel.writeInt(this.rat);
        parcel.writeInt(this.regPref);
        parcel.writeInt(this.netSelMode);
    }
}
