package glide.a_.b_;

import android.graphics.Bitmap;
import android.opengl.GLUtils;
import glide.a_.c_.i1;
import java.lang.ref.WeakReference;

/* JADX WARN: Classes with same name are omitted:
  /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex
 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g {

    /* compiled from: StreamAllocation.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a extends WeakReference<g> {

        /* renamed from: a, reason: collision with root package name */
        public final Object f75028a;

        a(g gVar, Object obj) {
            super(gVar);
            this.f75028a = obj;
        }
    }

    public static int a(Bitmap bitmap, int i2, boolean z) {
        int[] iArr = new int[1];
        if (i2 == -1) {
            i1.r(iArr, 0);
            i1.p(3553, iArr[0]);
            i1.e(10240, 9729.0f);
            i1.e(10241, 9729.0f);
            i1.e(10242, 33071.0f);
            i1.e(10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
        } else {
            i1.p(3553, i2);
            GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap);
            iArr[0] = i2;
        }
        if (z) {
            bitmap.recycle();
        }
        return iArr[0];
    }
}
