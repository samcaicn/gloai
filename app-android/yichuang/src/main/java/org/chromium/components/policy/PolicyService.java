package org.chromium.components.policy;

import WV.C1339kG;
import WV.C1403lG;
import WV.Q6;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class PolicyService {
    public final C1403lG a = new C1403lG();

    public PolicyService(long j) {
    }

    public final void onPolicyServiceInitialized() {
        Log.i("cr_PolicyService", "#onPolicyServiceInitialized()");
        C1403lG c1403lG = this.a;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        if (!a.hasNext()) {
            return;
        }
        a.next().getClass();
        throw new ClassCastException();
    }

    public final void onPolicyUpdated(PolicyMap policyMap, PolicyMap policyMap2) {
        C1403lG c1403lG = this.a;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        if (!a.hasNext()) {
            return;
        }
        a.next().getClass();
        throw new ClassCastException();
    }
}
