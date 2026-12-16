package com.oplus.internal.evolution;

import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.telephony.Rlog;
import com.android.internal.telephony.uicc.IccUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PendingSendSms implements Parcelable {
    public static final Parcelable.Creator<PendingSendSms> CREATOR = new Parcelable.Creator<PendingSendSms>() { // from class: com.oplus.internal.evolution.PendingSendSms.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendingSendSms createFromParcel(Parcel in) {
            return new PendingSendSms(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendingSendSms[] newArray(int size) {
            return new PendingSendSms[size];
        }
    };
    private int messageRef;
    private String pdu;
    private Message respone;
    private int serial;
    private int what;

    public PendingSendSms(int serial, int what, Message respone, String pdu) {
        this.serial = serial;
        this.what = what;
        this.respone = respone;
        this.pdu = pdu;
        this.messageRef = getMessageRefByPdu(pdu);
    }

    public int getSerial() {
        return this.serial;
    }

    public int getMessageRef() {
        return this.messageRef;
    }

    public int getWhat() {
        return this.what;
    }

    public Message getRespone() {
        return this.respone;
    }

    public String getPdu() {
        return this.pdu;
    }

    protected PendingSendSms(Parcel in) {
        this.serial = in.readInt();
        this.what = in.readInt();
        this.messageRef = in.readInt();
        this.respone = (Message) in.readParcelable(Message.class.getClassLoader());
        this.pdu = in.readString16NoHelper();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.serial);
        dest.writeInt(this.what);
        dest.writeInt(this.messageRef);
        dest.writeParcelable(this.respone, flags);
        dest.writeString16NoHelper(this.pdu);
    }

    private int getMessageRefByPdu(String pdu) {
        byte[] pduBytes = IccUtils.hexStringToBytes(pdu);
        if (pduBytes == null || (pduBytes != null && pduBytes.length < 2)) {
            Rlog.e("PendingSendSms", "wrong pdu");
            return -1;
        }
        int mti = pduBytes[0];
        int messageRef = pduBytes[1] & 255;
        Rlog.i("PendingSendSms", "mti: " + mti + ", messageRef: " + messageRef);
        return messageRef;
    }

    public String toString() {
        return new StringBuffer("PendingSendSms:").append(" serial=" + this.serial).append(" what=" + this.what).append(", messageRef=" + this.messageRef).toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
