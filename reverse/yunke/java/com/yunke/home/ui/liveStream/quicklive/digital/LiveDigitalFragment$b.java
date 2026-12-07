package com.yunke.home.ui.liveStream.quicklive.digital;
public final class LiveDigitalFragment$b implements p1.l {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment a;

    public LiveDigitalFragment$b(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p6)
    {
        if ((p6 != null) && (!p6.isEmpty())) {
            String v6_4 = ((com.luck.picture.lib.entity.LocalMedia) p6.get(0));
            if (v6_4 != null) {
                String v5_3 = this.a;
                androidx.appcompat.widget.AppCompatImageView v1_1 = a3.a.a.a(v5_3.R());
                if ((v6_4.getWidth() >= ((Number) v1_1.getFirst()).intValue()) && (v6_4.getHeight() >= ((Number) v1_1.getSecond()).intValue())) {
                    v5_3.s1(v6_4);
                    String v2_3 = com.blankj.utilcode.util.i.g(v6_4);
                    StringBuilder v3_7 = new StringBuilder();
                    v3_7.append("bgCrop=====");
                    v3_7.append(v2_3);
                    com.bumptech.glide.RequestBuilder v0_2 = new Object[0];
                    timber.log.Timber.a.k(v3_7.toString(), v0_2);
                    ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(v5_3).load(v6_4.getRealPath()).error(com.yunke.home.R$drawable.icon_live_spzb)).placeholder(com.yunke.home.R$drawable.icon_live_spzb)).into(((com.yunke.home.databinding.FragmentLiveDigitalBinding) v5_3.getVb()).ivCover);
                    com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.E0(v5_3, v6_4.getRealPath());
                    return;
                } else {
                    com.bumptech.glide.RequestBuilder v0_9 = v5_3.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "requireContext(...)");
                    String v2_6 = v1_1.getFirst();
                    androidx.appcompat.widget.AppCompatImageView v1_9 = v1_1.getSecond();
                    String v5_2 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(v5_3.R());
                    StringBuilder v3_9 = new StringBuilder();
                    v3_9.append("请上传大于");
                    v3_9.append(v2_6);
                    v3_9.append("x");
                    v3_9.append(v1_9);
                    v3_9.append("的图片，否则会导致在【");
                    v3_9.append(v5_2);
                    v3_9.append("】设置失效");
                    com.android.lib.base.utils.l.a.d(v0_9, v3_9.toString());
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
