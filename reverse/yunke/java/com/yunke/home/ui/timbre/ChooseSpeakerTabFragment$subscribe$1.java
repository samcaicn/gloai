package com.yunke.home.ui.timbre;
final class ChooseSpeakerTabFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.ChooseSpeakerTabFragment this$0;

    public ChooseSpeakerTabFragment$subscribe$1(com.yunke.home.ui.timbre.ChooseSpeakerTabFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p8)
    {
        if (!(p8 instanceof com.android.lib.base.data.a)) {
            if (!(p8 instanceof p.b)) {
                if (!(p8 instanceof p.a)) {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.timbre.ChooseSpeakerTabFragment.C(this.this$0);
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.timbre.ChooseSpeakerAdapter v0_3 = com.yunke.home.ui.timbre.ChooseSpeakerTabFragment.z(this.this$0);
                    java.util.Iterator v1_1 = ((Iterable) ((p.a) p8).c());
                    com.yunke.home.ui.timbre.ChooseSpeakerTabFragment v2_0 = this.this$0;
                    java.util.ArrayList v3_1 = new java.util.ArrayList(kotlin.collections.p.t(v1_1, 10));
                    java.util.Iterator v1_2 = v1_1.iterator();
                    while (v1_2.hasNext()) {
                        com.yunke.home.ui.timbre.ChooseSpeakerSource v6_1;
                        if (!com.yunke.home.ui.timbre.ChooseSpeakerTabFragment.B(v2_0)) {
                            v6_1 = com.yunke.home.ui.timbre.ChooseSpeakerSource.SYSTEM;
                        } else {
                            v6_1 = com.yunke.home.ui.timbre.ChooseSpeakerSource.MINE;
                        }
                        v3_1.add(new com.yunke.home.ui.timbre.l(((com.yunke.api.home.model.SpeakInfo) v1_2.next()), v6_1));
                    }
                    v0_3.b(v3_1);
                    com.yunke.home.ui.timbre.ChooseSpeakerTabFragment v7_1 = this.this$0;
                    if (!((java.util.List) ((p.a) p8).c()).isEmpty()) {
                        com.yunke.home.ui.timbre.ChooseSpeakerTabFragment.D(v7_1);
                        return;
                    } else {
                        com.yunke.home.ui.timbre.ChooseSpeakerTabFragment.C(v7_1);
                        return;
                    }
                }
            } else {
                this.this$0.dismissLoadingDialog();
                java.util.Iterator v1_4 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
                boolean v8_8 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p8).a());
                if (!v8_8) {
                    v8_8 = "";
                }
                com.android.lib.base.utils.l.a.d(v1_4, v8_8);
                com.yunke.home.ui.timbre.ChooseSpeakerTabFragment.C(this.this$0);
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
