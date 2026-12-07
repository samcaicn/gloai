package com.yunke.home.ui.liveStream.shopcar;
public final class UpdateShopCarIndexDialog extends com.lxj.xpopup.core.CenterPopupView {
    public final boolean A;
    public com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog$a B;
    public final java.util.List C;
    public final String y;
    public final String z;

    public UpdateShopCarIndexDialog(android.content.Context p7, String p8, String p9, boolean p10)
    {
        java.util.List v7_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "disallowText");
        super(p7);
        super.y = p8;
        super.z = p9;
        super.A = p10;
        if (p9.length() <= 0) {
            v7_1 = kotlin.collections.o.j();
        } else {
            v7_1 = kotlin.text.StringsKt__StringsKt.z0(p9, new String[] {"，"}), 0, 0, 6, 0);
        }
        super.C = v7_1;
        return;
    }

    public synthetic UpdateShopCarIndexDialog(android.content.Context p1, String p2, String p3, boolean p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 1;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic void O(android.widget.EditText p0, com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog.R(p0, p1, p2);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog.Q(p0, p1);
        return;
    }

    public static final void Q(com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void R(android.widget.EditText p18, com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog p19, android.view.View p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "this$0");
        StringBuilder v6_13;
        String v0_20 = p18.getText();
        com.android.lib.base.utils.l v4_0 = 0;
        if (v0_20 == null) {
            v6_13 = 0;
        } else {
            String v0_2 = v0_20.toString();
            if (v0_2 == null) {
            } else {
                String v0_17;
                StringBuilder v6_5 = (v0_2.length() - 1);
                if (v6_5 < null) {
                    v0_17 = "";
                } else {
                    while(true) {
                        String v7_6 = (v6_5 - 1);
                        int v8_1 = v0_2.charAt(v6_5);
                        if ((v8_1 != 65292) && (v8_1 != 44)) {
                            if (v8_1 != 32) {
                                break;
                            }
                        }
                        if (v7_6 >= null) {
                            v6_5 = v7_6;
                        } else {
                        }
                    }
                    v0_17 = v0_2.subSequence(0, (v6_5 + 1));
                }
                StringBuilder v6_12 = v0_17.toString();
                if (v6_12 == null) {
                } else {
                    v6_13 = kotlin.text.t.B(v6_12, ",", "，", 0, 4, 0);
                }
            }
        }
        int v8_7;
        if (v6_13 == null) {
            v8_7 = kotlin.collections.o.j();
        } else {
            String v7_11 = kotlin.text.StringsKt__StringsKt.z0(v6_13, new String[] {"，"}), 0, 0, 6, 0);
            if (v7_11 == null) {
            } else {
                v8_7 = new java.util.ArrayList();
                String v7_12 = v7_11.iterator();
                while (v7_12.hasNext()) {
                    java.util.ArrayList v9_2 = v7_12.next();
                    if (((String) v9_2).length() > 0) {
                        v8_7.add(v9_2);
                    }
                }
            }
        }
        int v12_1 = v8_7;
        if (p19.A) {
            if (v6_13 != null) {
                String v0_21 = kotlin.text.StringsKt__StringsKt.z0(v6_13, new String[] {"，"}), 0, 0, 6, 0);
                if (v0_21 != null) {
                    StringBuilder v6_15 = new java.util.ArrayList();
                    String v0_22 = v0_21.iterator();
                    while (v0_22.hasNext()) {
                        String v7_16 = v0_22.next();
                        if (((String) v7_16).length() > 0) {
                            v6_15.add(v7_16);
                        }
                    }
                    if (!v12_1.isEmpty()) {
                        String v0_5 = v12_1.iterator();
                        while (v0_5.hasNext()) {
                            StringBuilder v6_3 = v0_5.next();
                            String v7_3 = kotlin.text.s.l(((String) v6_3));
                            if (v7_3 != null) {
                                String v7_4 = v7_3.intValue();
                                if ((1 <= v7_4) && (v7_4 < 201)) {
                                }
                            }
                            v4_0 = v6_3;
                            break;
                        }
                        if (((String) v4_0) == null) {
                            String v0_7 = new java.util.ArrayList();
                            com.android.lib.base.utils.l v4_2 = v12_1.iterator();
                            while (v4_2.hasNext()) {
                                android.content.Context v5_2 = v4_2.next();
                                if (p19.C.contains(((String) p19))) {
                                    v0_7.add(v5_2);
                                }
                            }
                            if (!v0_7.isEmpty()) {
                                android.content.Context v5_1 = p19.getContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getContext(...)");
                                StringBuilder v6_7 = new StringBuilder();
                                v6_7.append("第");
                                v6_7.append(v0_7);
                                v6_7.append("个已经被选择，请重新输入");
                                com.android.lib.base.utils.l.a.d(v5_1, v6_7.toString());
                                return;
                            }
                        } else {
                            com.android.lib.base.utils.l v4_6 = p19.getContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "getContext(...)");
                            com.android.lib.base.utils.l.a.d(v4_6, "数值范围须1-200之间，请重新输入");
                            return;
                        }
                    }
                    String v0_8 = p19.B;
                    if (v0_8 != null) {
                        v0_8.a(kotlin.collections.CollectionsKt___CollectionsKt.k0(v12_1, "，", 0, 0, 0, 0, 0, 62, 0));
                    }
                    p19.p();
                    return;
                }
            }
            kotlin.collections.o.j();
        } else {
            if (v6_13 != null) {
                String v0_0 = kotlin.text.StringsKt__StringsKt.z0(v6_13, new String[] {"，"}), 0, 0, 6, 0);
                if (v0_0 != null) {
                    StringBuilder v6_1 = new java.util.ArrayList();
                    String v0_1 = v0_0.iterator();
                    while (v0_1.hasNext()) {
                        String v7_8 = v0_1.next();
                        if (((String) v7_8).length() > 0) {
                            v6_1.add(v7_8);
                        }
                    }
                    if (kotlin.collections.CollectionsKt___CollectionsKt.U(v6_1) != null) {
                    }
                }
            }
            kotlin.collections.o.j();
        }
    }

    public void D()
    {
        super.D();
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(com.yunke.home.R$id.ed_name));
        com.lihang.ShadowLayout v1_8 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tvHint));
        v0_2.setText(this.y);
        if (this.z.length() <= 0) {
            v1_8.setText("请输入数字，多个则使用逗号间隔");
        } else {
            com.yunke.home.ui.liveStream.shopcar.y v2_3 = this.z;
            int v3_1 = new StringBuilder();
            v3_1.append("请输入数字，多个则使用逗号间隔，其中第<font color=\'#0375FF\'>");
            v3_1.append(v2_3);
            v3_1.append("</font>已被选择不允许选");
            v1_8.setText(android.text.Html.fromHtml(v3_1.toString(), 0));
        }
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.x(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.y(v0_2, this));
        com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog$b v5_1 = new com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog$b;
        v5_1(v0_2);
        v0_2.addTextChangedListener(v5_1);
        return;
    }

    public final com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog S(com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.B = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_change_show_car;
    }

    public int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
