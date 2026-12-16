package android.text.format;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FormatterWrapper {
    public static final int FLAG_IEC_UNITS = 8;

    public static String formatFileSize(Context context, long sizeBytes, int flags) {
        return Formatter.formatFileSize(context, sizeBytes, flags);
    }
}
