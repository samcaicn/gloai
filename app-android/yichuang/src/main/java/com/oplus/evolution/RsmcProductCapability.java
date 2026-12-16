package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RsmcProductCapability implements Parcelable {
    public static final Parcelable.Creator<RsmcProductCapability> CREATOR = new Parcelable.Creator<RsmcProductCapability>() { // from class: com.oplus.evolution.RsmcProductCapability.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcProductCapability createFromParcel(Parcel in) {
            return new RsmcProductCapability(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcProductCapability[] newArray(int size) {
            return new RsmcProductCapability[size];
        }
    };
    private int ackSupport;
    private boolean isCMCCSupport;
    private boolean isOTTSupport;
    private boolean isSupport;
    private int revMsgSupport;

    public RsmcProductCapability(boolean isSupport, int ackSupport, int revMsgSupport, boolean isCMCCSupport, boolean isOTTSupport) {
        this.isSupport = isSupport;
        this.ackSupport = ackSupport;
        this.revMsgSupport = revMsgSupport;
        this.isCMCCSupport = isCMCCSupport;
        this.isOTTSupport = isOTTSupport;
    }

    public RsmcProductCapability(RsmcProductCapability cap) {
        this.isSupport = cap.isSupport;
        this.ackSupport = cap.ackSupport;
        this.revMsgSupport = cap.revMsgSupport;
        this.isCMCCSupport = cap.isCMCCSupport;
        this.isOTTSupport = cap.isOTTSupport;
    }

    protected RsmcProductCapability(Parcel in) {
        this.isSupport = in.readByte() != 0;
        this.ackSupport = in.readInt();
        this.revMsgSupport = in.readInt();
        this.isCMCCSupport = in.readByte() != 0;
        this.isOTTSupport = in.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isSupport ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.ackSupport);
        parcel.writeInt(this.revMsgSupport);
        parcel.writeByte(this.isCMCCSupport ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOTTSupport ? (byte) 1 : (byte) 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isSupport() {
        return this.isSupport;
    }

    public int getAckSupport() {
        return this.ackSupport;
    }

    public int getRevMsgSupport() {
        return this.revMsgSupport;
    }

    public boolean isCMCCSupport() {
        return this.isCMCCSupport;
    }

    public boolean isOTTSupport() {
        return this.isOTTSupport;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RsmcProductCapability other = (RsmcProductCapability) obj;
        if (this.isSupport == other.isSupport && this.ackSupport == other.ackSupport && this.revMsgSupport == other.revMsgSupport && this.isCMCCSupport == other.isCMCCSupport && this.isOTTSupport == other.isOTTSupport) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "RsmcProductCapability{isSupport=" + this.isSupport + ", ackSupport=" + this.ackSupport + ", revMsgSupport=" + this.revMsgSupport + ", isCMCCSupport=" + this.isCMCCSupport + ", isOTTSupport=" + this.isOTTSupport + '}';
    }
}
