package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class MipProfileInfo implements Parcelable {
    public static final Parcelable.Creator<MipProfileInfo> CREATOR = new Parcelable.Creator<MipProfileInfo>() { // from class: com.oplus.telephony.MipProfileInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MipProfileInfo createFromParcel(Parcel in) {
            return new MipProfileInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MipProfileInfo[] newArray(int size) {
            return new MipProfileInfo[size];
        }
    };
    private static final int MAX_NAI_LEN = 72;
    private int mHomeAddress;
    private int mHomeAgentPriv;
    private int mHomeAgentSec;
    private int mMnAaaSpi;
    private int mMnHaSpi;
    private char[] mNai;
    private int mNaiLength;
    private int mRevTunPref;

    public MipProfileInfo(char[] nai, int naiLength, int revTunPref, int mnHaSpi, int mnAaaSpi, int homeAddress, int homeAgentPriv, int homeAgentSec) {
        this.mNai = new char[MAX_NAI_LEN];
        for (int i = 0; i < naiLength; i++) {
            this.mNai[i] = nai[i];
        }
        this.mNaiLength = naiLength;
        this.mRevTunPref = revTunPref;
        this.mMnHaSpi = mnHaSpi;
        this.mMnAaaSpi = mnAaaSpi;
        this.mHomeAddress = homeAddress;
        this.mHomeAgentPriv = homeAgentPriv;
        this.mHomeAgentSec = homeAgentSec;
    }

    protected MipProfileInfo(Parcel in) {
        this.mNai = new char[MAX_NAI_LEN];
        in.readCharArray(this.mNai);
        this.mNaiLength = in.readInt();
        this.mRevTunPref = in.readInt();
        this.mMnHaSpi = in.readInt();
        this.mMnAaaSpi = in.readInt();
        this.mHomeAddress = in.readInt();
        this.mHomeAgentPriv = in.readInt();
        this.mHomeAgentSec = in.readInt();
    }

    public char[] getNai() {
        return this.mNai;
    }

    public int getNaiLength() {
        return this.mNaiLength;
    }

    public int getRevTunPref() {
        return this.mRevTunPref;
    }

    public int getMnHaSpi() {
        return this.mMnHaSpi;
    }

    public int getMnAaaSpi() {
        return this.mMnAaaSpi;
    }

    public int getHomeAddress() {
        return this.mHomeAddress;
    }

    public int getHomeAgentPriv() {
        return this.mHomeAgentPriv;
    }

    public int getHomeAgentSec() {
        return this.mHomeAgentSec;
    }

    public String toString() {
        return "mNai: " + Arrays.toString(this.mNai) + "mNaiLength: " + this.mNaiLength + "mRevTunPref: " + this.mRevTunPref + ", mMnHaSpi: " + this.mMnHaSpi + ", mMnAaaSpi: " + this.mMnAaaSpi + ", mHomeAddress: " + this.mHomeAddress + ", mHomeAgentPriv: " + this.mHomeAgentPriv + ", mHomeAgentSec: " + this.mHomeAgentSec;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeCharArray(this.mNai);
        parcel.writeInt(this.mNaiLength);
        parcel.writeInt(this.mRevTunPref);
        parcel.writeInt(this.mMnHaSpi);
        parcel.writeInt(this.mMnAaaSpi);
        parcel.writeInt(this.mHomeAddress);
        parcel.writeInt(this.mHomeAgentPriv);
        parcel.writeInt(this.mHomeAgentSec);
    }
}
