package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RsmcMailSynchronizeData implements Parcelable {
    public static final Parcelable.Creator<RsmcMailSynchronizeData> CREATOR = new Parcelable.Creator<RsmcMailSynchronizeData>() { // from class: com.oplus.evolution.RsmcMailSynchronizeData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcMailSynchronizeData createFromParcel(Parcel in) {
            return new RsmcMailSynchronizeData(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RsmcMailSynchronizeData[] newArray(int size) {
            return new RsmcMailSynchronizeData[size];
        }
    };
    private String mailBoxMsg;
    private String receiveMobile;
    private String sendMobile;
    private String sendTime;

    public RsmcMailSynchronizeData(String receiveMobile, String sendMobile, String sendTime, String mailBoxMsg) {
        this.receiveMobile = receiveMobile;
        this.sendMobile = sendMobile;
        this.sendTime = sendTime;
        this.mailBoxMsg = mailBoxMsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected RsmcMailSynchronizeData(Parcel in) {
        this.receiveMobile = in.readString();
        this.sendMobile = in.readString();
        this.sendTime = in.readString();
        this.mailBoxMsg = in.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.receiveMobile);
        dest.writeString(this.sendMobile);
        dest.writeString(this.sendTime);
        dest.writeString(this.mailBoxMsg);
    }

    public String getReceiveMobile() {
        return this.receiveMobile;
    }

    public String getSendMobile() {
        return this.sendMobile;
    }

    public String getSendTime() {
        return this.sendTime;
    }

    public String getMailBoxMsg() {
        return this.mailBoxMsg;
    }
}
