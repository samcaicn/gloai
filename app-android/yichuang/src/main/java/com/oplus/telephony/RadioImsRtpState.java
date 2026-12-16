package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioImsRtpState implements Parcelable {
    public static final Parcelable.Creator<RadioImsRtpState> CREATOR = new Parcelable.Creator<RadioImsRtpState>() { // from class: com.oplus.telephony.RadioImsRtpState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioImsRtpState createFromParcel(Parcel in) {
            return new RadioImsRtpState(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioImsRtpState[] newArray(int size) {
            return new RadioImsRtpState[size];
        }
    };
    public long averageFrameDelay;
    public long averageRelJitter;
    public long totalLost;
    public long totalPacketsCount;

    public RadioImsRtpState(long totalLost, long totalPacketsCount, long averageRelJitter, long averageFrameDelay) {
        this.totalLost = totalLost;
        this.totalPacketsCount = totalPacketsCount;
        this.averageRelJitter = averageRelJitter;
        this.averageFrameDelay = averageFrameDelay;
    }

    protected RadioImsRtpState(Parcel in) {
        this.totalLost = in.readLong();
        this.totalPacketsCount = in.readLong();
        this.averageRelJitter = in.readLong();
        this.averageFrameDelay = in.readLong();
    }

    public String toString() {
        return "RadioImsRtpState{ totalLost = " + this.totalLost + ", totalPacketsCount = " + this.totalPacketsCount + ", averageRelJitter = " + this.averageRelJitter + ", averageFrameDelay = " + this.averageFrameDelay + " }";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.totalLost);
        parcel.writeLong(this.totalPacketsCount);
        parcel.writeLong(this.averageRelJitter);
        parcel.writeLong(this.averageFrameDelay);
    }
}
