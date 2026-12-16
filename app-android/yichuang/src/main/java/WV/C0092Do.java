package WV;

import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.HashMap;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Do, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C0092Do extends AbstractC1624oj {
    public static final String[] e0 = {"Default", "Enabled", "Disabled"};
    public static final String[] f0 = {"Default", "Enabled"};
    public static final C1693po[] g0 = VI.a;
    public boolean Y;
    public boolean Z;
    public HashMap a0 = new HashMap();
    public C0040Bo b0;
    public MainActivity c0;
    public EditText d0;

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void G(View view) {
        this.c0.setTitle("WebView Flags");
        ListView listView = (ListView) view.findViewById(WJ.f0);
        if (AbstractC1688pj.b(this.c0.getPackageName())) {
            this.a0 = AbstractC1688pj.a(this.c0.getPackageName());
        }
        C1693po[] c1693poArr = g0;
        C1693po[] c1693poArr2 = new C1693po[c1693poArr.length];
        int i = 0;
        for (C1693po c1693po : c1693poArr) {
            if (this.a0.containsKey(c1693po.a)) {
                c1693poArr2[i] = c1693po;
                i++;
            }
        }
        for (C1693po c1693po2 : c1693poArr) {
            if (!this.a0.containsKey(c1693po2.a)) {
                c1693poArr2[i] = c1693po2;
                i++;
            }
        }
        C1693po[] c1693poArr3 = new C1693po[c1693poArr.length + 1];
        c1693poArr3[0] = null;
        int i2 = 0;
        while (i2 < c1693poArr.length) {
            int i3 = i2 + 1;
            c1693poArr3[i3] = c1693poArr2[i2];
            i2 = i3;
        }
        C0040Bo c0040Bo = new C0040Bo(this, c1693poArr3);
        this.b0 = c0040Bo;
        listView.setAdapter((ListAdapter) c0040Bo);
        if (this.Z) {
            this.Z = false;
            this.a0.clear();
            this.b0.notifyDataSetChanged();
            N();
        }
        ((Button) view.findViewById(WJ.P0)).setOnClickListener(new View.OnClickListener() { // from class: WV.uo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String[] strArr = C0092Do.e0;
                C0092Do c0092Do = C0092Do.this;
                c0092Do.a0.clear();
                c0092Do.b0.notifyDataSetChanged();
                c0092Do.N();
            }
        });
        EditText editText = (EditText) view.findViewById(WJ.c0);
        this.d0 = editText;
        editText.addTextChangedListener(new C2204xo(this));
        this.d0.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: WV.vo
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                C0092Do c0092Do = C0092Do.this;
                if (!z) {
                    ((InputMethodManager) c0092Do.c0.getSystemService("input_method")).hideSoftInputFromWindow(view2.getWindowToken(), 0);
                } else {
                    String[] strArr = C0092Do.e0;
                    c0092Do.getClass();
                }
            }
        });
    }

    public final void N() {
        ServiceConnectionC0066Co serviceConnectionC0066Co = new ServiceConnectionC0066Co(this);
        Intent intent = new Intent();
        intent.setClassName(this.c0.getPackageName(), "org.chromium.android_webview.services.DeveloperUiService");
        if (!BO.a(this.c0, intent, serviceConnectionC0066Co)) {
            Log.e("cr_WebViewDevTools", "Failed to bind to Developer UI service");
        }
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void t(MainActivity mainActivity) {
        super.t(mainActivity);
        this.c0 = mainActivity;
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final View w(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(YJ.C, (ViewGroup) null);
    }
}
