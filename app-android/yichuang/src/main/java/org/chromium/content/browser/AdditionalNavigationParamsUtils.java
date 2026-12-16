package org.chromium.content.browser;

import org.chromium.base.UnguessableToken;
import org.chromium.content_public.browser.AdditionalNavigationParams;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AdditionalNavigationParamsUtils {
    public static AdditionalNavigationParams create(UnguessableToken unguessableToken, int i, UnguessableToken unguessableToken2) {
        return new AdditionalNavigationParams(unguessableToken, i, unguessableToken2);
    }

    public static UnguessableToken getAttributionSrcToken(AdditionalNavigationParams additionalNavigationParams) {
        return additionalNavigationParams.c;
    }

    public static UnguessableToken getInitiatorFrameToken(AdditionalNavigationParams additionalNavigationParams) {
        return additionalNavigationParams.a;
    }

    public static int getInitiatorProcessId(AdditionalNavigationParams additionalNavigationParams) {
        return additionalNavigationParams.b;
    }
}
