package com.bytedance.ies.xbridge.model.context;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: XContextProviderFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0000J\"\u0010\b\u001a\n\u0012\u0004\u0012\u0002H\t\u0018\u00010\u0006\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0005J\u001a\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0005J\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0000J!\u0010\u0012\u001a\u0004\u0018\u0001H\t\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0005¢\u0006\u0002\u0010\u0013J)\u0010\u0014\u001a\u00020\u0010\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u00052\b\u0010\u0015\u001a\u0004\u0018\u0001H\t¢\u0006\u0002\u0010\u0016J*\u0010\u0017\u001a\u00020\u0010\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u00052\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\t0\u0019J(\u0010\u0017\u001a\u00020\u0010\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\t0\u0006J)\u0010\u001a\u001a\u00020\u0010\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u00052\b\u0010\u0015\u001a\u0004\u0018\u0001H\t¢\u0006\u0002\u0010\u0016J\u0006\u0010\u001b\u001a\u00020\u0010J\u001a\u0010\u001c\u001a\u00020\u0010\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0005R\"\u0010\u0003\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/ies/xbridge/model/context/XContextProviderFactory;", "", "()V", "providers", "", "Ljava/lang/Class;", "Lcom/bytedance/ies/xbridge/model/context/IXContextProvider;", "copy", "getProvider", "T", "clazz", "has", "", "keys", "", "merge", "", "other", "provideInstance", "(Ljava/lang/Class;)Ljava/lang/Object;", "registerHolder", "item", "(Ljava/lang/Class;Ljava/lang/Object;)V", "registerProvider", "provider", "Lkotlin/Function0;", "registerWeakHolder", "removeAll", "removeProvider", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.model.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XContextProviderFactory {
    private final Map<Class<?>, IXContextProvider<?>> a = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    public final <T> void a(Class<T> cls, IXContextProvider<? extends T> iXContextProvider) {
        IXContextProvider<?> iXContextProvider2 = (IXContextProvider) ZeusTransformUtils.wrapperContextForParams(iXContextProvider, IXContextProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(cls, "clazz");
        l.d(iXContextProvider2, "provider");
        IXContextProvider<?> iXContextProvider3 = (IXContextProvider) ZeusTransformUtils.preCheckCast(this.a.get(cls), IXContextProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iXContextProvider3 != null) {
            if (iXContextProvider3 == iXContextProvider2) {
                iXContextProvider3 = null;
            }
            if (iXContextProvider3 != null) {
                iXContextProvider3.a();
            }
        }
        this.a.put(cls, iXContextProvider2);
    }

    public final <T> void a(Class<T> cls, T t) {
        l.d(cls, "clazz");
        a((Class) cls, (IXContextProvider) ZeusTransformUtils.preCheckCast(new XWeakContextHolder(t), IXContextProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final <T> void b(Class<T> cls, T t) {
        l.d(cls, "clazz");
        a((Class) cls, (IXContextProvider) ZeusTransformUtils.preCheckCast(new XContextHolder(t), IXContextProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final <T> T a(Class<T> cls) {
        Object b;
        l.d(cls, "clazz");
        IXContextProvider iXContextProvider = (IXContextProvider) ZeusTransformUtils.preCheckCast(this.a.get(cls), IXContextProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iXContextProvider == null || (b = iXContextProvider.b()) == null) {
            return null;
        }
        if (!cls.isAssignableFrom(b.getClass())) {
            b = null;
        }
        if (b != null) {
            return (T) b;
        }
        return null;
    }
}
