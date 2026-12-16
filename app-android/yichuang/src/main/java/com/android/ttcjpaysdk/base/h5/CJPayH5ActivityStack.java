package com.android.ttcjpaysdk.base.h5;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayH5ActivityStack {
    private static LinkedList<WeakReference<CJPayH5Activity>> sActivities = new LinkedList<>();

    public static void addActivity(CJPayH5Activity cJPayH5Activity) {
        sActivities.add(new WeakReference<>((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")));
    }

    public static void removeActivity(String str) {
        Iterator<WeakReference<CJPayH5Activity>> it = sActivities.iterator();
        while (it.hasNext()) {
            CJPayH5Activity cJPayH5Activity = (CJPayH5Activity) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(it.next(), WeakReference.class, "com.byted.broadcast.lite")).get(), CJPayH5Activity.class, "com.byted.broadcast.lite");
            if (cJPayH5Activity == null || cJPayH5Activity.isFinishing()) {
                it.remove();
            } else if (cJPayH5Activity.getPageId().equals(str)) {
                cJPayH5Activity.finish();
                it.remove();
            }
        }
    }

    public static void batchRemoveActivity(List<String> list) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            removeActivity((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
        }
    }
}
