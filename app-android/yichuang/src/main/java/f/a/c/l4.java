package f.a.c;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class l4 {
    public long b;

    /* renamed from: c, reason: collision with root package name */
    public List<String> f488c;

    /* renamed from: f, reason: collision with root package name */
    public Thread f491f;

    /* renamed from: d, reason: collision with root package name */
    public AtomicBoolean f489d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public boolean f490e = false;
    public List<Bitmap> a = new ArrayList();

    public l4(List<String> list, long j) {
        this.f488c = list;
        Thread thread = new Thread(new n4(this));
        this.f491f = thread;
        thread.start();
        this.b = j;
    }

    public final int a() {
        List<String> list = this.f488c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void b(boolean z) {
        this.f489d.set(z);
    }

    public final void c() {
        e2.a().b(new m4(this));
    }

    public final void d() {
        Thread thread = this.f491f;
        if (thread != null) {
            try {
                thread.join(4000L);
            } catch (InterruptedException e2) {
                s.d("join decoder ".concat(String.valueOf(e2)));
            }
        }
    }
}
