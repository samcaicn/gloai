package android.adservices.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdTechIdentifier implements Parcelable {
    public static final Parcelable.Creator<AdTechIdentifier> CREATOR = new Parcelable.Creator<AdTechIdentifier>() { // from class: android.adservices.common.AdTechIdentifier.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdTechIdentifier createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AdTechIdentifier(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdTechIdentifier[] newArray(int size) {
            return new AdTechIdentifier[size];
        }
    };
    private final String mIdentifier;

    private AdTechIdentifier(Parcel in) {
        this(in.readString());
    }

    private AdTechIdentifier(String adTechIdentifier) {
        this(adTechIdentifier, true);
    }

    private AdTechIdentifier(String adTechIdentifier, boolean validate) {
        Objects.requireNonNull(adTechIdentifier);
        if (validate) {
            validate(adTechIdentifier);
        }
        this.mIdentifier = adTechIdentifier;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeString(this.mIdentifier);
    }

    public boolean equals(Object o) {
        return (o instanceof AdTechIdentifier) && this.mIdentifier.equals(((AdTechIdentifier) o).toString());
    }

    public int hashCode() {
        return this.mIdentifier.hashCode();
    }

    public String toString() {
        return this.mIdentifier;
    }

    public static AdTechIdentifier fromString(String source) {
        return fromString(source, true);
    }

    public static AdTechIdentifier fromString(String source, boolean validate) {
        return new AdTechIdentifier(source, validate);
    }

    private void validate(String inputString) {
    }
}
