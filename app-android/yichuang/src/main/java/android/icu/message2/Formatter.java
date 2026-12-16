package android.icu.message2;

import java.util.Map;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public interface Formatter {
    @Deprecated
    FormattedPlaceholder format(Object obj, Map<String, Object> map);

    @Deprecated
    String formatToString(Object obj, Map<String, Object> map);
}
