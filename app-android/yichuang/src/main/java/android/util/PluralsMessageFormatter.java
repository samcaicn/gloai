package android.util;

import android.content.res.Resources;
import android.icu.text.MessageFormat;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class PluralsMessageFormatter {
    public static String format(Resources resources, Map<String, Object> arguments, int messageId) {
        return new MessageFormat(resources.getString(messageId)).format(arguments);
    }
}
