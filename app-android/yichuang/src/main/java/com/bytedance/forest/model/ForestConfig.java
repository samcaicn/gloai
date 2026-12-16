package com.bytedance.forest.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.pollyfill.DownloadDepender;
import com.bytedance.forest.pollyfill.IDownloadDepender;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ForestConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u001b\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0003J\b\u0010.\u001a\u00020\u0003H\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/bytedance/forest/model/ForestConfig;", "", "host", "", "geckoConfig", "Lcom/bytedance/forest/model/GeckoConfig;", "geckoConfigs", "", "(Ljava/lang/String;Lcom/bytedance/forest/model/GeckoConfig;Ljava/util/Map;)V", "downloadDepender", "Lcom/bytedance/forest/pollyfill/IDownloadDepender;", "getDownloadDepender", "()Lcom/bytedance/forest/pollyfill/IDownloadDepender;", "setDownloadDepender", "(Lcom/bytedance/forest/pollyfill/IDownloadDepender;)V", "enableCDNCache", "", "getEnableCDNCache", "()Z", "setEnableCDNCache", "(Z)V", "enableMemoryCache", "getEnableMemoryCache", "setEnableMemoryCache", "enableNegotiation", "getEnableNegotiation", "setEnableNegotiation", "getGeckoConfig", "()Lcom/bytedance/forest/model/GeckoConfig;", "setGeckoConfig", "(Lcom/bytedance/forest/model/GeckoConfig;)V", "getGeckoConfigs", "()Ljava/util/Map;", "setGeckoConfigs", "(Ljava/util/Map;)V", "getHost", "()Ljava/lang/String;", "setHost", "(Ljava/lang/String;)V", "maxMem", "", "getMaxMem", "()I", "setMaxMem", "(I)V", "ak", "toString", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.b.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ForestConfig {
    private IDownloadDepender a;
    private int b;
    private boolean c;
    private boolean d;
    private boolean e;
    private String f;
    private GeckoConfig g;
    private Map<String, GeckoConfig> h;

    public ForestConfig(String str, GeckoConfig geckoConfig, Map<String, GeckoConfig> map) {
        Map<String, GeckoConfig> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "host");
        l.d(geckoConfig, "geckoConfig");
        l.d(map2, "geckoConfigs");
        this.f = str;
        this.g = geckoConfig;
        this.h = map2;
        this.a = DownloadDepender.a.b();
        this.b = 83886080;
        this.c = DefaultConfig.a.a();
        this.d = DefaultConfig.a.b();
        this.e = DefaultConfig.a.c();
    }

    /* renamed from: f, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final GeckoConfig getG() {
        return this.g;
    }

    public /* synthetic */ ForestConfig(String str, GeckoConfig geckoConfig, Map map, int i, g gVar) {
        this(str, geckoConfig, (i & 4) != 0 ? (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: a, reason: from getter */
    public final IDownloadDepender getA() {
        return this.a;
    }

    public final void a(int i) {
        this.b = i;
    }

    /* renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    public String toString() {
        return "{[host]=" + this.f + ",[region]=" + this.g.getI() + ",[appId]=" + this.g.getF() + ",[appVersion]=" + this.g.getG() + ",[did]=" + this.g.getH();
    }

    public final GeckoConfig a(String str) {
        Map<String, GeckoConfig> map = this.h;
        if (str == null) {
            str = "";
        }
        GeckoConfig geckoConfig = (GeckoConfig) ZeusTransformUtils.preCheckCast(map.get(str), GeckoConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return geckoConfig != null ? geckoConfig : this.g;
    }
}
