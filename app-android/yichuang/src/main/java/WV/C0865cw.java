package WV;

import android.os.StrictMode;
import java.security.SecureRandom;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0865cw {
    public static final C0865cw c;
    public final UUID a;
    public final AtomicLong b;

    static {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            c = new C0865cw(UUID.randomUUID(), new SecureRandom().nextLong());
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    public C0865cw(UUID uuid, long j) {
        this.a = uuid;
        this.b = new AtomicLong((j ^ 25214903917L) & 281474976710655L);
    }

    public final long a() {
        AtomicLong atomicLong;
        long j;
        long j2;
        do {
            atomicLong = this.b;
            j = atomicLong.get();
            j2 = (((int) (r5 >>> 16)) << 32) + ((int) (r3 >>> 16));
        } while (!atomicLong.compareAndSet(j, (((((j * 25214903917L) + 11) & 281474976710655L) * 25214903917L) + 11) & 281474976710655L));
        return j2;
    }

    public final UUID b() {
        long a = a() & (-61441);
        long a2 = a() >>> 2;
        UUID uuid = this.a;
        return new UUID(a ^ uuid.getMostSignificantBits(), a2 ^ uuid.getLeastSignificantBits());
    }
}
