package com.lynx.tasm.ui.image.b_;

import com.facebook.imagepipeline.core.h;
import com.facebook.imagepipeline.core.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: MultiSourceHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {

    /* compiled from: MultiSourceHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private final c a;
        private final c b;

        private a(c cVar, c cVar2) {
            this.a = cVar;
            this.b = cVar2;
        }

        public c a() {
            return this.a;
        }

        public c b() {
            return this.b;
        }
    }

    public static a a(int i, int i2, List<c> list) {
        return a(i, i2, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), 1.0d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a a(int i, int i2, List<c> list, double d2) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        c cVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        if (list2.isEmpty()) {
            return new a(cVar, objArr8 == true ? 1 : 0);
        }
        if (list2.size() == 1) {
            return new a((c) ZeusTransformUtils.preCheckCast(list2.get(0), c.class, "com.byted.broadcast.lite"), objArr6 == true ? 1 : 0);
        }
        if (i <= 0 || i2 <= 0) {
            return new a(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0);
        }
        h j = l.a().j();
        double d3 = i * i2 * d2;
        Iterator it = list2.iterator();
        double d4 = Double.MAX_VALUE;
        c cVar2 = null;
        c cVar3 = null;
        double d5 = Double.MAX_VALUE;
        while (it.hasNext()) {
            c cVar4 = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite");
            double abs = Math.abs(1.0d - (cVar4.c() / d3));
            if (abs < d4) {
                cVar3 = cVar4;
                d4 = abs;
            }
            if (abs < d5 && (j.a(cVar4.b()) || j.b(cVar4.b()))) {
                cVar2 = cVar4;
                d5 = abs;
            }
        }
        if (cVar2 != null && cVar3 != null && cVar2.a().equals(cVar3.a())) {
            cVar2 = null;
        }
        return new a(cVar3, cVar2);
    }
}
