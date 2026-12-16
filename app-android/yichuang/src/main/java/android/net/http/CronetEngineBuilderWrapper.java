package android.net.http;

import android.net.connectivity.org.chromium.net.ExperimentalCronetEngine;
import android.net.http.DnsOptions;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class CronetEngineBuilderWrapper extends IHttpEngineBuilder {
    private final ExperimentalCronetEngine.Builder backend;
    private final List<ExperimentalOptionsPatch> mExperimentalOptionsPatches = new ArrayList();
    private JSONObject mParsedExperimentalOptions = new JSONObject();

    /* JADX INFO: Access modifiers changed from: private */
    @FunctionalInterface
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface ExperimentalOptionsPatch {
        void applyTo(JSONObject jSONObject) throws JSONException;
    }

    public CronetEngineBuilderWrapper(ExperimentalCronetEngine.Builder backend) {
        this.backend = backend;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public String getDefaultUserAgent() {
        return this.backend.getDefaultUserAgent();
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setUserAgent(String userAgent) {
        this.backend.setUserAgent(userAgent);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setStoragePath(String value) {
        this.backend.setStoragePath(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setEnableQuic(boolean value) {
        this.backend.enableQuic(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setEnableHttp2(boolean value) {
        this.backend.enableHttp2(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setEnableBrotli(boolean value) {
        this.backend.enableBrotli(value);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setEnableHttpCache(int cacheMode, long maxSize) {
        this.backend.enableHttpCache(cacheMode, maxSize);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder addQuicHint(String host, int port, int alternatePort) {
        this.backend.addQuicHint(host, port, alternatePort);
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder addPublicKeyPins(String hostName, Set<byte[]> pinsSha256, boolean includeSubdomains, Instant expirationInstant) {
        this.backend.addPublicKeyPins(hostName, pinsSha256, includeSubdomains, Date.from(expirationInstant));
        return this;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setEnablePublicKeyPinningBypassForLocalTrustAnchors(boolean value) {
        this.backend.enablePublicKeyPinningBypassForLocalTrustAnchors(value);
        return this;
    }

    private static JSONObject createDefaultIfAbsent(JSONObject jsonObject, String key) {
        JSONObject object = jsonObject.optJSONObject(key);
        if (object == null) {
            object = new JSONObject();
            try {
                jsonObject.put(key, object);
            } catch (JSONException e) {
                throw new IllegalArgumentException("Failed adding a default object for key [" + key + "]", e);
            }
        }
        return object;
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setQuicOptions(final QuicOptions options) {
        this.mExperimentalOptionsPatches.add(new ExperimentalOptionsPatch() { // from class: android.net.http.CronetEngineBuilderWrapper$$ExternalSyntheticLambda2
            @Override // android.net.http.CronetEngineBuilderWrapper.ExperimentalOptionsPatch
            public final void applyTo(JSONObject jSONObject) {
                CronetEngineBuilderWrapper.lambda$setQuicOptions$0(QuicOptions.this, jSONObject);
            }
        });
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setQuicOptions$0(QuicOptions options, JSONObject experimentalOptions) throws JSONException {
        JSONObject quicOptions = createDefaultIfAbsent(experimentalOptions, "QUIC");
        if (!options.getAllowedQuicHosts().isEmpty()) {
            quicOptions.put("host_whitelist", String.join(",", options.getAllowedQuicHosts()));
        }
        if (options.hasInMemoryServerConfigsCacheSize()) {
            quicOptions.put("max_server_configs_stored_in_properties", options.getInMemoryServerConfigsCacheSize());
        }
        if (options.getHandshakeUserAgent() != null) {
            quicOptions.put("user_agent_id", options.getHandshakeUserAgent());
        }
        if (options.getIdleConnectionTimeout() != null) {
            quicOptions.put("idle_connection_timeout_seconds", options.getIdleConnectionTimeout().toSeconds());
        }
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setDnsOptions(final DnsOptions options) {
        this.mExperimentalOptionsPatches.add(new ExperimentalOptionsPatch() { // from class: android.net.http.CronetEngineBuilderWrapper$$ExternalSyntheticLambda0
            @Override // android.net.http.CronetEngineBuilderWrapper.ExperimentalOptionsPatch
            public final void applyTo(JSONObject jSONObject) {
                CronetEngineBuilderWrapper.lambda$setDnsOptions$1(DnsOptions.this, jSONObject);
            }
        });
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setDnsOptions$1(DnsOptions options, JSONObject experimentalOptions) throws JSONException {
        JSONObject asyncDnsOptions = createDefaultIfAbsent(experimentalOptions, "AsyncDNS");
        if (options.getUseHttpStackDnsResolver() != 0) {
            asyncDnsOptions.put("enable", options.getUseHttpStackDnsResolver() == 1);
        }
        JSONObject staleDnsOptions = createDefaultIfAbsent(experimentalOptions, "StaleDNS");
        if (options.getStaleDns() != 0) {
            staleDnsOptions.put("enable", options.getStaleDns() == 1);
        }
        if (options.getPersistHostCache() != 0) {
            staleDnsOptions.put("persist_to_disk", options.getPersistHostCache() == 1);
        }
        if (options.getPersistHostCachePeriod() != null) {
            staleDnsOptions.put("persist_delay_ms", options.getPersistHostCachePeriod().toMillis());
        }
        if (options.getStaleDnsOptions() != null) {
            DnsOptions.StaleDnsOptions staleDnsOptionsJava = options.getStaleDnsOptions();
            if (staleDnsOptionsJava.getAllowCrossNetworkUsage() != 0) {
                staleDnsOptions.put("allow_other_network", staleDnsOptionsJava.getAllowCrossNetworkUsage() == 1);
            }
            if (staleDnsOptionsJava.getFreshLookupTimeout() != null) {
                staleDnsOptions.put("delay_ms", staleDnsOptionsJava.getFreshLookupTimeout().toMillis());
            }
            if (staleDnsOptionsJava.getUseStaleOnNameNotResolved() != 0) {
                staleDnsOptions.put("use_stale_on_name_not_resolved", staleDnsOptionsJava.getUseStaleOnNameNotResolved() == 1);
            }
            if (staleDnsOptionsJava.getMaxExpiredDelay() != null) {
                staleDnsOptions.put("max_expired_time_ms", staleDnsOptionsJava.getMaxExpiredDelay().toMillis());
            }
        }
        JSONObject quicOptions = createDefaultIfAbsent(experimentalOptions, "QUIC");
        if (options.getPreestablishConnectionsToStaleDnsResults() != 0) {
            quicOptions.put("race_stale_dns_on_connection", options.getPreestablishConnectionsToStaleDnsResults() == 1);
        }
    }

    @Override // android.net.http.IHttpEngineBuilder
    public IHttpEngineBuilder setConnectionMigrationOptions(final ConnectionMigrationOptions options) {
        this.mExperimentalOptionsPatches.add(new ExperimentalOptionsPatch() { // from class: android.net.http.CronetEngineBuilderWrapper$$ExternalSyntheticLambda1
            @Override // android.net.http.CronetEngineBuilderWrapper.ExperimentalOptionsPatch
            public final void applyTo(JSONObject jSONObject) {
                CronetEngineBuilderWrapper.lambda$setConnectionMigrationOptions$2(ConnectionMigrationOptions.this, jSONObject);
            }
        });
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setConnectionMigrationOptions$2(ConnectionMigrationOptions options, JSONObject experimentalOptions) throws JSONException {
        JSONObject quicOptions = createDefaultIfAbsent(experimentalOptions, "QUIC");
        if (options.getDefaultNetworkMigration() != 0) {
            quicOptions.put("migrate_sessions_on_network_change_v2", options.getDefaultNetworkMigration() == 1);
        }
        if (options.getPathDegradationMigration() != 0) {
            boolean pathDegradationValue = options.getPathDegradationMigration() == 1;
            boolean skipPortMigrationFlag = false;
            if (options.getAllowNonDefaultNetworkUsage() != 0) {
                boolean nonDefaultNetworkValue = options.getAllowNonDefaultNetworkUsage() == 1;
                if (!pathDegradationValue && nonDefaultNetworkValue) {
                    throw new IllegalArgumentException("Unable to turn on non-default network usage without path degradation migration!");
                }
                if (pathDegradationValue && nonDefaultNetworkValue) {
                    quicOptions.put("migrate_sessions_early_v2", true);
                    skipPortMigrationFlag = true;
                } else {
                    quicOptions.put("migrate_sessions_early_v2", false);
                }
            }
            if (!skipPortMigrationFlag) {
                quicOptions.put("allow_port_migration", pathDegradationValue);
            }
        }
    }

    @Override // android.net.http.IHttpEngineBuilder
    public HttpEngine build() {
        for (ExperimentalOptionsPatch patch : this.mExperimentalOptionsPatches) {
            try {
                patch.applyTo(this.mParsedExperimentalOptions);
            } catch (JSONException e) {
                throw new IllegalStateException("Unable to apply JSON patch!", e);
            }
        }
        this.backend.setExperimentalOptions(this.mParsedExperimentalOptions.toString());
        return new CronetEngineWrapper(this.backend.build());
    }
}
