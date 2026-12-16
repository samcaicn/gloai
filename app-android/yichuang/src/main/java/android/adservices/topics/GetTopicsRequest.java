package android.adservices.topics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetTopicsRequest {
    private final String mAdsSdkName;
    private final boolean mRecordObservation;

    private GetTopicsRequest(Builder builder) {
        this.mAdsSdkName = builder.mAdsSdkName;
        this.mRecordObservation = builder.mRecordObservation;
    }

    public String getAdsSdkName() {
        return this.mAdsSdkName;
    }

    public boolean shouldRecordObservation() {
        return this.mRecordObservation;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mAdsSdkName = "";
        private boolean mRecordObservation = true;

        public Builder setAdsSdkName(String adsSdkName) {
            if (adsSdkName == null) {
                throw new IllegalArgumentException("When calling Topics API outside of the Sandbox, caller should set Ads Sdk Name");
            }
            this.mAdsSdkName = adsSdkName;
            return this;
        }

        public Builder setShouldRecordObservation(boolean recordObservation) {
            this.mRecordObservation = recordObservation;
            return this;
        }

        public GetTopicsRequest build() {
            return new GetTopicsRequest(this);
        }
    }
}
