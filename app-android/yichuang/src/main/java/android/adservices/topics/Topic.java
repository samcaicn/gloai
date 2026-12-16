package android.adservices.topics;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class Topic {
    private final long mModelVersion;
    private final long mTaxonomyVersion;
    private final int mTopicId;

    public Topic(long mTaxonomyVersion, long mModelVersion, int mTopicId) {
        this.mTaxonomyVersion = mTaxonomyVersion;
        this.mModelVersion = mModelVersion;
        this.mTopicId = mTopicId;
    }

    public long getModelVersion() {
        return this.mModelVersion;
    }

    public long getTaxonomyVersion() {
        return this.mTaxonomyVersion;
    }

    public int getTopicId() {
        return this.mTopicId;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Topic)) {
            return false;
        }
        Topic topic = (Topic) object;
        return getTaxonomyVersion() == topic.getTaxonomyVersion() && getModelVersion() == topic.getModelVersion() && getTopicId() == topic.getTopicId();
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(getTaxonomyVersion()), Long.valueOf(getModelVersion()), Integer.valueOf(getTopicId()));
    }

    public String toString() {
        return "Topic{mTaxonomyVersion=" + this.mTaxonomyVersion + ", mModelVersion=" + this.mModelVersion + ", mTopicCode=" + this.mTopicId + '}';
    }
}
