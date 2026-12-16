package android.net.http;

import android.net.connectivity.org.chromium.net.CronetException;
import android.net.connectivity.org.chromium.net.UrlRequest;
import android.net.http.UrlRequest;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
class UrlRequestCallbackWrapper extends UrlRequest.Callback {
    private final UrlRequest.Callback backend;

    public UrlRequestCallbackWrapper(UrlRequest.Callback backend) {
        this.backend = backend;
    }

    @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
    public void onRedirectReceived(android.net.connectivity.org.chromium.net.UrlRequest request, android.net.connectivity.org.chromium.net.UrlResponseInfo info, String newLocationUrl) throws Exception {
        UrlRequestWrapper wrappedRequest = new UrlRequestWrapper(request);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        this.backend.onRedirectReceived(wrappedRequest, wrappedInfo, newLocationUrl);
    }

    @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
    public void onResponseStarted(android.net.connectivity.org.chromium.net.UrlRequest request, android.net.connectivity.org.chromium.net.UrlResponseInfo info) throws Exception {
        UrlRequestWrapper wrappedRequest = new UrlRequestWrapper(request);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        this.backend.onResponseStarted(wrappedRequest, wrappedInfo);
    }

    @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
    public void onReadCompleted(android.net.connectivity.org.chromium.net.UrlRequest request, android.net.connectivity.org.chromium.net.UrlResponseInfo info, ByteBuffer buffer) throws Exception {
        UrlRequestWrapper wrappedRequest = new UrlRequestWrapper(request);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        this.backend.onReadCompleted(wrappedRequest, wrappedInfo, buffer);
    }

    @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
    public void onSucceeded(android.net.connectivity.org.chromium.net.UrlRequest request, android.net.connectivity.org.chromium.net.UrlResponseInfo info) {
        UrlRequestWrapper wrappedRequest = new UrlRequestWrapper(request);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        this.backend.onSucceeded(wrappedRequest, wrappedInfo);
    }

    @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
    public void onFailed(android.net.connectivity.org.chromium.net.UrlRequest request, android.net.connectivity.org.chromium.net.UrlResponseInfo info, CronetException e) {
        UrlRequestWrapper wrappedRequest = new UrlRequestWrapper(request);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        HttpException translatedException = CronetExceptionTranslationUtils.translateException(e);
        this.backend.onFailed(wrappedRequest, wrappedInfo, translatedException);
    }

    @Override // android.net.connectivity.org.chromium.net.UrlRequest.Callback
    public void onCanceled(android.net.connectivity.org.chromium.net.UrlRequest request, android.net.connectivity.org.chromium.net.UrlResponseInfo info) {
        UrlRequestWrapper wrappedRequest = new UrlRequestWrapper(request);
        UrlResponseInfoWrapper wrappedInfo = new UrlResponseInfoWrapper(info);
        this.backend.onCanceled(wrappedRequest, wrappedInfo);
    }
}
