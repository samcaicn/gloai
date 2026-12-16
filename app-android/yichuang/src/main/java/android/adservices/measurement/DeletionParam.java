package android.adservices.measurement;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class DeletionParam implements Parcelable {
    public static final Parcelable.Creator<DeletionParam> CREATOR = new Parcelable.Creator<DeletionParam>() { // from class: android.adservices.measurement.DeletionParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeletionParam createFromParcel(Parcel in) {
            return new DeletionParam(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeletionParam[] newArray(int size) {
            return new DeletionParam[size];
        }
    };
    private final String mAppPackageName;
    private final int mDeletionMode;
    private final List<Uri> mDomainUris;
    private final Instant mEnd;
    private final int mMatchBehavior;
    private final List<Uri> mOriginUris;
    private final String mSdkPackageName;
    private final Instant mStart;

    private DeletionParam(Builder builder) {
        this.mOriginUris = builder.mOriginUris;
        this.mDomainUris = builder.mDomainUris;
        this.mDeletionMode = builder.mDeletionMode;
        this.mMatchBehavior = builder.mMatchBehavior;
        this.mStart = builder.mStart;
        this.mEnd = builder.mEnd;
        this.mAppPackageName = builder.mAppPackageName;
        this.mSdkPackageName = builder.mSdkPackageName;
    }

    private DeletionParam(Parcel in) {
        this.mAppPackageName = in.readString();
        this.mSdkPackageName = in.readString();
        this.mDomainUris = new ArrayList();
        in.readTypedList(this.mDomainUris, Uri.CREATOR);
        this.mOriginUris = new ArrayList();
        in.readTypedList(this.mOriginUris, Uri.CREATOR);
        boolean hasStart = in.readBoolean();
        if (hasStart) {
            this.mStart = Instant.parse(in.readString());
        } else {
            this.mStart = null;
        }
        boolean hasEnd = in.readBoolean();
        if (hasEnd) {
            this.mEnd = Instant.parse(in.readString());
        } else {
            this.mEnd = null;
        }
        this.mDeletionMode = in.readInt();
        this.mMatchBehavior = in.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Objects.requireNonNull(out);
        out.writeString(this.mAppPackageName);
        out.writeString(this.mSdkPackageName);
        out.writeTypedList(this.mDomainUris);
        out.writeTypedList(this.mOriginUris);
        if (this.mStart != null) {
            out.writeBoolean(true);
            out.writeString(this.mStart.toString());
        } else {
            out.writeBoolean(false);
        }
        if (this.mEnd != null) {
            out.writeBoolean(true);
            out.writeString(this.mEnd.toString());
        } else {
            out.writeBoolean(false);
        }
        out.writeInt(this.mDeletionMode);
        out.writeInt(this.mMatchBehavior);
    }

    public List<Uri> getOriginUris() {
        return this.mOriginUris;
    }

    public List<Uri> getDomainUris() {
        return this.mDomainUris;
    }

    public int getDeletionMode() {
        return this.mDeletionMode;
    }

    public int getMatchBehavior() {
        return this.mMatchBehavior;
    }

    public Instant getStart() {
        return this.mStart;
    }

    public Instant getEnd() {
        return this.mEnd;
    }

    public String getAppPackageName() {
        return this.mAppPackageName;
    }

    public String getSdkPackageName() {
        return this.mSdkPackageName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private final String mAppPackageName;
        private int mDeletionMode;
        private final List<Uri> mDomainUris;
        private final Instant mEnd;
        private int mMatchBehavior;
        private final List<Uri> mOriginUris;
        private final String mSdkPackageName;
        private final Instant mStart;

        public Builder(List<Uri> originUris, List<Uri> domainUris, Instant start, Instant end, String appPackageName, String sdkPackageName) {
            Objects.requireNonNull(originUris);
            Objects.requireNonNull(domainUris);
            Objects.requireNonNull(start);
            Objects.requireNonNull(end);
            Objects.requireNonNull(appPackageName);
            Objects.requireNonNull(sdkPackageName);
            this.mOriginUris = originUris;
            this.mDomainUris = domainUris;
            this.mStart = start;
            this.mEnd = end;
            this.mAppPackageName = appPackageName;
            this.mSdkPackageName = sdkPackageName;
        }

        public Builder setDeletionMode(int deletionMode) {
            this.mDeletionMode = deletionMode;
            return this;
        }

        public Builder setMatchBehavior(int matchBehavior) {
            this.mMatchBehavior = matchBehavior;
            return this;
        }

        public DeletionParam build() {
            return new DeletionParam(this);
        }
    }
}
