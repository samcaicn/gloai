package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworklessDevice implements Parcelable {
    public static final Parcelable.Creator<NetworklessDevice> CREATOR = new Parcelable.Creator<NetworklessDevice>() { // from class: com.oplus.evolution.NetworklessDevice.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworklessDevice createFromParcel(Parcel in) {
            return new NetworklessDevice(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworklessDevice[] newArray(int size) {
            return new NetworklessDevice[size];
        }
    };
    private final int mCapabilitMask;
    private final String mDeviceId;
    private final String[] mMsisdnHash;
    private final String mNickName;
    private final int mOperatingMode;

    public NetworklessDevice(String deviceid, String nickName, String[] msisdnHash, int operatingmode, int capability) {
        this.mDeviceId = deviceid;
        this.mNickName = nickName;
        this.mMsisdnHash = msisdnHash;
        this.mOperatingMode = operatingmode;
        this.mCapabilitMask = capability;
    }

    public NetworklessDevice(NetworklessDevice source) {
        this.mDeviceId = source.mDeviceId;
        this.mNickName = source.mNickName;
        this.mMsisdnHash = source.mMsisdnHash;
        this.mOperatingMode = source.mOperatingMode;
        this.mCapabilitMask = source.mCapabilitMask;
    }

    public String getNickName() {
        return this.mNickName;
    }

    public String getDevicetflag() {
        return this.mDeviceId;
    }

    public String[] getMsisdnHash() {
        return this.mMsisdnHash;
    }

    public int getCapabilitMask() {
        return this.mCapabilitMask;
    }

    public int getOperatingMode() {
        return this.mOperatingMode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NetworklessDevice(Parcel in) {
        this.mDeviceId = in.readString();
        this.mNickName = in.readString();
        this.mMsisdnHash = in.readStringArray();
        this.mOperatingMode = in.readInt();
        this.mCapabilitMask = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mDeviceId);
        dest.writeString(this.mNickName);
        dest.writeStringArray(this.mMsisdnHash);
        dest.writeInt(this.mOperatingMode);
        dest.writeInt(this.mCapabilitMask);
    }

    public String toString() {
        return "NetworklessDevice [mDeviceId=" + this.mDeviceId + ", mOperatingMode=" + this.mOperatingMode + ", mCapabilitMask=" + this.mCapabilitMask + "]";
    }

    public int hashCode() {
        int result = (1 * 31) + this.mCapabilitMask;
        return (((((((result * 31) + (this.mDeviceId == null ? 0 : this.mDeviceId.hashCode())) * 31) + Arrays.hashCode(this.mMsisdnHash)) * 31) + (this.mNickName != null ? this.mNickName.hashCode() : 0)) * 31) + this.mOperatingMode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NetworklessDevice other = (NetworklessDevice) obj;
        if (this.mCapabilitMask != other.mCapabilitMask) {
            return false;
        }
        if (this.mDeviceId == null) {
            if (other.mDeviceId != null) {
                return false;
            }
        } else if (!this.mDeviceId.equals(other.mDeviceId)) {
            return false;
        }
        if (!Arrays.equals(this.mMsisdnHash, other.mMsisdnHash)) {
            return false;
        }
        if (this.mNickName == null) {
            if (other.mNickName != null) {
                return false;
            }
        } else if (!this.mNickName.equals(other.mNickName)) {
            return false;
        }
        if (this.mOperatingMode == other.mOperatingMode) {
            return true;
        }
        return false;
    }
}
