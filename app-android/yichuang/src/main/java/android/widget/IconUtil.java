package android.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.Slog;
import com.oplus.theme.OplusAppIconInfo;
import com.oplus.theme.OplusConvertIcon;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class IconUtil {
    private static final String TAG = "IconUtil";

    public static void initConvertIcon(Context context) {
        if (context == null) {
            Slog.e(TAG, "initConvertIcon -- context is null!");
            return;
        }
        Resources res = context.getResources();
        int userId = context.getUserId();
        try {
            if (context.getResources().mResourcesExt.getThemeChanged()) {
                context.getResources().mResourcesExt.setIsThemeChanged(false);
                OplusConvertIcon.initConvertIconForUser(res, userId);
                OplusAppIconInfo.parseIconXmlForUser(userId);
            } else {
                if (!OplusConvertIcon.hasInit()) {
                    OplusConvertIcon.initConvertIconForUser(res, userId);
                }
                if (OplusAppIconInfo.getAppsNumbers() <= 0) {
                    OplusAppIconInfo.parseIconXmlForUser(userId);
                }
            }
        } catch (Exception e) {
            Slog.e(TAG, "initConvertIcon error,e=" + e);
        }
    }
}
