package WV;

import WV.AbstractC1455m4;
import WV.C1173hg;
import WV.C1301jg;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.TextView;
import java.util.ArrayList;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C1301jg extends AbstractC1624oj {
    public static String e0;
    public MainActivity Y;
    public C1237ig Z;
    public TextView a0;
    public C1865sV b0;
    public C1865sV c0;
    public boolean d0;

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final boolean A(MenuItem menuItem) {
        if (menuItem.getItemId() == WJ.L0) {
            MainActivity.j(6);
            Intent intent = new Intent();
            intent.setClassName(this.Y.getPackageName(), e0);
            intent.putExtra("SERVICE_FINISH_CALLBACK", new ResultReceiver() { // from class: org.chromium.android_webview.devui.ComponentsListFragment$2
                {
                    super(null);
                }

                @Override // android.os.ResultReceiver
                public final void onReceiveResult(int i, Bundle bundle) {
                    Boolean bool = Boolean.TRUE;
                    C1301jg c1301jg = C1301jg.this;
                    c1301jg.getClass();
                    new C1173hg(c1301jg, bool).c(AbstractC1455m4.e);
                }
            });
            intent.putExtra("ON_DEMAND_UPDATE_REQUEST", this.d0);
            if (q() && this.b0.a() != null && this.b0.a().getWindowVisibility() != 0) {
                this.b0.c();
            }
            this.Y.startService(intent);
            return true;
        }
        return false;
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void G(View view) {
        this.Y.setTitle("WebView Components");
        this.a0 = (TextView) view.findViewById(WJ.s);
        ListView listView = (ListView) view.findViewById(WJ.r);
        C1237ig c1237ig = new C1237ig(this, new ArrayList());
        this.Z = c1237ig;
        listView.setAdapter((ListAdapter) c1237ig);
        new C1173hg(this, Boolean.FALSE).c(AbstractC1455m4.e);
        this.b0 = C1865sV.b(0, this.Y, "Updating Components...");
        this.c0 = C1865sV.b(0, this.Y, "Components Updated!");
        this.d0 = true;
        ((Switch) view.findViewById(WJ.D0)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: WV.gg
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                C1301jg.this.d0 = z;
            }
        });
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void t(MainActivity mainActivity) {
        super.t(mainActivity);
        this.Y = mainActivity;
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final void u(Bundle bundle) {
        e0 = "org.chromium.android_webview.nonembedded.AwComponentUpdateService";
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
        menuInflater.inflate(ZJ.a, menu);
    }

    @Override // WV.AbstractComponentCallbacksC1117gp
    public final View w(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(YJ.A, (ViewGroup) null);
    }
}
