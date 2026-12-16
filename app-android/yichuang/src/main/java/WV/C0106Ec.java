package WV;

import android.view.accessibility.CaptioningManager;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ec, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0106Ec extends CaptioningManager.CaptioningChangeListener {
    public static C0106Ec c;
    public final C0158Gc a = new C0158Gc();
    public final CaptioningManager b = (CaptioningManager) AbstractC0721ah.a.getSystemService("captioning");

    public static C0184Hc a(CaptioningManager.CaptionStyle captionStyle) {
        Integer num;
        Integer num2;
        Integer num3;
        if (captionStyle == null) {
            return new C0184Hc(null, null, null, null, null);
        }
        Integer num4 = null;
        if (captionStyle.hasBackgroundColor()) {
            num = Integer.valueOf(captionStyle.backgroundColor);
        } else {
            num = null;
        }
        if (captionStyle.hasEdgeColor()) {
            num2 = Integer.valueOf(captionStyle.edgeColor);
        } else {
            num2 = null;
        }
        if (captionStyle.hasEdgeType()) {
            num3 = Integer.valueOf(captionStyle.edgeType);
        } else {
            num3 = null;
        }
        if (captionStyle.hasForegroundColor()) {
            num4 = Integer.valueOf(captionStyle.foregroundColor);
        }
        captionStyle.hasWindowColor();
        return new C0184Hc(num, num2, num3, num4, captionStyle.getTypeface());
    }

    public final void b() {
        CaptioningManager captioningManager = this.b;
        boolean isEnabled = captioningManager.isEnabled();
        C0158Gc c0158Gc = this.a;
        c0158Gc.a = isEnabled;
        c0158Gc.c();
        c0158Gc.h = new DecimalFormat("#%", new DecimalFormatSymbols(Locale.US)).format(captioningManager.getFontScale());
        c0158Gc.c();
        captioningManager.getLocale();
        c0158Gc.d(a(captioningManager.getUserStyle()));
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onEnabledChanged(boolean z) {
        C0158Gc c0158Gc = this.a;
        c0158Gc.a = z;
        c0158Gc.c();
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onFontScaleChanged(float f) {
        C0158Gc c0158Gc = this.a;
        c0158Gc.getClass();
        c0158Gc.h = new DecimalFormat("#%", new DecimalFormatSymbols(Locale.US)).format(f);
        c0158Gc.c();
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onLocaleChanged(Locale locale) {
        this.a.getClass();
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onUserStyleChanged(CaptioningManager.CaptionStyle captionStyle) {
        this.a.d(a(captionStyle));
    }
}
