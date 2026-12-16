package android.net.connectivity.org.chromium.net;

import android.net.connectivity.org.chromium.net.BidirectionalStream;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class ExperimentalBidirectionalStream extends BidirectionalStream {

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Builder extends BidirectionalStream.Builder {
        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Builder
        public abstract Builder addHeader(String str, String str2);

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Builder
        public abstract ExperimentalBidirectionalStream build();

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Builder
        public abstract Builder delayRequestHeadersUntilFirstFlush(boolean z);

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Builder
        public abstract Builder setHttpMethod(String str);

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Builder
        public abstract Builder setPriority(int i);

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Builder
        public Builder addRequestAnnotation(Object annotation) {
            return this;
        }

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Builder
        public Builder setTrafficStatsTag(int tag) {
            return this;
        }

        @Override // android.net.connectivity.org.chromium.net.BidirectionalStream.Builder
        public Builder setTrafficStatsUid(int uid) {
            return this;
        }
    }
}
