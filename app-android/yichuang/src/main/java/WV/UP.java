package WV;

import android.content.Context;
import android.os.Handler;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class UP {
    public final C0702aO a;
    public WindowAndroid b;
    public TP c;
    public TextClassifier d;
    public final Handler e;
    public final RP f;
    public final PP g;

    public UP(C0702aO c0702aO, WebContents webContents, PP pp) {
        this.a = c0702aO;
        this.b = webContents.O();
        Q00 c = Q00.c(webContents);
        if (c != null) {
            c.a(new QP(this));
        }
        this.e = new Handler();
        this.f = new RP(this);
        this.g = pp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TextClassifier a() {
        Context context;
        TextClassifier textClassifier = this.d;
        if (textClassifier != null) {
            return textClassifier;
        }
        WindowAndroid windowAndroid = this.b;
        if (windowAndroid == null || (context = (Context) windowAndroid.d.get()) == null) {
            return null;
        }
        return ((TextClassificationManager) context.getSystemService("textclassification")).getTextClassifier();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i, String str, int i2, int i3) {
        TextClassifier textClassifier;
        TextClassifier textClassifier2;
        WindowAndroid windowAndroid = this.b;
        if (windowAndroid == null || ((Context) windowAndroid.d.get()) == null) {
            textClassifier2 = null;
        } else {
            PP pp = this.g;
            if (pp == null) {
                textClassifier = a();
            } else {
                textClassifier = pp.b;
                if (textClassifier == null || textClassifier.isDestroyed()) {
                    textClassifier = a();
                }
            }
            textClassifier2 = textClassifier;
        }
        if (textClassifier2 != null && textClassifier2 != TextClassifier.NO_OP) {
            TP tp = this.c;
            if (tp != null) {
                tp.a(false);
                this.c = null;
            }
            TP tp2 = new TP(this, textClassifier2, i, str, i2, i3, (Context) this.b.d.get());
            this.c = tp2;
            tp2.c(AbstractC1455m4.f);
            return;
        }
        this.e.post(this.f);
    }
}
