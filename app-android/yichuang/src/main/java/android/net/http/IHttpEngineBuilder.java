package android.net.http;

import java.time.Instant;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class IHttpEngineBuilder {
    public abstract IHttpEngineBuilder addPublicKeyPins(String str, Set<byte[]> set, boolean z, Instant instant);

    public abstract IHttpEngineBuilder addQuicHint(String str, int i, int i2);

    public abstract HttpEngine build();

    public abstract String getDefaultUserAgent();

    public abstract IHttpEngineBuilder setConnectionMigrationOptions(ConnectionMigrationOptions connectionMigrationOptions);

    public abstract IHttpEngineBuilder setDnsOptions(DnsOptions dnsOptions);

    public abstract IHttpEngineBuilder setEnableBrotli(boolean z);

    public abstract IHttpEngineBuilder setEnableHttp2(boolean z);

    public abstract IHttpEngineBuilder setEnableHttpCache(int i, long j);

    public abstract IHttpEngineBuilder setEnablePublicKeyPinningBypassForLocalTrustAnchors(boolean z);

    public abstract IHttpEngineBuilder setEnableQuic(boolean z);

    public abstract IHttpEngineBuilder setQuicOptions(QuicOptions quicOptions);

    public abstract IHttpEngineBuilder setStoragePath(String str);

    public abstract IHttpEngineBuilder setUserAgent(String str);
}
