package com.bytedance.sdk.bridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.bytedance.sdk.bridge.api.BridgeService;
import com.bytedance.sdk.bridge.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: BridgeManager.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0007J\u0016\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00072\b\b\u0001\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/sdk/bridge/BridgeManager;", "", "()V", "DEFAULT_DEBUG", "", "DEFAULT_IGNORE_NAMESPACE", "DEFAULT_SCHEMA", "", "bridgeConfig", "Lcom/bytedance/sdk/bridge/BridgeConfig;", "getBridgeConfig", "()Lcom/bytedance/sdk/bridge/BridgeConfig;", "setBridgeConfig", "(Lcom/bytedance/sdk/bridge/BridgeConfig;)V", "bridgeService", "Lcom/bytedance/sdk/bridge/api/BridgeService;", MetadataParser.ParserState.START_CONFIG, "", "registerBridgeWithLifeCycle", "bridgeModule", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "registerEvent", Api.KEY_V1, "privilege", "registerGlobalBridge", "bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BridgeManager {
    private static final boolean b = false;
    private static BridgeService e;
    private static b f;
    public static final BridgeManager a = new BridgeManager();
    private static final String c = c;
    private static final String c = c;
    private static final boolean d = true;

    static {
        b a2;
        BridgeService bridgeService = (BridgeService) ZeusTransformUtils.preCheckCast(com.bytedance.news.common.service.manager.d.a(BridgeService.class), BridgeService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        e = bridgeService;
        if (bridgeService == null || (a2 = bridgeService.initBridgeConfig()) == null) {
            a2 = new b.a().a(Boolean.valueOf(b)).a(c).b(true).c(false).d(false).a();
            kotlin.jvm.internal.l.b(a2, "BridgeConfig.Builder()\n …                 .build()");
        }
        f = a2;
    }

    private BridgeManager() {
    }

    public final b a() {
        return f;
    }
}
