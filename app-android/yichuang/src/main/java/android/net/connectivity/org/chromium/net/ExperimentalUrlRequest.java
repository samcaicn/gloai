package android.net.connectivity.org.chromium.net;

import android.net.connectivity.org.chromium.net.RequestFinishedInfo;
import android.net.connectivity.org.chromium.net.UrlRequest;
import java.util.concurrent.Executor;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class ExperimentalUrlRequest extends UrlRequest {

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Builder extends UrlRequest.Builder {
        public static final int DEFAULT_IDEMPOTENCY = 0;
        public static final int IDEMPOTENT = 1;
        public static final int NOT_IDEMPOTENT = 2;

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public abstract Builder addHeader(String str, String str2);

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public abstract Builder allowDirectExecutor();

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public abstract ExperimentalUrlRequest build();

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public abstract Builder disableCache();

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public abstract Builder setHttpMethod(String str);

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public abstract Builder setPriority(int i);

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public abstract Builder setUploadDataProvider(UploadDataProvider uploadDataProvider, Executor executor);

        public Builder disableConnectionMigration() {
            return this;
        }

        public Builder setIdempotency(int idempotency) {
            return this;
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public Builder addRequestAnnotation(Object annotation) {
            return this;
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public Builder setTrafficStatsTag(int tag) {
            return this;
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public Builder setTrafficStatsUid(int uid) {
            return this;
        }

        @Override // android.net.connectivity.org.chromium.net.UrlRequest.Builder
        public Builder setRequestFinishedListener(RequestFinishedInfo.Listener listener) {
            return this;
        }
    }
}
