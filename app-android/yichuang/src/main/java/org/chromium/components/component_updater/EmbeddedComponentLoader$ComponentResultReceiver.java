package org.chromium.components.component_updater;

import J.N;
import WV.AbstractC0721ah;
import WV.ServiceConnectionC1113gl;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import java.util.Map;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class EmbeddedComponentLoader$ComponentResultReceiver extends ResultReceiver {
    public final ComponentLoaderPolicyBridge a;
    public final /* synthetic */ ServiceConnectionC1113gl b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbeddedComponentLoader$ComponentResultReceiver(ServiceConnectionC1113gl serviceConnectionC1113gl, ComponentLoaderPolicyBridge componentLoaderPolicyBridge) {
        super(ThreadUtils.b());
        this.b = serviceConnectionC1113gl;
        this.a = componentLoaderPolicyBridge;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        ServiceConnectionC1113gl serviceConnectionC1113gl = this.b;
        if (!serviceConnectionC1113gl.a.remove(this)) {
            return;
        }
        if (serviceConnectionC1113gl.a.isEmpty()) {
            AbstractC0721ah.a.unbindService(serviceConnectionC1113gl);
        }
        ComponentLoaderPolicyBridge componentLoaderPolicyBridge = this.a;
        if (i != 0) {
            N.VIJ(4, 3, componentLoaderPolicyBridge.a);
            componentLoaderPolicyBridge.a = 0L;
            return;
        }
        Map map = (Map) bundle.getSerializable("RESULT");
        if (map == null) {
            N.VIJ(4, 3, componentLoaderPolicyBridge.a);
            componentLoaderPolicyBridge.a = 0L;
            return;
        }
        componentLoaderPolicyBridge.getClass();
        String[] strArr = new String[map.size()];
        int[] iArr = new int[map.size()];
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            strArr[i2] = (String) entry.getKey();
            iArr[i2] = ((ParcelFileDescriptor) entry.getValue()).detachFd();
            i2++;
        }
        N.VJOO(6, componentLoaderPolicyBridge.a, strArr, iArr);
        componentLoaderPolicyBridge.a = 0L;
    }
}
