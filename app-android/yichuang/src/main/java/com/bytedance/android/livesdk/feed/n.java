package com.bytedance.android.livesdk.feed;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: ListDiffImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class n<T> implements k<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.feed.k
    public boolean a(List<T> list, List<T> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        if ((list3 == null && list4 == null) || list3 == list4) {
            return true;
        }
        if (list3 == null || list4 == null || list3.size() != list4.size()) {
            return false;
        }
        for (int i = 0; i < list3.size(); i++) {
            if (!a(list3.get(i), list4.get(i))) {
                return false;
            }
        }
        return true;
    }

    private boolean a(T t, T t2) {
        if (t == null && t2 == null) {
            return true;
        }
        if (t == null || t2 == null) {
            return false;
        }
        return t.equals(t2);
    }
}
