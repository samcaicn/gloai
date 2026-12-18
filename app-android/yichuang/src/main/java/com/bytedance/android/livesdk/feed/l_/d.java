package com.bytedance.android.livesdk.feed.l_;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PerformanceMonitorScrollListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends RecyclerView.OnScrollListener {
    private String a;

    public d(String str) {
        this.a = str;
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (i == 0 || e.a(IPerformanceManager.class) == null) {
            return;
        }
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).monitorPerformance(this.a);
    }
}
