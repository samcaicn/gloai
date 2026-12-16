package android.security.keymaster;

import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class KeymasterArgument implements Parcelable {
    public static final Parcelable.Creator<KeymasterArgument> CREATOR = new Parcelable.Creator<KeymasterArgument>() { // from class: android.security.keymaster.KeymasterArgument.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KeymasterArgument createFromParcel(Parcel in) {
            int pos = in.dataPosition();
            int tag = in.readInt();
            switch (KeymasterDefs.getTagType(tag)) {
                case Integer.MIN_VALUE:
                case KeymasterDefs.KM_BYTES /* -1879048192 */:
                    return new KeymasterBlobArgument(tag, in);
                case KeymasterDefs.KM_ULONG_REP /* -1610612736 */:
                case KeymasterDefs.KM_ULONG /* 1342177280 */:
                    return new KeymasterLongArgument(tag, in);
                case 268435456:
                case 536870912:
                case 805306368:
                case 1073741824:
                    return new KeymasterIntArgument(tag, in);
                case KeymasterDefs.KM_DATE /* 1610612736 */:
                    return new KeymasterDateArgument(tag, in);
                case KeymasterDefs.KM_BOOL /* 1879048192 */:
                    return new KeymasterBooleanArgument(tag, in);
                default:
                    throw new ParcelFormatException("Bad tag: " + tag + " at " + pos);
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KeymasterArgument[] newArray(int size) {
            return new KeymasterArgument[size];
        }
    };
    public final int tag;

    public abstract void writeValue(Parcel parcel);

    /* JADX INFO: Access modifiers changed from: protected */
    public KeymasterArgument(int tag) {
        this.tag = tag;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.tag);
        writeValue(out);
    }
}
