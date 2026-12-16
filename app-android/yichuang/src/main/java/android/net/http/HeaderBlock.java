package android.net.http;

import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class HeaderBlock {
    public abstract List<Map.Entry<String, String>> getAsList();

    public abstract Map<String, List<String>> getAsMap();
}
