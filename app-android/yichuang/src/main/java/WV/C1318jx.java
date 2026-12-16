package WV;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.ResultAnd;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1318jx implements InterfaceC0711aX, ZC, InterfaceC0096Ds, KO {
    public static final C1318jx a = new Object();

    @Override // WV.InterfaceC0096Ds
    public final CoreImpl B() {
        return null;
    }

    @Override // WV.ZC
    public final void D(ByteBuffer byteBuffer, ArrayList arrayList) {
        throw new MojoException(3);
    }

    @Override // WV.ZC
    public final ResultAnd G() {
        throw new MojoException(3);
    }

    @Override // WV.KO
    public final void N(ByteBuffer byteBuffer) {
        throw new MojoException(3);
    }

    @Override // WV.InterfaceC0096Ds
    public final boolean d() {
        return false;
    }

    @Override // WV.KO
    public final ByteBuffer g(long j) {
        throw new MojoException(3);
    }

    @Override // WV.InterfaceC0096Ds
    public final long p() {
        return 0L;
    }

    @Override // WV.InterfaceC0096Ds
    public final InterfaceC0711aX J() {
        return this;
    }

    @Override // WV.InterfaceC0711aX
    public final KO L() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // WV.InterfaceC0711aX
    public final ZC l() {
        return this;
    }

    @Override // WV.ZC
    public final ZC q() {
        return this;
    }
}
