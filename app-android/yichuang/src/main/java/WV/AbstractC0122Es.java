package WV;

import android.util.Log;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Es, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0122Es implements InterfaceC0096Ds {
    public long a;
    public final CoreImpl b;

    public AbstractC0122Es(CoreImpl coreImpl, long j) {
        this.b = coreImpl;
        this.a = j;
    }

    @Override // WV.InterfaceC0096Ds
    public final CoreImpl B() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.aX, WV.Es] */
    @Override // WV.InterfaceC0096Ds
    public final InterfaceC0711aX J() {
        return new AbstractC0122Es(this);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j = this.a;
        if (j != 0) {
            this.a = 0L;
            CoreImpl coreImpl = this.b;
            coreImpl.getClass();
            int IJO = J.N.IJO(13, j, coreImpl);
            if (IJO != 0) {
                throw new MojoException(IJO);
            }
        }
    }

    @Override // WV.InterfaceC0096Ds
    public final boolean d() {
        if (this.a != 0) {
            return true;
        }
        return false;
    }

    public final void finalize() {
        if (d()) {
            Log.w("cr_HandleImpl", "Handle was not closed.");
            long j = this.a;
            CoreImpl coreImpl = this.b;
            coreImpl.getClass();
            J.N.IJO(13, j, coreImpl);
        }
        super.finalize();
    }

    @Override // WV.InterfaceC0096Ds
    public final long p() {
        long j = this.a;
        this.a = 0L;
        return j;
    }

    public AbstractC0122Es(AbstractC0122Es abstractC0122Es) {
        this.b = abstractC0122Es.b;
        long j = abstractC0122Es.a;
        abstractC0122Es.a = 0L;
        this.a = j;
    }
}
