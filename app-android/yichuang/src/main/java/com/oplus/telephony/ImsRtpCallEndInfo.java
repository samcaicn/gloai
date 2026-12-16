package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class ImsRtpCallEndInfo implements Parcelable {
    public static final Parcelable.Creator<ImsRtpCallEndInfo> CREATOR = new Parcelable.Creator<ImsRtpCallEndInfo>() { // from class: com.oplus.telephony.ImsRtpCallEndInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImsRtpCallEndInfo createFromParcel(Parcel in) {
            return new ImsRtpCallEndInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImsRtpCallEndInfo[] newArray(int size) {
            return new ImsRtpCallEndInfo[size];
        }
    };
    private int mCallId;
    private int mMediaId;
    private String mResult;
    private int mSource;
    private int mSubId;
    private int mType;

    public ImsRtpCallEndInfo(int subId, int callId, int mediaId, int source, int type, String result) {
        this.mSubId = subId;
        this.mCallId = callId;
        this.mMediaId = mediaId;
        this.mSource = source;
        this.mType = type;
        this.mResult = result;
    }

    protected ImsRtpCallEndInfo(Parcel in) {
        this.mSubId = in.readInt();
        this.mCallId = in.readInt();
        this.mMediaId = in.readInt();
        this.mSource = in.readInt();
        this.mType = in.readInt();
        this.mResult = in.readString();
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

    public int getSource() {
        return this.mSource;
    }

    public int getType() {
        return this.mType;
    }

    public String getResult() {
        return this.mResult;
    }

    public String toString() {
        return "subId:" + this.mSubId + ", callId:" + this.mCallId + ", mediaId:" + this.mMediaId + ", source:" + this.mSource + ", type:" + this.mType + ", result:" + this.mResult;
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
        parcel.writeInt(this.mSource);
        parcel.writeInt(this.mType);
        parcel.writeString(this.mResult);
    }
}
