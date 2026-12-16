package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RsmcReceiveSms implements Parcelable {
    public static final Parcelable.Creator<RsmcReceiveSms> CREATOR = new Parcelable.Creator<RsmcReceiveSms>() { // from class: com.oplus.evolution.RsmcReceiveSms.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcReceiveSms createFromParcel(Parcel in) {
            return new RsmcReceiveSms(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcReceiveSms[] newArray(int size) {
            return new RsmcReceiveSms[size];
        }
    };
    private int cause;
    private int isRemain;
    private String mailBoxMsg;
    private String replyMobile;
    private int status;

    public RsmcReceiveSms(int status, int cause, String replyMobile, int isRemain, String mailBoxMsg) {
        this.status = status;
        this.cause = cause;
        this.replyMobile = replyMobile;
        this.isRemain = isRemain;
        this.mailBoxMsg = mailBoxMsg;
    }

    public RsmcReceiveSms(RsmcReceiveSms receiveSms) {
        this.status = receiveSms.status;
        this.cause = receiveSms.cause;
        this.replyMobile = receiveSms.replyMobile;
        this.isRemain = receiveSms.isRemain;
        this.mailBoxMsg = receiveSms.mailBoxMsg;
    }

    protected RsmcReceiveSms(Parcel in) {
        this.status = in.readInt();
        this.cause = in.readInt();
        this.replyMobile = in.readString16NoHelper();
        this.isRemain = in.readInt();
        this.mailBoxMsg = in.readString16NoHelper();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.status);
        dest.writeInt(this.cause);
        dest.writeString16NoHelper(this.replyMobile);
        dest.writeInt(this.isRemain);
        dest.writeString16NoHelper(this.mailBoxMsg);
    }

    public int getStatus() {
        return this.status;
    }

    public int getCause() {
        return this.cause;
    }

    public String getRecvNumber() {
        return this.replyMobile;
    }

    public int getIsRemain() {
        return this.isRemain;
    }

    public String getMessage() {
        return this.mailBoxMsg;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RsmcReceiveSms other = (RsmcReceiveSms) obj;
        if (this.status != other.status || this.cause != other.cause) {
            return false;
        }
        if ((this.replyMobile != null && !this.replyMobile.equals(other.replyMobile)) || this.isRemain != other.isRemain) {
            return false;
        }
        if (this.mailBoxMsg == null || this.mailBoxMsg.equals(other.mailBoxMsg)) {
            return true;
        }
        return false;
    }

    public String toString() {
        return new StringBuffer("BDReceiveSms:").append(" status=" + this.status).append(", cause=" + this.cause).append(", recvNumber=" + this.replyMobile).append(", isRemain=" + this.isRemain).toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
