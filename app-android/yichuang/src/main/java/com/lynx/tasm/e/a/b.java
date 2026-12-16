package com.lynx.tasm.e.a;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.DisplayList;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* compiled from: RenderNodeV14Impl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class b extends a {
    private static Method i;
    private static Method j;
    private static Method k;
    private static Method l;
    private static Method m;
    private static Method n;
    private static Method o;
    int a;
    int b;
    int c;

    /* renamed from: d, reason: collision with root package name */
    int f2d;

    /* renamed from: e, reason: collision with root package name */
    int f3e;

    /* renamed from: f, reason: collision with root package name */
    int f4f;

    /* renamed from: g, reason: collision with root package name */
    DisplayList f5g;
    Constructor<?> h;

    @Override // com.lynx.tasm.e.a.a
    void c() {
        try {
            if (this.h == null) {
                Constructor<?> constructor = ZeusTransformUtils.forName("android.view.GLES20DisplayList", "com.byted.broadcast.lite").getConstructor(new Class[0]);
                this.h = constructor;
                constructor.setAccessible(true);
            }
            this.f5g = (DisplayList) ZeusTransformUtils.preCheckCast(this.h.newInstance(new Object[0]), DisplayList.class, "com.byted.broadcast.lite");
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.lynx.tasm.e.a.a
    public boolean d() {
        try {
            if (i == null) {
                Method declaredMethod = DisplayList.class.getDeclaredMethod("isValid", new Class[0]);
                i = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return ((Boolean) ZeusTransformUtils.preCheckCast(i.invoke(this.f5g, new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.lynx.tasm.e.a.a
    public void a(int i2, int i3, int i4, int i5) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.f2d = i5;
    }

    @Override // com.lynx.tasm.e.a.a
    public Canvas a(int i2, int i3) {
        this.f3e = i2;
        this.f4f = i3;
        try {
            if (j == null) {
                Method declaredMethod = DisplayList.class.getDeclaredMethod("start", new Class[0]);
                j = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Canvas canvas = (Canvas) ZeusTransformUtils.preCheckCast(j.invoke(this.f5g, new Object[0]), Canvas.class, "com.byted.broadcast.lite");
            a(i2, i3, canvas);
            try {
                if (k == null) {
                    Method declaredMethod2 = Canvas.class.getDeclaredMethod("onPreDraw", Rect.class);
                    k = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                k.invoke(canvas, null);
                return canvas;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2, int i3, Canvas canvas) {
        try {
            if (m == null) {
                Method declaredMethod = Canvas.class.getDeclaredMethod("setViewport", Integer.TYPE, Integer.TYPE);
                m = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            m.invoke(canvas, Integer.valueOf(i2), Integer.valueOf(i3));
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.lynx.tasm.e.a.a
    public void a(Canvas canvas) {
        a(canvas, this.f5g);
    }

    public void a(Canvas canvas, Object obj) {
        try {
            if (n == null) {
                Method declaredMethod = Canvas.class.getDeclaredMethod("drawDisplayList", DisplayList.class, Integer.TYPE, Integer.TYPE, Rect.class);
                n = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            n.invoke(canvas, obj, Integer.valueOf(this.f3e), Integer.valueOf(this.f4f), null);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.lynx.tasm.e.a.a
    public void b(Canvas canvas) {
        try {
            if (l == null) {
                Method declaredMethod = Canvas.class.getDeclaredMethod("onPostDraw", new Class[0]);
                l = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            l.invoke(canvas, new Object[0]);
            try {
                if (o == null) {
                    Method declaredMethod2 = DisplayList.class.getDeclaredMethod("end", new Class[0]);
                    o = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                o.invoke(this.f5g, new Object[0]);
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }
}
