package com.yunke.home.ui.main.room;
final class ChooseLiveTemplateDialog$loadVideoVIewByIndex$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b $option;
    int label;
    final synthetic com.yunke.home.ui.main.room.ChooseLiveTemplateDialog this$0;

    public ChooseLiveTemplateDialog$loadVideoVIewByIndex$1(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p1, com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$option = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$loadVideoVIewByIndex$1(this.this$0, this.$option, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$loadVideoVIewByIndex$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v5_6 = new IllegalStateException;
            v5_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_6;
        } else {
            kotlin.e.b(p6);
            androidx.cardview.widget.CardView v6_1 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.V(this.this$0);
            androidx.cardview.widget.CardView v0_1 = 0;
            if (v6_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                v6_1 = 0;
            }
            v6_1.setText(this.$option.a());
            androidx.cardview.widget.CardView v6_11 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$loadVideoVIewByIndex$1$a.a[this.$option.b().ordinal()];
            if (v6_11 == 1) {
                androidx.cardview.widget.CardView v6_13 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.R(this.this$0);
                if (v6_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                    v6_13 = 0;
                }
                x.c.r(v6_13);
                androidx.cardview.widget.CardView v6_16 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.R(this.this$0);
                if (v6_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                    v6_16 = 0;
                }
                v6_16.setImageResource(com.yunke.home.R$drawable.img_ditital_desc);
                kotlin.l v5_8 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.T(this.this$0);
                if (v5_8 != null) {
                    v0_1 = v5_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImageCardView");
                }
                x.c.e(v0_1);
            } else {
                if (v6_11 == 2) {
                    androidx.cardview.widget.CardView v6_20 = com.bumptech.glide.Glide.with(this.this$0.getContext()).load(com.yunke.home.data.p.a.a(1));
                    int v1_9 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.S(this.this$0);
                    if (v1_9 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImage");
                        v1_9 = 0;
                    }
                    v6_20.into(v1_9);
                    androidx.cardview.widget.CardView v6_22 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.R(this.this$0);
                    if (v6_22 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                        v6_22 = 0;
                    }
                    x.c.e(v6_22);
                    kotlin.l v5_10 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.T(this.this$0);
                    if (v5_10 != null) {
                        v0_1 = v5_10;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImageCardView");
                    }
                    x.c.r(v0_1);
                } else {
                    if (v6_11 == 3) {
                        androidx.cardview.widget.CardView v6_25 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.R(this.this$0);
                        if (v6_25 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                            v6_25 = 0;
                        }
                        x.c.r(v6_25);
                        androidx.cardview.widget.CardView v6_2 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.R(this.this$0);
                        if (v6_2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                            v6_2 = 0;
                        }
                        v6_2.setImageResource(com.yunke.home.R$drawable.img_live_template_game);
                        kotlin.l v5_2 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.T(this.this$0);
                        if (v5_2 != null) {
                            v0_1 = v5_2;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImageCardView");
                        }
                        x.c.e(v0_1);
                    } else {
                        androidx.cardview.widget.CardView v6_4 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.R(this.this$0);
                        if (v6_4 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                            v6_4 = 0;
                        }
                        x.c.r(v6_4);
                        androidx.cardview.widget.CardView v6_6 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.R(this.this$0);
                        if (v6_6 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                            v6_6 = 0;
                        }
                        v6_6.setImageResource(com.yunke.home.R$drawable.img_ditital_desc);
                        kotlin.l v5_4 = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.T(this.this$0);
                        if (v5_4 != null) {
                            v0_1 = v5_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImageCardView");
                        }
                        x.c.e(v0_1);
                    }
                }
            }
            return kotlin.l.a;
        }
    }
}
