package com.lynx.e.a.h;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.android.material.appbar.AppBarLayout;
import com.lynx.e.a.a.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DesignUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static void a(View view, h hVar, com.lynx.e.a.g.a aVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.e.a.g.a aVar2 = (com.lynx.e.a.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.e.a.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (ZeusTransformUtils.instanceOf(view, CoordinatorLayout.class)) {
                hVar2.a().d(false);
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (ZeusTransformUtils.instanceOf(childAt, AppBarLayout.class)) {
                        ((AppBarLayout) ZeusTransformUtils.preCheckCast(childAt, AppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new AppBarLayout.b(aVar2) { // from class: com.lynx.e.a.h.a.1
                            final /* synthetic */ com.lynx.e.a.g.a a;

                            {
                                this.a = (com.lynx.e.a.g.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.lynx.e.a.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            }

                            @Override // com.google.android.material.appbar.AppBarLayout.a
                            public void a(AppBarLayout appBarLayout, int i) {
                                this.a.a(i >= 0, appBarLayout.getTotalScrollRange() + i <= 0);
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
