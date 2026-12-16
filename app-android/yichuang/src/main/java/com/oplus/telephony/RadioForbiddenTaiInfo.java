package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioForbiddenTaiInfo implements Parcelable {
    public static final Parcelable.Creator<RadioForbiddenTaiInfo> CREATOR = new Parcelable.Creator<RadioForbiddenTaiInfo>() { // from class: com.oplus.telephony.RadioForbiddenTaiInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioForbiddenTaiInfo createFromParcel(Parcel in) {
            return new RadioForbiddenTaiInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioForbiddenTaiInfo[] newArray(int size) {
            return new RadioForbiddenTaiInfo[size];
        }
    };
    int action;
    int mcc;
    int mnc;
    boolean pcs;
    int rat;
    int tac;

    public RadioForbiddenTaiInfo() {
    }

    public RadioForbiddenTaiInfo(int action, int rat, int tac, int mcc, int mnc, boolean pcs) {
        this.action = action;
        this.rat = rat;
        this.tac = tac;
        this.mcc = mcc;
        this.mnc = mnc;
        this.pcs = pcs;
    }

    public int getAction() {
        return this.action;
    }

    public void setAction(int action) {
        this.action = action;
    }

    public int getRat() {
        return this.rat;
    }

    public void setRat(int rat) {
        this.rat = rat;
    }

    public int getTac() {
        return this.tac;
    }

    public void setTac(int tac) {
        this.tac = tac;
    }

    public int getMcc() {
        return this.mcc;
    }

    public void setMcc(int mcc) {
        this.mcc = mcc;
    }

    public int getMnc() {
        return this.mnc;
    }

    public void setMnc(int mnc) {
        this.mnc = mnc;
    }

    public boolean isPcs() {
        return this.pcs;
    }

    public boolean getPcs() {
        return this.pcs;
    }

    public void setPcs(boolean pcs) {
        this.pcs = pcs;
    }

    public RadioForbiddenTaiInfo(Parcel in) {
        this.action = in.readInt();
        this.rat = in.readInt();
        this.tac = in.readInt();
        this.mcc = in.readInt();
        this.mnc = in.readInt();
        this.pcs = in.readBoolean();
    }

    public String toString() {
        return "[mcc:" + this.mcc + " mnc: " + this.mnc + " pcs: " + this.pcs + " rat: " + this.rat + " action: " + this.action + " tac: " + this.tac + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.action);
        parcel.writeInt(this.rat);
        parcel.writeInt(this.tac);
        parcel.writeInt(this.mcc);
        parcel.writeInt(this.mnc);
        parcel.writeBoolean(this.pcs);
    }
}
