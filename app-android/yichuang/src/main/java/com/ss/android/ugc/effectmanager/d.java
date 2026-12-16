package com.ss.android.ugc.effectmanager;

import android.content.Context;
import com.ss.android.ugc.effectmanager.knadapt.KNJsonConverter;
import com.ss.android.ugc.effectmanager.knadapt.KNLogger;
import com.ss.android.ugc.effectmanager.knadapt.KNNetworkClient;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import com.ss.ugc.effectplatform.bridge.EffectFetcher;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* compiled from: EffectConfiguration.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private final EffectConfig a;
    private final a b;

    private d(a aVar) {
        this.b = aVar;
        EffectConfig b = aVar.b();
        this.a = b;
        b.a(KNLogger.a);
    }

    public EffectConfig a() {
        return this.a;
    }

    public Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(this.a.getD(), Context.class, "com.byted.broadcast.lite");
    }

    /* compiled from: EffectConfiguration.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private String a;
        private String b;
        private String c;

        /* renamed from: d, reason: collision with root package name */
        private String f319d;

        /* renamed from: e, reason: collision with root package name */
        private String f320e;

        /* renamed from: f, reason: collision with root package name */
        private String f321f;

        /* renamed from: g, reason: collision with root package name */
        private File f322g;
        private String h;
        private String i;
        private com.ss.android.ugc.effectmanager.common.a.a j;
        private com.ss.android.ugc.effectmanager.common.a.b k;
        private String m;
        private com.ss.android.ugc.effectmanager.effect.a.a n;
        private Context p;
        private List<com.ss.android.ugc.effectmanager.b.a.a.a> q;
        private int l = 3;
        private HashMap<String, String> o = new HashMap<>();
        private EffectConfig.a r = new EffectConfig.a();

        public a a(String str) {
            this.a = str;
            this.r.a(str);
            return this;
        }

        public a b(String str) {
            this.b = str;
            this.r.b(str);
            return this;
        }

        public a c(String str) {
            this.c = str;
            this.r.c(str);
            return this;
        }

        public a d(String str) {
            this.f319d = str;
            this.r.d(str);
            return this;
        }

        public a e(String str) {
            this.f320e = str;
            this.r.e(str);
            return this;
        }

        public a f(String str) {
            this.f321f = str;
            this.r.f(str);
            return this;
        }

        public a a(File file) {
            this.f322g = file;
            if (file == null) {
                return this;
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            this.r.g(file.getAbsolutePath());
            return this;
        }

        public a g(String str) {
            this.h = str;
            this.r.h(str);
            return this;
        }

        public a a(int i) {
            this.l = i;
            this.r.a(i);
            return this;
        }

        public a a(com.ss.android.ugc.effectmanager.common.a.a aVar) {
            com.ss.android.ugc.effectmanager.common.a.a aVar2 = (com.ss.android.ugc.effectmanager.common.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.effectmanager.common.a.a.class, "com.byted.broadcast.lite");
            this.j = aVar2;
            this.r.a((INetworkClient) new KNNetworkClient(aVar2));
            return this;
        }

        public a a(com.ss.android.ugc.effectmanager.common.a.b bVar) {
            com.ss.android.ugc.effectmanager.common.a.b bVar2 = (com.ss.android.ugc.effectmanager.common.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.android.ugc.effectmanager.common.a.b.class, "com.byted.broadcast.lite");
            this.k = bVar2;
            this.r.a(new IJsonConverter(new KNJsonConverter(bVar2)));
            return this;
        }

        public a h(String str) {
            this.i = str;
            this.r.j(str);
            return this;
        }

        public a i(String str) {
            this.m = str;
            this.r.i(str);
            return this;
        }

        public a a(Context context) {
            Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.p = wrapperContext;
            this.r.a(wrapperContext);
            return this;
        }

        public a a(List<com.ss.android.ugc.effectmanager.b.a.a.a> list) {
            List<com.ss.android.ugc.effectmanager.b.a.a.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.q = list2;
            if (!list2.isEmpty()) {
                this.r.k(((com.ss.android.ugc.effectmanager.b.a.a.a) ZeusTransformUtils.preCheckCast(list2.get(0), com.ss.android.ugc.effectmanager.b.a.a.a.class, "com.byted.broadcast.lite")).c());
            }
            return this;
        }

        public a a(com.ss.android.ugc.effectmanager.effect.a.a aVar) {
            this.n = (com.ss.android.ugc.effectmanager.effect.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.effectmanager.effect.a.a.class, "com.byted.broadcast.lite");
            this.r.a((EffectFetcher) AlgorithmResourceManager.d().b());
            return this;
        }

        public d a() {
            return new d(this);
        }

        public EffectConfig b() {
            return this.r.G();
        }
    }
}
