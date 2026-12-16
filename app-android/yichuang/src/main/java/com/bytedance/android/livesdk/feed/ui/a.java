package com.bytedance.android.livesdk.feed.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.live.core.utils.an;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FeedItemDecoration2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends RecyclerView.ItemDecoration {
    private static float a = 2.0f;

    public static float a() {
        return a;
    }

    public void a(float f) {
        a = f;
    }

    public static float b() {
        return an.a(2.0f);
    }

    public static float c() {
        return an.a(1.0f);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int a2 = view.getVisibility() == 0 ? (int) a() : 0;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RecyclerView.LayoutParams.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(layoutParams, StaggeredGridLayoutManager.LayoutParams.class) ? ((StaggeredGridLayoutManager.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, StaggeredGridLayoutManager.LayoutParams.class, "com.byted.broadcast.lite")).isFullSpan() : false) {
            a2 = (int) b();
        }
        int c = (int) c();
        rect.set(c, a2, c, 0);
    }
}
