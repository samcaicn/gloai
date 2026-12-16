package WV;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.Set;
import org.chromium.android_webview.AwSettings;
import org.chromium.content_public.browser.LoadCommittedDetails;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class M9 extends AbstractC1678pZ {
    public WeakReference b;
    public WeakReference c;

    @Override // WV.AbstractC1678pZ
    public final void navigationEntryCommitted(LoadCommittedDetails loadCommittedDetails) {
        Set set;
        AwSettings awSettings;
        boolean ZJO;
        int i;
        int i2;
        if (loadCommittedDetails.a) {
            Context context = (Context) this.b.get();
            WeakReference weakReference = this.c;
            if (context != null && (awSettings = (AwSettings) weakReference.get()) != null) {
                int b = AbstractC2262yi.b(context);
                int a = AbstractC2262yi.a(context);
                synchronized (awSettings.j) {
                    ZJO = J.N.ZJO(7, awSettings.x0, awSettings);
                }
                synchronized (awSettings.j) {
                    i = awSettings.a;
                }
                synchronized (awSettings.j) {
                    i2 = awSettings.c;
                }
                TypedArray obtainStyledAttributes = AbstractC1427le.b(context).getTheme().obtainStyledAttributes(new int[]{R.attr.textColorPrimary});
                int i3 = 0;
                if (obtainStyledAttributes.hasValue(0)) {
                    try {
                        i3 = AbstractC0005Af.b(obtainStyledAttributes.getColor(0, 0)) < 0.5d ? 2 : 1;
                    } catch (UnsupportedOperationException e) {
                        Log.e("cr_DarkModeHelper", "Wrong color format", e);
                    }
                }
                obtainStyledAttributes.recycle();
                AbstractC1663pK.h(i2, 3, "Android.WebView.DarkMode.ForceDarkBehavior");
                AbstractC1663pK.h(i, 3, "Android.WebView.DarkMode.ForceDarkMode");
                AbstractC1663pK.c("Android.WebView.DarkMode.InDarkMode", ZJO);
                int i4 = (!ZJO ? 1 : 0) * 3;
                AbstractC1663pK.h(i4 + a, 6, "Android.WebView.DarkMode.InDarkModeVsLightTheme");
                AbstractC1663pK.h(i4 + b, 6, "Android.WebView.DarkMode.InDarkModeVsNightMode");
                AbstractC1663pK.h(a, 3, "Android.WebView.DarkMode.LightTheme");
                int i5 = i3 * 3;
                AbstractC1663pK.h(i5 + a, 9, "Android.WebView.DarkMode.PrimaryTextLuminanceVsLightTheme");
                AbstractC1663pK.h(i5 + b, 9, "Android.WebView.DarkMode.PrimaryTextLuminanceVsNightMode");
                AbstractC1663pK.h(b, 3, "Android.WebView.DarkMode.NightMode");
                AbstractC1663pK.h((b * 3) + a, 9, "Android.WebView.DarkMode.NightModeVsLightTheme");
            }
            AwSettings awSettings2 = (AwSettings) weakReference.get();
            if (awSettings2 != null) {
                synchronized (awSettings2.j) {
                    set = awSettings2.d;
                }
                AbstractC1663pK.d(set.size(), "Android.WebView.RequestedWithHeader.OnNavigationRequestedWithHeaderAllowListSize");
            }
        }
    }
}
