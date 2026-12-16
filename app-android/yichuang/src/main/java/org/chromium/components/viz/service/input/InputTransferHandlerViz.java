package org.chromium.components.viz.service.input;

import WV.AbstractC0721ah;
import android.content.Context;
import android.view.WindowManager;
import android.window.InputTransferToken;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class InputTransferHandlerViz {
    public static boolean transferInput(InputTransferToken inputTransferToken, InputTransferToken inputTransferToken2) {
        boolean transferTouchGesture;
        Context context = AbstractC0721ah.a;
        if (context != null) {
            transferTouchGesture = ((WindowManager) context.getSystemService(WindowManager.class)).transferTouchGesture(inputTransferToken, inputTransferToken2);
            return transferTouchGesture;
        }
        return false;
    }
}
