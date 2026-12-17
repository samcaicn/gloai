package org.apache.a.a.a_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: TimeInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private final c a;
    private List<String> b;
    private Long c;

    /* renamed from: d, reason: collision with root package name */
    private Long f1799d;

    /* renamed from: e, reason: collision with root package name */
    private final long f1800e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1801f;

    public d(c cVar, long j, boolean z) {
        this((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite"), j, null, z);
    }

    public d(c cVar, long j, List<String> list, boolean z) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (cVar2 == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.f1800e = j;
        this.a = cVar2;
        this.b = list2;
        if (z) {
            a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.a.a.a_.d.a():void");
    }

    public c b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite");
        return this.f1800e == dVar.f1800e && this.a.equals(dVar.a);
    }

    public int hashCode() {
        return (((int) this.f1800e) * 31) + this.a.hashCode();
    }
}
