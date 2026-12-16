package WV;

import android.util.Log;
import android.view.AttachedSurfaceControl$OnBufferTransformHintChangedListener;
import android.view.Window;
import java.lang.ref.WeakReference;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eH, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AttachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH implements AttachedSurfaceControl$OnBufferTransformHintChangedListener, Window.OnFrameMetricsAvailableListener {
    public final WindowAndroid a;
    public final WeakReference b;
    public boolean c;
    public boolean d;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        r4 = r4.getRootSurfaceControl();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AttachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH(org.chromium.ui.base.WindowAndroid r4) {
        /*
            r3 = this;
            r3.<init>()
            r3.a = r4
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            android.view.Window r4 = r4.c()
            r0.<init>(r4)
            r3.b = r0
            java.lang.Object r4 = r0.get()
            android.view.Window r4 = (android.view.Window) r4
            if (r4 != 0) goto L19
            goto L56
        L19:
            android.view.AttachedSurfaceControl r4 = WV.AbstractC0824cH.a(r4)
            r1 = 1
            if (r4 != 0) goto L3d
            boolean r4 = r3.d
            if (r4 == 0) goto L25
            goto L56
        L25:
            java.lang.Object r4 = r0.get()
            android.view.Window r4 = (android.view.Window) r4
            if (r4 != 0) goto L2e
            goto L56
        L2e:
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.myLooper()
            r0.<init>(r2)
            r4.addOnFrameMetricsAvailableListener(r3, r0)
            r3.d = r1
            return
        L3d:
            boolean r4 = r3.c
            if (r4 == 0) goto L42
            goto L56
        L42:
            java.lang.Object r4 = r0.get()
            android.view.Window r4 = (android.view.Window) r4
            if (r4 != 0) goto L4b
            goto L56
        L4b:
            android.view.AttachedSurfaceControl r4 = WV.AbstractC0824cH.a(r4)
            if (r4 == 0) goto L56
            WV.AbstractC0889dH.b(r4, r3)
            r3.c = r1
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AttachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH.<init>(org.chromium.ui.base.WindowAndroid):void");
    }

    public final void a() {
        Window window;
        if (!this.d || (window = (Window) this.b.get()) == null) {
            return;
        }
        try {
            window.removeOnFrameMetricsAvailableListener(this);
        } catch (IllegalArgumentException e) {
            Log.w("cr_OverlayTransformAH", "Ignoring IllegalArgumentException from removeOnFrameMetricsAvailableListener", e);
        }
        this.d = false;
    }

    public final void onBufferTransformHintChanged(int i) {
        WindowAndroid windowAndroid = this.a;
        long j = windowAndroid.b;
        if (j != 0) {
            J.N.VJO(143, j, windowAndroid);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        r1 = r1.getRootSurfaceControl();
     */
    @Override // android.view.Window.OnFrameMetricsAvailableListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFrameMetricsAvailable(android.view.Window r1, android.view.FrameMetrics r2, int r3) {
        /*
            r0 = this;
            android.view.AttachedSurfaceControl r1 = WV.AbstractC0824cH.a(r1)
            if (r1 == 0) goto L25
            r0.a()
            boolean r1 = r0.c
            if (r1 == 0) goto Le
            goto L25
        Le:
            java.lang.ref.WeakReference r1 = r0.b
            java.lang.Object r1 = r1.get()
            android.view.Window r1 = (android.view.Window) r1
            if (r1 != 0) goto L19
            goto L25
        L19:
            android.view.AttachedSurfaceControl r1 = WV.AbstractC0824cH.a(r1)
            if (r1 == 0) goto L25
            WV.AbstractC0889dH.b(r1, r0)
            r1 = 1
            r0.c = r1
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AttachedSurfaceControlOnBufferTransformHintChangedListenerC0953eH.onFrameMetricsAvailable(android.view.Window, android.view.FrameMetrics, int):void");
    }
}
