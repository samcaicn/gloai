package WV;

import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.chromium.android_webview.devui.MainActivity;
import org.chromium.android_webview.services.SafeModeService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C1665pM extends AbstractC1624oj {
    public MainActivity Y;
    public TextView Z;
    public ListView a0;
    public View b0;

    @Override // WV.AbstractC1624oj, WV.AbstractComponentCallbacksC1117gp
    public final void C() {
        String str;
        int i;
        super.C();
        MainActivity mainActivity = this.Y;
        String packageName = mainActivity.getPackageName();
        C1792rM c1792rM = new C1792rM(mainActivity, packageName);
        HashMap hashMap = C1473mM.b;
        AbstractC1409lM.a.getClass();
        boolean b = C1473mM.b(packageName);
        TextView textView = this.Z;
        if (b) {
            str = "Enabled";
        } else {
            str = "Disabled";
        }
        textView.setText(str);
        View view = this.b0;
        if (b) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
        if (b) {
            ServiceConnectionC1729qM serviceConnectionC1729qM = new ServiceConnectionC1729qM(c1792rM, new C1537nM(this));
            Intent intent = new Intent();
            intent.setClassName(packageName, SafeModeService.class.getName());
            if (!BO.a(mainActivity, intent, serviceConnectionC1729qM)) {
                Log.w("cr_WebViewDevTools", "Could not bind to SafeModeService to get SafeMode Activation Time");
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = C1473mM.c(packageName).iterator();
            while (it.hasNext()) {
                arrayList.add(new C1281jM((String) it.next()));
            }
            this.a0.setAdapter((ListAdapter) new C1601oM(this, arrayList));
        }
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void G(View view) {
        this.Y.setTitle("WebView SafeMode");
        this.Z = (TextView) view.findViewById(WJ.S0);
        this.a0 = (ListView) view.findViewById(WJ.R0);
        this.b0 = view.findViewById(WJ.Q0);
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void t(MainActivity mainActivity) {
        super.t(mainActivity);
        this.Y = mainActivity;
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final View w(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(YJ.F, (ViewGroup) null);
    }
}
