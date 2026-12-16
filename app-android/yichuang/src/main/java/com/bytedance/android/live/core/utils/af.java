package com.bytedance.android.live.core.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: ListUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class af {
    public static boolean a(List<?> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        return list2 == null || list2.size() == 0;
    }
}
