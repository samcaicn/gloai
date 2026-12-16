package android.adservices.adselection;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.InputEvent;
import com.android.adservices.AdServicesParcelableUtil;
import com.android.internal.util.Preconditions;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class ReportInteractionInput implements Parcelable {
    public static final Parcelable.Creator<ReportInteractionInput> CREATOR = new Parcelable.Creator<ReportInteractionInput>() { // from class: android.adservices.adselection.ReportInteractionInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReportInteractionInput createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new ReportInteractionInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReportInteractionInput[] newArray(int size) {
            return new ReportInteractionInput[size];
        }
    };
    private static final int UNSET_REPORTING_DESTINATIONS = 0;
    private static final String UNSET_REPORTING_DESTINATIONS_MESSAGE = "Reporting Destinations bitfield not set.";
    private final String mAdId;
    private final long mAdSelectionId;
    private final String mCallerPackageName;
    private final String mCallerSdkName;
    private final InputEvent mInputEvent;
    private final String mInteractionData;
    private final String mInteractionKey;
    private final int mReportingDestinations;

    private ReportInteractionInput(long adSelectionId, String interactionKey, String interactionData, String callerPackageName, int reportingDestinations, InputEvent inputEvent, String adId, String callerSdkName) {
        Objects.requireNonNull(interactionKey);
        Objects.requireNonNull(interactionData);
        Objects.requireNonNull(callerPackageName);
        this.mAdSelectionId = adSelectionId;
        this.mInteractionKey = interactionKey;
        this.mInteractionData = interactionData;
        this.mCallerPackageName = callerPackageName;
        this.mReportingDestinations = reportingDestinations;
        this.mInputEvent = inputEvent;
        this.mAdId = adId;
        this.mCallerSdkName = callerSdkName;
    }

    private ReportInteractionInput(final Parcel in) {
        this.mAdSelectionId = in.readLong();
        this.mInteractionKey = in.readString();
        this.mInteractionData = in.readString();
        this.mCallerPackageName = in.readString();
        this.mReportingDestinations = in.readInt();
        Parcelable.Creator creator = InputEvent.CREATOR;
        Objects.requireNonNull(creator);
        this.mInputEvent = (InputEvent) AdServicesParcelableUtil.readNullableFromParcel(in, new ReportInteractionInput$$ExternalSyntheticLambda2(creator));
        this.mAdId = (String) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.adselection.ReportInteractionInput$$ExternalSyntheticLambda3
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                String readString;
                readString = in.readString();
                return readString;
            }
        });
        this.mCallerSdkName = (String) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.adselection.ReportInteractionInput$$ExternalSyntheticLambda4
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                String readString;
                readString = in.readString();
                return readString;
            }
        });
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, final int flags) {
        Objects.requireNonNull(dest);
        dest.writeLong(this.mAdSelectionId);
        dest.writeString(this.mInteractionKey);
        dest.writeString(this.mInteractionData);
        dest.writeString(this.mCallerPackageName);
        dest.writeInt(this.mReportingDestinations);
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mInputEvent, new AdServicesParcelableUtil.ParcelWriter() { // from class: android.adservices.adselection.ReportInteractionInput$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelWriter
            public final void write(Parcel parcel, Object obj) {
                ((InputEvent) obj).writeToParcel(parcel, flags);
            }
        });
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mAdId, new ReportInteractionInput$$ExternalSyntheticLambda1());
        AdServicesParcelableUtil.writeNullableToParcel(dest, this.mCallerSdkName, new ReportInteractionInput$$ExternalSyntheticLambda1());
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public String getInteractionKey() {
        return this.mInteractionKey;
    }

    public String getInteractionData() {
        return this.mInteractionData;
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    public int getReportingDestinations() {
        return this.mReportingDestinations;
    }

    public InputEvent getInputEvent() {
        return this.mInputEvent;
    }

    public String getAdId() {
        return this.mAdId;
    }

    public String getCallerSdkName() {
        return this.mCallerSdkName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mAdId;
        private String mCallerPackageName;
        private String mCallerSdkName;
        private InputEvent mInputEvent;
        private String mInteractionData;
        private String mInteractionKey;
        private long mAdSelectionId = 0;
        private int mReportingDestinations = 0;

        public Builder setAdSelectionId(long adSelectionId) {
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setInteractionKey(String interactionKey) {
            Objects.requireNonNull(interactionKey);
            this.mInteractionKey = interactionKey;
            return this;
        }

        public Builder setInteractionData(String interactionData) {
            Objects.requireNonNull(interactionData);
            this.mInteractionData = interactionData;
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public Builder setReportingDestinations(int reportingDestinations) {
            Preconditions.checkArgument(reportingDestinations != 0, ReportInteractionInput.UNSET_REPORTING_DESTINATIONS_MESSAGE);
            this.mReportingDestinations = reportingDestinations;
            return this;
        }

        public Builder setInputEvent(InputEvent inputEvent) {
            this.mInputEvent = inputEvent;
            return this;
        }

        public Builder setAdId(String adId) {
            this.mAdId = adId;
            return this;
        }

        public Builder setCallerSdkName(String callerSdkName) {
            this.mCallerSdkName = callerSdkName;
            return this;
        }

        public ReportInteractionInput build() {
            Objects.requireNonNull(this.mInteractionKey);
            Objects.requireNonNull(this.mInteractionData);
            Objects.requireNonNull(this.mCallerPackageName);
            Preconditions.checkArgument(this.mAdSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            Preconditions.checkArgument(this.mReportingDestinations != 0, ReportInteractionInput.UNSET_REPORTING_DESTINATIONS_MESSAGE);
            return new ReportInteractionInput(this.mAdSelectionId, this.mInteractionKey, this.mInteractionData, this.mCallerPackageName, this.mReportingDestinations, this.mInputEvent, this.mAdId, this.mCallerSdkName);
        }
    }
}
