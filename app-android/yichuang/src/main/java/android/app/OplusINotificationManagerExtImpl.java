package android.app;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusINotificationManagerExtImpl implements INotificationManagerExt {
    private static final String DELIMITER = "|";
    private static final ArrayList<String> USE_APP_ICON_WHITE_LIST = new ArrayList<>(Arrays.asList("com.ss.android.article.news", "com.max.xiaoheihe"));

    public OplusINotificationManagerExtImpl(Object base) {
    }

    public void fixTotalCustom(Notification notification) {
        notification.extras.remove("oplus_total_custom_layout");
        notification.extras.remove("appPackage");
    }

    public String formatReason(String pkg, String reason) {
        if (!TextUtils.isEmpty(reason) && reason.contains(DELIMITER)) {
            return reason;
        }
        return pkg + DELIMITER + reason;
    }

    public boolean isUseAppIcon(String packageName) {
        return USE_APP_ICON_WHITE_LIST.contains(packageName);
    }
}
