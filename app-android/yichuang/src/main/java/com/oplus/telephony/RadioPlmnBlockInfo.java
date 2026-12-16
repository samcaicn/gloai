package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioPlmnBlockInfo implements Parcelable {
    public static final Parcelable.Creator<RadioPlmnBlockInfo> CREATOR = new Parcelable.Creator<RadioPlmnBlockInfo>() { // from class: com.oplus.telephony.RadioPlmnBlockInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPlmnBlockInfo createFromParcel(Parcel in) {
            return new RadioPlmnBlockInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPlmnBlockInfo[] newArray(int size) {
            return new RadioPlmnBlockInfo[size];
        }
    };
    int action;
    int cause;
    int interval;
    int mcc;
    int mnc;
    int mode;
    boolean pcs;

    public RadioPlmnBlockInfo() {
    }

    public RadioPlmnBlockInfo(int action, int interval, int mode, int cause, int mcc, int mnc, boolean pcs) {
        this.action = action;
        this.interval = interval;
        this.mode = mode;
        this.cause = cause;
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

    public int getInterval() {
        return this.interval;
    }

    public void setInterval(int interval) {
        this.interval = interval;
    }

    public int getMode() {
        return this.mode;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }

    public int getCause() {
        return this.cause;
    }

    public void setCause(int cause) {
        this.cause = cause;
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

    public RadioPlmnBlockInfo(Parcel in) {
        this.action = in.readInt();
        this.interval = in.readInt();
        this.mode = in.readInt();
        this.cause = in.readInt();
        this.mcc = in.readInt();
        this.mnc = in.readInt();
        this.pcs = in.readBoolean();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.action);
        parcel.writeInt(this.interval);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.cause);
        parcel.writeInt(this.mcc);
        parcel.writeInt(this.mnc);
        parcel.writeBoolean(this.pcs);
    }
}
