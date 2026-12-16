package com.bytedance.android.livesdkapi.jsb;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.web.a.d;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: ExternalJsBridgeMethodInjector.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R)\u0010\u0003\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR)\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR1\u0010\u000e\u001a\"\u0012\u001e\u0012\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f0\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdkapi/jsb/ExternalJsBridgeMethodInjector;", "", "()V", "legacyMethodsProviders", "", "Lkotlin/Function0;", "", "", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "getLegacyMethodsProviders", "()Ljava/util/Collection;", "statefulMethodsProviders", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "getStatefulMethodsProviders", "statelessMethodsProviders", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "getStatelessMethodsProviders", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ExternalJsBridgeMethodInjector {
    public static final ExternalJsBridgeMethodInjector INSTANCE = new ExternalJsBridgeMethodInjector();
    private static final Collection<Function0<Map<String, f<?, ?>>>> statelessMethodsProviders = (Collection) ZeusTransformUtils.preCheckCast(new CopyOnWriteArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static final Collection<Function0<Map<String, e.b>>> statefulMethodsProviders = (Collection) ZeusTransformUtils.preCheckCast(new CopyOnWriteArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static final Collection<Function0<Map<String, d>>> legacyMethodsProviders = (Collection) ZeusTransformUtils.preCheckCast(new CopyOnWriteArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    private ExternalJsBridgeMethodInjector() {
    }

    public final Collection<Function0<Map<String, f<?, ?>>>> getStatelessMethodsProviders() {
        return statelessMethodsProviders;
    }

    public final Collection<Function0<Map<String, e.b>>> getStatefulMethodsProviders() {
        return statefulMethodsProviders;
    }

    public final Collection<Function0<Map<String, d>>> getLegacyMethodsProviders() {
        return legacyMethodsProviders;
    }
}
