package WV;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import org.chromium.android_webview.services.ComponentsProviderPathUtil;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1173hg extends AbstractC1455m4 {
    public final /* synthetic */ Boolean g;
    public final /* synthetic */ C1301jg h;

    public C1173hg(C1301jg c1301jg, Boolean bool) {
        this.g = bool;
        this.h = c1301jg;
    }

    @Override // WV.AbstractC1455m4
    public final Object b() {
        String str;
        File file = new File(ComponentsProviderPathUtil.a());
        ArrayList arrayList = new ArrayList();
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length != 0) {
            Arrays.sort(listFiles);
            for (File file2 : listFiles) {
                String[] list = file2.list();
                if (list != null && list.length != 0) {
                    str = list[0];
                } else {
                    str = "";
                }
                arrayList.add(new C0914dg(file2.getName(), str));
            }
        }
        return arrayList;
    }

    @Override // WV.AbstractC1455m4
    public final void g(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C1301jg c1301jg = this.h;
        c1301jg.Z.clear();
        c1301jg.Z.addAll(arrayList);
        c1301jg.a0.setText("Components (" + arrayList.size() + ")");
        if (this.g.booleanValue() && c1301jg.q() && c1301jg.c0.a() != null && c1301jg.c0.a().getWindowVisibility() != 0) {
            c1301jg.c0.c();
        }
    }
}
