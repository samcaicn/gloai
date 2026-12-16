package com.bytedance.ies.web.jsbridge2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LegacySupportStub.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class ad {
    private String a;
    private ah b;
    private a c;
    private boolean d;

    /* compiled from: LegacySupportStub.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    interface a {
        void a(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ad(String str, ah ahVar, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = true;
        this.a = str;
        this.b = ahVar;
        this.c = aVar2;
    }

    public ah a() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        b();
        j.a("Jsb async call about to finish with response: " + this.a + ", stub: " + hashCode());
        this.c.a(str);
        this.d = false;
    }

    private void b() {
        if (this.d) {
            return;
        }
        j.a(new IllegalStateException("Jsb async call already finished: " + this.a + ", stub: " + hashCode()));
    }
}
