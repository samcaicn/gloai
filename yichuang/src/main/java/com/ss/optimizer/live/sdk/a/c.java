package com.ss.optimizer.live.sdk.a;

import android.util.Log;
import android.util.Pair;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: LiveSDKConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    final String a;
    final String b;
    final com.ss.optimizer.live.sdk.a.b c;

    /* renamed from: d, reason: collision with root package name */
    final List<Pair<String, String>> f1039d;

    /* renamed from: e, reason: collision with root package name */
    final ThreadPoolExecutor f1040e;

    /* renamed from: f, reason: collision with root package name */
    final boolean f1041f;

    /* renamed from: g, reason: collision with root package name */
    final Map<String, Integer> f1042g;
    long h;
    int i;

    private c(a aVar) {
        this.h = 10000L;
        this.i = 5;
        String str = aVar.a;
        this.a = str;
        this.b = aVar.b;
        if (aVar.f1044e == null) {
            this.c = new b();
        } else {
            this.c = aVar.f1044e;
        }
        ArrayList arrayList = new ArrayList();
        this.f1039d = arrayList;
        if (str != null) {
            arrayList.add(Pair.create("ProjectKey", str));
        }
        if (aVar.c != null) {
            arrayList.add(Pair.create("DeviceId", aVar.c));
        }
        this.f1040e = aVar.f1045f;
        this.f1041f = aVar.f1046g;
        Map<String, Integer> map = aVar.h;
        this.f1042g = map;
        if (map != null) {
            if (map.containsKey("request_retry_interval")) {
                this.h = ((Integer) ZeusTransformUtils.preCheckCast(map.get("request_retry_interval"), Integer.class, "com.byted.broadcast.lite")).intValue();
            }
            if (map.containsKey("request_max_retry_times")) {
                this.i = ((Integer) ZeusTransformUtils.preCheckCast(map.get("request_max_retry_times"), Integer.class, "com.byted.broadcast.lite")).intValue();
            }
            Log.w("LiveSDKConfig", "request retryInterval: " + this.h + ", retryMaxTimes: " + this.i);
        }
    }

    /* compiled from: LiveSDKConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private String a;
        private String b;
        private String c;

        /* renamed from: d, reason: collision with root package name */
        private int f1043d;

        /* renamed from: e, reason: collision with root package name */
        private com.ss.optimizer.live.sdk.a.b f1044e;

        /* renamed from: f, reason: collision with root package name */
        private ThreadPoolExecutor f1045f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f1046g;
        private Map<String, Integer> h;

        public a a(String str) {
            this.b = str;
            return this;
        }

        public a a(int i) {
            this.f1043d = i;
            return this;
        }

        public a a(com.ss.optimizer.live.sdk.a.b bVar) {
            this.f1044e = (com.ss.optimizer.live.sdk.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.optimizer.live.sdk.a.b.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(boolean z) {
            this.f1046g = z;
            return this;
        }

        public a a(Map<String, Integer> map) {
            this.h = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            return this;
        }

        public c a() {
            return new c(this);
        }
    }

    /* compiled from: LiveSDKConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class b implements com.ss.optimizer.live.sdk.a.b {
        private b() {
        }

        @Override // com.ss.optimizer.live.sdk.a.b
        public String a(String str) throws Exception {
            throw new RuntimeException("no implementation");
        }

        @Override // com.ss.optimizer.live.sdk.a.b
        public String a(String str, byte[] bArr, String str2, String str3) throws Exception {
            throw new RuntimeException("no implementation");
        }
    }
}
