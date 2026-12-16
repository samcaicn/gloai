package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioImsMessage implements Parcelable {
    public static final Parcelable.Creator<RadioImsMessage> CREATOR = new Parcelable.Creator<RadioImsMessage>() { // from class: com.oplus.telephony.RadioImsMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioImsMessage createFromParcel(Parcel in) {
            return new RadioImsMessage(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioImsMessage[] newArray(int size) {
            return new RadioImsMessage[size];
        }
    };
    public int direction;
    public int messageId;
    public int responseCode;
    public int sdpPresense;
    public String sipCallId;
    public String sipMessage;

    public RadioImsMessage(int messageId, int direction, int sdpPresense, int responseCode, String sipCallId, String sipMessage) {
        this.messageId = messageId;
        this.direction = direction;
        this.sdpPresense = sdpPresense;
        this.responseCode = responseCode;
        this.sipCallId = sipCallId;
        this.sipMessage = sipMessage;
    }

    protected RadioImsMessage(Parcel in) {
        this.messageId = in.readInt();
        this.direction = in.readInt();
        this.sdpPresense = in.readInt();
        this.responseCode = in.readInt();
        this.sipCallId = in.readString();
        this.sipMessage = in.readString();
    }

    public String toString() {
        return "RadioImsMessage{ messageId = " + this.messageId + ", direction = " + this.direction + ", sdpPresense = " + this.sdpPresense + ", responseCode = " + this.responseCode + ", sipCallId = " + (this.sipCallId != null ? Integer.valueOf(this.sipCallId.length()) : "null") + ", sipMessage = " + (this.sipMessage != null ? Integer.valueOf(this.sipMessage.length()) : "null") + " }";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.messageId);
        parcel.writeInt(this.direction);
        parcel.writeInt(this.sdpPresense);
        parcel.writeInt(this.responseCode);
        parcel.writeString(this.sipCallId);
        parcel.writeString(this.sipMessage);
    }
}
