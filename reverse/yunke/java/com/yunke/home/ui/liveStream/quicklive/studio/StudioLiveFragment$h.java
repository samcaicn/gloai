package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$h implements p1.l {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;

    public StudioLiveFragment$h(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p6)
    {
        if ((p6 != null) && (!p6.isEmpty())) {
            String v6_4 = ((com.luck.picture.lib.entity.LocalMedia) p6.get(0));
            if (v6_4 != null) {
                String v5_5 = this.a;
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog v0_1 = a3.a.a.a(v5_5.V1());
                if ((v6_4.getWidth() >= ((Number) v0_1.getFirst()).intValue()) && (v6_4.getHeight() >= ((Number) v0_1.getSecond()).intValue())) {
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.H0(v5_5, v6_4.getRealPath());
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog v0_4 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.d0(v5_5);
                    if (v0_4 != null) {
                        String v6_1 = v6_4.getRealPath();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "getRealPath(...)");
                        v0_4.e0(v6_1);
                    }
                    v5_5.E3();
                    return;
                } else {
                    String v1_4 = v5_5.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
                    String v2_7 = v0_1.getFirst();
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog v0_6 = v0_1.getSecond();
                    String v5_2 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(v5_5.V1());
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append("请上传大于");
                    v3_1.append(v2_7);
                    v3_1.append("x");
                    v3_1.append(v0_6);
                    v3_1.append("的图片，否则会导致在【");
                    v3_1.append(v5_2);
                    v3_1.append("】设置失效");
                    com.android.lib.base.utils.l.a.d(v1_4, v3_1.toString());
                }
            }
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}
