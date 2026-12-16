package com.bytedance.android.monitor.lynx.config;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.lynx.tasm.LynxView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxConfigHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0006H\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/monitor/lynx/config/LynxConfigHandler;", "Lcom/bytedance/android/monitor/lynx/config/IConfigHandler;", "()V", "configMap", "", "Lcom/lynx/tasm/LynxView;", "Lcom/bytedance/android/monitor/lynx/config/LynxMonitorConfig;", "get", "view", "put", "", MetadataParser.ParserState.START_CONFIG, "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxConfigHandler {
    private final Map<LynxView, LynxMonitorConfig> a = (Map) ZeusTransformUtils.preCheckCast(new WeakHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    public LynxMonitorConfig a(LynxView lynxView) {
        l.d(lynxView, "view");
        return (LynxMonitorConfig) ZeusTransformUtils.preCheckCast(this.a.get(lynxView), LynxMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
