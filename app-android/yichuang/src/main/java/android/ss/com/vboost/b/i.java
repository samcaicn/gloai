package android.ss.com.vboost.b;

import android.content.Context;
import android.os.Build;
import androidx.core.internal.view.SupportMenu;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: QcomPerfInterface.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class i implements c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f74a = "i";

    /* renamed from: b, reason: collision with root package name */
    private static h f75b = null;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f76c = false;
    private static int[] i;
    private static int[] j;
    private static int[] d = {1077936128, 1, 1086324736, 1, 1082130432, 4095, 1082130688, 4095, 1082130944, 4095, 1098907648, 255, 1119944704, 1, 1124073472, 255, 1128267776, SupportMenu.USER_MASK, 1115799552, 2000, 1115734016, 1000};
    private static int[] e = {1077936128, 1, 1086324736, 1, 1082130432, 4095, 1082130688, 4095, 1098907648, 255, 1119944704, 1, 1124073472, 255, 1128267776, SupportMenu.USER_MASK, 1115799552, 2000, 1115734016, 1000};
    private static int[] f = {1077936128, 1, 1086324736, 1, 1082130432, 4095, 1082130688, 4095, 1098907648, 255, 1119944704, 1, 1124073472, 255, 1128267776, SupportMenu.USER_MASK, 1115799552, 1, 1115734016, 1000};
    private static int[] g = {1077936128, 1, 1086324736, 1, 1082130432, 4095, 1082130688, 4095, 1098907648, 255, 1119944704, 1};
    private static int[] h = {1077936128, 1, 1086324736, 1, 1090519040, 4, 1090519296, 4, 1082130432, 4095, 1082130688, 4095, 1098907648, 255};
    private static int[] k = {1077936128, 1, 1115799552, 2000, 1115734016, 1000};
    private static int[] l = {1082146816, 4095};

    static {
        int[] iArr = {1077936128, 1, 1086324736, 1, 1082130432, 4095, 1082130688, 4095, 1098907648, 255, 1119944704, 1};
        i = iArr;
        j = iArr;
    }

    @Override // android.ss.com.vboost.b.c
    public boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (f75b == null) {
            f75b = new h(context2);
        }
        if (f75b.a()) {
            int c2 = e.c();
            if (Build.VERSION.SDK_INT >= 28) {
                android.ss.com.vboost.e.c.a(f74a, "cluster num:" + c2);
                if (c2 == 3) {
                    j = d;
                } else {
                    j = e;
                }
            } else if (Build.VERSION.SDK_INT >= 26) {
                j = f;
            } else if (Build.VERSION.SDK_INT >= 24) {
                j = g;
            } else if (Build.VERSION.SDK_INT >= 23) {
                j = h;
            }
            android.ss.com.vboost.e.c.b(f74a, "QcomPerfInterface init.");
            return true;
        }
        return false;
    }

    @Override // android.ss.com.vboost.b.c
    public void a() {
        if (f75b != null) {
            android.ss.com.vboost.e.c.a(f74a, "try boost");
            f75b.a(30000, j);
            f76c = true;
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void a(long j2) {
        if (f75b != null) {
            android.ss.com.vboost.e.c.a(f74a, "try boost timeout " + j2);
            f75b.a((int) j2, j);
            f76c = true;
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void b(long j2) {
        if (f75b != null) {
            android.ss.com.vboost.e.c.a(f74a, "try boost storage with timeout " + j2);
            f75b.a((int) j2, j);
            f76c = true;
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void c(long j2) {
        if (f75b != null) {
            android.ss.com.vboost.e.c.a(f74a, "try boost gpu with timeout " + j2);
            f75b.a((int) j2, k);
            f76c = true;
        }
    }

    @Override // android.ss.com.vboost.b.c
    public void b() {
        if (f75b != null) {
            android.ss.com.vboost.e.c.a(f74a, "release");
            f75b.b();
        }
    }
}
