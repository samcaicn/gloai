package com.ss.android.ugc.aweme.a;

import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThreadPoolProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i {
    private j a;
    private a b;

    /* compiled from: ThreadPoolProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        ExecutorService a(h hVar);
    }

    private i() {
        this.a = new j();
        this.b = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ThreadPoolProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b {
        private static final i a = new i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i a() {
        return b.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExecutorService a(h hVar, boolean z) {
        ExecutorService a2 = this.b.a(hVar);
        if (f.a().a()) {
            this.a.a(hVar.a, a2, z);
        }
        return a2;
    }
}
