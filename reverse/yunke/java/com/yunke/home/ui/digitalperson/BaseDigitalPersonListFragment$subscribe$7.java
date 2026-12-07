package com.yunke.home.ui.digitalperson;
final class BaseDigitalPersonListFragment$subscribe$7 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment this$0;

    public BaseDigitalPersonListFragment$subscribe$7(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        if (!(p4 instanceof com.android.lib.base.data.a)) {
            if (!(p4 instanceof p.b)) {
                if (!(p4 instanceof p.a)) {
                    if ((p4 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    String v4_3 = ((com.yunke.home.model.response.DigitalStreamInfoData) ((p.a) p4).c());
                    com.yunke.home.ui.videobank.play.VideoPlayFragment v0_2 = v4_3.getPull_url();
                    if ((v0_2 != null) && (v0_2.length() != 0)) {
                        com.yunke.home.ui.videobank.play.VideoPlayFragment v0_6 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
                        android.os.Bundle v1_1 = new android.os.Bundle();
                        v1_1.putString("uri", v4_3.getPull_url());
                        v0_6.setArguments(v1_1);
                        v0_6.show(this.this$0.getChildFragmentManager(), "VideoPlayFragment");
                        return;
                    } else {
                        androidx.fragment.app.FragmentManager v3_4 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v3_4, "获取播放地址失败");
                        return;
                    }
                }
            } else {
                this.this$0.dismissLoadingDialog();
                androidx.fragment.app.FragmentManager v3_6 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v3_6, com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p4).a()));
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
