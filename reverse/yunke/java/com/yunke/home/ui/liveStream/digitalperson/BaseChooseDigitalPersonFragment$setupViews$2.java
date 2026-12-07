package com.yunke.home.ui.liveStream.digitalperson;
final class BaseChooseDigitalPersonFragment$setupViews$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment this$0;

    public BaseChooseDigitalPersonFragment$setupViews$2(com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        if (com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment.l0(this.this$0) != 0) {
            if (this.this$0.r0() == null) {
                this.this$0.v0();
                return;
            } else {
                com.android.lib.base.utils.l v2_3;
                com.android.lib.base.utils.l v2_2 = this.this$0.q0();
                if (v2_2 == null) {
                    v2_3 = 0;
                } else {
                    v2_3 = v2_2.intValue();
                }
                if (v2_3 != null) {
                    this.this$0.U().x(v2_3);
                    return;
                } else {
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel v1_5 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v1_5, "房间ID无效，请重新选择直播间");
                    return;
                }
            }
        } else {
            if (this.this$0.o0()) {
                com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment.m0(this.this$0, 1);
                return;
            } else {
                return;
            }
        }
    }
}
