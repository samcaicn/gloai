package android.app.adservices.consent;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class ConsentParcel implements Parcelable {
    public static final int ALL_API = 1;
    public static final Parcelable.Creator<ConsentParcel> CREATOR = new Parcelable.Creator<ConsentParcel>() { // from class: android.app.adservices.consent.ConsentParcel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConsentParcel createFromParcel(Parcel in) {
            return new ConsentParcel(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConsentParcel[] newArray(int size) {
            return new ConsentParcel[size];
        }
    };
    public static final int FLEDGE = 3;
    public static final int MEASUREMENT = 4;
    public static final int TOPICS = 2;
    public static final int UNKNOWN = 0;
    private final int mConsentApiType;
    private final boolean mIsGiven;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface ConsentApiType {
    }

    private ConsentParcel(Builder builder) {
        this.mIsGiven = builder.mIsGiven;
        this.mConsentApiType = builder.mConsentApiType;
    }

    private ConsentParcel(Parcel in) {
        this.mConsentApiType = in.readInt();
        this.mIsGiven = in.readBoolean();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mConsentApiType);
        out.writeBoolean(this.mIsGiven);
    }

    public int getConsentApiType() {
        return this.mConsentApiType;
    }

    public boolean isIsGiven() {
        return this.mIsGiven;
    }

    public static ConsentParcel createRevokedConsent(int consentApiType) {
        return new Builder().setConsentApiType(consentApiType).setIsGiven(false).build();
    }

    public static ConsentParcel createGivenConsent(int consentApiType) {
        return new Builder().setConsentApiType(consentApiType).setIsGiven(true).build();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private int mConsentApiType = 0;
        private boolean mIsGiven = false;

        public Builder setConsentApiType(int consentApiType) {
            this.mConsentApiType = consentApiType;
            return this;
        }

        public Builder setIsGiven(Boolean isGiven) {
            this.mIsGiven = isGiven != null ? isGiven.booleanValue() : false;
            return this;
        }

        public ConsentParcel build() {
            if (this.mConsentApiType == 0) {
                throw new IllegalArgumentException("One must set the valid ConsentApiType");
            }
            return new ConsentParcel(this);
        }
    }
}
