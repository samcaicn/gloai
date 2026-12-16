package android.net.http;

import android.content.Context;
import android.net.Network;
import android.net.connectivity.org.chromium.net.ApiVersion;
import android.net.connectivity.org.chromium.net.ExperimentalCronetEngine;
import android.net.connectivity.org.chromium.net.ICronetEngineBuilder;
import android.net.http.BidirectionalStream;
import android.net.http.UrlRequest;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.time.Instant;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class HttpEngine {
    public abstract URLStreamHandlerFactory createUrlStreamHandlerFactory();

    public abstract BidirectionalStream.Builder newBidirectionalStreamBuilder(String str, Executor executor, BidirectionalStream.Callback callback);

    public abstract UrlRequest.Builder newUrlRequestBuilder(String str, Executor executor, UrlRequest.Callback callback);

    public abstract URLConnection openConnection(URL url) throws IOException;

    public abstract void shutdown();

    public static Builder builder(Context context) {
        return new Builder(context);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Builder {
        public static final int HTTP_CACHE_DISABLED = 0;
        public static final int HTTP_CACHE_DISK = 3;
        public static final int HTTP_CACHE_DISK_NO_HTTP = 2;
        public static final int HTTP_CACHE_IN_MEMORY = 1;
        protected final IHttpEngineBuilder mBuilderDelegate;

        public Builder(Context context) {
            this(createBuilderDelegate(context));
        }

        public Builder(IHttpEngineBuilder builderDelegate) {
            this.mBuilderDelegate = builderDelegate;
        }

        public String getDefaultUserAgent() {
            return this.mBuilderDelegate.getDefaultUserAgent();
        }

        public Builder setUserAgent(String userAgent) {
            this.mBuilderDelegate.setUserAgent(userAgent);
            return this;
        }

        public Builder setStoragePath(String value) {
            this.mBuilderDelegate.setStoragePath(value);
            return this;
        }

        public Builder setEnableQuic(boolean value) {
            this.mBuilderDelegate.setEnableQuic(value);
            return this;
        }

        public Builder setEnableHttp2(boolean value) {
            this.mBuilderDelegate.setEnableHttp2(value);
            return this;
        }

        public Builder setEnableBrotli(boolean value) {
            this.mBuilderDelegate.setEnableBrotli(value);
            return this;
        }

        public Builder setEnableHttpCache(int cacheMode, long maxSize) {
            this.mBuilderDelegate.setEnableHttpCache(cacheMode, maxSize);
            return this;
        }

        public Builder addQuicHint(String host, int port, int alternatePort) {
            this.mBuilderDelegate.addQuicHint(host, port, alternatePort);
            return this;
        }

        public Builder addPublicKeyPins(String hostName, Set<byte[]> pinsSha256, boolean includeSubdomains, Instant expirationInstant) {
            this.mBuilderDelegate.addPublicKeyPins(hostName, pinsSha256, includeSubdomains, expirationInstant);
            return this;
        }

        public Builder setEnablePublicKeyPinningBypassForLocalTrustAnchors(boolean value) {
            this.mBuilderDelegate.setEnablePublicKeyPinningBypassForLocalTrustAnchors(value);
            return this;
        }

        public Builder setQuicOptions(QuicOptions quicOptions) {
            this.mBuilderDelegate.setQuicOptions(quicOptions);
            return this;
        }

        public Builder setDnsOptions(DnsOptions dnsOptions) {
            this.mBuilderDelegate.setDnsOptions(dnsOptions);
            return this;
        }

        public Builder setConnectionMigrationOptions(ConnectionMigrationOptions connectionMigrationOptions) {
            this.mBuilderDelegate.setConnectionMigrationOptions(connectionMigrationOptions);
            return this;
        }

        public HttpEngine build() {
            return this.mBuilderDelegate.build();
        }

        private static IHttpEngineBuilder createBuilderDelegate(Context context) {
            try {
                Class<?> cronetClazz = context.getClassLoader().loadClass("android.net.connectivity.org.chromium.net.impl.NativeCronetEngineBuilderImpl");
                Class<?> aospClazz = context.getClassLoader().loadClass("android.net.http.CronetEngineBuilderWrapper");
                ICronetEngineBuilder cronetBuilderImpl = (ICronetEngineBuilder) cronetClazz.getConstructor(Context.class).newInstance(context);
                IHttpEngineBuilder aospBuilderImpl = (IHttpEngineBuilder) aospClazz.getConstructor(ExperimentalCronetEngine.Builder.class).newInstance(new ExperimentalCronetEngine.Builder(cronetBuilderImpl));
                return aospBuilderImpl;
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                throw new IllegalArgumentException(e);
            }
        }
    }

    public static String getVersionString() {
        return ApiVersion.getCronetVersion();
    }

    public void bindToNetwork(Network network) {
    }
}
