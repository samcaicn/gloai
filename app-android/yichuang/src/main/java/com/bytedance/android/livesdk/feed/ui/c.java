package com.bytedance.android.livesdk.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FixEmptyItemInStaggeredLayoutScrollListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends RecyclerView.OnScrollListener {
    private int[] a;
    private int[] b;
    private int c;

    public c(int i) {
        this.a = new int[i];
        this.b = new int[i];
        this.c = i;
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        try {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (ZeusTransformUtils.instanceOf(layoutManager, StaggeredGridLayoutManager.class)) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, StaggeredGridLayoutManager.class, "com.byted.broadcast.lite");
                staggeredGridLayoutManager.findFirstVisibleItemPositions(this.a);
                if (this.a[0] < this.c) {
                    staggeredGridLayoutManager.invalidateSpanAssignments();
                }
                staggeredGridLayoutManager.findLastVisibleItemPositions(this.b);
                if (this.b[0] >= staggeredGridLayoutManager.getItemCount() - this.c) {
                    staggeredGridLayoutManager.invalidateSpanAssignments();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
