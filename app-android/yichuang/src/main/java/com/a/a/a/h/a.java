package com.a.a.a.h;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.a.a.a.a.h;
import com.google.android.material.appbar.AppBarLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DesignUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static void a(View view, h hVar, com.a.a.a.g.a aVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        com.a.a.a.g.a aVar2 = (com.a.a.a.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.a.a.a.g.a.class, "com.byted.broadcast.lite");
        try {
            if (ZeusTransformUtils.instanceOf(view, CoordinatorLayout.class)) {
                hVar2.a().d(false);
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite");
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (ZeusTransformUtils.instanceOf(childAt, AppBarLayout.class)) {
                        ((AppBarLayout) ZeusTransformUtils.preCheckCast(childAt, AppBarLayout.class, "com.byted.broadcast.lite")).a(new AppBarLayout.b(aVar2) { // from class: com.a.a.a.h.a.1

                            /* renamed from: a, reason: collision with root package name */
                            final /* synthetic */ com.a.a.a.g.a f493a;

                            {
                                this.f493a = (com.a.a.a.g.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.a.a.a.g.a.class, "com.byted.broadcast.lite");
                            }

                            public void a(AppBarLayout appBarLayout, int i) {
                                this.f493a.a(i >= 0, appBarLayout.getTotalScrollRange() + i <= 0);
                            }
                        });
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
