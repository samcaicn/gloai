package WV;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.ArrayList;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Us, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C0537Us extends AbstractC1624oj {
    public MainActivity Y;
    public ListView Z;

    @Override // WV.AbstractC1624oj, WV.AbstractComponentCallbacksC1117gp
    public final void C() {
        super.C();
        ArrayList arrayList = new ArrayList();
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        MainActivity mainActivity = this.Y;
        try {
            boolean z = false;
            PackageInfo packageInfo = mainActivity.getPackageManager().getPackageInfo(mainActivity.getPackageName(), 0);
            if (currentWebViewPackage == null || !packageInfo.packageName.equals(currentWebViewPackage.packageName)) {
                z = true;
            }
            if (currentWebViewPackage != null) {
                arrayList.add(new C0485Ss("WebView package", currentWebViewPackage.packageName + " (" + currentWebViewPackage.versionName + "/" + currentWebViewPackage.versionCode + ")"));
            }
            if (z) {
                arrayList.add(new C0485Ss("DevTools package", packageInfo.packageName + " (" + packageInfo.versionName + "/" + packageInfo.versionCode + ")"));
            }
            arrayList.add(new C0485Ss("Device info", Build.MODEL + " - " + Build.FINGERPRINT));
            this.Z.setAdapter((ListAdapter) new C0511Ts(this, arrayList));
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void G(View view) {
        this.Y.setTitle("WebView DevTools");
        ListView listView = (ListView) view.findViewById(WJ.m0);
        this.Z = listView;
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: WV.Rs
            @Override // android.widget.AdapterView.OnItemLongClickListener
            public final boolean onItemLongClick(AdapterView adapterView, View view2, int i, long j) {
                C0537Us c0537Us = C0537Us.this;
                c0537Us.getClass();
                C0485Ss c0485Ss = (C0485Ss) adapterView.getItemAtPosition(i);
                ((ClipboardManager) c0537Us.Y.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(c0485Ss.a, c0485Ss.b));
                C1865sV.b(0, c0537Us.Y, "Copied ".concat(c0485Ss.a)).c();
                return true;
            }
        });
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void t(MainActivity mainActivity) {
        super.t(mainActivity);
        this.Y = mainActivity;
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final View w(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(YJ.D, (ViewGroup) null);
    }
}
