package com.yunke.home.ui.liveStream.video.local;
final class ChooseLocalVideoTabFragment$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment this$0;

    public ChooseLocalVideoTabFragment$subscribe$3(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p2)
    {
        if (!(p2 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.android.lib.base.data.a.a)) {
                if (!(p2 instanceof p.a)) {
                    if ((p2 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment v1_3 = com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.A(this.this$0);
                    if (v1_3 != null) {
                        v1_3.Z(((kotlin.Pair) ((p.a) p2).c()));
                        return;
                    }
                }
                return;
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            return;
        }
    }
}
