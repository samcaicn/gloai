package com.bytedance.e.c.d;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CheckUrlTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private String a;
    private String b;
    private String c;
    private long d;
    private String e = "seclink_verify";
    private String f;
    private boolean g;
    private int h;
    private com.bytedance.e.c.d.a i;

    static /* synthetic */ com.bytedance.e.c.d.a a(d dVar, com.bytedance.e.c.d.a aVar) {
        com.bytedance.e.c.d.a aVar2 = (com.bytedance.e.c.d.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.e.c.d.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        dVar.i = aVar2;
        return aVar2;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public com.bytedance.e.c.d.a f() {
        return this.i;
    }

    public boolean g() {
        return this.g;
    }

    public int h() {
        return this.h;
    }

    /* compiled from: CheckUrlTask.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private boolean e;
        private com.bytedance.e.c.d.a f;
        private int g;

        public a a(String str) {
            this.a = str;
            return this;
        }

        public a b(String str) {
            this.b = str;
            return this;
        }

        public a c(String str) {
            this.c = str;
            return this;
        }

        public a d(String str) {
            this.d = str;
            return this;
        }

        public a a(com.bytedance.e.c.d.a aVar) {
            this.f = (com.bytedance.e.c.d.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.e.c.d.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a a(int i) {
            this.g = i;
            return this;
        }

        public a a(boolean z) {
            this.e = z;
            return this;
        }

        public d a() {
            d dVar = new d();
            dVar.a = this.a;
            dVar.b = this.b;
            dVar.c = this.c;
            dVar.d = System.currentTimeMillis() / 1000;
            dVar.f = this.d;
            d.a(dVar, this.f);
            dVar.h = this.g;
            dVar.g = this.e;
            return dVar;
        }
    }
}
