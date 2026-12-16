package com.bytedance.common.utility.collection;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CollectionUtils {
    public static <T> boolean isEmpty(Collection<T> collection) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return collection2 == null || collection2.isEmpty();
    }

    public static void clear(Object obj) {
        JavaCalls.callMethod(obj, "clear", new Object[0]);
    }
}
