package WV;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import org.chromium.android_webview.devui.MainActivity;
import org.chromium.android_webview.services.AwNetLogService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class FE extends AbstractC1624oj {
    public static ArrayList a0 = O();
    public static long b0;
    public static EE c0;
    public MainActivity Y;
    public View Z;

    public static void N(File file) {
        if (file.exists()) {
            long length = file.length();
            if (file.delete()) {
                a0.remove(file);
                c0.remove(file);
                c0.notifyDataSetChanged();
                b0 -= length;
                return;
            }
            AbstractC2269yp.a("Failed to delete file: ", file.getAbsolutePath(), "cr_WebViewDevTools");
        }
    }

    public static ArrayList O() {
        ArrayList arrayList = new ArrayList();
        b0 = 0L;
        File file = AwNetLogService.b;
        file.mkdir();
        for (File file2 : file.listFiles()) {
            arrayList.add(file2);
            b0 = file2.length() + b0;
        }
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < arrayList.size(); i++) {
            Long a = AwNetLogService.a(((File) arrayList.get(i)).getName());
            hashMap.put(a, (File) arrayList.get(i));
            arrayList2.add(a);
        }
        ArrayList arrayList3 = new ArrayList();
        Collections.sort(arrayList2);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            arrayList3.add((File) hashMap.get(arrayList2.get(size)));
        }
        return arrayList3;
    }

    @Override // WV.AbstractC1624oj, WV.AbstractComponentCallbacksC1117gp
    public final void C() {
        super.C();
        ArrayList O = O();
        if (O.size() == a0.size()) {
            return;
        }
        a0 = O;
        c0.notifyDataSetChanged();
        ((TextView) this.Z.findViewById(WJ.C0)).setText("Total Disk Usage: ".concat(String.format(Locale.US, "%.2f MB", Double.valueOf(b0 / 1048576))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$OnClickListener, java.lang.Object] */
    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void G(View view) {
        this.Y.setTitle("WebView Net Logs");
        ((Button) view.findViewById(WJ.M)).setOnClickListener(new Object());
        ((TextView) view.findViewById(WJ.C0)).setText("Total Disk Usage: ".concat(String.format(Locale.US, "%.2f MB", Double.valueOf(b0 / 1048576))));
        ListView listView = (ListView) view.findViewById(WJ.z0);
        EE ee = new EE(this, a0);
        c0 = ee;
        listView.setAdapter((ListAdapter) ee);
        this.Z = view;
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void t(MainActivity mainActivity) {
        super.t(mainActivity);
        this.Y = mainActivity;
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final View w(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(YJ.E, (ViewGroup) null);
    }
}
