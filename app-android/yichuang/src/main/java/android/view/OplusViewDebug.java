package android.view;

import android.util.Log;
import android.view.ViewTreeObserver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewDebug {
    private static final String LOG_TAG = "View";
    private static boolean sAppCancelDraw = false;
    private static int sAppCancelDrawCount = 0;

    public static boolean firstCancelDrawListener() {
        return sAppCancelDraw;
    }

    public static void dispatchOnPreDraw(boolean cancelDraw, ViewTreeObserver.OnPreDrawListener listener) {
        if (!sAppCancelDraw && cancelDraw) {
            if (sAppCancelDrawCount > 5 && sAppCancelDrawCount % 100 == 0) {
                Log.d(LOG_TAG, "dispatchOnPreDraw cancelDraw listener = " + listener + ",cancelDraw times =" + sAppCancelDrawCount);
            }
            sAppCancelDraw = cancelDraw;
        }
    }

    public static void performTraversals(boolean cancelDraw) {
        if (cancelDraw) {
            sAppCancelDrawCount++;
        } else {
            if (sAppCancelDrawCount > 5) {
                Log.d(LOG_TAG, "cancelDraw times  = " + sAppCancelDrawCount);
            }
            sAppCancelDrawCount = 0;
        }
        sAppCancelDraw = false;
    }
}
