package WV;

import android.view.View;
import android.widget.PopupMenu;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CE implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ EE b;

    public CE(EE ee, int i) {
        this.a = i;
        this.b = ee;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EE ee = this.b;
        PopupMenu popupMenu = new PopupMenu(view.getContext(), view);
        popupMenu.getMenuInflater().inflate(ZJ.c, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new DE(ee, this.a));
        popupMenu.show();
    }
}
