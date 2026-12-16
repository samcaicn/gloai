package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class NasAccessBarringStatusType implements Parcelable {
    public static final Parcelable.Creator<NasAccessBarringStatusType> CREATOR = new Parcelable.Creator<NasAccessBarringStatusType>() { // from class: com.oplus.telephony.NasAccessBarringStatusType.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NasAccessBarringStatusType createFromParcel(Parcel in) {
            return new NasAccessBarringStatusType(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NasAccessBarringStatusType[] newArray(int size) {
            return null;
        }
    };
    private static final int UNAVAILABLE = -1;
    private static final byte UNAVAILABLE_BYTE = -1;
    public byte mDataBarringStatus;
    public int mDataBarringTime;
    public int mRadioIf;
    public byte mVideoBarringStatus;
    public int mVideoBarringTime;
    public byte mVoiceBarringStatus;
    public int mVoiceBarringTime;

    public NasAccessBarringStatusType() {
        this.mRadioIf = -1;
        this.mDataBarringStatus = (byte) -1;
        this.mDataBarringTime = -1;
        this.mVoiceBarringStatus = (byte) -1;
        this.mVoiceBarringTime = -1;
        this.mVideoBarringStatus = (byte) -1;
        this.mVideoBarringTime = -1;
    }

    protected NasAccessBarringStatusType(Parcel in) {
        this.mRadioIf = in.readInt();
        this.mDataBarringStatus = in.readByte();
        this.mDataBarringTime = in.readInt();
        this.mVoiceBarringStatus = in.readByte();
        this.mVoiceBarringTime = in.readInt();
        this.mVideoBarringStatus = in.readByte();
        this.mVideoBarringTime = in.readInt();
    }

    public int getRadioIf() {
        return this.mRadioIf;
    }

    public byte getDataBarringStatus() {
        return this.mDataBarringStatus;
    }

    public byte getVoiceBarringStatus() {
        return this.mVoiceBarringStatus;
    }

    public byte getVideoBarringStatus() {
        return this.mVideoBarringStatus;
    }

    public int getDataBarringTime() {
        return this.mDataBarringTime;
    }

    public int getVoiceBarringTime() {
        return this.mVoiceBarringTime;
    }

    public int getVideoBarringTime() {
        return this.mVideoBarringTime;
    }

    public void setRadioIf(int radioIf) {
        this.mRadioIf = radioIf;
    }

    public void setDataBarringStatus(byte dataBarringStatus) {
        this.mDataBarringStatus = dataBarringStatus;
    }

    public void setVoiceBarringStatus(byte voiceBarringStatus) {
        this.mVoiceBarringStatus = voiceBarringStatus;
    }

    public void setVideoBarringStatus(byte videoBarringStatus) {
        this.mVideoBarringStatus = videoBarringStatus;
    }

    public void setDataBarringTime(int dataBarringTime) {
        this.mDataBarringTime = dataBarringTime;
    }

    public void setVoiceBarringTime(int voiceBarringTime) {
        this.mVoiceBarringTime = voiceBarringTime;
    }

    public void setVideoBarringTime(int videoBarringTime) {
        this.mVideoBarringTime = videoBarringTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        dest.writeInt(this.mRadioIf);
        dest.writeByte(this.mDataBarringStatus);
        dest.writeInt(this.mDataBarringTime);
        dest.writeByte(this.mVoiceBarringStatus);
        dest.writeInt(this.mVoiceBarringTime);
        dest.writeByte(this.mVideoBarringStatus);
        dest.writeInt(this.mVideoBarringTime);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "radioIf:" + this.mRadioIf + ", dataBarringStatus:" + ((int) this.mDataBarringStatus) + ", dataBarringTime:" + this.mDataBarringTime + ", voiceBarringStatus:" + ((int) this.mVoiceBarringStatus) + ", voiceBarringTime:" + this.mVoiceBarringTime + ", videoBarringStatus:" + ((int) this.mVideoBarringStatus) + ", videoBarringTime:" + this.mVideoBarringTime;
    }
}
