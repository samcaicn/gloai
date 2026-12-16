package WV;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ic, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0210Ic implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ ViewOnKeyListenerC0339Nc a;

    public ViewTreeObserverOnGlobalLayoutListenerC0210Ic(ViewOnKeyListenerC0339Nc viewOnKeyListenerC0339Nc) {
        this.a = viewOnKeyListenerC0339Nc;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewOnKeyListenerC0339Nc viewOnKeyListenerC0339Nc = this.a;
        if (viewOnKeyListenerC0339Nc.f()) {
            ArrayList arrayList = viewOnKeyListenerC0339Nc.h;
            if (arrayList.size() > 0) {
                int i = 0;
                if (!((C0313Mc) arrayList.get(0)).a.u) {
                    View view = viewOnKeyListenerC0339Nc.o;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((C0313Mc) obj).a.a();
                        }
                        return;
                    }
                    viewOnKeyListenerC0339Nc.dismiss();
                }
            }
        }
    }
}
