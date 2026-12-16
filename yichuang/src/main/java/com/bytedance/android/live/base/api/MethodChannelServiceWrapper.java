package com.bytedance.android.live.base.api;

import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface MethodChannelServiceWrapper extends IService {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.MethodChannelService";

    String identity();

    Object invokeMethod(String str, Map<String, String> map);
}
