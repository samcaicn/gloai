package android.nearby;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.internal.util.Preconditions;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class CredentialElement implements Parcelable {
    public static final Parcelable.Creator<CredentialElement> CREATOR = new Parcelable.Creator<CredentialElement>() { // from class: android.nearby.CredentialElement.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CredentialElement createFromParcel(Parcel in) {
            String key = in.readString();
            byte[] value = new byte[in.readInt()];
            in.readByteArray(value);
            return new CredentialElement(key, value);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CredentialElement[] newArray(int size) {
            return new CredentialElement[size];
        }
    };
    private final String mKey;
    private final byte[] mValue;

    public CredentialElement(String key, byte[] value) {
        Preconditions.checkState((key == null || value == null) ? false : true, "neither key or value can be null");
        this.mKey = key;
        this.mValue = value;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mKey);
        dest.writeInt(this.mValue.length);
        dest.writeByteArray(this.mValue);
    }

    public String getKey() {
        return this.mKey;
    }

    public byte[] getValue() {
        return this.mValue;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CredentialElement)) {
            return false;
        }
        CredentialElement that = (CredentialElement) obj;
        return this.mKey.equals(that.mKey) && Arrays.equals(this.mValue, that.mValue);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mKey.hashCode()), Integer.valueOf(Arrays.hashCode(this.mValue)));
    }
}
