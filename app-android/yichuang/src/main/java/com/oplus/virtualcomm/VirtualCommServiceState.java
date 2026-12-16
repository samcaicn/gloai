package com.oplus.virtualcomm;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class VirtualCommServiceState implements Parcelable {
    public static final int CONNECTION_TYPE_AP = 16;
    public static final int CONNECTION_TYPE_BLE = 4;
    public static final int CONNECTION_TYPE_BT = 1;
    public static final int CONNECTION_TYPE_P2P = 2;
    public static final Parcelable.Creator<VirtualCommServiceState> CREATOR = new Parcelable.Creator<VirtualCommServiceState>() { // from class: com.oplus.virtualcomm.VirtualCommServiceState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VirtualCommServiceState createFromParcel(Parcel in) {
            return new VirtualCommServiceState(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VirtualCommServiceState[] newArray(int size) {
            return new VirtualCommServiceState[size];
        }
    };
    static final String LOG_TAG = "VirtualCommState";
    public static final int STATE_IN_SERVICE = 0;
    public static final int STATE_NOT_AVAILABLE = 2;
    public static final int STATE_OUT_OF_SERVICE = 1;
    private String mBtAddress;
    private int mConnectType;
    private boolean mHasONetDevice;
    private boolean mIsSameAccount;
    private String mLocalDeviceName;
    private String mPeerDeviceModel;
    private String mPeerDeviceName;
    private int mState;

    public VirtualCommServiceState() {
        this.mState = 2;
        this.mPeerDeviceName = null;
        this.mPeerDeviceModel = null;
        this.mLocalDeviceName = null;
        this.mConnectType = 0;
        this.mBtAddress = null;
        this.mIsSameAccount = false;
        this.mHasONetDevice = false;
    }

    public VirtualCommServiceState(VirtualCommServiceState s) {
        this.mState = 2;
        this.mPeerDeviceName = null;
        this.mPeerDeviceModel = null;
        this.mLocalDeviceName = null;
        this.mConnectType = 0;
        this.mBtAddress = null;
        this.mIsSameAccount = false;
        this.mHasONetDevice = false;
        copyFrom(s);
    }

    private void copyFrom(VirtualCommServiceState s) {
        this.mState = s.mState;
        this.mPeerDeviceName = s.mPeerDeviceName;
        this.mPeerDeviceModel = s.mPeerDeviceModel;
        this.mLocalDeviceName = s.mLocalDeviceName;
        this.mConnectType = s.mConnectType;
        this.mBtAddress = s.mBtAddress;
        this.mIsSameAccount = s.mIsSameAccount;
        this.mHasONetDevice = s.mHasONetDevice;
    }

    public VirtualCommServiceState(Parcel in) {
        this.mState = 2;
        this.mPeerDeviceName = null;
        this.mPeerDeviceModel = null;
        this.mLocalDeviceName = null;
        this.mConnectType = 0;
        this.mBtAddress = null;
        this.mIsSameAccount = false;
        this.mHasONetDevice = false;
        this.mState = in.readInt();
        this.mPeerDeviceName = in.readString();
        this.mPeerDeviceModel = in.readString();
        this.mLocalDeviceName = in.readString();
        this.mConnectType = in.readInt();
        this.mBtAddress = in.readString();
        this.mIsSameAccount = in.readByte() != 0;
        this.mHasONetDevice = in.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mState);
        parcel.writeString(this.mPeerDeviceName);
        parcel.writeString(this.mPeerDeviceModel);
        parcel.writeString(this.mLocalDeviceName);
        parcel.writeInt(this.mConnectType);
        parcel.writeString(this.mBtAddress);
        parcel.writeByte(this.mIsSameAccount ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mHasONetDevice ? (byte) 1 : (byte) 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setState(int state) {
        this.mState = state;
    }

    public void setPeerDeviceName(String peerName) {
        this.mPeerDeviceName = peerName;
    }

    public void setPeerDeviceModel(String peerModel) {
        this.mPeerDeviceModel = peerModel;
    }

    public void setLocalDeviceName(String localName) {
        this.mLocalDeviceName = localName;
    }

    public void setConnectType(int connectType) {
        this.mConnectType = connectType;
    }

    public void setBtAddress(String btAddress) {
        this.mBtAddress = btAddress;
    }

    public void setSameAccountFlag(boolean isSameAccount) {
        this.mIsSameAccount = isSameAccount;
    }

    public void setHasONetDevice(boolean hasONetDevice) {
        this.mHasONetDevice = hasONetDevice;
    }

    public int getState() {
        return this.mState;
    }

    public String getPeerDeviceName() {
        return this.mPeerDeviceName;
    }

    public String getPeerDeviceModel() {
        return this.mPeerDeviceModel;
    }

    public String getLocalDeviceName() {
        return this.mPeerDeviceName;
    }

    public int getConnectType() {
        return this.mConnectType;
    }

    public String getBtAddress() {
        return this.mBtAddress;
    }

    public String getBtAddress(Context context) {
        if (context != null) {
            context.getPackageManager();
            if (context.checkCallingOrSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0) {
                return this.mBtAddress;
            }
            return "";
        }
        return "";
    }

    public boolean getSameAccountFlag() {
        return this.mIsSameAccount;
    }

    public boolean hashONetDevice() {
        return this.mHasONetDevice;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        VirtualCommServiceState that = (VirtualCommServiceState) o;
        if (this.mState == that.mState && this.mConnectType == that.mConnectType && Objects.equals(this.mPeerDeviceName, that.mPeerDeviceName) && Objects.equals(this.mLocalDeviceName, that.mLocalDeviceName) && this.mIsSameAccount == that.mIsSameAccount && this.mHasONetDevice == that.mHasONetDevice) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mState), this.mPeerDeviceName, this.mLocalDeviceName, Integer.valueOf(this.mConnectType), Boolean.valueOf(this.mIsSameAccount), Boolean.valueOf(this.mHasONetDevice));
    }

    public String toString() {
        return "VirtualCommServiceState{mState=" + this.mState + ", mPeerDeviceName='" + this.mPeerDeviceName + "', mLocalDeviceName='" + this.mLocalDeviceName + "', mConnectType=" + this.mConnectType + ", mIsSameAccount=" + this.mIsSameAccount + ", mHasONetDevice" + this.mHasONetDevice + '}';
    }
}
