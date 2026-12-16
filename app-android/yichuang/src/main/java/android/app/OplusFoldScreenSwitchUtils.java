package android.app;

import android.content.res.Configuration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusFoldScreenSwitchUtils {
    public static boolean loggingWhenFolding(Configuration configToReport) {
        if (configToReport == null) {
            return false;
        }
        int flag = configToReport.getOplusExtraConfiguration().getFlag();
        if ((flag & 8) == 0) {
            return false;
        }
        return true;
    }
}
