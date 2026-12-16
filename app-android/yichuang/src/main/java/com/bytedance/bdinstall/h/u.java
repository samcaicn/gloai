package com.bytedance.bdinstall.h;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.h.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* compiled from: XiaomiOppoImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class u implements k {
    private static Object a;
    private static Class<?> b;
    private static Method c;

    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return "Xiaomi";
    }

    static {
        try {
            Class<?> forName = ZeusTransformUtils.forName("com.android.id.impl.IdProviderImpl", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            b = forName;
            a = forName.newInstance();
            c = b.getMethod("getOAID", Context.class);
        } catch (Exception e) {
            com.bytedance.bdinstall.q.c("Oaid#static reflect exception! " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        return (b == null || a == null || c == null) ? false : true;
    }

    @Override // com.bytedance.bdinstall.h.k
    public boolean b(Context context) {
        return a();
    }

    @Override // com.bytedance.bdinstall.h.k
    public k.a c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            k.a aVar = new k.a();
            aVar.b = a(context2, c);
            return aVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String a(Context context, Method method) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Object obj = a;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(obj, context2);
            if (invoke != null) {
                return (String) ZeusTransformUtils.preCheckCast(invoke, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
