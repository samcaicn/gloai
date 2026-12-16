package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class DhcpOption implements Parcelable {
    public static final Parcelable.Creator<DhcpOption> CREATOR = new Parcelable.Creator<DhcpOption>() { // from class: android.net.DhcpOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DhcpOption createFromParcel(Parcel in) {
            return new DhcpOption(in.readByte(), in.createByteArray());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DhcpOption[] newArray(int size) {
            return new DhcpOption[size];
        }
    };
    private final byte mType;
    private final byte[] mValue;

    public DhcpOption(byte type, byte[] value) {
        this.mType = type;
        this.mValue = value;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByte(this.mType);
        dest.writeByteArray(this.mValue);
    }

    public byte getType() {
        return this.mType;
    }

    public byte[] getValue() {
        if (this.mValue == null) {
            return null;
        }
        return (byte[]) this.mValue.clone();
    }
}
