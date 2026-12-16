package com.bytedance.android.livesdk.feed.q;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.live.core.rxutils.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DislikeTipViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends n {
    private boolean a;
    private int b;
    private Context c;
    private boolean d;

    public b(com.bytedance.android.livesdk.feed.repository.a aVar, long j, Context context) {
        com.bytedance.android.livesdk.feed.repository.a aVar2 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        aVar2.a(j);
        this.a = false;
        this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        b();
    }

    private void b() {
        this.d = com.bytedance.ies.e.a.a(this.c, "ttlive_live_user").a("HAVE_SHOW_DISLIKE_GUIDE", false);
    }

    public void a(RecyclerView recyclerView) {
        if (!this.a || recyclerView == null || this.d || this.b != -1) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (ZeusTransformUtils.instanceOf(layoutManager, StaggeredGridLayoutManager.class)) {
            this.b = ((StaggeredGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, StaggeredGridLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPositions((int[]) null)[0];
        } else if (ZeusTransformUtils.instanceOf(layoutManager, GridLayoutManager.class)) {
            this.b = ((GridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, GridLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(androidx.recyclerview.widget.RecyclerView r6) {
        /*
            r5 = this;
            boolean r0 = r5.a
            r1 = 0
            if (r0 == 0) goto L6d
            if (r6 == 0) goto L6d
            boolean r0 = r5.d
            if (r0 == 0) goto Lc
            goto L6d
        Lc:
            int r0 = r5.b
            r2 = -1
            if (r0 == r2) goto L6d
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r6.getLayoutManager()
            java.lang.Class<androidx.recyclerview.widget.StaggeredGridLayoutManager> r0 = androidx.recyclerview.widget.StaggeredGridLayoutManager.class
            boolean r0 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r6, r0)
            java.lang.String r3 = "com.byted.broadcast.lite"
            r4 = 1
            if (r0 == 0) goto L33
            java.lang.Class<androidx.recyclerview.widget.StaggeredGridLayoutManager> r0 = androidx.recyclerview.widget.StaggeredGridLayoutManager.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r3)
            androidx.recyclerview.widget.StaggeredGridLayoutManager r6 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r6
            r0 = 0
            int[] r6 = r6.findLastVisibleItemPositions(r0)
            int r0 = r6.length
            if (r0 <= r4) goto L48
            r6 = r6[r4]
            goto L49
        L33:
            java.lang.Class<androidx.recyclerview.widget.GridLayoutManager> r0 = androidx.recyclerview.widget.GridLayoutManager.class
            boolean r0 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r6, r0)
            if (r0 == 0) goto L48
            java.lang.Class<androidx.recyclerview.widget.GridLayoutManager> r0 = androidx.recyclerview.widget.GridLayoutManager.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r3)
            androidx.recyclerview.widget.GridLayoutManager r6 = (androidx.recyclerview.widget.GridLayoutManager) r6
            int r6 = r6.findLastVisibleItemPosition()
            goto L49
        L48:
            r6 = -1
        L49:
            if (r6 < 0) goto L6d
            int r0 = r5.b
            int r6 = r6 - r0
            r0 = 10
            if (r6 <= r0) goto L6d
            r5.b = r2
            android.content.Context r6 = r5.c
            java.lang.String r0 = "ttlive_live_user"
            com.bytedance.ies.e.a r6 = com.bytedance.ies.e.a.a(r6, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            java.lang.String r1 = "HAVE_SHOW_DISLIKE_GUIDE"
            com.bytedance.ies.e.a r6 = r6.a(r1, r0)
            r6.c()
            r5.d = r4
            return r4
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.q.b.b(androidx.recyclerview.widget.RecyclerView):boolean");
    }

    public void a() {
        this.b = -1;
    }
}
