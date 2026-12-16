package com.oplus.telephony;

import android.net.wifi.WifiSsid;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class WifiScanResult implements Parcelable {
    public static final Parcelable.Creator<WifiScanResult> CREATOR = new Parcelable.Creator<WifiScanResult>() { // from class: com.oplus.telephony.WifiScanResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WifiScanResult createFromParcel(Parcel in) {
            return new WifiScanResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WifiScanResult[] newArray(int size) {
            return new WifiScanResult[size];
        }
    };
    public String mBssid;
    public String mCapabilities;
    public int mChannelWidth;
    public int mFrequency;
    public int mLevel;
    public long mTime;
    public WifiSsid mWifiSsid;
    public int mWifiStandard;

    public WifiScanResult() {
    }

    public WifiScanResult(String bssid, long time, String capabilities, int hannelWidth, int wifiStandard, int level, int frequency, WifiSsid wifiSsid) {
        this.mBssid = bssid;
        this.mTime = time;
        this.mCapabilities = capabilities;
        this.mChannelWidth = hannelWidth;
        this.mWifiStandard = wifiStandard;
        this.mLevel = level;
        this.mFrequency = frequency;
        this.mWifiSsid = wifiSsid;
    }

    protected WifiScanResult(Parcel in) {
        this.mBssid = in.readString();
        this.mTime = in.readLong();
        this.mCapabilities = in.readString();
        this.mChannelWidth = in.readInt();
        this.mWifiStandard = in.readInt();
        this.mLevel = in.readInt();
        this.mFrequency = in.readInt();
        this.mWifiSsid = (WifiSsid) in.readTypedObject(WifiSsid.CREATOR);
    }

    public String toString() {
        return "mBssid=" + this.mBssid + ", mTime=" + this.mTime + ", mCapabilities=" + this.mCapabilities + ", mChannelWidth=" + this.mChannelWidth + ", mWifiStandard=" + this.mWifiStandard + ", mLevel=" + this.mLevel + ", mFrequency=" + this.mFrequency + ", mWifiSsid=" + this.mWifiSsid.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mBssid);
        parcel.writeLong(this.mTime);
        parcel.writeString(this.mCapabilities);
        parcel.writeInt(this.mChannelWidth);
        parcel.writeInt(this.mWifiStandard);
        parcel.writeInt(this.mLevel);
        parcel.writeInt(this.mFrequency);
        parcel.writeTypedObject(this.mWifiSsid, i);
    }
}
