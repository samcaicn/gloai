package android.net.http;

import android.net.Network;
import android.net.connectivity.org.chromium.net.BidirectionalStream;
import android.net.connectivity.org.chromium.net.ExperimentalCronetEngine;
import android.net.connectivity.org.chromium.net.UrlRequest;
import android.net.http.BidirectionalStream;
import android.net.http.CronetExceptionTranslationUtils;
import android.net.http.UrlRequest;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class CronetEngineWrapper extends HttpEngine {
    private final ExperimentalCronetEngine backend;

    public CronetEngineWrapper(ExperimentalCronetEngine backend) {
        this.backend = backend;
    }

    @Override // android.net.http.HttpEngine
    public void shutdown() {
        this.backend.shutdown();
    }

    @Override // android.net.http.HttpEngine
    public URLConnection openConnection(final URL url) throws IOException {
        return (URLConnection) CronetExceptionTranslationUtils.executeTranslatingExceptions(new CronetExceptionTranslationUtils.CronetRunnable() { // from class: android.net.http.CronetEngineWrapper$$ExternalSyntheticLambda0
            @Override // android.net.http.CronetExceptionTranslationUtils.CronetRunnable
            public final Object run() {
                URLConnection lambda$openConnection$0;
                lambda$openConnection$0 = CronetEngineWrapper.this.lambda$openConnection$0(url);
                return lambda$openConnection$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ URLConnection lambda$openConnection$0(URL url) throws IOException {
        return this.backend.openConnection(url);
    }

    @Override // android.net.http.HttpEngine
    public URLStreamHandlerFactory createUrlStreamHandlerFactory() {
        return this.backend.createURLStreamHandlerFactory();
    }

    @Override // android.net.http.HttpEngine
    public void bindToNetwork(Network network) {
        long networkHandle = -1;
        if (network != null) {
            networkHandle = network.getNetworkHandle();
        }
        this.backend.bindToNetwork(networkHandle);
    }

    @Override // android.net.http.HttpEngine
    public BidirectionalStream.Builder newBidirectionalStreamBuilder(String url, Executor executor, BidirectionalStream.Callback callback) {
        BidirectionalStreamCallbackWrapper wrappedCallback = new BidirectionalStreamCallbackWrapper(callback);
        return new BidirectionalStreamBuilderWrapper(this.backend.newBidirectionalStreamBuilder(url, (BidirectionalStream.Callback) wrappedCallback, executor));
    }

    @Override // android.net.http.HttpEngine
    public UrlRequest.Builder newUrlRequestBuilder(String url, Executor executor, UrlRequest.Callback callback) {
        UrlRequestCallbackWrapper wrappedCallback = new UrlRequestCallbackWrapper(callback);
        return new UrlRequestBuilderWrapper(this.backend.newUrlRequestBuilder(url, (UrlRequest.Callback) wrappedCallback, executor));
    }
}
