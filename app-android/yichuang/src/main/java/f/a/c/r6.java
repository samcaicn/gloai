package f.a.c;

import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class r6 {
    public final Rect a;
    public List<Camera.Area> b;

    /* renamed from: c, reason: collision with root package name */
    public List<Camera.Area> f554c;

    /* renamed from: d, reason: collision with root package name */
    public e6 f555d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f556e;

    /* renamed from: f, reason: collision with root package name */
    public int f557f;
    public int g;
    public int h;

    public r6(int i, int i2, boolean z, int i3) {
        Rect rect = new Rect(0, 0, 0, 0);
        this.a = rect;
        this.g = i;
        this.h = i2;
        this.f556e = z;
        this.f557f = i3;
        Rect b = b(new RectF(0.0f, 0.0f, this.g, this.h));
        if (!rect.equals(b)) {
            rect.set(b);
        }
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        this.f555d = new e6(this.f556e, this.f557f, new RectF(rect.left, rect.top, rect.right, rect.bottom));
    }

    public static Rect b(RectF rectF) {
        Rect rect = new Rect();
        c(rectF, rect);
        return rect;
    }

    public static void c(RectF rectF, Rect rect) {
        rect.left = Math.round(rectF.left);
        rect.top = Math.round(rectF.top);
        rect.right = Math.round(rectF.right);
        rect.bottom = Math.round(rectF.bottom);
    }

    public static int d(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    public final Rect a(int i, int i2, int i3) {
        int i4 = i3 / 2;
        Rect rect = this.a;
        int d2 = d(i - i4, rect.left, rect.right - i3);
        int i5 = i2 - i4;
        Rect rect2 = this.a;
        RectF rectF = new RectF(d2, d(i5, rect2.top, rect2.bottom - i3), d2 + i3, r5 + i3);
        e6 e6Var = this.f555d;
        RectF rectF2 = new RectF();
        e6Var.b.mapRect(rectF2, rectF);
        return b(rectF2);
    }
}
