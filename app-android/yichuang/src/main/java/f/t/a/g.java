package f.t.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LoggerPrinter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class g implements i {
    public final ThreadLocal<String> a = new ThreadLocal<>();
    public final List<c> b = new ArrayList();

    @Override // f.t.a.i
    public void a(@NonNull String str, @Nullable Object... objArr) {
        j(3, null, str, objArr);
    }

    @Override // f.t.a.i
    public i b(String str) {
        if (str != null) {
            this.a.set(str);
        }
        return this;
    }

    @Override // f.t.a.i
    public void c(@NonNull c cVar) {
        List<c> list = this.b;
        j.a(cVar);
        list.add(cVar);
    }

    @Override // f.t.a.i
    public void d(@NonNull String str, @Nullable Object... objArr) {
        j(4, null, str, objArr);
    }

    @Override // f.t.a.i
    public void e(@Nullable Throwable th, @NonNull String str, @Nullable Object... objArr) {
        j(6, th, str, objArr);
    }

    @Override // f.t.a.i
    public void f(@Nullable Object obj) {
        j(3, null, j.e(obj), new Object[0]);
    }

    @NonNull
    public final String g(@NonNull String str, @Nullable Object... objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(str, objArr);
    }

    @Nullable
    public final String h() {
        String str = this.a.get();
        if (str == null) {
            return null;
        }
        this.a.remove();
        return str;
    }

    public synchronized void i(int i, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
        if (th != null && str2 != null) {
            str2 = str2 + " : " + j.c(th);
        }
        if (th != null && str2 == null) {
            str2 = j.c(th);
        }
        if (j.d(str2)) {
            str2 = "Empty/NULL log message";
        }
        for (c cVar : this.b) {
            if (cVar.b(i, str)) {
                cVar.a(i, str, str2);
            }
        }
    }

    public final synchronized void j(int i, @Nullable Throwable th, @NonNull String str, @Nullable Object... objArr) {
        j.a(str);
        i(i, h(), g(str, objArr), th);
    }
}
