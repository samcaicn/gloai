package WV;

import android.view.Surface;
import android.view.SurfaceHolder;
import org.chromium.content.browser.androidoverlay.DialogOverlayImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Dj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SurfaceHolderCallback2C0087Dj implements SurfaceHolder.Callback2 {
    public final /* synthetic */ C0113Ej a;

    public SurfaceHolderCallback2C0087Dj(C0113Ej c0113Ej) {
        this.a = c0113Ej;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        DialogOverlayImpl dialogOverlayImpl;
        C0113Ej c0113Ej = this.a;
        if (c0113Ej.b != null && (dialogOverlayImpl = c0113Ej.a) != null) {
            Surface surface = surfaceHolder.getSurface();
            if (dialogOverlayImpl.c != null && dialogOverlayImpl.a != null) {
                int IO = J.N.IO(1, surface);
                dialogOverlayImpl.e = IO;
                U1 u1 = dialogOverlayImpl.a;
                long j = IO;
                u1.getClass();
                P1 p1 = new P1();
                p1.b = j;
                C1381kw c1381kw = u1.a;
                c1381kw.b.R(p1.c(c1381kw.a, new PC(0)));
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        DialogOverlayImpl dialogOverlayImpl;
        C0113Ej c0113Ej = this.a;
        if (c0113Ej.b != null && (dialogOverlayImpl = c0113Ej.a) != null) {
            if (dialogOverlayImpl.c != null) {
                dialogOverlayImpl.c();
                dialogOverlayImpl.b();
            }
            c0113Ej.a = null;
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }
}
