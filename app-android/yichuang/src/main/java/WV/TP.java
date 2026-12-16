package WV;

import android.app.RemoteAction;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.util.Log;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TP extends AbstractC1455m4 {
    public final TextClassifier g;
    public final int h;
    public final String i;
    public final int j;
    public final int k;
    public final Context l;
    public final /* synthetic */ UP m;

    public TP(UP up, TextClassifier textClassifier, int i, String str, int i2, int i3, Context context) {
        this.m = up;
        this.g = textClassifier;
        this.h = i;
        this.i = str;
        this.j = i2;
        this.k = i3;
        this.l = context;
    }

    @Override // WV.AbstractC1455m4
    public final Object b() {
        TextSelection textSelection;
        TextSelection suggestSelection;
        TextSelection.Request.Builder includeTextClassification;
        try {
            int i = this.h;
            TextClassifier textClassifier = this.g;
            String str = this.i;
            int i2 = this.j;
            int i3 = this.k;
            TextClassification textClassification = null;
            if (i == 1) {
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 31) {
                    includeTextClassification = new TextSelection.Request.Builder(str, i2, i3).setDefaultLocales(LocaleList.getAdjustedDefault()).setIncludeTextClassification(true);
                    suggestSelection = textClassifier.suggestSelection(includeTextClassification.build());
                } else {
                    suggestSelection = textClassifier.suggestSelection(str, i2, i3, LocaleList.getAdjustedDefault());
                }
                int max = Math.max(0, suggestSelection.getSelectionStartIndex());
                int min = Math.min(str.length(), suggestSelection.getSelectionEndIndex());
                if (this.c.get()) {
                    return new Object();
                }
                if (i4 >= 31) {
                    textClassification = suggestSelection.getTextClassification();
                }
                textSelection = suggestSelection;
                i2 = max;
                i3 = min;
            } else {
                textSelection = null;
            }
            if (textClassification == null) {
                textClassification = textClassifier.classifyText(str, i2, i3, LocaleList.getAdjustedDefault());
            }
            return i(i2, i3, textClassification, textSelection);
        } catch (IllegalStateException e) {
            Log.e("cr_SmartSelProvider", "Failed to use text classifier for smart selection", e);
            return new Object();
        }
    }

    @Override // WV.AbstractC1455m4
    public final void g(Object obj) {
        this.m.a.a((PN) obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.PN] */
    public final PN i(int i, int i2, TextClassification textClassification, TextSelection textSelection) {
        ArrayList arrayList;
        ?? obj = new Object();
        this.i.getClass();
        obj.a = i - this.j;
        obj.b = i2 - this.k;
        obj.c = textClassification.getLabel();
        obj.d = textClassification.getIcon();
        obj.e = textClassification.getIntent();
        obj.f = textClassification.getOnClickListener();
        obj.h = textSelection;
        obj.g = textClassification;
        Context context = this.l;
        if (context != null) {
            arrayList = new ArrayList();
            Iterator<RemoteAction> it = textClassification.getActions().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getIcon().loadDrawable(context));
            }
        } else {
            arrayList = null;
        }
        obj.i = arrayList;
        return obj;
    }
}
