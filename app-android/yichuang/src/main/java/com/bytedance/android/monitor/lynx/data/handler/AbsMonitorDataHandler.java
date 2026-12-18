package com.bytedance.android.monitor.lynx.data.handler;

import android.view.View;
import com.bytedance.android.monitor.b_.a;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AbsMonitorDataHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0005J\u0015\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0002\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0002\u0010\nJ\u001d\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fR\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/handler/AbsMonitorDataHandler;", "C", "Lcom/bytedance/android/monitor/base/BaseMonitorData;", "Lcom/bytedance/android/monitor/lynx/data/handler/IMonitorDataHandler;", "Lcom/lynx/tasm/LynxView;", "()V", "mCacheMap", "", "createNewDataWithView", "view", "(Lcom/lynx/tasm/LynxView;)Lcom/bytedance/android/monitor/base/BaseMonitorData;", "findLastDataWithView", "putDataWithView", "", "data", "(Lcom/lynx/tasm/LynxView;Lcom/bytedance/android/monitor/base/BaseMonitorData;)V", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class AbsMonitorDataHandler<C extends a> implements IMonitorDataHandler<LynxView, C> {
    private final Map<LynxView, C> a = (Map) ZeusTransformUtils.preCheckCast(new WeakHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    public C a(LynxView lynxView) {
        l.d(lynxView, "view");
        C a = a((AbsMonitorDataHandler<C>) ZeusTransformUtils.preCheckCast(lynxView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a.put(lynxView, a);
        return a;
    }

    public C b(LynxView lynxView) {
        l.d(lynxView, "view");
        return (C) ZeusTransformUtils.preCheckCast(this.a.get(lynxView), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
