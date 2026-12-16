package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RsmcSendStatus implements Parcelable {
    public static final Parcelable.Creator<RsmcSendStatus> CREATOR = new Parcelable.Creator<RsmcSendStatus>() { // from class: com.oplus.evolution.RsmcSendStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcSendStatus createFromParcel(Parcel in) {
            return new RsmcSendStatus(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcSendStatus[] newArray(int size) {
            return new RsmcSendStatus[size];
        }
    };
    private int cause;
    private int idx;
    private int status;
    private int type;

    public RsmcSendStatus(int idx, int type, int status, int cause) {
        this.idx = idx;
        this.type = type;
        this.status = status;
        this.cause = cause;
    }

    public RsmcSendStatus(RsmcSendStatus status) {
        this.idx = status.idx;
        this.type = status.type;
        this.status = status.status;
        this.cause = status.cause;
    }

    protected RsmcSendStatus(Parcel in) {
        this.idx = in.readInt();
        this.type = in.readInt();
        this.status = in.readInt();
        this.cause = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.idx);
        dest.writeInt(this.type);
        dest.writeInt(this.status);
        dest.writeInt(this.cause);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getIdx() {
        return this.idx;
    }

    public int getType() {
        return this.type;
    }

    public int getStatus() {
        return this.status;
    }

    public int getCause() {
        return this.cause;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RsmcSendStatus other = (RsmcSendStatus) obj;
        if (this.idx == other.idx && this.type == other.type && this.status == other.status && this.cause == other.cause) {
            return true;
        }
        return false;
    }

    public String toString() {
        return new StringBuffer("BDSendSmsStatus:").append(" idx=" + this.idx).append(", type=" + this.type).append(", status=" + this.status).append(", cause=" + this.cause).toString();
    }
}
