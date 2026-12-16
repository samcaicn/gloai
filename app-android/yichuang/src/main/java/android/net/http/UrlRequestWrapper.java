package android.net.http;

import android.net.connectivity.org.chromium.net.UrlResponseInfo;
import android.net.http.UrlRequest;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
class UrlRequestWrapper extends UrlRequest {
    private final android.net.connectivity.org.chromium.net.UrlRequest backend;

    public UrlRequestWrapper(android.net.connectivity.org.chromium.net.UrlRequest backend) {
        this.backend = backend;
    }

    @Override // android.net.http.UrlRequest
    public void start() {
        this.backend.start();
    }

    @Override // android.net.http.UrlRequest
    public void followRedirect() {
        this.backend.followRedirect();
    }

    @Override // android.net.http.UrlRequest
    public void read(ByteBuffer buffer) {
        this.backend.read(buffer);
    }

    @Override // android.net.http.UrlRequest
    public void cancel() {
        this.backend.cancel();
    }

    @Override // android.net.http.UrlRequest
    public boolean isDone() {
        return this.backend.isDone();
    }

    @Override // android.net.http.UrlRequest
    public void getStatus(UrlRequest.StatusListener listener) {
        this.backend.getStatus(new UrlRequestStatusListenerWrapper(listener));
    }

    @Override // android.net.http.UrlRequest
    public String getHttpMethod() {
        return this.backend.getHttpMethod();
    }

    @Override // android.net.http.UrlRequest
    public HeaderBlock getHeaders() {
        UrlResponseInfo.HeaderBlock headers = this.backend.getHeaders();
        return new HeaderBlockWrapper(headers);
    }

    @Override // android.net.http.UrlRequest
    public boolean isCacheDisabled() {
        return this.backend.isCacheDisabled();
    }

    @Override // android.net.http.UrlRequest
    public boolean isDirectExecutorAllowed() {
        return this.backend.isDirectExecutorAllowed();
    }

    @Override // android.net.http.UrlRequest
    public int getPriority() {
        return this.backend.getPriority();
    }

    @Override // android.net.http.UrlRequest
    public boolean hasTrafficStatsTag() {
        return this.backend.hasTrafficStatsTag();
    }

    @Override // android.net.http.UrlRequest
    public int getTrafficStatsTag() {
        return this.backend.getTrafficStatsTag();
    }

    @Override // android.net.http.UrlRequest
    public boolean hasTrafficStatsUid() {
        return this.backend.hasTrafficStatsUid();
    }

    @Override // android.net.http.UrlRequest
    public int getTrafficStatsUid() {
        return this.backend.getTrafficStatsUid();
    }
}
