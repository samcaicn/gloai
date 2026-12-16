package WV;

import android.os.SystemClock;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1624oj extends AbstractComponentCallbacksC1117gp {
    public long X;

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void B() {
        String str;
        if (this instanceof C0537Us) {
            str = "HomeFragment";
        } else if (this instanceof C0092Do) {
            str = "FlagsFragment";
        } else if (this instanceof C0656Zh) {
            str = "CrashesListFragment";
        } else if (this instanceof C1301jg) {
            str = "ComponentsListFragment";
        } else if (this instanceof C1665pM) {
            str = "SafeModeFragment";
        } else if (this instanceof FE) {
            str = "NetLogsFragment";
        } else {
            str = "Unknown";
        }
        AbstractC1663pK.g("Android.WebView.DevUi.SessionDuration2.".concat(str), SystemClock.elapsedRealtime() - this.X, 1L, 3600000L, 100);
        this.F = true;
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public void C() {
        this.F = true;
        this.X = SystemClock.elapsedRealtime();
    }

    public void M(HH hh) {
        hh.a.setVisibility(8);
    }
}
