package android.adservices.customaudience;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.time.Duration;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class ScheduleCustomAudienceUpdateInput implements Parcelable {
    public static final Parcelable.Creator<ScheduleCustomAudienceUpdateInput> CREATOR = new Parcelable.Creator<ScheduleCustomAudienceUpdateInput>() { // from class: android.adservices.customaudience.ScheduleCustomAudienceUpdateInput.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScheduleCustomAudienceUpdateInput createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new ScheduleCustomAudienceUpdateInput(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScheduleCustomAudienceUpdateInput[] newArray(int size) {
            return new ScheduleCustomAudienceUpdateInput[size];
        }
    };
    private final String mCallerPackageName;
    private final Duration mMinDelay;
    private final List<PartialCustomAudience> mPartialCustomAudienceList;
    private final Uri mUpdateUri;

    private ScheduleCustomAudienceUpdateInput(Builder builder) {
        Objects.requireNonNull(builder);
        this.mUpdateUri = builder.mUpdateUri;
        this.mCallerPackageName = builder.mCallerPackageName;
        this.mMinDelay = builder.mMinDelay;
        this.mPartialCustomAudienceList = builder.mPartialCustomAudienceList;
    }

    private ScheduleCustomAudienceUpdateInput(Parcel in) {
        Objects.requireNonNull(in);
        this.mUpdateUri = (Uri) Uri.CREATOR.createFromParcel(in);
        this.mCallerPackageName = in.readString();
        this.mMinDelay = Duration.ofMillis(in.readLong());
        this.mPartialCustomAudienceList = in.createTypedArrayList(PartialCustomAudience.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        this.mUpdateUri.writeToParcel(dest, flags);
        dest.writeString(this.mCallerPackageName);
        dest.writeLong(this.mMinDelay.toMillis());
        dest.writeTypedList(this.mPartialCustomAudienceList);
    }

    public Uri getUpdateUri() {
        return this.mUpdateUri;
    }

    public String getCallerPackageName() {
        return this.mCallerPackageName;
    }

    public Duration getMinDelay() {
        return this.mMinDelay;
    }

    public List<PartialCustomAudience> getPartialCustomAudienceList() {
        return this.mPartialCustomAudienceList;
    }

    public int hashCode() {
        return Objects.hash(this.mUpdateUri, this.mCallerPackageName, this.mMinDelay, this.mPartialCustomAudienceList);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ScheduleCustomAudienceUpdateInput)) {
            return false;
        }
        ScheduleCustomAudienceUpdateInput that = (ScheduleCustomAudienceUpdateInput) o;
        return this.mUpdateUri.equals(that.mUpdateUri) && this.mCallerPackageName.equals(that.mCallerPackageName) && this.mMinDelay.equals(that.mMinDelay) && Objects.equals(this.mPartialCustomAudienceList, that.mPartialCustomAudienceList);
    }

    public String toString() {
        return "ScheduleCustomAudienceUpdateInput {updateUri=" + this.mUpdateUri + ", callerPackageName=" + this.mCallerPackageName + ", delayTimeMinutes=" + this.mMinDelay.toMinutes() + ", partialCustomAudienceList=" + this.mPartialCustomAudienceList + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mCallerPackageName;
        private Duration mMinDelay;
        private List<PartialCustomAudience> mPartialCustomAudienceList;
        private Uri mUpdateUri;

        public Builder(Uri updateUri, String callerPackageName, Duration minDelay, List<PartialCustomAudience> partialCustomAudienceList) {
            Objects.requireNonNull(updateUri);
            Objects.requireNonNull(callerPackageName);
            Objects.requireNonNull(minDelay);
            Objects.requireNonNull(partialCustomAudienceList);
            this.mUpdateUri = updateUri;
            this.mCallerPackageName = callerPackageName;
            this.mMinDelay = minDelay;
            this.mPartialCustomAudienceList = partialCustomAudienceList;
        }

        public Builder setUpdateUri(Uri updateUri) {
            Objects.requireNonNull(updateUri);
            this.mUpdateUri = updateUri;
            return this;
        }

        public Builder setCallerPackageName(String callerPackageName) {
            Objects.requireNonNull(callerPackageName);
            this.mCallerPackageName = callerPackageName;
            return this;
        }

        public Builder setMinDelay(Duration minDelay) {
            Objects.requireNonNull(minDelay);
            this.mMinDelay = minDelay;
            return this;
        }

        public Builder setPartialCustomAudienceList(List<PartialCustomAudience> partialCustomAudiences) {
            this.mPartialCustomAudienceList = partialCustomAudiences;
            return this;
        }

        public ScheduleCustomAudienceUpdateInput build() {
            Objects.requireNonNull(this.mUpdateUri);
            Objects.requireNonNull(this.mCallerPackageName);
            Objects.requireNonNull(this.mMinDelay);
            Objects.requireNonNull(this.mPartialCustomAudienceList);
            return new ScheduleCustomAudienceUpdateInput(this);
        }
    }
}
