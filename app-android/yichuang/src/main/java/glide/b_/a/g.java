package glide.b_.a;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* compiled from: LottieImageAsset.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g {
    public final int a;
    public final int b;

    /* renamed from: c, reason: collision with root package name */
    public final String f651c;

    /* renamed from: d, reason: collision with root package name */
    public final String f652d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    public Bitmap f653e;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public g(int i, int i2, String str, String str2, String str3) {
        this.a = i;
        this.b = i2;
        this.f651c = str;
        this.f652d = str2;
    }

    @Nullable
    public Bitmap a() {
        return this.f653e;
    }

    public String b() {
        return this.f652d;
    }

    public int c() {
        return this.b;
    }

    public String d() {
        return this.f651c;
    }

    public int e() {
        return this.a;
    }

    public void f(@Nullable Bitmap bitmap) {
        this.f653e = bitmap;
    }
}
