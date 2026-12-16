package WV;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.TextView;
import org.chromium.android_webview.devui.MainActivity;
import org.chromium.base.Callback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Zh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C0656Zh extends AbstractC1624oj {
    public C0630Yh Y;
    public MainActivity Z;

    public static void N(View view, String str, String str2) {
        TextView textView = (TextView) view.findViewById(R.id.text1);
        TextView textView2 = (TextView) view.findViewById(R.id.text2);
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
        if (str2 != null) {
            textView2.setVisibility(0);
            textView2.setText(str2);
        } else {
            textView2.setVisibility(8);
        }
    }

    public static void O(int i) {
        AbstractC1663pK.h(i, 6, "Android.WebView.DevUi.CrashList.CollectionState");
    }

    public static void P(int i) {
        AbstractC1663pK.h(i, 8, "Android.WebView.DevUi.CrashList.CrashInteraction");
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final boolean A(MenuItem menuItem) {
        if (menuItem.getItemId() == WJ.H0) {
            MainActivity.j(3);
            C0630Yh c0630Yh = this.Y;
            c0630Yh.getClass();
            new C0604Xh(c0630Yh).c(AbstractC1455m4.e);
            return true;
        }
        return false;
    }

    @Override // WV.AbstractC1624oj, WV.AbstractComponentCallbacksC1117gp
    public final void C() {
        super.C();
        C0630Yh c0630Yh = this.Y;
        c0630Yh.getClass();
        new C0604Xh(c0630Yh).c(AbstractC1455m4.e);
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void G(View view) {
        this.Z.setTitle("WebView Crashes");
        this.Y = new C0630Yh(this, (TextView) view.findViewById(WJ.G));
        ((ExpandableListView) view.findViewById(WJ.F)).setAdapter(this.Y);
    }

    @Override // WV.AbstractC1624oj
    public final void M(final HH hh) {
        boolean z = false;
        if (C0109Ef.d.c("enable-crash-reporter-for-testing")) {
            O(0);
            hh.a.setVisibility(8);
            return;
        }
        if (AbstractC1688pj.b(this.Z.getPackageName())) {
            z = Boolean.TRUE.equals((Boolean) AbstractC1688pj.a(this.Z.getPackageName()).get("enable-crash-reporter-for-testing"));
        }
        if (z) {
            O(1);
            hh.a.setVisibility(8);
        } else {
            C1469mI.a().b(new Callback() { // from class: WV.Rh
                @Override // org.chromium.base.Callback
                /* renamed from: onResult */
                public final void a(Object obj) {
                    C0656Zh c0656Zh = C0656Zh.this;
                    c0656Zh.getClass();
                    boolean equals = Boolean.TRUE.equals((Boolean) obj);
                    HH hh2 = hh;
                    if (equals) {
                        C0656Zh.O(2);
                        hh2.a.setVisibility(8);
                        return;
                    }
                    if (C1469mI.a().a) {
                        hh2.b("Crash collection is disabled. Please turn on 'Usage & diagnostics' from the three-dotted menu in Google settings.");
                        Intent intent = new Intent("com.android.settings.action.EXTRA_SETTINGS");
                        if (AbstractC1276jH.a(0, intent)) {
                            C0656Zh.O(3);
                            hh2.a("Open Settings", new ViewOnClickListenerC0552Vh(3, c0656Zh, intent));
                        } else {
                            C0656Zh.O(4);
                            Log.e("cr_WebViewDevTools", "Cannot find GMS settings activity");
                        }
                    } else {
                        C0656Zh.O(5);
                        hh2.b("Crash collection is not supported at the moment.");
                    }
                    hh2.a.setVisibility(0);
                }
            });
        }
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void t(MainActivity mainActivity) {
        super.t(mainActivity);
        this.Z = mainActivity;
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void u(Bundle bundle) {
        super.u(bundle);
        if (!this.D) {
            this.D = true;
            if (n() && !o()) {
                this.u.e.invalidateOptionsMenu();
            }
        }
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void v(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(ZJ.b, menu);
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final View w(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(YJ.B, (ViewGroup) null);
    }
}
