package com.bytedance.android.live.core.utils;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RecyclerViewUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class am {
    public static void a(RecyclerView recyclerView, int i) {
        if (i < 0) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite")).scrollToPositionWithOffset(i, 0);
        } else if (ZeusTransformUtils.instanceOf(layoutManager, StaggeredGridLayoutManager.class)) {
            ((StaggeredGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, StaggeredGridLayoutManager.class, "com.byted.broadcast.lite")).scrollToPositionWithOffset(i, 0);
        }
    }
}
