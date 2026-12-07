package com.yunke.helper.ui.tiktok;
public final class ChoosePositionDialogFragment extends com.lxj.xpopup.core.BottomPopupView implements com.yunke.helper.ui.materialHome.listener.OnChannelDragListener {
    public static final int J = 8;
    private boolean A;
    private final int B;
    private androidx.recyclerview.widget.RecyclerView C;
    private java.util.List D;
    private String E;
    private com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity F;
    private androidx.appcompat.app.AppCompatActivity G;
    private final java.util.List H;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener I;
    private com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter w;
    private com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment$OnClickListener x;
    private androidx.recyclerview.widget.ItemTouchHelper y;
    private boolean z;

    static ChoosePositionDialogFragment()
    {
        return;
    }

    public ChoosePositionDialogFragment(android.content.Context p37)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "context");
        super(p37);
        super.z = 1;
        super.B = 360;
        super.D = new java.util.ArrayList();
        super.E = "44";
        String v4 = "上海";
        String v6 = "河北";
        String v8 = "辽宁";
        String v10 = "黑龙江";
        String v12 = "浙江";
        String v14 = "福建";
        String v16 = "山东";
        String v18 = "湖北";
        String v20 = "广东";
        String v22 = "四川";
        String v24 = "云南";
        String v26 = "甘肃";
        String v28 = "台湾";
        String v30 = "广西";
        String v32 = "宁夏";
        super.H = kotlin.collections.CollectionsKt.listOf(new String[] {"北京", "澳门"}));
        super.I = new com.yunke.helper.ui.tiktok.b(super);
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment.h0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment.i0(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter X(com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment p0)
    {
        return p0.w;
    }

    public static final synthetic void Y(com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment p0, boolean p1)
    {
        p0.A = p1;
        return;
    }

    private final android.widget.ImageView Z(android.view.ViewGroup p8, android.view.View p9)
    {
        p9.destroyDrawingCache();
        p9.setDrawingCacheEnabled(1);
        android.widget.ImageView v1_1 = new android.widget.ImageView(p9.getContext());
        int v2_0 = android.graphics.Bitmap.createBitmap(p9.getDrawingCache());
        v1_1.setImageBitmap(v2_0);
        p9.setDrawingCacheEnabled(0);
        int v5_0 = new int[2];
        p9.getLocationOnScreen(v5_0);
        int v9_1 = new int[2];
        android.widget.FrameLayout$LayoutParams v4_1 = this.C;
        if (v4_1 != null) {
            v4_1.getLocationOnScreen(v9_1);
        }
        android.widget.FrameLayout$LayoutParams v4_3 = new android.widget.FrameLayout$LayoutParams(v2_0.getWidth(), v2_0.getHeight());
        v4_3.setMargins(v5_0[0], (v5_0[1] - v9_1[1]), 0, 0);
        p8.addView(v1_1, v4_3);
        return v1_1;
    }

    private final java.util.List a0()
    {
        java.util.ArrayList v0_0 = this.H;
        java.util.Iterator v1_2 = new java.util.ArrayList();
        java.util.ArrayList v0_2 = v0_0.iterator();
        while (v0_2.hasNext()) {
            com.yunke.repository.db.table.TokerTiktokLabelModel v2_5 = v0_2.next();
            com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity v3_3 = ((String) v2_5);
            int v4_1 = this.D;
            if ((v4_1 == 0) || (!v4_1.isEmpty())) {
                int v4_2 = v4_1.iterator();
                while (v4_2.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.TokerTiktokLabelModel) v4_2.next()).getName(), v3_3)) {
                    }
                }
            }
            v1_2.add(v2_5);
        }
        java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_2, 10));
        java.util.Iterator v1_1 = v1_2.iterator();
        while (v1_1.hasNext()) {
            v0_1.add(new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(4, this.d0(((String) v1_1.next()))));
        }
        return v0_1;
    }

    private final void b0(int p3)
    {
        com.yunke.helper.citypicker.a.c(this.G).a(1).g(0).h(new com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment$chooseCityBean$1(this, p3)).i();
        return;
    }

    private final android.view.animation.TranslateAnimation e0(float p12, float p13)
    {
        com.yunke.util.LogUtils v0 = com.yunke.util.LogUtils.a;
        String v1_3 = new StringBuilder();
        v1_3.append("targetX");
        v1_3.append(p12);
        v0.c(v1_3.toString());
        String v1_1 = new StringBuilder();
        v1_1.append("targetY");
        v1_1.append(p13);
        v0.c(v1_1.toString());
        android.view.animation.TranslateAnimation v2_2 = new android.view.animation.TranslateAnimation(1, 0, 0, p12, 1, 0, 0, p13);
        v2_2.setDuration(((long) this.B));
        v2_2.setFillAfter(1);
        return v2_2;
    }

    private final void f0()
    {
        this.w = new com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter(this.z);
        androidx.recyclerview.widget.ItemTouchHelper v0_10 = new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3);
        androidx.recyclerview.widget.RecyclerView v1_13 = this.C;
        if (v1_13 != null) {
            v1_13.setLayoutManager(v0_10);
        }
        androidx.recyclerview.widget.RecyclerView v1_1 = this.C;
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v2_0 = 0;
        if (v1_1 != null) {
            int v4_0 = this.w;
            if (v4_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_0 = 0;
            }
            v1_1.setAdapter(v4_0);
        }
        v0_10.setSpanSizeLookup(new com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment$initRv$1(this));
        androidx.recyclerview.widget.ItemTouchHelper v0_2 = this.C;
        if (v0_2 != null) {
            v0_2.addItemDecoration(new com.yunke.helper.utils.SpaceItemDecoration(13, 0));
        }
        androidx.recyclerview.widget.ItemTouchHelper v0_3 = this.w;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v1_7 = new int[7];
        v1_7 = {2131365296, 2131363389, 2131362534, 2131363723, 2131363532, 2131363669, 2131362946};
        v0_3.addChildClickViewIds(v1_7);
        androidx.recyclerview.widget.ItemTouchHelper v0_4 = this.w;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.setOnItemChildClickListener(this.I);
        this.y = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.helper.ui.materialHome.listener.ItemDragHelperCallBack(this));
        androidx.recyclerview.widget.ItemTouchHelper v0_8 = this.w;
        if (v0_8 != null) {
            v2_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2_0.setOnChannelDragListener(this);
        androidx.recyclerview.widget.ItemTouchHelper v0_9 = this.y;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
        androidx.recyclerview.widget.RecyclerView v1_11 = this.C;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_11);
        v0_9.attachToRecyclerView(v1_11);
        return;
    }

    private final void getList()
    {
        java.util.List v0_1 = new java.util.ArrayList();
        v0_1.add(new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(1, this.d0("已选所属地")));
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v1_10 = this.D;
        if ((v1_10 != null) && (!v1_10.isEmpty())) {
            com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v1_2 = this.D.iterator();
            while (v1_2.hasNext()) {
                v0_1.add(new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(3, ((com.yunke.repository.db.table.TokerTiktokLabelModel) v1_2.next())));
            }
        }
        v0_1.add(new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(2, this.d0("所有所属地")));
        v0_1.addAll(this.a0());
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v1_7 = this.w;
        com.yunke.repository.db.table.TokerTiktokLabelModel v2_4 = 0;
        if (v1_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_7 = 0;
        }
        v1_7.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v0_1));
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v1_8 = this.w;
        if (v1_8 != null) {
            v2_4 = v1_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2_4.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v0_1));
        return;
    }

    private static final void h0(com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.k0().t();
        return;
    }

    private static final void i0(com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment p10, com.chad.library.adapter.base.BaseQuickAdapter p11, android.view.View p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "view");
        Integer v4 = 0;
        switch (p12.getId()) {
            case 2131362534:
                if (p10.z) {
                    int v11_17 = p10.w;
                    if (v11_17 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v11_17 = 0;
                    }
                    int v11_21 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v11_17.getData().get(p13)).b();
                    if ((v11_21 == 0) || (v11_21.isSort() != 0)) {
                        int v11_23 = com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil.a;
                        int v12_10 = p10.w;
                        if (v12_10 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v12_10 = 0;
                        }
                        int v5_6;
                        int v12_12 = v11_23.c(v12_10.getData());
                        int v0_7 = (v12_12 - 2);
                        int v5_5 = p10.C;
                        if (v5_5 == 0) {
                            v5_6 = 0;
                        } else {
                            v5_6 = v5_5.getLayoutManager();
                        }
                        Integer v6_7;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_6);
                        int v5_7 = v5_6.findViewByPosition(v0_7);
                        Integer v6_6 = p10.C;
                        if (v6_6 == null) {
                            v6_7 = 0;
                        } else {
                            v6_7 = v6_6.getLayoutManager();
                        }
                        androidx.recyclerview.widget.RecyclerView$LayoutManager v7_3;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_7);
                        Integer v6_8 = v6_7.findViewByPosition(p13);
                        androidx.recyclerview.widget.RecyclerView$LayoutManager v7_2 = p10.C;
                        if (v7_2 == null) {
                            v7_3 = 0;
                        } else {
                            v7_3 = Integer.valueOf(v7_2.indexOfChild(v5_7));
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_3);
                        if ((v7_3.intValue() < 0) || (v0_7 == -1)) {
                            p10.a(p13, v12_12);
                            return;
                        } else {
                            int v0_9;
                            int v0_8 = p10.C;
                            if (v0_8 == 0) {
                                v0_9 = 0;
                            } else {
                                v0_9 = v0_8.getLayoutManager();
                            }
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                            int v0_11 = ((androidx.recyclerview.widget.GridLayoutManager) v0_9).getSpanCount();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_7);
                            int v1_3 = (v5_7.getLeft() + v5_7.getWidth());
                            int v2_6 = v5_7.getTop();
                            int v5_8 = p10.w;
                            if (v5_8 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                v5_8 = 0;
                            }
                            if ((v11_23.e(v5_8.getData()) % v0_11) == 0) {
                                int v11_27 = p10.C;
                                if (v11_27 != 0) {
                                    v4 = v11_27.getLayoutManager();
                                }
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4);
                                int v11_30 = v4.findViewByPosition((v12_12 - 3));
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v11_30);
                                v1_3 = v11_30.getLeft();
                                v2_6 = (v11_30.getTop() + v11_30.getHeight());
                            }
                            p10.a(p13, v12_12);
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_8);
                            p10.m0(v6_8, v1_3, v2_6);
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    p11.removeAt(p13);
                    return;
                }
            case 2131362946:
                p10.b0(p13);
                return;
            case 2131363389:
                if (p10.z) {
                    int v11_1 = p10.w;
                    if (v11_1 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v11_1 = 0;
                    }
                    int v11_5 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v11_1.getData().get(p13)).b();
                    int v12_1 = com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil.a;
                    int v0_1 = p10.w;
                    if (v0_1 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_1 = 0;
                    }
                    int v0_3 = v12_1.c(v0_1.getData());
                    if ((p10.z) && ((v11_5 == 0) || (v11_5.isSort() != 0))) {
                        int v11_8;
                        int v11_7 = p10.C;
                        if (v11_7 == 0) {
                            v11_8 = 0;
                        } else {
                            v11_8 = v11_7.getLayoutManager();
                        }
                        int v5_3;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v11_8);
                        int v11_9 = v11_8.findViewByPosition((v0_3 + 1));
                        int v5_2 = p10.C;
                        if (v5_2 == 0) {
                            v5_3 = 0;
                        } else {
                            v5_3 = v5_2.getLayoutManager();
                        }
                        Integer v6_1;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
                        int v5_4 = v5_3.findViewByPosition(p13);
                        Integer v6_0 = p10.C;
                        if (v6_0 == null) {
                            v6_1 = 0;
                        } else {
                            v6_1 = Integer.valueOf(v6_0.indexOfChild(v11_9));
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
                        if ((v6_1.intValue() < 0) || (v0_3 == -1)) {
                            p10.c(p13, v0_3);
                            return;
                        } else {
                            int v2_1;
                            int v2_0 = p10.C;
                            if (v2_0 == 0) {
                                v2_1 = 0;
                            } else {
                                v2_1 = v2_0.getLayoutManager();
                            }
                            int v2_3;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                            int v1_0 = ((androidx.recyclerview.widget.GridLayoutManager) v2_1).getSpanCount();
                            if (v11_9 == 0) {
                                v2_3 = 0;
                            } else {
                                v2_3 = Integer.valueOf(v11_9.getLeft());
                            }
                            Integer v6_4;
                            if (v11_9 == 0) {
                                v6_4 = 0;
                            } else {
                                v6_4 = Integer.valueOf(v11_9.getTop());
                            }
                            androidx.recyclerview.widget.RecyclerView$LayoutManager v7_0 = com.yunke.util.LogUtils.a;
                            String v8_1 = new StringBuilder();
                            v8_1.append("targetX:");
                            v8_1.append(v2_3);
                            v7_0.c(v8_1.toString());
                            String v8_4 = new StringBuilder();
                            v8_4.append("targetY:");
                            v8_4.append(v6_4);
                            v7_0.c(v8_4.toString());
                            androidx.recyclerview.widget.RecyclerView$LayoutManager v7_1 = p10.w;
                            if (v7_1 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                v7_1 = 0;
                            }
                            if ((v12_1.e(v7_1.getData()) % v1_0) == 1) {
                                if (v6_4 != null) {
                                    int v12_5 = v6_4.intValue();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v11_9);
                                    v4 = Integer.valueOf((v12_5 - v11_9.getHeight()));
                                }
                                v6_4 = v4;
                            }
                            p10.c(p13, v0_3);
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
                            int v11_14 = v2_3.intValue();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_4);
                            p10.m0(v5_4, v11_14, v6_4.intValue());
                            return;
                        }
                    } else {
                        void v10_1 = p10.w;
                        if (v10_1 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v10_1 = 0;
                        }
                        void v10_5 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v10_1.getData().get(p13)).b();
                        if (v10_5 != 0) {
                            v4 = Integer.valueOf(v10_5.isSort());
                        }
                        void v10_8 = new StringBuilder();
                        v10_8.append("-------");
                        v10_8.append(v4);
                        com.yunke.util.LogUtils.a.c(v10_8.toString());
                        return;
                    }
                } else {
                    p11.removeAt(p13);
                    return;
                }
            case 2131363532:
                if (p10.z) {
                } else {
                    p11.removeAt(p13);
                }
                break;
            case 2131363669:
                if (p10.z) {
                } else {
                    p11.removeAt(p13);
                    return;
                }
            case 2131365296:
                StringBuilder v13_1 = "完成";
                if (kotlin.jvm.internal.Intrinsics.areEqual(((android.widget.TextView) p12).getText().toString(), "完成")) {
                    v13_1 = "删除";
                }
                int v11_16 = kotlin.jvm.internal.Intrinsics.areEqual(v13_1, "删除");
                p10.z = v11_16;
                if (v11_16 == 0) {
                    int v11_24 = p10.w;
                    if (v11_24 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v11_24 = 0;
                    }
                    int v11_28 = v11_24.getData();
                    int v1_4 = p10.F;
                    if (v1_4 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addView");
                        v1_4 = 0;
                    }
                    v11_28.remove(v1_4);
                } else {
                    int v11_32 = p10.w;
                    if (v11_32 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v11_32 = 0;
                    }
                    int v11_33 = v11_32.getData();
                    int v2_7 = p10.w;
                    if (v2_7 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_7 = 0;
                    }
                    int v1_6 = com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil.a.a(v2_7.getData());
                    int v2_9 = p10.F;
                    if (v2_9 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addView");
                        v2_9 = 0;
                    }
                    v11_33.add(v1_6, v2_9);
                }
                ((android.widget.TextView) p12).setText(v13_1);
                int v11_34 = p10.w;
                if (v11_34 != 0) {
                    v4 = v11_34;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v4.setIsEdit(p10.z);
                if (p10.z) {
                } else {
                    int v11_37 = com.yunke.util.LogUtils.a;
                    int v12_13 = p10.A;
                    StringBuilder v13_3 = new StringBuilder();
                    v13_3.append("--isModify--");
                    v13_3.append(v12_13);
                    v11_37.c(v13_3.toString());
                    if (!p10.A) {
                        v11_37.c("--当前没有修改，无需改动");
                        return;
                    } else {
                        p10.k0().A = 0;
                        return;
                    }
                }
            default:
        }
        return;
    }

    private final void j0(int p5, int p6)
    {
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v0_0 = this.w;
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v0_1 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v0_0.getData().get(p5));
        java.util.List v3_0 = this.w;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_0 = 0;
        }
        v3_0.getData().remove(p5);
        java.util.List v3_2 = this.w;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_2 = 0;
        }
        v3_2.getData().add(p6, v0_1);
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v0_2 = this.w;
        if (v0_2 != null) {
            v1 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1.notifyItemMoved(p5, p6);
        return;
    }

    private final void k0()
    {
        String v0_1 = new java.util.ArrayList();
        String v1_0 = com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil.a;
        String v2_2 = this.w;
        StringBuilder v3_0 = 0;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_2 = 0;
        }
        String v2_0 = v2_2.getData();
        StringBuilder v5_0 = this.E;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append(v5_0);
        v6_1.append(v5_0);
        String v2_1 = v1_0.f(v2_0, v6_1.toString());
        StringBuilder v5_2 = this.w;
        if (v5_2 != null) {
            v3_0 = v5_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        StringBuilder v3_1 = v3_0.getData();
        String v4_0 = this.E;
        StringBuilder v5_4 = new StringBuilder();
        v5_4.append(v4_0);
        v5_4.append(v4_0);
        String v1_1 = v1_0.d(v3_1, v5_4.toString());
        StringBuilder v3_2 = this.x;
        if (v3_2 != null) {
            v3_2.a(v2_1);
        }
        StringBuilder v3_3 = com.yunke.util.GsonUtils.a;
        String v2_3 = v3_3.d(v2_1);
        String v1_2 = v3_3.d(v1_1);
        String v0_2 = v3_3.d(v0_1);
        StringBuilder v3_5 = new StringBuilder();
        v3_5.append(v2_3);
        v3_5.append("---");
        v3_5.append(v1_2);
        v3_5.append("---");
        v3_5.append(v0_2);
        com.yunke.util.j.a("抖音拓客评论筛选词", v3_5.toString());
        return;
    }

    private final void m0(android.view.View p8, int p9, int p10)
    {
        android.view.ViewGroup v0_1;
        android.view.ViewGroup v0_0 = this.C;
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getParent();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.view.ViewGroup");
        android.view.ViewGroup v0_2 = ((android.view.ViewGroup) v0_1);
        android.widget.ImageView v1_1 = this.Z(v0_2, p8);
        int v2_0 = com.yunke.util.LogUtils.a;
        String v3_0 = v1_1.getLeft();
        int v4_0 = v1_1.getBottom();
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("mirrorView.left: ");
        v5_1.append(v3_0);
        v5_1.append("--mirrorView.bottom");
        v5_1.append(v4_0);
        v2_0.c(v5_1.toString());
        String v3_3 = v1_1.getRight();
        int v4_1 = v1_1.getTop();
        StringBuilder v5_3 = new StringBuilder();
        v5_3.append("mirrorView.right: ");
        v5_3.append(v3_3);
        v5_3.append("--mirrorView.top");
        v5_3.append(v4_1);
        v2_0.c(v5_3.toString());
        android.view.animation.TranslateAnimation v9_3 = this.e0(((float) (p9 - p8.getLeft())), ((float) (p10 - p8.getTop())));
        p8.setVisibility(4);
        v1_1.startAnimation(v9_3);
        v9_3.setAnimationListener(new com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment$startAnimation$1(v0_2, v1_1, p8));
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.ImageView) this.findViewById(2131363491)).setOnClickListener(new com.yunke.helper.ui.tiktok.a(this));
        this.C = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.f0();
        this.getList();
        ((android.widget.TextView) this.findViewById(2131366050)).setText("管理所属地");
        return;
    }

    public void a(int p4, int p5)
    {
        int v1_2 = new StringBuilder();
        v1_2.append("移动到我的频道,  starPos");
        v1_2.append(p4);
        v1_2.append(" endPos");
        v1_2.append(p5);
        v1_2.append(" ");
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        this.A = 1;
        com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity v0_2 = this.w;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v0_2.getData().get(p4)).f(3);
        this.j0(p4, p5);
        return;
    }

    public void c(int p3, int p4)
    {
        this.A = 1;
        com.yunke.util.LogUtils.a.c("移动到推荐频道-------");
        com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity v0_5 = this.w;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v0_5.getData().get(p3)).f(4);
        this.j0(p3, p4);
        return;
    }

    public final void c0(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.D = kotlin.collections.CollectionsKt.toMutableList(p2);
        return;
    }

    public void d(com.chad.library.adapter.base.viewholder.BaseViewHolder p3)
    {
        com.yunke.util.LogUtils.a.c("onStarDrag-------");
        this.A = 1;
        androidx.recyclerview.widget.ItemTouchHelper v0_2 = this.y;
        if (v0_2 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
            v0_2.startDrag(p3);
        }
        return;
    }

    public final com.yunke.repository.db.table.TokerTiktokLabelModel d0(String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "name");
        com.yunke.repository.db.table.TokerTiktokLabelModel v1_0 = new com.yunke.repository.db.table.TokerTiktokLabelModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        v1_0.setName(p15);
        v1_0.setSort(1);
        return v1_0;
    }

    public boolean e(int p2)
    {
        int v0_0 = this.w;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        return v0_0.canMove(p2);
    }

    public void f(int p4, int p5)
    {
        int v0_0 = this.w;
        String v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        int v0_9 = v0_0.getData();
        String v2_1 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v0_9.get(p4)).b();
        if ((v2_1 == null) || (v2_1.isSort() != 0)) {
            int v0_3 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v0_9.get(p5)).b();
            if (v0_3 != 0) {
                v1_0 = v0_3.getName();
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "添加View¥¥##")) {
                String v1_2 = new StringBuilder();
                v1_2.append("我的频道之间移动starPos");
                v1_2.append(p4);
                v1_2.append("---endPos");
                v1_2.append(p5);
                com.yunke.util.LogUtils.a.c(v1_2.toString());
                this.A = 1;
                if ((p4 >= 0) && (p5 >= 0)) {
                    this.j0(p4, p5);
                }
            }
            return;
        } else {
            return;
        }
    }

    public final void g0(String p2, androidx.appcompat.app.AppCompatActivity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        this.z = 1;
        this.E = p2;
        this.G = p3;
        return;
    }

    public final java.util.List getCity()
    {
        return this.H;
    }

    protected int getImplLayoutId()
    {
        return 2131559143;
    }

    protected int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.h.A(this.getContext())) * 1061997773));
    }

    protected int getMaxWidth()
    {
        return -1;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener getOnItemChildClickListener()
    {
        return this.I;
    }

    public final String getTypeStr()
    {
        return this.E;
    }

    public final com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment l0(com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.x = p2;
        return this;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.I = p2;
        return;
    }

    public final void setTypeStr(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.E = p2;
        return;
    }

    protected void w()
    {
        super.w();
        this.k0();
        return;
    }
}
