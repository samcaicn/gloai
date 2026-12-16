package org.chromium.components.crash;

import J.N;
import WV.AbstractC0344Nh;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CrashKeys {
    public static final String[] c = {"application_status", "installed_modules", "partner_customization_config", "first_run"};
    public final AtomicReferenceArray a = new AtomicReferenceArray(4);
    public boolean b;

    public static CrashKeys getInstance() {
        return AbstractC0344Nh.a;
    }

    public final void flushToNative() {
        int i = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (i < atomicReferenceArray.length()) {
                N.VIOO(1, i, this, (String) atomicReferenceArray.getAndSet(i, null));
                i++;
            } else {
                this.b = true;
                return;
            }
        }
    }

    public final void set(int i, String str) {
        if (this.b) {
            N.VIOO(1, i, this, str);
        } else {
            this.a.set(i, str);
        }
    }
}
