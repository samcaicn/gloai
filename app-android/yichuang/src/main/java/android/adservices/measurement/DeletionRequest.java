package android.adservices.measurement;

import android.net.Uri;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class DeletionRequest {
    public static final int DELETION_MODE_ALL = 0;
    public static final int DELETION_MODE_EXCLUDE_INTERNAL_DATA = 1;
    public static final int MATCH_BEHAVIOR_DELETE = 0;
    public static final int MATCH_BEHAVIOR_PRESERVE = 1;
    private final int mDeletionMode;
    private final List<Uri> mDomainUris;
    private final Instant mEnd;
    private final int mMatchBehavior;
    private final List<Uri> mOriginUris;
    private final Instant mStart;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface DeletionMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface MatchBehavior {
    }

    private DeletionRequest(Builder builder) {
        this.mOriginUris = builder.mOriginUris;
        this.mDomainUris = builder.mDomainUris;
        this.mMatchBehavior = builder.mMatchBehavior;
        this.mDeletionMode = builder.mDeletionMode;
        this.mStart = builder.mStart;
        this.mEnd = builder.mEnd;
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

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private int mDeletionMode;
        private List<Uri> mDomainUris;
        private int mMatchBehavior;
        private List<Uri> mOriginUris;
        private Instant mStart = Instant.MIN;
        private Instant mEnd = Instant.MAX;

        public Builder setOriginUris(List<Uri> originUris) {
            this.mOriginUris = originUris;
            return this;
        }

        public Builder setDomainUris(List<Uri> domainUris) {
            this.mDomainUris = domainUris;
            return this;
        }

        public Builder setMatchBehavior(int matchBehavior) {
            this.mMatchBehavior = matchBehavior;
            return this;
        }

        public Builder setDeletionMode(int deletionMode) {
            this.mDeletionMode = deletionMode;
            return this;
        }

        public Builder setStart(Instant start) {
            Objects.requireNonNull(start);
            this.mStart = start;
            return this;
        }

        public Builder setEnd(Instant end) {
            Objects.requireNonNull(end);
            this.mEnd = end;
            return this;
        }

        public DeletionRequest build() {
            if (this.mDomainUris == null) {
                this.mDomainUris = new ArrayList();
            }
            if (this.mOriginUris == null) {
                this.mOriginUris = new ArrayList();
            }
            return new DeletionRequest(this);
        }
    }
}
