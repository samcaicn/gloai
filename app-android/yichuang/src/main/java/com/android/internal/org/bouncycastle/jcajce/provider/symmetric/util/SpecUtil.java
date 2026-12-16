package com.android.internal.org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.AlgorithmParameters;
import java.security.spec.AlgorithmParameterSpec;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
class SpecUtil {
    SpecUtil() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AlgorithmParameterSpec extractSpec(AlgorithmParameters params, Class[] availableSpecs) {
        try {
            return params.getParameterSpec(AlgorithmParameterSpec.class);
        } catch (Exception e) {
            for (int i = 0; i != availableSpecs.length; i++) {
                if (availableSpecs[i] != null) {
                    try {
                        return params.getParameterSpec(availableSpecs[i]);
                    } catch (Exception e2) {
                    }
                }
            }
            return null;
        }
    }
}
