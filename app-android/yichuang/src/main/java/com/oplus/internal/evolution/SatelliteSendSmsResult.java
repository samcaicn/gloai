package com.oplus.internal.evolution;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class SatelliteSendSmsResult implements Parcelable {
    public static final Parcelable.Creator<SatelliteSendSmsResult> CREATOR = new Parcelable.Creator<SatelliteSendSmsResult>() { // from class: com.oplus.internal.evolution.SatelliteSendSmsResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SatelliteSendSmsResult createFromParcel(Parcel in) {
            return new SatelliteSendSmsResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SatelliteSendSmsResult[] newArray(int size) {
            return new SatelliteSendSmsResult[size];
        }
    };
    private String ackPDU;
    private int errorCode;
    private int messageRef;
    private int rilError;
    private int rspType;
    private int serial;

    public SatelliteSendSmsResult() {
        this.messageRef = 0;
        this.ackPDU = new String();
        this.errorCode = 0;
        this.rspType = 0;
        this.rilError = 0;
    }

    public SatelliteSendSmsResult(int messageRef, String ackPDU, int errorCode, int rspType, int rilError, int serial) {
        this.messageRef = 0;
        this.ackPDU = new String();
        this.errorCode = 0;
        this.rspType = 0;
        this.rilError = 0;
        this.messageRef = messageRef;
        this.ackPDU = ackPDU;
        this.errorCode = errorCode;
        this.rspType = rspType;
        this.rilError = rilError;
        this.serial = serial;
    }

    public SatelliteSendSmsResult(Parcel in) {
        this.messageRef = 0;
        this.ackPDU = new String();
        this.errorCode = 0;
        this.rspType = 0;
        this.rilError = 0;
        this.messageRef = in.readInt();
        this.ackPDU = in.readString16NoHelper();
        this.errorCode = in.readInt();
        this.rspType = in.readInt();
        this.rilError = in.readInt();
        this.serial = in.readInt();
    }

    public int getMessageRef() {
        return this.messageRef;
    }

    public String getAckPDU() {
        return this.ackPDU;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getRspType() {
        return this.rspType;
    }

    public int getRilError() {
        return this.rilError;
    }

    public void setRilError(int rilError) {
        this.rilError = rilError;
    }

    public int getSerial() {
        return this.serial;
    }

    public void setSerial(int serial) {
        this.serial = serial;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.messageRef);
        dest.writeString16NoHelper(this.ackPDU);
        dest.writeInt(this.errorCode);
        dest.writeInt(this.rspType);
        dest.writeInt(this.rilError);
        dest.writeInt(this.serial);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.messageRef), this.ackPDU, Integer.valueOf(this.errorCode), Integer.valueOf(this.rspType), Integer.valueOf(this.rilError), Integer.valueOf(this.serial));
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof SatelliteSendSmsResult)) {
            return false;
        }
        SatelliteSendSmsResult newObj = (SatelliteSendSmsResult) obj;
        return this.messageRef == newObj.messageRef && this.ackPDU.equals(newObj.ackPDU) && this.errorCode == newObj.errorCode && this.rspType == newObj.rspType && this.rilError == newObj.rilError && this.serial == newObj.serial;
    }

    public String toString() {
        return new StringBuffer("SatelliteSendSmsResult{").append("serial=").append(this.serial).append("messageRef=").append(this.messageRef).append(",ackPDU=").append(this.ackPDU).append(",errorCode=").append(this.errorCode).append(",rspType=").append(this.rspType).append(",rilError=").append(this.rilError).toString();
    }
}
