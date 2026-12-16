package WV;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PM {
    public final LinkedHashMap a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final LinkedHashMap d = new LinkedHashMap();
    public final OM e = new OM(this);

    public PM(Map map) {
        this.a = new LinkedHashMap(map);
    }

    public final void a(Object obj, String str) {
        this.a.put(str, obj);
        InterfaceC1210iE interfaceC1210iE = (InterfaceC1210iE) this.c.get(str);
        if (interfaceC1210iE != null) {
            ((C1223iR) interfaceC1210iE).a(obj);
        }
        InterfaceC1210iE interfaceC1210iE2 = (InterfaceC1210iE) this.d.get(str);
        if (interfaceC1210iE2 == null) {
            return;
        }
        ((C1223iR) interfaceC1210iE2).a(obj);
    }
}
