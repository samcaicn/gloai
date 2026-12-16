package android.adservices.adselection;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.util.Preconditions;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class ReportImpressionInput implements Parcelable {
    public static final Parcelable.Creator<ReportImpressionInput> CREATOR = new Parcelable.Creator<ReportImpressionInput>() { // from class: android.adservices.adselection.ReportImpressionInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReportImpressionInput createFromParcel(Parcel in) {
            return new ReportImpressionInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReportImpressionInput[] newArray(int size) {
            return new ReportImpressionInput[size];
        }
    };
    private final AdSelectionConfig mAdSelectionConfig;
    private final long mAdSelectionId;
    private final String mCallerPackageName;

    private ReportImpressionInput(long adSelectionId, AdSelectionConfig adSelectionConfig, String callerPackageName) {
        Objects.requireNonNull(adSelectionConfig);
        this.mAdSelectionId = adSelectionId;
        this.mAdSelectionConfig = adSelectionConfig;
        this.mCallerPackageName = callerPackageName;
    }

    private ReportImpressionInput(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdSelectionId = in.readLong();
        this.mAdSelectionConfig = AdSelectionConfig.CREATOR.createFromParcel(in);
        this.mCallerPackageName = in.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeLong(this.mAdSelectionId);
        this.mAdSelectionConfig.writeToParcel(dest, flags);
        dest.writeString(this.mCallerPackageName);
    }

    public long getAdSelectionId() {
        return this.mAdSelectionId;
    }

    public AdSelectionConfig getAdSelectionConfig() {
        return this.mAdSelectionConfig;
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private AdSelectionConfig mAdSelectionConfig;
        private long mAdSelectionId = 0;
        private String mCallerPackageName;

        public Builder setAdSelectionId(long adSelectionId) {
            this.mAdSelectionId = adSelectionId;
            return this;
        }

        public Builder setAdSelectionConfig(AdSelectionConfig adSelectionConfig) {
            Objects.requireNonNull(adSelectionConfig);
            this.mAdSelectionConfig = adSelectionConfig;
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public ReportImpressionInput build() {
            Objects.requireNonNull(this.mAdSelectionConfig);
            Objects.requireNonNull(this.mCallerPackageName);
            Preconditions.checkArgument(this.mAdSelectionId != 0, AdSelectionOutcome.UNSET_AD_SELECTION_ID_MESSAGE);
            return new ReportImpressionInput(this.mAdSelectionId, this.mAdSelectionConfig, this.mCallerPackageName);
        }
    }
}
