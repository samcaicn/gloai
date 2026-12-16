package org.chromium.content.browser.device_posture;

import J.N;
import WV.AbstractC2007uj;
import WV.C0395Pg;
import WV.C1260j10;
import WV.C1403lG;
import WV.N00;
import WV.P00;
import WV.Q00;
import WV.RW;
import WV.TW;
import WV.UW;
import WV.k10;
import WV.l10;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.layout.DisplayFeature;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DevicePosturePlatformProviderAndroid implements P00 {
    public long a;
    public final WebContentsImpl b;
    public C1260j10 c;
    public boolean d;

    public DevicePosturePlatformProviderAndroid(long j, WebContentsImpl webContentsImpl) {
        this.a = j;
        this.b = webContentsImpl;
        Q00 c = Q00.c(webContentsImpl);
        if (c != null) {
            c.a(this);
        }
    }

    public static DevicePosturePlatformProviderAndroid create(long j, WebContentsImpl webContentsImpl) {
        return new DevicePosturePlatformProviderAndroid(j, webContentsImpl);
    }

    private void destroy() {
        stopListening();
        this.a = 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(WindowAndroid windowAndroid) {
        boolean isUiContext;
        TW tw;
        RW rw;
        if (windowAndroid != null && Build.VERSION.SDK_INT >= 33 && C0395Pg.b.b("DevicePosture") && N00.a) {
            UW uw = C1260j10.e;
            Context context = (Context) windowAndroid.d.get();
            C1260j10 c1260j10 = null;
            RW rw2 = null;
            c1260j10 = null;
            if (context != null) {
                isUiContext = context.isUiContext();
                if (isUiContext) {
                    UW uw2 = C1260j10.e;
                    Iterator it = uw2.b.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        tw = windowAndroid.h;
                        if (hasNext) {
                            if (tw.equals((TW) it.next())) {
                                rw = tw.a(uw2);
                                break;
                            }
                        } else {
                            rw = null;
                            break;
                        }
                    }
                    C1260j10 c1260j102 = (C1260j10) rw;
                    if (c1260j102 == null) {
                        c1260j102 = new C1260j10(windowAndroid);
                        tw.a.getClass();
                        if (tw.c.containsKey(uw2) && !c1260j102.equals(tw.a(uw2))) {
                            uw2.a(tw);
                        }
                        tw.c.put(uw2, new WeakReference(c1260j102));
                        Set set = uw2.b;
                        Iterator it2 = set.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            } else if (tw.equals((TW) it2.next())) {
                                rw2 = tw.a(uw2);
                                break;
                            }
                        }
                        if (rw2 == null) {
                            set.add(tw);
                        }
                    }
                    c1260j10 = c1260j102;
                }
            }
            this.c = c1260j10;
            if (c1260j10 != null) {
                Context context2 = (Context) c1260j10.b.d.get();
                C1403lG c1403lG = c1260j10.c;
                if (c1403lG.c == 0 && context2 != null) {
                    k10.d(l10.a).addWindowLayoutInfoListener(context2, c1260j10.a);
                }
                c1403lG.b(this);
                WindowLayoutInfo windowLayoutInfo = c1260j10.d;
                if (windowLayoutInfo != null) {
                    b(windowLayoutInfo);
                }
            }
        }
    }

    public final void b(WindowLayoutInfo windowLayoutInfo) {
        List displayFeatures;
        int state;
        int type;
        List displayFeatures2;
        if (this.a != 0) {
            displayFeatures = windowLayoutInfo.getDisplayFeatures();
            FoldingFeature foldingFeature = null;
            if (!displayFeatures.isEmpty()) {
                displayFeatures2 = windowLayoutInfo.getDisplayFeatures();
                Iterator it = displayFeatures2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DisplayFeature c = AbstractC2007uj.c(it.next());
                    if (AbstractC2007uj.f(c)) {
                        foldingFeature = AbstractC2007uj.d(c);
                        break;
                    }
                }
            }
            Rect rect = new Rect();
            boolean z = false;
            if (foldingFeature != null) {
                state = foldingFeature.getState();
                if (state == 2) {
                    z = true;
                }
                boolean z2 = z;
                type = foldingFeature.getType();
                if (type == 2 || z2) {
                    rect = foldingFeature.getBounds();
                }
                N.VIIIIJZ(0, rect.left, rect.top, rect.right, rect.bottom, this.a, z2);
                return;
            }
            N.VIIIIJZ(0, rect.left, rect.top, rect.right, rect.bottom, this.a, false);
        }
    }

    @Override // WV.P00
    public final void l(WindowAndroid windowAndroid) {
        boolean z;
        C1260j10 c1260j10 = this.c;
        if (c1260j10 != null) {
            C1403lG c1403lG = c1260j10.c;
            c1403lG.c(this);
            if (c1403lG.c == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                k10.d(l10.a).removeWindowLayoutInfoListener(c1260j10.a);
                c1260j10.d = null;
            }
            this.c = null;
        }
        if (this.d) {
            a(windowAndroid);
        }
    }

    public final void startListening() {
        C0395Pg c0395Pg = C0395Pg.b;
        if (!c0395Pg.b("DevicePosture") && !c0395Pg.b("ViewportSegments")) {
            return;
        }
        this.d = true;
        a(this.b.O());
    }

    public final void stopListening() {
        boolean z = false;
        this.d = false;
        C1260j10 c1260j10 = this.c;
        if (c1260j10 != null) {
            C1403lG c1403lG = c1260j10.c;
            c1403lG.c(this);
            if (c1403lG.c == 0) {
                z = true;
            }
            if (z) {
                k10.d(l10.a).removeWindowLayoutInfoListener(c1260j10.a);
                c1260j10.d = null;
            }
            this.c = null;
        }
    }
}
