package com.bytedance.android.livesdk.widget.recyclerview;

import android.view.View;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ScrollbarHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class q {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(LiveOuterRecyclerView.s sVar, n nVar, View view, View view2, LiveOuterRecyclerView.g gVar, boolean z, boolean z2) {
        int max;
        if (gVar.v() == 0 || sVar.d() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(gVar.d(view), gVar.d(view2));
        int max2 = Math.max(gVar.d(view), gVar.d(view2));
        if (z2) {
            max = Math.max(0, (sVar.d() - max2) - 1);
        } else {
            max = Math.max(0, min);
        }
        if (!z) {
            return max;
        }
        return Math.round((max * (Math.abs(nVar.b(view2) - nVar.a(view)) / (Math.abs(gVar.d(view) - gVar.d(view2)) + 1))) + (nVar.c() - nVar.a(view)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(LiveOuterRecyclerView.s sVar, n nVar, View view, View view2, LiveOuterRecyclerView.g gVar, boolean z) {
        if (gVar.v() == 0 || sVar.d() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(gVar.d(view) - gVar.d(view2)) + 1;
        }
        return Math.min(nVar.f(), nVar.b(view2) - nVar.a(view));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(LiveOuterRecyclerView.s sVar, n nVar, View view, View view2, LiveOuterRecyclerView.g gVar, boolean z) {
        if (gVar.v() == 0 || sVar.d() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return sVar.d();
        }
        return (int) (((nVar.b(view2) - nVar.a(view)) / (Math.abs(gVar.d(view) - gVar.d(view2)) + 1)) * sVar.d());
    }
}
