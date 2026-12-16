package q.a.a;

import android.os.Looper;

/* compiled from: MainThreadSupport.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface g {

    /* compiled from: MainThreadSupport.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a implements g {
        public final Looper a;

        public a(Looper looper) {
            this.a = looper;
        }

        @Override // q.a.a.g
        public k a(c cVar) {
            return new e(cVar, this.a, 10);
        }

        @Override // q.a.a.g
        public boolean b() {
            return this.a == Looper.myLooper();
        }
    }

    k a(c cVar);

    boolean b();
}
