package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class ImsRtpRedunControlInfo implements Parcelable {
    public static final Parcelable.Creator<ImsRtpRedunControlInfo> CREATOR = new Parcelable.Creator<ImsRtpRedunControlInfo>() { // from class: com.oplus.telephony.ImsRtpRedunControlInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImsRtpRedunControlInfo createFromParcel(Parcel in) {
            return new ImsRtpRedunControlInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImsRtpRedunControlInfo[] newArray(int size) {
            return new ImsRtpRedunControlInfo[size];
        }
    };
    private int mCallId;
    private int mControlId;
    private int mMediaId;
    private int mReason;
    private int mSubId;

    public ImsRtpRedunControlInfo(int subId, int callId, int mediaId, int controlId, int reason) {
        this.mSubId = subId;
        this.mCallId = callId;
        this.mMediaId = mediaId;
        this.mControlId = controlId;
        this.mReason = reason;
    }

    protected ImsRtpRedunControlInfo(Parcel in) {
        this.mSubId = in.readInt();
        this.mCallId = in.readInt();
        this.mMediaId = in.readInt();
        this.mControlId = in.readInt();
        this.mReason = in.readInt();
    }

    public int getSubId() {
        return this.mSubId;
    }

    public int getCallId() {
        return this.mCallId;
    }

    public int getMediaId() {
        return this.mMediaId;
    }

    public int getControlId() {
        return this.mControlId;
    }

    public int getReason() {
        return this.mReason;
    }

    public String toString() {
        return "subId:" + this.mSubId + ", callId:" + this.mCallId + ", mediaId:" + this.mMediaId + ", controlId:" + this.mControlId + ", reason:" + this.mReason;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mSubId);
        parcel.writeInt(this.mCallId);
        parcel.writeInt(this.mMediaId);
        parcel.writeInt(this.mControlId);
        parcel.writeInt(this.mReason);
    }
}
