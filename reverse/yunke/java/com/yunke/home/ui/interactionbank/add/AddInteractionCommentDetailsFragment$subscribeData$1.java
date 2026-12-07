package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment this$0;

    public AddInteractionCommentDetailsFragment$subscribeData$1(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p18)
    {
        if (!(p18 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p18, com.android.lib.base.data.a.a)) {
                if (!(p18 instanceof p.a)) {
                    if ((p18 instanceof p.c)) {
                        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment v0_6 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.P(this.this$0);
                        if (v0_6 != null) {
                            v0_6.p();
                        }
                    }
                } else {
                    com.luck.picture.lib.entity.LocalMedia v2_12 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.P(this.this$0);
                    if (v2_12 != null) {
                        v2_12.p();
                    }
                    com.luck.picture.lib.entity.LocalMedia v2_15;
                    com.luck.picture.lib.entity.LocalMedia v2_14 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.M(this.this$0);
                    if (v2_14 == null) {
                        v2_15 = 0;
                    } else {
                        v2_15 = v2_14.getId();
                    }
                    com.luck.picture.lib.entity.LocalMedia v2_19;
                    long v7 = v2_15;
                    com.luck.picture.lib.entity.LocalMedia v2_17 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.O(this.this$0);
                    if (v2_17 == null) {
                        v2_19 = 0;
                    } else {
                        com.luck.picture.lib.entity.LocalMedia v2_18 = v2_17.getGroupId();
                        if (v2_18 == null) {
                        } else {
                            v2_19 = Integer.parseInt(v2_18);
                        }
                    }
                    int v6 = v2_19;
                    int v16 = ((Number) ((kotlin.Pair) ((p.a) p18).c()).getSecond()).intValue();
                    String v14 = ((com.luck.picture.lib.entity.LocalMedia) ((kotlin.Pair) ((p.a) p18).c()).getFirst()).getFileName();
                    String v11 = ((com.luck.picture.lib.entity.LocalMedia) ((kotlin.Pair) ((p.a) p18).c()).getFirst()).getRealPath();
                    long v9 = ((com.luck.picture.lib.entity.LocalMedia) ((kotlin.Pair) ((p.a) p18).c()).getFirst()).getDuration();
                    long v12 = ((com.luck.picture.lib.entity.LocalMedia) ((kotlin.Pair) ((p.a) p18).c()).getFirst()).getSize();
                    java.util.Date v15_1 = new java.util.Date();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v11);
                    com.yunke.home.model.db.table.InteractionMaterialVoiceEntity v4_5 = new com.yunke.home.model.db.table.InteractionMaterialVoiceEntity(0, v6, v7, v9, v11, v12, v14, v15_1, v16);
                    com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.T(this.this$0).add(v4_5);
                    com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.J(this.this$0).add(v4_5);
                    com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.W(this.this$0);
                    return;
                }
            } else {
                com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter v1_2 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.P(this.this$0);
                if (v1_2 != null) {
                    v1_2.p();
                }
                com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter v1_3 = this.this$0;
                int v5_0 = Boolean.FALSE;
                com.luck.picture.lib.entity.LocalMedia v2_5 = new y1.a$a(v1_3.requireContext()).m(1).j(v5_0).n(1).l(v5_0);
                int v5_2 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "requireContext(...)");
                com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.b0(v1_3, v2_5.d(new com.yunke.home.ui.dialog.PushLoadingDialog(v5_2, "正在检查音频")));
                com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment v0_3 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.P(this.this$0);
                if (v0_3 != null) {
                    v0_3.J();
                    return;
                }
            }
            return;
        } else {
            com.luck.picture.lib.entity.LocalMedia v2_8 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.P(this.this$0);
            if (v2_8 != null) {
                v2_8.p();
            }
            com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment v0_5 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "requireContext(...)");
            com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter v1_7 = ((p.b) p18).a().getMessage();
            if (v1_7 == null) {
                v1_7 = "音频文件格式不符合";
            }
            com.android.lib.base.utils.l.a.b(v0_5, v1_7);
            return;
        }
    }
}
