package android.view.viewextract;

import android.app.ActivityThread;
import android.os.Bundle;
import android.os.IBinder;
import com.oplus.viewextract.ViewExtractSDK;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SpecificViewExtractHelper {
    private static final String TAG = "SpecificViewExtractHelper";

    public static void process(OplusViewExtractManager mgr, Bundle bundle, ActivityThread activityThread, IBinder iBinder) {
        int specificType = bundle.getInt(ViewExtractSDK.Request.SPECIFIC_VIEW_TYPE, 0);
        switch (specificType) {
            case 0:
                WebViewExtractHelper.process(mgr, bundle, activityThread, iBinder);
                return;
            case 1:
                RecyclerViewExtractHelper.process(mgr, bundle, activityThread, iBinder);
                return;
            default:
                Bundle resultBundle = new Bundle();
                resultBundle.putBoolean("result", false);
                resultBundle.putString("error", "invalid use of specific_type, please check it.");
                bundle.putBundle("result", resultBundle);
                mgr.reportViewExtractResult(bundle);
                return;
        }
    }
}
