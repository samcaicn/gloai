package android.bluetooth;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothCodecType implements Parcelable {
    public static final long CODEC_ID_AAC = 2;
    public static final long CODEC_ID_APTX = 16797695;
    public static final long CODEC_ID_APTX_ADAPTIVE = -1392453633;
    public static final long CODEC_ID_APTX_HD = 604035071;
    public static final long CODEC_ID_APTX_TWSP = 620812287;
    public static final long CODEC_ID_LDAC = -1442763265;
    public static final long CODEC_ID_LHDCV3 = 327273495295L;
    public static final long CODEC_ID_LHDCV5 = 327307049727L;
    public static final long CODEC_ID_OPUS = 16834815;
    public static final long CODEC_ID_SBC = 0;
    public static final Parcelable.Creator<BluetoothCodecType> CREATOR = new Parcelable.Creator<BluetoothCodecType>() { // from class: android.bluetooth.BluetoothCodecType.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothCodecType createFromParcel(Parcel in) {
            return new BluetoothCodecType(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothCodecType[] newArray(int size) {
            return new BluetoothCodecType[size];
        }
    };
    private final long mCodecId;
    private final String mCodecName;
    private final int mNativeCodecType;

    private BluetoothCodecType(Parcel in) {
        this.mNativeCodecType = in.readInt();
        this.mCodecId = in.readLong();
        this.mCodecName = in.readString();
    }

    private BluetoothCodecType(int codecType, long codecId) {
        this.mNativeCodecType = codecType;
        this.mCodecId = codecId;
        this.mCodecName = BluetoothCodecConfig.getCodecName(codecType);
    }

    @SystemApi
    public BluetoothCodecType(int codecType, long codecId, String codecName) {
        this.mNativeCodecType = codecType;
        this.mCodecId = codecId;
        this.mCodecName = codecName;
    }

    public boolean isMandatoryCodec() {
        return this.mNativeCodecType == 0;
    }

    public long getCodecId() {
        return this.mCodecId;
    }

    public String getCodecName() {
        return this.mCodecName;
    }

    public int getNativeCodecType() {
        return this.mNativeCodecType;
    }

    public String toString() {
        return this.mCodecName;
    }

    public int hashCode() {
        return Long.hashCode(this.mCodecId);
    }

    public boolean equals(Object o) {
        if (!(o instanceof BluetoothCodecType)) {
            return false;
        }
        BluetoothCodecType other = (BluetoothCodecType) o;
        return other.mCodecId == this.mCodecId;
    }

    public static BluetoothCodecType createFromParcel(Parcel in) {
        return new BluetoothCodecType(in);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mNativeCodecType);
        dest.writeLong(this.mCodecId);
        dest.writeString(this.mCodecName);
    }

    @SystemApi
    public static BluetoothCodecType createFromType(int codecType) {
        long codecId;
        switch (codecType) {
            case 0:
                codecId = 0;
                break;
            case 1:
                codecId = 2;
                break;
            case 2:
                codecId = CODEC_ID_APTX;
                break;
            case 3:
                codecId = CODEC_ID_APTX_HD;
                break;
            case 4:
                codecId = CODEC_ID_LDAC;
                break;
            case 5:
            case 1000000:
                codecId = -1;
                break;
            case 6:
                codecId = CODEC_ID_OPUS;
                break;
            case 16:
                codecId = CODEC_ID_APTX_ADAPTIVE;
                break;
            case 17:
                codecId = CODEC_ID_APTX_TWSP;
                break;
            case 18:
                codecId = CODEC_ID_LHDCV3;
                break;
            case 19:
                codecId = CODEC_ID_LHDCV5;
                break;
            default:
                codecId = -1;
                break;
        }
        if (codecId == -1) {
            return null;
        }
        return new BluetoothCodecType(codecType, codecId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
