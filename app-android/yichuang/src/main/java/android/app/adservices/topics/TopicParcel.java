package android.app.adservices.topics;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class TopicParcel implements Parcelable {
    public static final Parcelable.Creator<TopicParcel> CREATOR = new Parcelable.Creator<TopicParcel>() { // from class: android.app.adservices.topics.TopicParcel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TopicParcel createFromParcel(Parcel in) {
            return new TopicParcel(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TopicParcel[] newArray(int size) {
            return new TopicParcel[size];
        }
    };
    private final long mModelVersion;
    private final long mTaxonomyVersion;
    private final int mTopicId;

    private TopicParcel(Builder builder) {
        this.mTaxonomyVersion = builder.mTaxonomyVersion;
        this.mModelVersion = builder.mModelVersion;
        this.mTopicId = builder.mTopicId;
    }

    private TopicParcel(Parcel in) {
        this.mTaxonomyVersion = in.readLong();
        this.mModelVersion = in.readLong();
        this.mTopicId = in.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeLong(this.mTaxonomyVersion);
        out.writeLong(this.mModelVersion);
        out.writeInt(this.mTopicId);
    }

    public long getTaxonomyVersion() {
        return this.mTaxonomyVersion;
    }

    public long getModelVersion() {
        return this.mModelVersion;
    }

    public int getTopicId() {
        return this.mTopicId;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private long mModelVersion;
        private long mTaxonomyVersion;
        private int mTopicId;

        public Builder setTaxonomyVersion(long taxonomyVersion) {
            this.mTaxonomyVersion = taxonomyVersion;
            return this;
        }

        public Builder setModelVersion(long modelVersion) {
            this.mModelVersion = modelVersion;
            return this;
        }

        public Builder setTopicId(int topicId) {
            this.mTopicId = topicId;
            return this;
        }

        public TopicParcel build() {
            return new TopicParcel(this);
        }
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(getTaxonomyVersion()), Long.valueOf(getModelVersion()), Integer.valueOf(getTopicId()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopicParcel)) {
            return false;
        }
        TopicParcel topicParcel = (TopicParcel) obj;
        return getTaxonomyVersion() == topicParcel.getTaxonomyVersion() && getModelVersion() == topicParcel.getModelVersion() && getTopicId() == topicParcel.getTopicId();
    }
}
