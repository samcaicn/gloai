package com.bytedance.sdk.open.aweme.core;

import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface OpenHostSettingService extends IOpenService {
    List<String> getExposeVids();

    JSONObject getSettingJson(String str);

    boolean setExposeVids(List<String> list);
}
