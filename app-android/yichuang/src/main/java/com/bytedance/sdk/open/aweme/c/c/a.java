package com.bytedance.sdk.open.aweme.c.c;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.c.c.d;
import com.bytedance.sdk.open.aweme.init.DouYinSdkContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static volatile a a;
    private Context b;
    private e c;
    private f d;
    private d e;

    /* renamed from: com.bytedance.sdk.open.aweme.c.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class C0102a implements d.b {
        C0102a() {
        }

        @Override // com.bytedance.sdk.open.aweme.c.c.d.b
        public void a(f fVar) {
            a.this.d = fVar;
        }
    }

    private a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = null;
        this.b = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        e eVar = new e(context2);
        this.c = eVar;
        this.e = new d(this.b, eVar, new C0102a());
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DouYinSdkContext.inst().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
        return a;
    }

    private f b() {
        f fVar = this.d;
        if (fVar != null) {
            return fVar;
        }
        f a2 = this.c.a();
        this.d = a2;
        return a2;
    }

    public Object a(String str) {
        f b = b();
        com.bytedance.sdk.open.a.b.a(this.b).a(str, b.f());
        Object opt = b.e().opt(str);
        a(false, "opt_" + str);
        return opt;
    }

    public void a(boolean z, String str) {
        this.e.a((Map<String, String>) null, z, str);
    }
}
