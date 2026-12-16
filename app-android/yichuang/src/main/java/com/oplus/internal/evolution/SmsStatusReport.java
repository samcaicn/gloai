package com.oplus.internal.evolution;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SmsStatusReport implements Parcelable {
    public static final Parcelable.Creator<SmsStatusReport> CREATOR = new Parcelable.Creator<SmsStatusReport>() { // from class: com.oplus.internal.evolution.SmsStatusReport.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SmsStatusReport createFromParcel(Parcel in) {
            return new SmsStatusReport(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SmsStatusReport[] newArray(int size) {
            return new SmsStatusReport[size];
        }
    };
    private int messageRef;
    private int pssmStatu;
    private int tpStatus;

    public SmsStatusReport(int messageRef, int pssmStatu, int tpStatus) {
        this.messageRef = 0;
        this.pssmStatu = 0;
        this.tpStatus = 0;
        this.messageRef = messageRef;
        this.pssmStatu = pssmStatu;
        this.tpStatus = tpStatus;
    }

    protected SmsStatusReport(Parcel in) {
        this.messageRef = 0;
        this.pssmStatu = 0;
        this.tpStatus = 0;
        this.messageRef = in.readInt();
        this.pssmStatu = in.readInt();
        this.tpStatus = in.readInt();
    }

    public int getMessageRef() {
        return this.messageRef;
    }

    public int getPssmStatu() {
        return this.pssmStatu;
    }

    public int getTpStatus() {
        return this.tpStatus;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getStability() {
        return super.getStability();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.messageRef);
        dest.writeInt(this.pssmStatu);
        dest.writeInt(this.tpStatus);
    }

    public String toString() {
        return new StringBuffer("SmsStatusReport:").append(" messageRef=" + this.messageRef).append(", pssmStatu=" + this.pssmStatu).append(", tpStatus=" + this.tpStatus).toString();
    }
}
