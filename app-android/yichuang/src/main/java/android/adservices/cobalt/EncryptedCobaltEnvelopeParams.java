package android.adservices.cobalt;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class EncryptedCobaltEnvelopeParams implements Parcelable {
    public static final Parcelable.Creator<EncryptedCobaltEnvelopeParams> CREATOR = new Parcelable.Creator<EncryptedCobaltEnvelopeParams>() { // from class: android.adservices.cobalt.EncryptedCobaltEnvelopeParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EncryptedCobaltEnvelopeParams createFromParcel(Parcel in) {
            return new EncryptedCobaltEnvelopeParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EncryptedCobaltEnvelopeParams[] newArray(int size) {
            return new EncryptedCobaltEnvelopeParams[size];
        }
    };
    public static final int ENVIRONMENT_DEV = 1;
    public static final int ENVIRONMENT_PROD = 0;
    private final byte[] mCipherText;
    private final int mEnvironment;
    private final int mKeyIndex;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface Environment {
    }

    public EncryptedCobaltEnvelopeParams(int environment, int keyIndex, byte[] cipherText) {
        this.mEnvironment = environment;
        this.mKeyIndex = keyIndex;
        this.mCipherText = (byte[]) Objects.requireNonNull(cipherText);
    }

    private EncryptedCobaltEnvelopeParams(Parcel in) {
        this.mEnvironment = in.readInt();
        this.mKeyIndex = in.readInt();
        this.mCipherText = in.createByteArray();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mEnvironment);
        out.writeInt(this.mKeyIndex);
        out.writeByteArray(this.mCipherText);
    }

    public int getEnvironment() {
        return this.mEnvironment;
    }

    public int getKeyIndex() {
        return this.mKeyIndex;
    }

    public byte[] getCipherText() {
        return this.mCipherText;
    }
}
