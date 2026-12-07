package com.yunke.home.ui.liveStream.digitalperson;
final class BaseChooseDigitalPersonFragment$subscribeExtra$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment this$0;

    public BaseChooseDigitalPersonFragment$subscribeExtra$1(com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p3)
    {
        if (!(p3 instanceof com.android.lib.base.data.a)) {
            if (!(p3 instanceof p.b)) {
                if (!(p3 instanceof p.a)) {
                    if ((p3 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.android.lib.base.utils.l v3_3 = ((com.yunke.home.model.response.DigitalStreamInfoData) ((p.a) p3).c());
                    int v0_2 = v3_3.getPull_url();
                    if ((v0_2 != 0) && (v0_2.length() != 0)) {
                        int v0_9;
                        v3_3.setSelectScriptTitle(this.this$0.s0());
                        int v0_8 = this.this$0.r0();
                        if (v0_8 == 0) {
                            v0_9 = 0;
                        } else {
                            v0_9 = v0_8.intValue();
                        }
                        v3_3.setScript_id(v0_9);
                        this.this$0.w0(v3_3);
                        return;
                    } else {
                        com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment v2_3 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v2_3, "获取推流地址失败");
                        return;
                    }
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment v2_5 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v2_5, com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p3).a()));
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
