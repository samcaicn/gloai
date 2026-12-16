package android.adservices.topics;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetTopicsResponse {
    private final List<EncryptedTopic> mEncryptedTopics;
    private final List<Topic> mTopics;

    private GetTopicsResponse(List<Topic> topics, List<EncryptedTopic> encryptedTopics) {
        this.mTopics = topics;
        this.mEncryptedTopics = encryptedTopics;
    }

    public List<Topic> getTopics() {
        return this.mTopics;
    }

    public List<EncryptedTopic> getEncryptedTopics() {
        return this.mEncryptedTopics;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetTopicsResponse)) {
            return false;
        }
        GetTopicsResponse that = (GetTopicsResponse) o;
        return this.mTopics.equals(that.mTopics) && this.mEncryptedTopics.equals(that.mEncryptedTopics);
    }

    public int hashCode() {
        return Objects.hash(this.mTopics, this.mEncryptedTopics);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private List<EncryptedTopic> mEncryptedTopics;
        private List<Topic> mTopics;

        @Deprecated
        public Builder(List<Topic> topics) {
            this.mTopics = new ArrayList();
            this.mEncryptedTopics = new ArrayList();
            this.mTopics = (List) Objects.requireNonNull(topics);
        }

        public Builder(List<Topic> topics, List<EncryptedTopic> encryptedTopics) {
            this.mTopics = new ArrayList();
            this.mEncryptedTopics = new ArrayList();
            this.mTopics = (List) Objects.requireNonNull(topics);
            this.mEncryptedTopics = (List) Objects.requireNonNull(encryptedTopics);
        }

        public GetTopicsResponse build() {
            if (this.mTopics == null || this.mEncryptedTopics == null) {
                throw new IllegalArgumentException("Topics is null");
            }
            return new GetTopicsResponse(this.mTopics, this.mEncryptedTopics);
        }
    }
}
