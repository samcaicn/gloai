package android.adservices.customaudience;

import android.adservices.common.AdSelectionSignals;
import android.net.Uri;
import java.time.Instant;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class FetchAndJoinCustomAudienceRequest {
    private final Instant mActivationTime;
    private final Instant mExpirationTime;
    private final Uri mFetchUri;
    private final String mName;
    private final AdSelectionSignals mUserBiddingSignals;

    private FetchAndJoinCustomAudienceRequest(Builder builder) {
        Objects.requireNonNull(builder.mFetchUri);
        this.mFetchUri = builder.mFetchUri;
        this.mName = builder.mName;
        this.mActivationTime = builder.mActivationTime;
        this.mExpirationTime = builder.mExpirationTime;
        this.mUserBiddingSignals = builder.mUserBiddingSignals;
    }

    public Uri getFetchUri() {
        return this.mFetchUri;
    }

    public String getName() {
        return this.mName;
    }

    public Instant getActivationTime() {
        return this.mActivationTime;
    }

    public Instant getExpirationTime() {
        return this.mExpirationTime;
    }

    public AdSelectionSignals getUserBiddingSignals() {
        return this.mUserBiddingSignals;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FetchAndJoinCustomAudienceRequest)) {
            return false;
        }
        FetchAndJoinCustomAudienceRequest that = (FetchAndJoinCustomAudienceRequest) o;
        return this.mFetchUri.equals(that.mFetchUri) && Objects.equals(this.mName, that.mName) && Objects.equals(this.mActivationTime, that.mActivationTime) && Objects.equals(this.mExpirationTime, that.mExpirationTime) && Objects.equals(this.mUserBiddingSignals, that.mUserBiddingSignals);
    }

    public int hashCode() {
        return Objects.hash(this.mFetchUri, this.mName, this.mActivationTime, this.mExpirationTime, this.mUserBiddingSignals);
    }

    public String toString() {
        return "FetchAndJoinCustomAudienceRequest{fetchUri=" + this.mFetchUri + ", name=" + this.mName + ", activationTime=" + this.mActivationTime + ", expirationTime=" + this.mExpirationTime + ", userBiddingSignals=" + this.mUserBiddingSignals + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Instant mActivationTime;
        private Instant mExpirationTime;
        private Uri mFetchUri;
        private String mName;
        private AdSelectionSignals mUserBiddingSignals;

        public Builder(Uri fetchUri) {
            Objects.requireNonNull(fetchUri);
            this.mFetchUri = fetchUri;
        }

        public Builder setFetchUri(Uri fetchUri) {
            Objects.requireNonNull(fetchUri);
            this.mFetchUri = fetchUri;
            return this;
        }

        public Builder setName(String name) {
            this.mName = name;
            return this;
        }

        public Builder setActivationTime(Instant activationTime) {
            this.mActivationTime = activationTime;
            return this;
        }

        public Builder setExpirationTime(Instant expirationTime) {
            this.mExpirationTime = expirationTime;
            return this;
        }

        public Builder setUserBiddingSignals(AdSelectionSignals userBiddingSignals) {
            this.mUserBiddingSignals = userBiddingSignals;
            return this;
        }

        public FetchAndJoinCustomAudienceRequest build() {
            Objects.requireNonNull(this.mFetchUri);
            return new FetchAndJoinCustomAudienceRequest(this);
        }
    }
}
