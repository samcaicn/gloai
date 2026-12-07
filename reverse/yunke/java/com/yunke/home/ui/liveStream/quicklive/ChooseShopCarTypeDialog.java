package com.yunke.home.ui.liveStream.quicklive;
public final class ChooseShopCarTypeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public android.widget.CheckedTextView A;
    public int B;
    public boolean C;
    public boolean D;
    public com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog$a w;
    public int x;
    public android.widget.CheckedTextView y;
    public android.widget.CheckedTextView z;

    public ChooseShopCarTypeDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog.Z(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog.W(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog.X(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog.Y(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog.V(p0, p1);
        return;
    }

    public static final synthetic void S(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p0, int p1)
    {
        p0.T(p1);
        return;
    }

    private final void T(int p8)
    {
        this.x = p8;
        android.widget.CheckedTextView v5 = 0;
        if (p8 == null) {
            android.widget.CheckedTextView v8_1 = this.y;
            if (v8_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvGoods");
                v8_1 = 0;
            }
            v8_1.setChecked(1);
            android.widget.CheckedTextView v8_2 = this.z;
            if (v8_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvService");
                v8_2 = 0;
            }
            v8_2.setChecked(0);
            android.widget.CheckedTextView v7_1 = this.A;
            if (v7_1 != null) {
                v5 = v7_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvGroup");
            }
            v5.setChecked(0);
            return;
        } else {
            if (p8 == 1) {
                android.widget.CheckedTextView v8_3 = this.A;
                if (v8_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvGroup");
                    v8_3 = 0;
                }
                v8_3.setChecked(1);
                android.widget.CheckedTextView v8_4 = this.y;
                if (v8_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvGoods");
                    v8_4 = 0;
                }
                v8_4.setChecked(0);
                android.widget.CheckedTextView v7_2 = this.z;
                if (v7_2 != null) {
                    v5 = v7_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvService");
                }
                v5.setChecked(0);
                return;
            } else {
                if (p8 == 2) {
                    android.widget.CheckedTextView v8_5 = this.z;
                    if (v8_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvService");
                        v8_5 = 0;
                    }
                    v8_5.setChecked(1);
                    android.widget.CheckedTextView v8_6 = this.y;
                    if (v8_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvGoods");
                        v8_6 = 0;
                    }
                    v8_6.setChecked(0);
                    android.widget.CheckedTextView v7_3 = this.A;
                    if (v7_3 != null) {
                        v5 = v7_3;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvGroup");
                    }
                    v5.setChecked(0);
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public static final void V(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_2 = p0.y;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvGoods");
            v1_2 = 0;
        }
        if (!v1_2.isChecked()) {
            p0.U(0);
            return;
        } else {
            return;
        }
    }

    public static final void W(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_2 = p0.A;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvGroup");
            v1_2 = 0;
        }
        if (!v1_2.isChecked()) {
            p0.U(1);
            return;
        } else {
            return;
        }
    }

    public static final void X(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_2 = p0.z;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvService");
            v1_2 = 0;
        }
        if (!v1_2.isChecked()) {
            p0.U(2);
            return;
        } else {
            return;
        }
    }

    public static final void Y(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v0 = p2.x;
        if ((p2.B != v0) && (p2.D)) {
            p2.C = 1;
        }
        int v3_4 = p2.w;
        if (v3_4 != 0) {
            v3_4.a(v0, p2.C);
        }
        p2.p();
        return;
    }

    public static final void Z(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        int v0_9 = this.findViewById(com.yunke.home.R$id.ctv_type_goods);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "findViewById(...)");
        this.y = ((android.widget.CheckedTextView) v0_9);
        int v0_1 = this.findViewById(com.yunke.home.R$id.ctv_type_service);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "findViewById(...)");
        this.z = ((android.widget.CheckedTextView) v0_1);
        int v0_4 = this.findViewById(com.yunke.home.R$id.ctv_type_group);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "findViewById(...)");
        this.A = ((android.widget.CheckedTextView) v0_4);
        int v0_6 = this.y;
        com.yunke.home.ui.liveStream.quicklive.r v1_0 = 0;
        if (v0_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvGoods");
            v0_6 = 0;
        }
        v0_6.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.n(this));
        int v0_8 = this.A;
        if (v0_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvGroup");
            v0_8 = 0;
        }
        v0_8.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.o(this));
        int v0_11 = this.z;
        if (v0_11 != 0) {
            v1_0 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvService");
        }
        v1_0.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.p(this));
        ((android.widget.Button) this.findViewById(com.yunke.home.R$id.btn_commit)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.q(this));
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.r(this));
        this.T(this.x);
        return;
    }

    public final boolean U(int p2)
    {
        if ((this.B == p2) || (!this.D)) {
            this.T(p2);
            return 1;
        } else {
            this.c0(p2);
            return 0;
        }
    }

    public final void a0(int p1, boolean p2)
    {
        this.x = p1;
        this.B = p1;
        this.D = p2;
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog b0(com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public final void c0(int p17)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog v2_0;
        android.content.Context v3_0;
        if (p17 == 0) {
            v2_0 = "确定要选择直播电商吗？";
            v3_0 = "选择直播电商，将自动移除当前添加的商品配置弹窗规则";
        } else {
            if (p17 == 1) {
                v2_0 = "确定要选择团购吗？";
                v3_0 = "选择直播团购，将自动移除当前添加的商品配置弹窗规则";
            } else {
                if (p17 == 2) {
                    v2_0 = "确定要选择留存转化吗？";
                    v3_0 = "选择留存转化，将自动移除当前添加的商品配置弹窗规则";
                } else {
                    return;
                }
            }
        }
        String v6 = v2_0;
        String v7 = v3_0;
        y1.a$a v1_2 = new y1.a$a(this.getContext()).n(1).j(Boolean.TRUE);
        android.content.Context v5 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5);
        v1_2.d(new com.yunke.home.ui.dialog.CommonDialog(v5, v6, v7, 0, 0, 0, com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog$showTips$1.INSTANCE, new com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog$showTips$2(this, p17), 0, 56, 0)).J();
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_shopcar_type;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
