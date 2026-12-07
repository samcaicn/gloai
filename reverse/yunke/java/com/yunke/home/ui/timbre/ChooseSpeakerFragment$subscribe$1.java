package com.yunke.home.ui.timbre;
final class ChooseSpeakerFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.ChooseSpeakerFragment this$0;

    public ChooseSpeakerFragment$subscribe$1(com.yunke.home.ui.timbre.ChooseSpeakerFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        if (!(p5 instanceof com.android.lib.base.data.a)) {
            if (!(p5 instanceof p.b)) {
                if (!(p5 instanceof p.a)) {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.timbre.ChooseSpeakerFragment.C(this.this$0);
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    boolean v5_3 = ((java.util.List) ((p.a) p5).c());
                    com.yunke.home.ui.timbre.ChooseSpeakerViewModel v0_5 = com.yunke.home.ui.timbre.ChooseSpeakerFragment.B(this.this$0).m();
                    if (v0_5 != null) {
                        if ((!v5_3) || (!v5_3.isEmpty())) {
                            int v1_1 = v5_3.iterator();
                            while (v1_1.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.timbre.l) v1_1.next()).b().getSpeakId(), v0_5.getSpeakId())) {
                                    com.yunke.home.ui.timbre.ChooseSpeakerFragment.A(this.this$0).b(v5_3);
                                    com.yunke.home.ui.timbre.ChooseSpeakerFragment v4_1 = this.this$0;
                                    if (!v5_3.isEmpty()) {
                                        com.yunke.home.ui.timbre.ChooseSpeakerFragment.E(v4_1);
                                        return;
                                    } else {
                                        com.yunke.home.ui.timbre.ChooseSpeakerFragment.C(v4_1);
                                        return;
                                    }
                                }
                            }
                        }
                        com.yunke.home.ui.timbre.ChooseSpeakerFragment.B(this.this$0).v(0);
                    }
                }
            } else {
                this.this$0.dismissLoadingDialog();
                int v1_4 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v1_4, com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p5).a()));
                com.yunke.home.ui.timbre.ChooseSpeakerFragment.C(this.this$0);
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
