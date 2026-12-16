package android.net.connectivity.org.chromium.net.telemetry;

import android.net.connectivity.org.chromium.net.impl.CronetLogger;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class CronetLoggerImpl extends CronetLogger {
    private static final MessageDigest MD5_MESSAGE_DIGEST;
    private static final String TAG = CronetLoggerImpl.class.getSimpleName();
    private final RateLimiter mRateLimiter;
    private final AtomicInteger mSamplesRateLimited;

    static {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            Log.d(TAG, "Error while instantiating messageDigest", e);
            messageDigest = null;
        }
        MD5_MESSAGE_DIGEST = messageDigest;
    }

    public CronetLoggerImpl(int sampleRatePerSecond) {
        this(new RateLimiter(sampleRatePerSecond));
    }

    public CronetLoggerImpl(RateLimiter rateLimiter) {
        this.mSamplesRateLimited = new AtomicInteger();
        this.mRateLimiter = rateLimiter;
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetLogger
    public void logCronetEngineCreation(int cronetEngineId, CronetLogger.CronetEngineBuilderInfo builder, CronetLogger.CronetVersion version, CronetLogger.CronetSource source) {
        if (builder == null || version == null || source == null) {
            return;
        }
        writeCronetEngineCreation(cronetEngineId, builder, version, source);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetLogger
    public void logCronetTrafficInfo(int cronetEngineId, CronetLogger.CronetTrafficInfo trafficInfo) {
        if (trafficInfo == null) {
            return;
        }
        if (!this.mRateLimiter.tryAcquire()) {
            this.mSamplesRateLimited.incrementAndGet();
        } else {
            writeCronetTrafficReported(cronetEngineId, trafficInfo, this.mSamplesRateLimited.getAndSet(0));
        }
    }

    public void writeCronetEngineCreation(long cronetEngineId, CronetLogger.CronetEngineBuilderInfo builder, CronetLogger.CronetVersion version, CronetLogger.CronetSource source) {
        try {
            ExperimentalOptions experimentalOptions = new ExperimentalOptions(builder.getExperimentalOptions());
            CronetStatsLog.write(CronetStatsLog.CRONET_ENGINE_CREATED, cronetEngineId, version.getMajorVersion(), version.getMinorVersion(), version.getBuildVersion(), version.getPatchVersion(), convertToProtoCronetSource(source), builder.isBrotliEnabled(), builder.isHttp2Enabled(), convertToProtoHttpCacheMode(builder.getHttpCacheMode()), builder.isPublicKeyPinningBypassForLocalTrustAnchorsEnabled(), builder.isQuicEnabled(), builder.isNetworkQualityEstimatorEnabled(), builder.getThreadPriority(), experimentalOptions.getConnectionOptionsOption(), experimentalOptions.getStoreServerConfigsInPropertiesOption().getValue(), experimentalOptions.getMaxServerConfigsStoredInPropertiesOption(), experimentalOptions.getIdleConnectionTimeoutSecondsOption(), experimentalOptions.getGoawaySessionsOnIpChangeOption().getValue(), experimentalOptions.getCloseSessionsOnIpChangeOption().getValue(), experimentalOptions.getMigrateSessionsOnNetworkChangeV2Option().getValue(), experimentalOptions.getMigrateSessionsEarlyV2().getValue(), experimentalOptions.getDisableBidirectionalStreamsOption().getValue(), experimentalOptions.getMaxTimeBeforeCryptoHandshakeSecondsOption(), experimentalOptions.getMaxIdleTimeBeforeCryptoHandshakeSecondsOption(), experimentalOptions.getEnableSocketRecvOptimizationOption().getValue(), experimentalOptions.getAsyncDnsEnableOption().getValue(), experimentalOptions.getStaleDnsEnableOption().getValue(), experimentalOptions.getStaleDnsDelayMillisOption(), experimentalOptions.getStaleDnsMaxExpiredTimeMillisOption(), experimentalOptions.getStaleDnsMaxStaleUsesOption(), experimentalOptions.getStaleDnsAllowOtherNetworkOption().getValue(), experimentalOptions.getStaleDnsPersistToDiskOption().getValue(), experimentalOptions.getStaleDnsPersistDelayMillisOption(), experimentalOptions.getStaleDnsUseStaleOnNameNotResolvedOption().getValue(), experimentalOptions.getDisableIpv6OnWifiOption().getValue(), -1L);
        } catch (Exception e) {
            Log.d(TAG, String.format("Failed to log CronetEngine:%s creation: %s", Long.valueOf(cronetEngineId), e.getMessage()));
        }
    }

    public void writeCronetTrafficReported(long cronetEngineId, CronetLogger.CronetTrafficInfo trafficInfo, int samplesRateLimitedCount) {
        try {
            CronetStatsLog.write(CronetStatsLog.CRONET_TRAFFIC_REPORTED, cronetEngineId, SizeBuckets.calcRequestHeadersSizeBucket(trafficInfo.getRequestHeaderSizeInBytes()), SizeBuckets.calcRequestBodySizeBucket(trafficInfo.getRequestBodySizeInBytes()), SizeBuckets.calcResponseHeadersSizeBucket(trafficInfo.getResponseHeaderSizeInBytes()), SizeBuckets.calcResponseBodySizeBucket(trafficInfo.getResponseBodySizeInBytes()), trafficInfo.getResponseStatusCode(), hashNegotiatedProtocol(trafficInfo.getNegotiatedProtocol()), (int) trafficInfo.getHeadersLatency().toMillis(), (int) trafficInfo.getTotalLatency().toMillis(), trafficInfo.wasConnectionMigrationAttempted(), trafficInfo.didConnectionMigrationSucceed(), samplesRateLimitedCount, 0, -1, -1L, -1L, -1, -1, 0);
        } catch (Exception e) {
            this.mSamplesRateLimited.addAndGet(samplesRateLimitedCount);
            Log.d(TAG, String.format("Failed to log cronet traffic sample for CronetEngine %s: %s", Long.valueOf(cronetEngineId), e.getMessage()));
        }
    }

    private static int convertToProtoCronetSource(CronetLogger.CronetSource source) {
        switch (source) {
            case CRONET_SOURCE_STATICALLY_LINKED:
                return 1;
            case CRONET_SOURCE_PLAY_SERVICES:
                return 2;
            case CRONET_SOURCE_FALLBACK:
                return 3;
            case CRONET_SOURCE_UNSPECIFIED:
                return 0;
            default:
                return 0;
        }
    }

    private static int convertToProtoHttpCacheMode(int httpCacheMode) {
        switch (httpCacheMode) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            default:
                throw new IllegalArgumentException("Expected httpCacheMode to range from 0 to 3");
        }
    }

    private static long hashNegotiatedProtocol(String protocol) {
        if (MD5_MESSAGE_DIGEST == null || protocol == null || protocol.isEmpty()) {
            return 0L;
        }
        byte[] md = MD5_MESSAGE_DIGEST.digest(protocol.getBytes(StandardCharsets.UTF_8));
        return ByteBuffer.wrap(md).getLong();
    }
}
