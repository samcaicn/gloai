package f.q.b.j.f;

import android.util.Log;
import l.m.b.f;

/* compiled from: DefaultLogCat.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a implements b {
    @Override // f.q.b.j.f.b
    public void a(String str, String str2) {
        f.f(str, "tag");
        f.f(str2, "msg");
        Log.d(str, str2);
    }

    @Override // f.q.b.j.f.b
    public void b(String str, String str2, Throwable th) {
        f.f(str, "tag");
        Log.e(str, str2, th);
    }

    @Override // f.q.b.j.f.b
    public void c(String str, String str2) {
        f.f(str, "tag");
        f.f(str2, "msg");
        Log.i(str, str2);
    }
}
