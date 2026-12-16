package WV;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import java.io.IOException;
import org.chromium.ui.base.SelectFileDialog;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AN extends AbstractC1455m4 {
    public final Boolean g;
    public final WindowAndroid h;
    public final SelectFileDialog i;
    public final /* synthetic */ SelectFileDialog j;

    public AN(SelectFileDialog selectFileDialog, WindowAndroid windowAndroid, SelectFileDialog selectFileDialog2) {
        Boolean bool = Boolean.FALSE;
        this.j = selectFileDialog;
        this.g = bool;
        this.h = windowAndroid;
        this.i = selectFileDialog2;
    }

    @Override // WV.AbstractC1455m4
    public final Object b() {
        try {
            SelectFileDialog.a(this.j, AbstractC0721ah.a);
            synchronized (AbstractC0299Ln.a) {
            }
            return null;
        } catch (IOException e) {
            Log.e("cr_SelectFileDialog", "Cannot retrieve content uri from file", e);
            return null;
        }
    }

    @Override // WV.AbstractC1455m4
    public final void g(Object obj) {
        boolean z;
        Uri uri = (Uri) obj;
        SelectFileDialog selectFileDialog = this.j;
        selectFileDialog.g = uri;
        Boolean bool = this.g;
        Intent intent = null;
        if (uri == null) {
            if (selectFileDialog.e && selectFileDialog.c("image")) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !bool.booleanValue()) {
                selectFileDialog.h(null);
                return;
            } else {
                selectFileDialog.i();
                return;
            }
        }
        if (bool.booleanValue()) {
            if (selectFileDialog.c("video")) {
                boolean hasPermission = selectFileDialog.h.hasPermission("android.permission.CAMERA");
                if (selectFileDialog.j && hasPermission) {
                    intent = new Intent("android.media.action.VIDEO_CAPTURE");
                }
            } else {
                intent = SelectFileDialog.b(selectFileDialog);
            }
            this.h.h(intent, this.i, Integer.valueOf(AbstractC0763bK.i0));
            return;
        }
        selectFileDialog.h(SelectFileDialog.b(selectFileDialog));
    }
}
