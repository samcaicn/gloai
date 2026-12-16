package org.chromium.content_public.browser;

import WV.QS;
import WV.RS;
import android.window.InputTransferToken;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class InputTransferHandler {
    public InputTransferToken a;

    public static int maybeTransferInputToViz(int i, float f) {
        Integer num;
        RS rs = QS.a;
        InputTransferHandler inputTransferHandler = (InputTransferHandler) rs.a.get(Integer.valueOf(i));
        if (inputTransferHandler == null) {
            return 1;
        }
        if (inputTransferHandler.a == null) {
            if (rs.a.size() == 1) {
                num = 3;
            } else {
                num = 10;
            }
            return num.intValue();
        }
        throw null;
    }
}
