package WV;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupMenu;
import androidx.core.content.FileProvider;
import java.io.File;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DE implements PopupMenu.OnMenuItemClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ EE b;

    public DE(EE ee, int i) {
        this.a = i;
        this.b = ee;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        EE ee = this.b;
        File file = (File) ee.a.get(this.a);
        if (itemId == WJ.A0) {
            FE.N(file);
            return true;
        }
        if (itemId == WJ.B0) {
            FE fe = ee.b;
            try {
                MainActivity mainActivity = fe.Y;
                Uri d = FileProvider.d(mainActivity, mainActivity.getPackageName() + ".net_logs_provider", file);
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("application/json");
                intent.putExtra("android.intent.extra.STREAM", d);
                intent.addFlags(1);
                Intent createChooser = Intent.createChooser(intent, "Share JSON File");
                C1374kp c1374kp = fe.u;
                if (c1374kp != null) {
                    c1374kp.b.startActivity(createChooser, null);
                    return true;
                }
                throw new IllegalStateException("Fragment " + fe + " not attached to Activity");
            } catch (Exception e) {
                C1865sV.b(1, fe.Y, "Error sharing net log file").c();
                Log.e("cr_WebViewDevTools", "Error sharing net log file:", e);
                return true;
            }
        }
        return false;
    }
}
