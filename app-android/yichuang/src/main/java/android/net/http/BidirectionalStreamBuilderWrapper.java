package android.net.http;

import android.net.connectivity.org.chromium.net.ExperimentalBidirectionalStream;
import android.net.http.BidirectionalStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class BidirectionalStreamBuilderWrapper extends BidirectionalStream.Builder {
    private final ExperimentalBidirectionalStream.Builder backend;

    public BidirectionalStreamBuilderWrapper(ExperimentalBidirectionalStream.Builder backend) {
        this.backend = backend;
    }

    @Override // android.net.http.BidirectionalStream.Builder
    public BidirectionalStream.Builder setHttpMethod(String method) {
        this.backend.setHttpMethod(method);
        return this;
    }

    @Override // android.net.http.BidirectionalStream.Builder
    public BidirectionalStream.Builder addHeader(String header, String value) {
        this.backend.addHeader(header, value);
        return this;
    }

    @Override // android.net.http.BidirectionalStream.Builder
    public BidirectionalStream.Builder setPriority(int priority) {
        this.backend.setPriority(priority);
        return this;
    }

    @Override // android.net.http.BidirectionalStream.Builder
    public BidirectionalStream.Builder setDelayRequestHeadersUntilFirstFlushEnabled(boolean delayRequestHeadersUntilFirstFlush) {
        this.backend.delayRequestHeadersUntilFirstFlush(delayRequestHeadersUntilFirstFlush);
        return this;
    }

    @Override // android.net.http.BidirectionalStream.Builder
    public BidirectionalStream build() {
        return new BidirectionalStreamWrapper(this.backend.build());
    }

    @Override // android.net.http.BidirectionalStream.Builder
    public BidirectionalStream.Builder setTrafficStatsTag(int tag) {
        this.backend.setTrafficStatsTag(tag);
        return this;
    }

    @Override // android.net.http.BidirectionalStream.Builder
    public BidirectionalStream.Builder setTrafficStatsUid(int uid) {
        this.backend.setTrafficStatsUid(uid);
        return this;
    }
}
