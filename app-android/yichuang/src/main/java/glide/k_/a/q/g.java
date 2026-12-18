package glide.k_.a.q;

import java.io.File;

/* compiled from: TotalSizeLruDiskUsage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g extends e {

    /* renamed from: c, reason: collision with root package name */
    public final long f1419c;

    public g(long j) {
        if (j > 0) {
            this.f1419c = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // glide.k_.a.q.e
    public boolean b(File file, long j, int i) {
        return j <= this.f1419c;
    }
}
