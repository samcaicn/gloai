package WV;

import com.google.protobuf.BaseGeneratedExtensionRegistryLite$Loader;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2070vi extends C0984em {
    public final HashMap d;

    public C2070vi() {
        HashMap hashMap = new HashMap();
        this.d = hashMap;
        hashMap.put(BaseGeneratedExtensionRegistryLite$Loader.class, new BaseGeneratedExtensionRegistryLite$Loader().a());
    }

    @Override // WV.C0984em
    public final AbstractC1696pr a(RC rc, int i) {
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((C0984em) it.next()).a(rc, i);
        }
        return null;
    }
}
