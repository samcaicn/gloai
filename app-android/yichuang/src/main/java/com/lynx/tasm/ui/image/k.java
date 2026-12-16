package com.lynx.tasm.ui.image;

import android.graphics.Bitmap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: MultiPostprocessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class k implements com.facebook.imagepipeline.k.d {
    private final List<com.facebook.imagepipeline.k.d> a;

    public static com.facebook.imagepipeline.k.d a(List<com.facebook.imagepipeline.k.d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int size = list2.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(list2.get(0), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite");
        }
        return new k(list2);
    }

    private k(List<com.facebook.imagepipeline.k.d> list) {
        this.a = new LinkedList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        Iterator<com.facebook.imagepipeline.k.d> it = this.a.iterator();
        while (it.hasNext()) {
            com.facebook.imagepipeline.k.d dVar = (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(it.next(), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite");
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(dVar.a());
        }
        sb.insert(0, "MultiPostProcessor (");
        sb.append(")");
        return sb.toString();
    }

    public com.facebook.cache.a.d b() {
        LinkedList linkedList = new LinkedList();
        Iterator<com.facebook.imagepipeline.k.d> it = this.a.iterator();
        while (it.hasNext()) {
            linkedList.push(((com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(it.next(), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite")).b());
        }
        return new com.facebook.cache.a.f(linkedList);
    }

    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, com.facebook.imagepipeline.b.f fVar) {
        com.facebook.common.g.a aVar = null;
        try {
            Iterator<com.facebook.imagepipeline.k.d> it = this.a.iterator();
            com.facebook.common.g.a aVar2 = null;
            while (it.hasNext()) {
                aVar = ((com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(it.next(), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite")).a(aVar2 != null ? (Bitmap) ZeusTransformUtils.preCheckCast(aVar2.a(), Bitmap.class, "com.byted.broadcast.lite") : bitmap, fVar);
                com.facebook.common.g.a.c(aVar2);
                aVar2 = com.facebook.common.g.a.b(aVar);
            }
            return com.facebook.common.g.a.b(aVar);
        } finally {
            com.facebook.common.g.a.c(aVar);
        }
    }
}
