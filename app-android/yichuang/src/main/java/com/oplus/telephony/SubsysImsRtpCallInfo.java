package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class SubsysImsRtpCallInfo implements Parcelable {
    public static final Parcelable.Creator<SubsysImsRtpCallInfo> CREATOR = new Parcelable.Creator<SubsysImsRtpCallInfo>() { // from class: com.oplus.telephony.SubsysImsRtpCallInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubsysImsRtpCallInfo createFromParcel(Parcel in) {
            return new SubsysImsRtpCallInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SubsysImsRtpCallInfo[] newArray(int size) {
            return new SubsysImsRtpCallInfo[size];
        }
    };
    private int mAllCallEnd;
    private String mAppId;
    private int mCallId;
    private int mCallState;
    private int mLinkType;
    private int mLinkTypeValid;
    private int mMediaId;
    private String mOrtcUserId;
    private String mOrtcUserName;
    private String mPrivateKey;
    private String mRoomId;
    private String mServerUrl;
    private int mSubId;

    public SubsysImsRtpCallInfo(int subId, int callId, int mediaId, int callState, String ortcUserId, String ortcUserName, String privateKey, String appId, String serverUrl, String roomId, int allCallEnd, int linkTypeValid, int linkType) {
        this.mSubId = subId;
        this.mCallId = callId;
        this.mMediaId = mediaId;
        this.mCallState = callState;
        this.mOrtcUserId = ortcUserId;
        this.mOrtcUserName = ortcUserName;
        this.mPrivateKey = privateKey;
        this.mAppId = appId;
        this.mServerUrl = serverUrl;
        this.mRoomId = roomId;
        this.mAllCallEnd = allCallEnd;
        this.mLinkTypeValid = linkTypeValid;
        this.mLinkType = linkType;
    }

    protected SubsysImsRtpCallInfo(Parcel in) {
        this.mSubId = in.readInt();
        this.mCallId = in.readInt();
        this.mMediaId = in.readInt();
        this.mCallState = in.readInt();
        this.mOrtcUserId = in.readString();
        this.mOrtcUserName = in.readString();
        this.mPrivateKey = in.readString();
        this.mAppId = in.readString();
        this.mServerUrl = in.readString();
        this.mRoomId = in.readString();
        this.mAllCallEnd = in.readInt();
        this.mLinkTypeValid = in.readInt();
        this.mLinkType = in.readInt();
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

    public int getCallState() {
        return this.mCallState;
    }

    public String getOrtcUserId() {
        return this.mOrtcUserId;
    }

    public String getOrtcUserName() {
        return this.mOrtcUserName;
    }

    public String getPrivateKey() {
        return this.mPrivateKey;
    }

    public String getAppId() {
        return this.mAppId;
    }

    public String getServerUrl() {
        return this.mServerUrl;
    }

    public String getRoomId() {
        return this.mRoomId;
    }

    public int getAllCallEnd() {
        return this.mAllCallEnd;
    }

    public int getLinkTypeValid() {
        return this.mLinkTypeValid;
    }

    public int getLinkType() {
        return this.mLinkType;
    }

    public String toString() {
        return "subId:" + this.mSubId + ", callId:" + this.mCallId + ", mediaId:" + this.mMediaId + ", callState:" + this.mCallState + ", callCount:" + this.mAllCallEnd + ", linkType:" + this.mLinkType + "(" + this.mLinkTypeValid + ")";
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
        parcel.writeInt(this.mCallState);
        parcel.writeString(this.mOrtcUserId);
        parcel.writeString(this.mOrtcUserName);
        parcel.writeString(this.mPrivateKey);
        parcel.writeString(this.mAppId);
        parcel.writeString(this.mServerUrl);
        parcel.writeString(this.mRoomId);
        parcel.writeInt(this.mAllCallEnd);
        parcel.writeInt(this.mLinkTypeValid);
        parcel.writeInt(this.mLinkType);
    }
}
