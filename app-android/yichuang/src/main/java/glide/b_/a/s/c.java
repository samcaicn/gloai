package glide.b_.a.s;

import androidx.annotation.RestrictTo;
import glide.b_.a.s.j.j;
import java.util.List;

/* compiled from: FontCharacter.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {
    public final List<j> a;
    public final char b;

    /* renamed from: c, reason: collision with root package name */
    public final double f725c;

    /* renamed from: d, reason: collision with root package name */
    public final String f726d;

    /* renamed from: e, reason: collision with root package name */
    public final String f727e;

    public c(List<j> list, char c2, double d2, double d3, String str, String str2) {
        this.a = list;
        this.b = c2;
        this.f725c = d3;
        this.f726d = str;
        this.f727e = str2;
    }

    public static int c(char c2, String str, String str2) {
        return ((((0 + c2) * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<j> a() {
        return this.a;
    }

    public double b() {
        return this.f725c;
    }

    public int hashCode() {
        return c(this.b, this.f727e, this.f726d);
    }
}
