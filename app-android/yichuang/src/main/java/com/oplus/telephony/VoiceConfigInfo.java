package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class VoiceConfigInfo implements Parcelable {
    public static final Parcelable.Creator<VoiceConfigInfo> CREATOR = new Parcelable.Creator<VoiceConfigInfo>() { // from class: com.oplus.telephony.VoiceConfigInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VoiceConfigInfo createFromParcel(Parcel in) {
            return new VoiceConfigInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VoiceConfigInfo[] newArray(int size) {
            return new VoiceConfigInfo[size];
        }
    };
    private int mHomeOrigVoiceSo;
    private int mHomePageVoiceSo;
    private int mRoamOrigVoiceSo;

    public VoiceConfigInfo(int homeOrigVoiceSo, int homePageVoiceSo, int roamOrigVoiceSo) {
        this.mHomeOrigVoiceSo = homeOrigVoiceSo;
        this.mHomePageVoiceSo = homePageVoiceSo;
        this.mRoamOrigVoiceSo = roamOrigVoiceSo;
    }

    protected VoiceConfigInfo(Parcel in) {
        this.mHomeOrigVoiceSo = in.readInt();
        this.mHomePageVoiceSo = in.readInt();
        this.mRoamOrigVoiceSo = in.readInt();
    }

    public int getHomeOrigVoiceSo() {
        return this.mHomeOrigVoiceSo;
    }

    public int getHomePageVoiceSo() {
        return this.mHomePageVoiceSo;
    }

    public int getRoamOrigVoiceSo() {
        return this.mRoamOrigVoiceSo;
    }

    public String toString() {
        return "mHomeOrigVoiceSo=" + this.mHomeOrigVoiceSo + ", mHomePageVoiceSo=" + this.mHomePageVoiceSo + ", mRoamOrigVoiceSo=" + this.mRoamOrigVoiceSo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mHomeOrigVoiceSo);
        parcel.writeInt(this.mHomePageVoiceSo);
        parcel.writeInt(this.mRoamOrigVoiceSo);
    }
}
