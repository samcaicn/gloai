package WV;

import android.content.Context;
import java.util.HashMap;
import org.chromium.components.embedder_support.contextmenu.ContextMenuParams;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class P7 {
    public final Context a;
    public final N7 b;
    public final ContextMenuParams c;

    public P7(Context context, N7 n7, ContextMenuParams contextMenuParams) {
        this.a = context;
        this.b = n7;
        this.c = contextMenuParams;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [WV.dJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [WV.fJ, java.lang.Object] */
    public final PA a(int i) {
        HashMap a = C1470mJ.a(O7.c);
        C1342kJ c1342kJ = O7.b;
        int i2 = M7.a[i];
        ?? obj = new Object();
        obj.a = i2;
        a.put(c1342kJ, obj);
        C1406lJ c1406lJ = O7.a;
        String string = this.a.getString(M7.b[i]);
        ?? obj2 = new Object();
        obj2.a = string;
        a.put(c1406lJ, obj2);
        return new PA(2, new C1470mJ(a));
    }
}
