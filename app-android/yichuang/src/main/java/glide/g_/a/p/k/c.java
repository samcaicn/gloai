package glide.g_.a.p.k;

import androidx.annotation.NonNull;

/* compiled from: StateVerifier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class c {

    /* compiled from: StateVerifier.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b extends c {
        public volatile boolean a;

        public b() {
            super();
        }

        @Override // glide.g_.a.p.k.c
        public void b(boolean z) {
            this.a = z;
        }

        @Override // glide.g_.a.p.k.c
        public void c() {
            if (this.a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    @NonNull
    public static c a() {
        return new b();
    }

    public abstract void b(boolean z);

    public abstract void c();

    public c() {
    }
}
