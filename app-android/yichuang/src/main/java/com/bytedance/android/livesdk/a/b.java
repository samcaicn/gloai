package com.bytedance.android.livesdk.a;

import androidx.recyclerview.widget.DiffUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: ListDiffCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends DiffUtil.Callback {
    private final List<?> a;
    private final List<?> b;

    public b(List<?> list, List<?> list2) {
        List<?> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<?> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        this.a = list3;
        this.b = list4;
    }

    public int getOldListSize() {
        List<?> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public int getNewListSize() {
        List<?> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public boolean areItemsTheSame(int i, int i2) {
        if (ZeusTransformUtils.instanceOf(this.a.get(i), a.class) && ZeusTransformUtils.instanceOf(this.b.get(i2), a.class)) {
            return ((a) ZeusTransformUtils.preCheckCast(this.a.get(i), a.class, "com.byted.broadcast.lite")).a(this.b.get(i2));
        }
        return this.a.get(i) == this.b.get(i2);
    }

    public boolean areContentsTheSame(int i, int i2) {
        if (ZeusTransformUtils.instanceOf(this.a.get(i), a.class) && ZeusTransformUtils.instanceOf(this.b.get(i2), a.class)) {
            return ((a) ZeusTransformUtils.preCheckCast(this.a.get(i), a.class, "com.byted.broadcast.lite")).b(this.b.get(i2));
        }
        return false;
    }
}
