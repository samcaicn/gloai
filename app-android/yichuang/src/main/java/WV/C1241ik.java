package WV;

import android.graphics.Point;
import android.view.Display;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ik, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1241ik {
    public final Point a;
    public final boolean b;

    public C1241ik(Point point) {
        this.b = true;
        this.a = point;
    }

    public C1241ik(Display.Mode mode, boolean z) {
        if (mode != null) {
            this.b = z;
            this.a = new Point(mode.getPhysicalWidth(), mode.getPhysicalHeight());
            return;
        }
        throw new NullPointerException("Display.Mode == null, can't wrap a null reference");
    }
}
