package glide.a_.b_;

import glide.a_.c_.e1;
import glide.a_.c_.s;

/* JADX WARN: Classes with same name are omitted:
  /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex
 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d extends c {

    /* renamed from: k, reason: collision with root package name */
    public e1 f75017k;

    /* renamed from: l, reason: collision with root package name */
    public e1 f75018l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f75019m = new Object();

    public d() {
        this.f75017k = null;
        this.f75018l = null;
        this.f75017k = new e1(true);
        this.f75018l = new e1(false);
    }

    public e1 t() {
        return this.f75017k;
    }

    public e1 u() {
        return this.f75018l;
    }

    public void v(float f2) {
        synchronized (this.f75019m) {
            if (f2 < 0.0f || f2 > 100.0f) {
                s.d("blur  range is 0---100; default is 8.0f ");
            } else {
                this.f75017k.u(f2);
                this.f75018l.u(f2);
            }
        }
    }
}
