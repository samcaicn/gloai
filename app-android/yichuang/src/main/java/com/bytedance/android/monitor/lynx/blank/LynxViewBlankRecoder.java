package com.bytedance.android.monitor.lynx.blank;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.monitor.executor.MonitorExecutor;
import com.bytedance.android.monitor.h.b;
import com.bytedance.android.monitor.lynx.blank.a;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LynxViewBlankRecoder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u001f\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/monitor/lynx/blank/LynxViewBlankRecoder;", "", "()V", "mCacheMap", "", "Lcom/lynx/tasm/LynxView;", "Lcom/bytedance/android/monitor/lynx/blank/BlankDetectData;", "getMCacheMap", "()Ljava/util/Map;", "addElement", "", "view", "element", "Lcom/bytedance/android/monitor/lynx/blank/BlankDetectData$Element;", "addPercentage", "percentage", "", "init", AppConstants.API_HOST_LOG_PREFIX, "tag", "", "message", "logInfo", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxViewBlankRecoder {
    public static final LynxViewBlankRecoder a = new LynxViewBlankRecoder();
    private static final Map<LynxView, com.bytedance.android.monitor.lynx.blank.a> b = (Map) ZeusTransformUtils.preCheckCast(new WeakHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    /* compiled from: LynxViewBlankRecoder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<ab> {
        final /* synthetic */ com.bytedance.android.monitor.lynx.blank.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.bytedance.android.monitor.lynx.blank.a aVar) {
            super(0);
            this.a = aVar;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            int i;
            String a = this.a.a();
            LynxViewBlankRecoder lynxViewBlankRecoder = LynxViewBlankRecoder.a;
            l.b(a, "data");
            lynxViewBlankRecoder.a("LynxBlankData_Template", a);
            if (this.a.g != null) {
                StringBuilder sb = new StringBuilder();
                List<a.C0023a> list = this.a.g;
                l.b(list, "dataList");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                loop0: while (true) {
                    i = 0;
                    while (it.hasNext()) {
                        a.C0023a c0023a = (a.C0023a) ZeusTransformUtils.preCheckCast(it.next(), a.C0023a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(c0023a);
                        sb2.append(' ');
                        sb.append(sb2.toString());
                        i++;
                        if (i >= 6) {
                            break;
                        }
                    }
                    LynxViewBlankRecoder lynxViewBlankRecoder2 = LynxViewBlankRecoder.a;
                    String sb3 = sb.toString();
                    l.b(sb3, "builder.toString()");
                    lynxViewBlankRecoder2.a("LynxBlankData_Element", sb3);
                    n.a(sb);
                }
                if (i != 0) {
                    LynxViewBlankRecoder lynxViewBlankRecoder3 = LynxViewBlankRecoder.a;
                    String sb4 = sb.toString();
                    l.b(sb4, "builder.toString()");
                    lynxViewBlankRecoder3.a("LynxBlankData_Element", sb4);
                }
            }
        }
    }

    private LynxViewBlankRecoder() {
    }

    public final Map<LynxView, com.bytedance.android.monitor.lynx.blank.a> a() {
        return b;
    }

    public final void a(LynxView lynxView) {
        l.d(lynxView, "view");
        com.bytedance.android.monitor.lynx.blank.a aVar = new com.bytedance.android.monitor.lynx.blank.a();
        aVar.a = lynxView.getTemplateUrl();
        aVar.c = lynxView.getWidth();
        aVar.d = lynxView.getHeight();
        aVar.e = kotlin.b_.a.a(lynxView.getAlpha() * 100);
        b.put(lynxView, aVar);
    }

    public final void a(LynxView lynxView, a.C0023a c0023a) {
        l.d(lynxView, "view");
        l.d(c0023a, "element");
        com.bytedance.android.monitor.lynx.blank.a aVar = (com.bytedance.android.monitor.lynx.blank.a) ZeusTransformUtils.preCheckCast(b.get(lynxView), com.bytedance.android.monitor.lynx.blank.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            aVar.a(c0023a);
        }
    }

    public final void a(LynxView lynxView, float f) {
        l.d(lynxView, "view");
        com.bytedance.android.monitor.lynx.blank.a aVar = (com.bytedance.android.monitor.lynx.blank.a) ZeusTransformUtils.preCheckCast(b.get(lynxView), com.bytedance.android.monitor.lynx.blank.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            aVar.b = f;
        }
    }

    public final void b(LynxView lynxView) {
        l.d(lynxView, "view");
        com.bytedance.android.monitor.lynx.blank.a aVar = (com.bytedance.android.monitor.lynx.blank.a) ZeusTransformUtils.preCheckCast(b.get(lynxView), com.bytedance.android.monitor.lynx.blank.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            MonitorExecutor.a.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new a(aVar), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        com.bytedance.android.monitor.util.a.a(str, str2);
        b.a(str, str2);
    }
}
