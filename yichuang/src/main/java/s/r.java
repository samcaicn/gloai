package s;

import java.util.Objects;
import javax.annotation.Nullable;
import o.i0;
import o.j0;

/* compiled from: Response.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class r<T> {
    public final i0 a;

    @Nullable
    public final T b;

    public r(i0 i0Var, @Nullable T t2, @Nullable j0 j0Var) {
        this.a = i0Var;
        this.b = t2;
    }

    public static <T> r<T> c(j0 j0Var, i0 i0Var) {
        Objects.requireNonNull(j0Var, "body == null");
        Objects.requireNonNull(i0Var, "rawResponse == null");
        if (!i0Var.O()) {
            return new r<>(i0Var, null, j0Var);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> r<T> f(@Nullable T t2, i0 i0Var) {
        Objects.requireNonNull(i0Var, "rawResponse == null");
        if (i0Var.O()) {
            return new r<>(i0Var, t2, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    @Nullable
    public T a() {
        return this.b;
    }

    public int b() {
        return this.a.d();
    }

    public boolean d() {
        return this.a.O();
    }

    public String e() {
        return this.a.P();
    }

    public String toString() {
        return this.a.toString();
    }
}
