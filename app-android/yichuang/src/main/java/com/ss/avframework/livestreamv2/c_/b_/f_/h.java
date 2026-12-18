package com.ss.avframework.livestreamv2.c_.b_.f_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RemoteUserStatistics.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h extends HashMap<String, a> {
    public synchronized Map<String, a> a() {
        HashMap hashMap;
        hashMap = new HashMap();
        long currentTimeMillis = System.currentTimeMillis();
        Iterator<Map.Entry<String, a>> it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
            a aVar = (a) ZeusTransformUtils.preCheckCast(entry.getValue(), a.class, "com.byted.broadcast.lite");
            long j = (aVar.j == 0 || currentTimeMillis <= aVar.j) ? 0L : currentTimeMillis - aVar.j;
            aVar.c = j > 0 ? (int) ((aVar.k * 1000.0d) / j) : 0;
            hashMap.put(str, aVar.clone());
            aVar.a = 0;
            aVar.b = 0;
            aVar.c = 0;
            aVar.f663d = 0;
            aVar.f664e = 0;
            aVar.f665f = 0;
            aVar.f666g = 0;
            aVar.h = 0;
            aVar.j = currentTimeMillis;
            aVar.k = 0;
        }
        return hashMap;
    }

    /* compiled from: RemoteUserStatistics.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a {
        public int a;
        public int b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f663d;

        /* renamed from: e, reason: collision with root package name */
        public int f664e;

        /* renamed from: f, reason: collision with root package name */
        public int f665f;

        /* renamed from: g, reason: collision with root package name */
        public int f666g;
        public int h;
        private long j;
        private int k;

        public a() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.a = this.a;
            aVar.b = this.b;
            aVar.c = this.c;
            aVar.f663d = this.f663d;
            aVar.f664e = this.f664e;
            aVar.f665f = this.f665f;
            aVar.f666g = this.f666g;
            aVar.h = this.h;
            aVar.j = this.j;
            aVar.k = this.k;
            return aVar;
        }
    }
}
