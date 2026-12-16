package android.net.http;

import android.net.Network;
import android.net.connectivity.org.chromium.net.ExperimentalUrlRequest;
import android.net.http.UrlRequest;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class UrlRequestBuilderWrapper extends UrlRequest.Builder {
    private final ExperimentalUrlRequest.Builder backend;

    public UrlRequestBuilderWrapper(ExperimentalUrlRequest.Builder backend) {
        this.backend = backend;
    }

    @Override // android.net.http.UrlRequest.Builder
    public UrlRequest.Builder setHttpMethod(String method) {
        this.backend.setHttpMethod(method);
        return this;
    }

    @Override // android.net.http.UrlRequest.Builder
    public UrlRequest.Builder addHeader(String header, String value) {
        this.backend.addHeader(header, value);
        return this;
    }

    @Override // android.net.http.UrlRequest.Builder
    public UrlRequest.Builder setCacheDisabled(boolean disableCache) {
        this.backend.disableCache();
        return this;
    }

    @Override // android.net.http.UrlRequest.Builder
    public UrlRequest.Builder setPriority(int priority) {
        this.backend.setPriority(priority);
        return this;
    }

    @Override // android.net.http.UrlRequest.Builder
    public UrlRequest.Builder setUploadDataProvider(UploadDataProvider provider, Executor executor) {
        UploadDataProviderWrapper wrappedProvider = new UploadDataProviderWrapper(provider);
        this.backend.setUploadDataProvider((android.net.connectivity.org.chromium.net.UploadDataProvider) wrappedProvider, executor);
        return this;
    }

    @Override // android.net.http.UrlRequest.Builder
    public UrlRequest.Builder setDirectExecutorAllowed(boolean allowDirectExecutor) {
        this.backend.allowDirectExecutor();
        return this;
    }

    @Override // android.net.http.UrlRequest.Builder
    public UrlRequest.Builder bindToNetwork(Network network) {
        long networkHandle = -1;
        if (network != null) {
            networkHandle = network.getNetworkHandle();
        }
        this.backend.bindToNetwork(networkHandle);
        return this;
    }

    @Override // android.net.http.UrlRequest.Builder
    public UrlRequest.Builder setTrafficStatsUid(int uid) {
        this.backend.setTrafficStatsUid(uid);
        return this;
    }

    @Override // android.net.http.UrlRequest.Builder
    public UrlRequest.Builder setTrafficStatsTag(int tag) {
        this.backend.setTrafficStatsTag(tag);
        return this;
    }

    @Override // android.net.http.UrlRequest.Builder
    public UrlRequest build() {
        return new UrlRequestWrapper(this.backend.build());
    }
}
