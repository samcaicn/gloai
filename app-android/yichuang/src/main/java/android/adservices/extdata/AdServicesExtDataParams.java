package android.adservices.extdata;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdServicesExtDataParams implements Parcelable {
    public static final int BOOLEAN_FALSE = 0;
    public static final int BOOLEAN_TRUE = 1;
    public static final int BOOLEAN_UNKNOWN = -1;
    public static final Parcelable.Creator<AdServicesExtDataParams> CREATOR = new Parcelable.Creator<AdServicesExtDataParams>() { // from class: android.adservices.extdata.AdServicesExtDataParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdServicesExtDataParams createFromParcel(Parcel in) {
            return new AdServicesExtDataParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdServicesExtDataParams[] newArray(int size) {
            return new AdServicesExtDataParams[size];
        }
    };
    public static final int STATE_MANUAL_INTERACTIONS_RECORDED = 1;
    public static final int STATE_NO_MANUAL_INTERACTIONS_RECORDED = -1;
    public static final int STATE_UNKNOWN = 0;
    private final int mIsAdultAccount;
    private final int mIsMeasurementConsented;
    private final int mIsNotificationDisplayed;
    private final int mIsU18Account;
    private final int mManualInteractionWithConsentStatus;
    private final long mMeasurementRollbackApexVersion;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface TriStateBoolean {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface UserManualInteraction {
    }

    public AdServicesExtDataParams(int isNotificationDisplayed, int isMeasurementConsented, int isU18Account, int isAdultAccount, int manualInteractionWithConsentStatus, long measurementRollbackApexVersion) {
        this.mIsNotificationDisplayed = isNotificationDisplayed;
        this.mIsMeasurementConsented = isMeasurementConsented;
        this.mIsU18Account = isU18Account;
        this.mIsAdultAccount = isAdultAccount;
        this.mManualInteractionWithConsentStatus = manualInteractionWithConsentStatus;
        this.mMeasurementRollbackApexVersion = measurementRollbackApexVersion;
    }

    private AdServicesExtDataParams(Parcel in) {
        this.mIsNotificationDisplayed = in.readInt();
        this.mIsMeasurementConsented = in.readInt();
        this.mIsU18Account = in.readInt();
        this.mIsAdultAccount = in.readInt();
        this.mManualInteractionWithConsentStatus = in.readInt();
        this.mMeasurementRollbackApexVersion = in.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mIsNotificationDisplayed);
        out.writeInt(this.mIsMeasurementConsented);
        out.writeInt(this.mIsU18Account);
        out.writeInt(this.mIsAdultAccount);
        out.writeInt(this.mManualInteractionWithConsentStatus);
        out.writeLong(this.mMeasurementRollbackApexVersion);
    }

    public int getIsNotificationDisplayed() {
        return this.mIsNotificationDisplayed;
    }

    public int getIsMeasurementConsented() {
        return this.mIsMeasurementConsented;
    }

    public int getIsU18Account() {
        return this.mIsU18Account;
    }

    public int getIsAdultAccount() {
        return this.mIsAdultAccount;
    }

    public int getManualInteractionWithConsentStatus() {
        return this.mManualInteractionWithConsentStatus;
    }

    public long getMeasurementRollbackApexVersion() {
        return this.mMeasurementRollbackApexVersion;
    }

    public String toString() {
        return String.format("AdServicesExtDataParams{mIsNotificationDisplayed=%d, mIsMsmtConsented=%d, mIsU18Account=%d, mIsAdultAccount=%d, mManualInteractionWithConsentStatus=%d, mMsmtRollbackApexVersion=%d}", Integer.valueOf(this.mIsNotificationDisplayed), Integer.valueOf(this.mIsMeasurementConsented), Integer.valueOf(this.mIsU18Account), Integer.valueOf(this.mIsAdultAccount), Integer.valueOf(this.mManualInteractionWithConsentStatus), Long.valueOf(this.mMeasurementRollbackApexVersion));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private int mIsAdultAccount;
        private int mIsU18Account;
        private int mManualInteractionWithConsentStatus;
        private int mMsmtConsent;
        private long mMsmtRollbackApexVersion;
        private int mNotificationDisplayed;

        public Builder setNotificationDisplayed(int notificationDisplayed) {
            this.mNotificationDisplayed = notificationDisplayed;
            return this;
        }

        public Builder setMsmtConsent(int msmtConsent) {
            this.mMsmtConsent = msmtConsent;
            return this;
        }

        public Builder setIsU18Account(int isU18Account) {
            this.mIsU18Account = isU18Account;
            return this;
        }

        public Builder setIsAdultAccount(int isAdultAccount) {
            this.mIsAdultAccount = isAdultAccount;
            return this;
        }

        public Builder setManualInteractionWithConsentStatus(int manualInteractionWithConsentStatus) {
            this.mManualInteractionWithConsentStatus = manualInteractionWithConsentStatus;
            return this;
        }

        public Builder setMsmtRollbackApexVersion(long msmtRollbackApexVersion) {
            this.mMsmtRollbackApexVersion = msmtRollbackApexVersion;
            return this;
        }

        public AdServicesExtDataParams build() {
            return new AdServicesExtDataParams(this.mNotificationDisplayed, this.mMsmtConsent, this.mIsU18Account, this.mIsAdultAccount, this.mManualInteractionWithConsentStatus, this.mMsmtRollbackApexVersion);
        }
    }
}
