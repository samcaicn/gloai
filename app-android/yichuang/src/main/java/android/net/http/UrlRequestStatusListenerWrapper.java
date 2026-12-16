package android.net.http;

import android.net.connectivity.org.chromium.net.UrlRequest;
import android.net.http.UrlRequest;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class UrlRequestStatusListenerWrapper extends UrlRequest.StatusListener {
    private final UrlRequest.StatusListener backend;

    public UrlRequestStatusListenerWrapper(UrlRequest.StatusListener backend) {
        this.backend = backend;
    }

    @Override // android.net.connectivity.org.chromium.net.UrlRequest.StatusListener
    public void onStatus(int i) {
        this.backend.onStatus(i);
    }
}
