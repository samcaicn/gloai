package com.bytedance.common.jato.boost.a_;

import android.content.Context;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BoostFramework.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static a a;
    private com.bytedance.common.jato.c b;
    private c c;

    private a(Context context, com.bytedance.common.jato.c cVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (com.bytedance.common.jato.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.common.jato.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c c = c();
        this.c = c;
        c.a(this, context2);
    }

    public static synchronized a a(Context context, com.bytedance.common.jato.c cVar) {
        a aVar;
        synchronized (a.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.common.jato.c cVar2 = (com.bytedance.common.jato.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.common.jato.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (a == null) {
                synchronized (a.class) {
                    a = new a(context2, cVar2);
                }
            }
            aVar = a;
        }
        return aVar;
    }

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            aVar = a;
        }
        return aVar;
    }

    public synchronized boolean a(long j) {
        c cVar = this.c;
        if (cVar == null) {
            return false;
        }
        return cVar.a(j);
    }

    public synchronized boolean b(long j) {
        c cVar = this.c;
        if (cVar == null) {
            return false;
        }
        return cVar.b(j);
    }

    public synchronized void b() {
        c cVar = this.c;
        if (cVar != null) {
            cVar.a();
        }
    }

    private c c() {
        String str = Build.HARDWARE;
        a("cpuboost hardware: " + Build.HARDWARE);
        if (str.startsWith("qcom") || str.startsWith("msm") || str.startsWith("qsc") || str.startsWith("sdm")) {
            a("cpuboost qcm boost");
            return new e();
        }
        if (str.startsWith("mt")) {
            if (Build.VERSION.SDK_INT <= 28) {
                a("cpuboost mtk boost");
                return new d();
            }
            a("cpuboost unsupport for MTK Android9: " + Build.HARDWARE + Build.VERSION.SDK_INT);
            return new f();
        }
        if (str.startsWith("kirin") || str.startsWith("hi")) {
            a("cpuboost hisilicon boost");
            return new b();
        }
        a("cpuboost not found boost for: " + Build.HARDWARE);
        return new f();
    }

    public void a(String str) {
        com.bytedance.common.jato.c cVar = this.b;
        if (cVar != null) {
            cVar.onDebugInfo(str);
        }
    }

    public void b(String str) {
        com.bytedance.common.jato.c cVar = this.b;
        if (cVar != null) {
            cVar.onDebugInfo(str);
        }
    }
}
