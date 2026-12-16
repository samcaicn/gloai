package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class ImsRtpRedunSystemInfo implements Parcelable {
    public static final Parcelable.Creator<ImsRtpRedunSystemInfo> CREATOR = new Parcelable.Creator<ImsRtpRedunSystemInfo>() { // from class: com.oplus.telephony.ImsRtpRedunSystemInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImsRtpRedunSystemInfo createFromParcel(Parcel in) {
            return new ImsRtpRedunSystemInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImsRtpRedunSystemInfo[] newArray(int size) {
            return new ImsRtpRedunSystemInfo[size];
        }
    };
    private int mCallId;
    private int mMediaId;
    private int mStatus;
    private int mStopReason;
    private int mSubId;

    public ImsRtpRedunSystemInfo(int subId, int callId, int mediaId, int status, int stopReason) {
        this.mSubId = subId;
        this.mCallId = callId;
        this.mMediaId = mediaId;
        this.mStatus = status;
        this.mStopReason = stopReason;
    }

    protected ImsRtpRedunSystemInfo(Parcel in) {
        this.mSubId = in.readInt();
        this.mCallId = in.readInt();
        this.mMediaId = in.readInt();
        this.mStatus = in.readInt();
        this.mStopReason = in.readInt();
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

    public int getStatus() {
        return this.mStatus;
    }

    public int getStopReason() {
        return this.mStopReason;
    }

    public String toString() {
        return "subId:" + this.mSubId + ", callId:" + this.mCallId + ", mediaId:" + this.mMediaId + ", status:" + this.mStatus + ", reason:" + this.mStopReason;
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
        parcel.writeInt(this.mStatus);
        parcel.writeInt(this.mStopReason);
    }
}
