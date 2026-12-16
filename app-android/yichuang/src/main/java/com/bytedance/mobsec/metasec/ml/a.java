package com.bytedance.mobsec.metasec.ml;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.b;
import ms.bd.c.d0;
import ms.bd.c.g3;
import ms.bd.c.h2;
import ms.bd.c.i2;
import ms.bd.c.j2;
import ms.bd.c.o3;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a {

    /* renamed from: com.bytedance.mobsec.metasec.ml.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class C0083a extends b.a {
        C0083a() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            return i2.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class b extends b.a {
        b() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class c extends b.a {
        c() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            j2.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class d extends b.a {
        d() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            return j2.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class e extends b.a {
        e() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            Display defaultDisplay;
            Point point;
            int i2;
            int height;
            try {
                defaultDisplay = ((WindowManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("window"), WindowManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDefaultDisplay();
                point = new Point();
                i2 = Build.VERSION.SDK_INT;
            } catch (Throwable unused) {
            }
            if (i2 >= 17) {
                defaultDisplay.getRealSize(point);
            } else {
                if (i2 < 13) {
                    h2.a = defaultDisplay.getWidth();
                    height = defaultDisplay.getHeight();
                    h2.b = height;
                    return h2.a + "*" + h2.b;
                }
                defaultDisplay.getSize(point);
            }
            h2.a = point.x;
            height = point.y;
            h2.b = height;
            return h2.a + "*" + h2.b;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class f extends b.a {
        f() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            return "np";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class g extends b.a {
        g() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            return "np";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class h extends b.a {
        h() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            return o3.a("");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class i extends b.a {
        i() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            return o3.a((String) null);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class j extends b.a {
        j() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            return g3.a();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class k extends b.a {
        k() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            JSONArray jSONArray = new JSONArray();
            if (context == null) {
                return jSONArray.toString();
            }
            try {
                if (d0.a()) {
                    return jSONArray.toString();
                }
            } catch (Throwable unused) {
            }
            return "[]";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class l extends b.a {
        l() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
        
            if (r5.length() > 0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x008c, code lost:
        
            r3 = r5.trim();
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0089, code lost:
        
            if (r5.length() > 0) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object a(int r3, long r4, java.lang.String r6, java.lang.Object r7) throws java.lang.Throwable {
            /*
                r2 = this;
                java.lang.String r3 = "null"
                java.lang.String r4 = "[<!>]"
                r5 = 0
                ms.bd.c.d0.a()     // Catch: java.lang.Throwable -> L4a
                java.lang.String r6 = ms.bd.c.o3.a(r5)
                java.lang.String r7 = ms.bd.c.o3.a(r5)
                java.lang.String r5 = ms.bd.c.o3.a(r5)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                if (r7 == 0) goto L27
                int r1 = r7.length()
                if (r1 > 0) goto L22
                goto L27
            L22:
                java.lang.String r7 = r7.trim()
                goto L28
            L27:
                r7 = r3
            L28:
                r0.append(r7)
                r0.append(r4)
                if (r6 == 0) goto L3b
                int r7 = r6.length()
                if (r7 > 0) goto L37
                goto L3b
            L37:
                java.lang.String r3 = r6.trim()
            L3b:
                r0.append(r3)
                r0.append(r4)
                if (r5 == 0) goto L91
                int r3 = r5.length()
                if (r3 > 0) goto L8c
                goto L91
            L4a:
                java.lang.String r6 = ms.bd.c.o3.a(r5)
                java.lang.String r7 = ms.bd.c.o3.a(r5)
                java.lang.String r5 = ms.bd.c.o3.a(r5)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                if (r7 == 0) goto L69
                int r1 = r7.length()
                if (r1 > 0) goto L64
                goto L69
            L64:
                java.lang.String r7 = r7.trim()
                goto L6a
            L69:
                r7 = r3
            L6a:
                r0.append(r7)
                r0.append(r4)
                if (r6 == 0) goto L7d
                int r7 = r6.length()
                if (r7 > 0) goto L79
                goto L7d
            L79:
                java.lang.String r3 = r6.trim()
            L7d:
                r0.append(r3)
                r0.append(r4)
                if (r5 == 0) goto L91
                int r3 = r5.length()
                if (r3 > 0) goto L8c
                goto L91
            L8c:
                java.lang.String r3 = r5.trim()
                goto L93
            L91:
                java.lang.String r3 = "0"
            L93:
                r0.append(r3)
                r0.append(r4)
                java.lang.String r3 = r0.toString()
                java.lang.String r3 = r3.trim()
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mobsec.metasec.ml.a.l.a(int, long, java.lang.String, java.lang.Object):java.lang.Object");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class m extends b.a {
        m() {
        }

        public Object a(int i, long j, String str, Object obj) throws Throwable {
            return i2.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public static void a() {
        ms.bd.c.b.a(268435457, new e());
        ms.bd.c.b.a(268435458, new f());
        ms.bd.c.b.a(268435459, new g());
        ms.bd.c.b.a(268435460, new h());
        ms.bd.c.b.a(268435461, new i());
        ms.bd.c.b.a(268435462, new j());
        ms.bd.c.b.a(268435463, new k());
        ms.bd.c.b.a(268435464, new l());
        ms.bd.c.b.a(268435465, new m());
        ms.bd.c.b.a(268435469, new C0083a());
        ms.bd.c.b.a(268435466, new b());
        ms.bd.c.b.a(268435467, new c());
        ms.bd.c.b.a(268435468, new d());
    }
}
