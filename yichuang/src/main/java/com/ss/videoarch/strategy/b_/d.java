package com.ss.videoarch.strategy.b_;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: LSSDKConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    final String a;
    final com.ss.videoarch.strategy.b_.b b;
    final List<Pair<String, String>> c;

    /* renamed from: d, reason: collision with root package name */
    final ThreadPoolExecutor f1340d;

    private d(a aVar) {
        this.a = aVar.a;
        if (aVar.b == null) {
            this.b = new b();
        } else {
            this.b = aVar.b;
        }
        this.c = new ArrayList();
        this.f1340d = aVar.c;
    }

    /* compiled from: LSSDKConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private String a;
        private com.ss.videoarch.strategy.b_.b b;
        private ThreadPoolExecutor c;

        public d a() {
            return new d(this);
        }
    }

    /* compiled from: LSSDKConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class b implements com.ss.videoarch.strategy.b_.b {
        private b() {
        }

        @Override // com.ss.videoarch.strategy.b_.b
        public String a(String str, byte[] bArr, String str2, String str3) throws Exception {
            throw new RuntimeException("no implementation");
        }
    }
}
