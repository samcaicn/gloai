package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioRsuSimlockLockStatus implements Parcelable {
    public static final Parcelable.Creator<RadioRsuSimlockLockStatus> CREATOR = new Parcelable.Creator<RadioRsuSimlockLockStatus>() { // from class: com.oplus.telephony.RadioRsuSimlockLockStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioRsuSimlockLockStatus createFromParcel(Parcel in) {
            return new RadioRsuSimlockLockStatus(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioRsuSimlockLockStatus[] newArray(int size) {
            return new RadioRsuSimlockLockStatus[size];
        }
    };
    private byte mBlacklist;
    private int mCategory;
    private byte mCategoryOkToReactivate;
    private byte mCategoryStatus;
    private byte mCkPresent;
    private int mCurrRetries;
    private byte mIsPersoEverLocked;
    private int mNumRetriesMax;

    public RadioRsuSimlockLockStatus(int category, byte categoryStatus, byte blacklist, int numRetriesMax, int currRetries, byte categoryOkToReactivate, byte ckPresent, byte isPersoEverLocked) {
        this.mCategory = category;
        this.mCategoryStatus = categoryStatus;
        this.mBlacklist = blacklist;
        this.mNumRetriesMax = numRetriesMax;
        this.mCurrRetries = currRetries;
        this.mCategoryOkToReactivate = categoryOkToReactivate;
        this.mCkPresent = ckPresent;
        this.mIsPersoEverLocked = isPersoEverLocked;
    }

    public RadioRsuSimlockLockStatus(byte[] data) {
        ByteBuffer byteBuffer = ByteBuffer.wrap(data);
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        this.mCategory = byteBuffer.get();
        this.mCategoryStatus = byteBuffer.get();
        this.mBlacklist = byteBuffer.get();
        byteBuffer.get();
        this.mNumRetriesMax = byteBuffer.getInt();
        this.mCurrRetries = byteBuffer.getInt();
        this.mCategoryOkToReactivate = byteBuffer.get();
        this.mCkPresent = byteBuffer.get();
        this.mIsPersoEverLocked = byteBuffer.get();
    }

    protected RadioRsuSimlockLockStatus(Parcel in) {
        this.mCategory = in.readInt();
        this.mCategoryStatus = in.readByte();
        this.mBlacklist = in.readByte();
        this.mNumRetriesMax = in.readInt();
        this.mCurrRetries = in.readInt();
        this.mCategoryOkToReactivate = in.readByte();
        this.mCkPresent = in.readByte();
        this.mIsPersoEverLocked = in.readByte();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RadioRsuSimlockLockStatus{").append(this.mCategory).append(", ").append((int) this.mCategoryStatus).append(", ").append((int) this.mBlacklist).append(", ").append(this.mNumRetriesMax).append(", ").append(this.mCurrRetries).append(", ").append((int) this.mCategoryOkToReactivate).append(", ").append((int) this.mCkPresent).append(", ").append((int) this.mIsPersoEverLocked).append("}");
        return sb.toString();
    }

    public int getCategory() {
        return this.mCategory;
    }

    public byte getCategoryStatus() {
        return this.mCategoryStatus;
    }

    public byte getBlacklist() {
        return this.mBlacklist;
    }

    public int getNumRetriesMax() {
        return this.mNumRetriesMax;
    }

    public int getCurrRetries() {
        return this.mCurrRetries;
    }

    public byte getCategoryOkToReactivate() {
        return this.mCategoryOkToReactivate;
    }

    public byte getCkPresent() {
        return this.mCkPresent;
    }

    public byte getIsPersoEverLocked() {
        return this.mIsPersoEverLocked;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mCategory);
        dest.writeByte(this.mCategoryStatus);
        dest.writeByte(this.mBlacklist);
        dest.writeInt(this.mNumRetriesMax);
        dest.writeInt(this.mCurrRetries);
        dest.writeByte(this.mCategoryOkToReactivate);
        dest.writeByte(this.mCkPresent);
        dest.writeByte(this.mIsPersoEverLocked);
    }
}
