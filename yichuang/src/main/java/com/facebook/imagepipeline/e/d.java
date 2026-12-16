package com.facebook.imagepipeline.e;

import com.facebook.d.c;
import java.util.List;
import java.util.Map;

/* compiled from: ImageDecoderConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private final Map<com.facebook.d.c, c> a;
    private final List<c.a> b;

    private d(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
    }

    public Map<com.facebook.d.c, c> a() {
        return this.a;
    }

    public List<c.a> b() {
        return this.b;
    }

    public static a c() {
        return new a();
    }

    /* compiled from: ImageDecoderConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private Map<com.facebook.d.c, c> a;
        private List<c.a> b;

        public d a() {
            return new d(this);
        }
    }
}
