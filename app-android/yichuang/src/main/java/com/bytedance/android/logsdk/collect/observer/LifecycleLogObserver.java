package com.bytedance.android.logsdk.collect.observer;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.logsdk.collect.data.IEnvData;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.android.logsdk.report.TTLog;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LifecycleLogObserver.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0014\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0018J\u001a\u0010\u0019\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/logsdk/collect/observer/LifecycleLogObserver;", "Lcom/bytedance/android/logsdk/collect/observer/ILogLifeCycle;", "()V", "CLICK_EVENT", "", "CUSTOM_EVENT", "KEY_LIFECYCLE", "", "PAGE_EVENT", "envDatas", "Ljava/util/WeakHashMap;", "Lcom/bytedance/android/logsdk/collect/data/ITrackData;", "", "getEnvDatas", "()Ljava/util/WeakHashMap;", "addEnvData", "", "data", "", "appear", "create", "destroy", "disAppear", "getEnvDataSet", "", AppConstants.API_HOST_LOG_PREFIX, "state", "Lcom/bytedance/android/logsdk/collect/observer/LifecycleLogObserver$LIFECYCLESTATE;", "removeEnvData", "LIFECYCLESTATE", "logsdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.logsdk.a.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LifecycleLogObserver {
    public static final LifecycleLogObserver a = new LifecycleLogObserver();
    private static final WeakHashMap<ITrackData, Byte> b = new WeakHashMap<>();

    private LifecycleLogObserver() {
    }

    public void a(Object obj) {
        e(obj);
        if (ZeusTransformUtils.instanceOf(obj, ITrackData.class)) {
            a((ITrackData) ZeusTransformUtils.preCheckCast(obj, ITrackData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a.CREATE);
        }
    }

    public void b(Object obj) {
        f(obj);
        if (ZeusTransformUtils.instanceOf(obj, ITrackData.class)) {
            a((ITrackData) ZeusTransformUtils.preCheckCast(obj, ITrackData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a.DESTROY);
        }
    }

    public void c(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, ITrackData.class)) {
            a((ITrackData) ZeusTransformUtils.preCheckCast(obj, ITrackData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a.APPEAR);
        }
    }

    public void d(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, ITrackData.class)) {
            a((ITrackData) ZeusTransformUtils.preCheckCast(obj, ITrackData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a.DISAPPEAR);
        }
    }

    private final void a(ITrackData iTrackData, a aVar) {
        String spm;
        ITrackData iTrackData2 = (ITrackData) ZeusTransformUtils.wrapperContextForParams(iTrackData, ITrackData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iTrackData2 == null || iTrackData2.isIgnored() || (spm = iTrackData2.getSpm()) == null || l.a(spm, "")) {
            return;
        }
        HashMap hashMap = new HashMap();
        Map<String, Object> propertyParams = iTrackData2.getPropertyParams();
        if (propertyParams != null) {
            hashMap.putAll(propertyParams);
        }
        if (TTLog.a()) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("lifecycle", aVar);
        } else {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("lifecycle", Integer.valueOf(aVar.getF()));
        }
        Spm args = Spm.INSTANCE.a(spm, 1000).args((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (TTLog.a()) {
            args.aliasAppend(iTrackData2.getClass().getSimpleName());
        }
        com.bytedance.android.logsdk.format.a.a(args, "lifecycle");
    }

    private final void e(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, IEnvData.class)) {
            ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put((ITrackData) ZeusTransformUtils.preCheckCast(obj, ITrackData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (byte) 1);
        }
    }

    private final void f(Object obj) {
        try {
            if (ZeusTransformUtils.instanceOf(obj, ITrackData.class)) {
                b.remove(obj);
            }
        } catch (Exception e) {
            Spm result = Spm.INSTANCE.a("a100.b1000").result(101);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            com.bytedance.android.logsdk.format.a.a(result.reason(message).addArg("tag", "LifecycleLogObserver_removeEnvData"), "crash");
        }
    }

    public final Set<ITrackData> a() {
        return (Set) ZeusTransformUtils.preCheckCast(new HashSet((Collection) ZeusTransformUtils.preCheckCast(b.keySet(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LifecycleLogObserver.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/logsdk/collect/observer/LifecycleLogObserver$LIFECYCLESTATE;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "CREATE", "APPEAR", "DISAPPEAR", "DESTROY", "logsdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.logsdk.a.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum a {
        CREATE(1),
        APPEAR(10),
        DISAPPEAR(20),
        DESTROY(30);

        private final int f;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        a(int i) {
            this.f = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getF() {
            return this.f;
        }
    }
}
