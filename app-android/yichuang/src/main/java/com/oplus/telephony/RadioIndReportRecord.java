package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioIndReportRecord implements Parcelable {
    public static final Parcelable.Creator<RadioIndReportRecord> CREATOR = new Parcelable.Creator<RadioIndReportRecord>() { // from class: com.oplus.telephony.RadioIndReportRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioIndReportRecord createFromParcel(Parcel in) {
            return new RadioIndReportRecord(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioIndReportRecord[] newArray(int size) {
            return new RadioIndReportRecord[size];
        }
    };
    public int alignedTimes;
    public int discardTimes;
    public int msgId;
    public int wakeupTimes;

    public RadioIndReportRecord(int msgId, int wakeupTimes, int discardTimes, int alignedTimes) {
        this.msgId = msgId;
        this.wakeupTimes = wakeupTimes;
        this.discardTimes = discardTimes;
        this.alignedTimes = alignedTimes;
    }

    protected RadioIndReportRecord(Parcel in) {
        this.msgId = in.readInt();
        this.wakeupTimes = in.readInt();
        this.discardTimes = in.readInt();
        this.alignedTimes = in.readInt();
    }

    public String toString() {
        return "[ msgId:" + this.msgId + " wakeupTimes:" + this.wakeupTimes + " discardTimes:" + this.discardTimes + " alignedTimes:" + this.alignedTimes + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.msgId);
        parcel.writeInt(this.wakeupTimes);
        parcel.writeInt(this.discardTimes);
        parcel.writeInt(this.alignedTimes);
    }
}
