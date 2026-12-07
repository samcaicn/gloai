package com.yunke.helper.dialog;
public final class HomeMaterialLabelDialog extends com.lxj.xpopup.core.BottomPopupView implements com.yunke.helper.ui.materialHome.listener.OnChannelDragListener {
    public static final int G = 8;
    private boolean A;
    private boolean B;
    private final int C;
    private android.widget.TextView D;
    private androidx.recyclerview.widget.RecyclerView E;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener F;
    private com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter w;
    private com.yunke.helper.dialog.HomeMaterialLabelDialog$OnClickListener x;
    private androidx.recyclerview.widget.ItemTouchHelper y;
    private String z;

    static HomeMaterialLabelDialog()
    {
        return;
    }

    public HomeMaterialLabelDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userType");
        super(p2);
        super.z = p3;
        super.C = 360;
        super.F = new com.yunke.helper.dialog.u0(super);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.HomeMaterialLabelDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.HomeMaterialLabelDialog.j0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.HomeMaterialLabelDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.dialog.HomeMaterialLabelDialog.k0(p0, p1, p2, p3);
        return;
    }

    public static synthetic boolean X(android.widget.EditText p0, com.yunke.helper.dialog.HomeMaterialLabelDialog p1, int p2, android.view.View p3, android.widget.TextView p4, int p5, android.view.KeyEvent p6)
    {
        return com.yunke.helper.dialog.HomeMaterialLabelDialog.l0(p0, p1, p2, p3, p4, p5, p6);
    }

    public static synthetic void Y(com.yunke.helper.dialog.HomeMaterialLabelDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.HomeMaterialLabelDialog.h0(p0, p1);
        return;
    }

    public static synthetic void Z(com.yunke.helper.dialog.HomeMaterialLabelDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.HomeMaterialLabelDialog.i0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter a0(com.yunke.helper.dialog.HomeMaterialLabelDialog p0)
    {
        return p0.w;
    }

    private final android.widget.ImageView b0(android.view.ViewGroup p8, android.view.View p9)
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
        android.widget.FrameLayout$LayoutParams v4_1 = this.E;
        if (v4_1 != null) {
            v4_1.getLocationOnScreen(v9_1);
        }
        android.widget.FrameLayout$LayoutParams v4_3 = new android.widget.FrameLayout$LayoutParams(v2_0.getWidth(), v2_0.getHeight());
        v4_3.setMargins(v5_0[0], (v5_0[1] - v9_1[1]), 0, 0);
        p8.addView(v1_1, v4_3);
        return v1_1;
    }

    private final android.view.animation.TranslateAnimation f0(float p12, float p13)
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
        v2_2.setDuration(((long) this.C));
        v2_2.setFillAfter(1);
        return v2_2;
    }

    private final void g0()
    {
        this.w = new com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter(0);
        androidx.recyclerview.widget.ItemTouchHelper v0_10 = new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3);
        com.yunke.helper.utils.SpaceItemDecoration v2_6 = this.E;
        if (v2_6 != null) {
            v2_6.setLayoutManager(v0_10);
        }
        com.yunke.helper.utils.SpaceItemDecoration v2_0 = this.E;
        com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter v3_0 = 0;
        if (v2_0 != null) {
            int v5_0 = this.w;
            if (v5_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v5_0 = 0;
            }
            v2_0.setAdapter(v5_0);
        }
        v0_10.setSpanSizeLookup(new com.yunke.helper.dialog.HomeMaterialLabelDialog$initRv$1(this));
        androidx.recyclerview.widget.ItemTouchHelper v0_2 = this.E;
        if (v0_2 != null) {
            v0_2.addItemDecoration(new com.yunke.helper.utils.SpaceItemDecoration(13, 0));
        }
        androidx.recyclerview.widget.ItemTouchHelper v0_3 = this.w;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v1_2 = new int[6];
        v1_2 = {2131363425, 2131365296, 2131363389, 2131362534, 2131363723, 2131362946};
        v0_3.addChildClickViewIds(v1_2);
        androidx.recyclerview.widget.ItemTouchHelper v0_4 = this.w;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.setOnItemChildClickListener(this.F);
        this.y = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.helper.ui.materialHome.listener.ItemDragHelperCallBack(this));
        androidx.recyclerview.widget.ItemTouchHelper v0_8 = this.w;
        if (v0_8 != null) {
            v3_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v3_0.setOnChannelDragListener(this);
        androidx.recyclerview.widget.ItemTouchHelper v0_9 = this.y;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
        androidx.recyclerview.widget.RecyclerView v1_6 = this.E;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
        v0_9.attachToRecyclerView(v1_6);
        return;
    }

    private static final void h0(com.yunke.helper.dialog.HomeMaterialLabelDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void i0(com.yunke.helper.dialog.HomeMaterialLabelDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.HomeMaterialLabelDialog$OnClickListener v0_1 = p0.x;
        if (v0_1 != null) {
            v0_1.a(1);
        }
        return;
    }

    private static final void j0(com.yunke.helper.dialog.HomeMaterialLabelDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.HomeMaterialLabelDialog$OnClickListener v0_1 = p0.x;
        if (v0_1 != null) {
            v0_1.a(2);
        }
        return;
    }

    private static final void k0(com.yunke.helper.dialog.HomeMaterialLabelDialog p11, com.chad.library.adapter.base.BaseQuickAdapter p12, android.view.View p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "view");
        Integer v10 = 0;
        switch (p13.getId()) {
            case 2131362534:
                if (!p11.A) {
                } else {
                    int v12_22 = p11.w;
                    if (v12_22 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v12_22 = 0;
                    }
                    int v12_26 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v12_22.getData().get(p14)).b();
                    if ((v12_26 == 0) || (v12_26.getIsSort() != 0)) {
                        int v12_28 = com.yunke.helper.ui.materialHome.MaterialLabelUtil.a;
                        int v13_14 = p11.w;
                        if (v13_14 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v13_14 = 0;
                        }
                        java.util.List v3_8;
                        int v13_16 = v12_28.c(v13_14.getData());
                        int v0_11 = (v13_16 - 2);
                        java.util.List v3_7 = p11.E;
                        if (v3_7 == null) {
                            v3_8 = 0;
                        } else {
                            v3_8 = v3_7.getLayoutManager();
                        }
                        Integer v4_8;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_8);
                        java.util.List v3_9 = v3_8.findViewByPosition(v0_11);
                        Integer v4_7 = p11.E;
                        if (v4_7 == null) {
                            v4_8 = 0;
                        } else {
                            v4_8 = v4_7.getLayoutManager();
                        }
                        java.util.List v5_5;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_8);
                        Integer v4_9 = v4_8.findViewByPosition(p14);
                        java.util.List v5_4 = p11.E;
                        if (v5_4 == null) {
                            v5_5 = 0;
                        } else {
                            v5_5 = Integer.valueOf(v5_4.indexOfChild(v3_9));
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_5);
                        if ((v5_5.intValue() < 0) || (v0_11 == -1)) {
                            p11.a(p14, v13_16);
                        } else {
                            int v0_13;
                            int v0_12 = p11.E;
                            if (v0_12 == 0) {
                                v0_13 = 0;
                            } else {
                                v0_13 = v0_12.getLayoutManager();
                            }
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                            int v0_15 = ((androidx.recyclerview.widget.GridLayoutManager) v0_13).getSpanCount();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_9);
                            int v1_6 = (v3_9.getLeft() + v3_9.getWidth());
                            int v2_12 = v3_9.getTop();
                            java.util.List v3_10 = p11.w;
                            if (v3_10 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                v3_10 = 0;
                            }
                            if ((v12_28.e(v3_10.getData()) % v0_15) == 0) {
                                int v12_33 = p11.E;
                                if (v12_33 != 0) {
                                    v10 = v12_33.getLayoutManager();
                                }
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v10);
                                int v12_35 = v10.findViewByPosition((v13_16 - 3));
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_35);
                                v1_6 = v12_35.getLeft();
                                v2_12 = (v12_35.getTop() + v12_35.getHeight());
                            }
                            p11.a(p14, (v13_16 - 1));
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_9);
                            p11.p0(v4_9, v1_6, v2_12);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            case 2131362946:
                com.yunke.util.LogUtils.a.c("-----edit-------");
                int v12_19 = p12.getViewByPosition(p14, 2131362946);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_19, "null cannot be cast to non-null type android.widget.EditText");
                int v12_20 = ((android.widget.EditText) v12_19);
                v12_20.requestFocus();
                v12_20.setOnEditorActionListener(new com.yunke.helper.dialog.t0(v12_20, p11, p14, p13));
                return;
            case 2131363389:
                int v12_3 = p11.w;
                if (v12_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v12_3 = 0;
                }
                int v12_7 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v12_3.getData().get(p14)).b();
                int v13_6 = com.yunke.helper.ui.materialHome.MaterialLabelUtil.a;
                int v0_3 = p11.w;
                if (v0_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_3 = 0;
                }
                int v0_5 = v13_6.c(v0_3.getData());
                if ((p11.A) && ((v12_7 == 0) || (v12_7.getIsSort() != 0))) {
                    int v12_10;
                    int v12_9 = p11.E;
                    if (v12_9 == 0) {
                        v12_10 = 0;
                    } else {
                        v12_10 = v12_9.getLayoutManager();
                    }
                    java.util.List v3_5;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_10);
                    int v12_11 = v12_10.findViewByPosition((v0_5 + 1));
                    java.util.List v3_4 = p11.E;
                    if (v3_4 == null) {
                        v3_5 = 0;
                    } else {
                        v3_5 = v3_4.getLayoutManager();
                    }
                    Integer v4_2;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_5);
                    java.util.List v3_6 = v3_5.findViewByPosition(p14);
                    Integer v4_1 = p11.E;
                    if (v4_1 == null) {
                        v4_2 = 0;
                    } else {
                        v4_2 = Integer.valueOf(v4_1.indexOfChild(v12_11));
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
                    if ((v4_2.intValue() < 0) || (v0_5 == -1)) {
                        p11.c(p14, v0_5);
                        return;
                    } else {
                        int v2_7;
                        int v2_6 = p11.E;
                        if (v2_6 == 0) {
                            v2_7 = 0;
                        } else {
                            v2_7 = v2_6.getLayoutManager();
                        }
                        int v2_9;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_7, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                        int v1_4 = ((androidx.recyclerview.widget.GridLayoutManager) v2_7).getSpanCount();
                        if (v12_11 == 0) {
                            v2_9 = 0;
                        } else {
                            v2_9 = Integer.valueOf(v12_11.getLeft());
                        }
                        Integer v4_5;
                        if (v12_11 == 0) {
                            v4_5 = 0;
                        } else {
                            v4_5 = Integer.valueOf(v12_11.getTop());
                        }
                        java.util.List v5_1 = com.yunke.util.LogUtils.a;
                        String v6_2 = new StringBuilder();
                        v6_2.append("targetX:");
                        v6_2.append(v2_9);
                        v5_1.c(v6_2.toString());
                        String v6_5 = new StringBuilder();
                        v6_5.append("targetY:");
                        v6_5.append(v4_5);
                        v5_1.c(v6_5.toString());
                        java.util.List v5_2 = p11.w;
                        if (v5_2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v5_2 = 0;
                        }
                        if ((v13_6.e(v5_2.getData()) % v1_4) == 1) {
                            if (v4_5 != null) {
                                int v13_10 = v4_5.intValue();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_11);
                                v10 = Integer.valueOf((v13_10 - v12_11.getHeight()));
                            }
                            v4_5 = v10;
                        }
                        p11.c(p14, v0_5);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_6);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_9);
                        int v12_16 = v2_9.intValue();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5);
                        p11.p0(v3_6, v12_16, v4_5.intValue());
                        return;
                    }
                } else {
                    void v11_5 = p11.w;
                    if (v11_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v11_5 = 0;
                    }
                    void v11_9 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v11_5.getData().get(p14)).b();
                    if (v11_9 != 0) {
                        v10 = Integer.valueOf(v11_9.getIsSort());
                    }
                    void v11_12 = new StringBuilder();
                    v11_12.append("-------");
                    v11_12.append(v10);
                    com.yunke.util.LogUtils.a.c(v11_12.toString());
                    return;
                }
            case 2131363425:
                int v0_1 = com.yunke.util.LogUtils.a;
                v0_1.c("-----edit-------");
                int v12_1 = p12.getViewByPosition(p14, 2131362946);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_1, "null cannot be cast to non-null type android.widget.EditText");
                int v12_2 = ((android.widget.EditText) v12_1);
                int v1_1 = v12_2.getText().toString();
                if (!android.text.TextUtils.isEmpty(v1_1)) {
                    int v2_2 = new StringBuilder();
                    v2_2.append("inputContent:");
                    v2_2.append(v1_1);
                    v0_1.c(v2_2.toString());
                    int v0_2 = p11.d0(v1_1);
                    int v1_2 = p11.w;
                    if (v1_2 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_2 = 0;
                    }
                    v1_2.getData().add(p14, new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(3, v0_2));
                    p11.B = 1;
                    void v11_1 = p11.w;
                    if (v11_1 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v11_1 = 0;
                    }
                    v11_1.notifyDataSetChanged();
                }
                void v11_3 = p13.getContext().getSystemService("input_method");
                kotlin.jvm.internal.Intrinsics.checkNotNull(v11_3, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((android.view.inputmethod.InputMethodManager) v11_3).hideSoftInputFromWindow(v12_2.getWindowToken(), 0);
                v12_2.setText(0);
                v12_2.clearFocus();
                return;
            case 2131365296:
                StringBuilder v14_1 = "编辑";
                if (kotlin.jvm.internal.Intrinsics.areEqual(((android.widget.TextView) p13).getText().toString(), "编辑")) {
                    v14_1 = "完成";
                }
                int v12_18 = kotlin.jvm.internal.Intrinsics.areEqual(v14_1, "完成");
                p11.A = v12_18;
                if (v12_18 == 0) {
                    int v12_29 = p11.w;
                    if (v12_29 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v12_29 = 0;
                    }
                    int v12_30 = v12_29.getData();
                    int v1_7 = p11.w;
                    if (v1_7 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_7 = 0;
                    }
                    v12_30.remove(com.yunke.helper.ui.materialHome.MaterialLabelUtil.a.g(v1_7.getData()));
                } else {
                    int v12_37 = p11.w;
                    if (v12_37 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v12_37 = 0;
                    }
                    int v12_38 = v12_37.getData();
                    int v1_9 = p11.w;
                    if (v1_9 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_9 = 0;
                    }
                    v12_38.add(com.yunke.helper.ui.materialHome.MaterialLabelUtil.a.a(v1_9.getData()), new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(3, p11.d0("添加View¥¥##")));
                }
                ((android.widget.TextView) p13).setText(v14_1);
                int v12_39 = p11.w;
                if (v12_39 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v12_39 = 0;
                }
                v12_39.setIsEdit(p11.A);
                if (p11.A) {
                } else {
                    int v12_41 = com.yunke.util.LogUtils.a;
                    int v13_19 = p11.B;
                    StringBuilder v14_3 = new StringBuilder();
                    v14_3.append("--isModify--");
                    v14_3.append(v13_19);
                    v12_41.c(v14_3.toString());
                    if (!p11.B) {
                        v12_41.c("--当前没有修改，无需改动");
                        return;
                    } else {
                        int v12_42 = p11.x;
                        if (v12_42 != 0) {
                            int v13_22 = p11.w;
                            if (v13_22 != 0) {
                                v10 = v13_22;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            }
                            v12_42.b(p11.c0(v10.getData()));
                        }
                        p11.B = 0;
                        return;
                    }
                }
            default:
        }
        return;
    }

    private static final boolean l0(android.widget.EditText p5, com.yunke.helper.dialog.HomeMaterialLabelDialog p6, int p7, android.view.View p8, android.widget.TextView p9, int p10, android.view.KeyEvent p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$editText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$view");
        if (p10 != 4) {
            return 0;
        } else {
            com.yunke.common.net.entity.MaterialGroupNameEntity v9_2 = p5.getText().toString();
            if (!android.text.TextUtils.isEmpty(v9_2)) {
                String v2_1 = new StringBuilder();
                v2_1.append("inputContent:");
                v2_1.append(v9_2);
                com.yunke.util.LogUtils.a.c(v2_1.toString());
                com.yunke.common.net.entity.MaterialGroupNameEntity v9_4 = p6.d0(v9_2);
                java.util.List v10_3 = p6.w;
                if (v10_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v10_3 = 0;
                }
                v10_3.getData().add(p7, new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(3, v9_4));
                p6.B = 1;
                int v6_1 = p6.w;
                if (v6_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_1 = 0;
                }
                v6_1.notifyDataSetChanged();
            }
            int v6_3 = p8.getContext().getSystemService("input_method");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((android.view.inputmethod.InputMethodManager) v6_3).hideSoftInputFromWindow(p5.getWindowToken(), 0);
            p5.setText(0);
            p5.clearFocus();
            return 1;
        }
    }

    private final void m0(int p5, int p6)
    {
        com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter v0_0 = this.w;
        com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter v0_1 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v0_0.getData().get(p5));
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
        com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter v0_2 = this.w;
        if (v0_2 != null) {
            v1 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1.notifyItemMoved(p5, p6);
        return;
    }

    private final void p0(android.view.View p8, int p9, int p10)
    {
        android.view.ViewGroup v0_1;
        android.view.ViewGroup v0_0 = this.E;
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getParent();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.view.ViewGroup");
        android.view.ViewGroup v0_2 = ((android.view.ViewGroup) v0_1);
        android.widget.ImageView v1_1 = this.b0(v0_2, p8);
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
        android.view.animation.TranslateAnimation v9_3 = this.f0(((float) (p9 - p8.getLeft())), ((float) (p10 - p8.getTop())));
        p8.setVisibility(4);
        v1_1.startAnimation(v9_3);
        v9_3.setAnimationListener(new com.yunke.helper.dialog.HomeMaterialLabelDialog$startAnimation$1(v0_2, v1_1, p8));
        return;
    }

    protected void J()
    {
        com.yunke.helper.dialog.x0 v1_7;
        super.J();
        com.yunke.helper.dialog.x0 v1_2 = this.z;
        String v2_2 = new StringBuilder();
        v2_2.append("---userType: ");
        v2_2.append(v1_2);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(new com.yunke.helper.dialog.v0(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362615)).setOnClickListener(new com.yunke.helper.dialog.w0(this));
        android.widget.TextView v0_9 = ((android.widget.TextView) this.findViewById(2131365452));
        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", this.z)) {
            v1_7 = 0;
        } else {
            v1_7 = 8;
        }
        v0_9.setVisibility(v1_7);
        v0_9.setOnClickListener(new com.yunke.helper.dialog.x0(this));
        this.E = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.D = ((android.widget.TextView) this.findViewById(2131366050));
        this.g0();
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
        this.B = 1;
        com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity v0_2 = this.w;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v0_2.getData().get(p4)).f(3);
        this.m0(p4, p5);
        return;
    }

    public void c(int p3, int p4)
    {
        this.B = 1;
        com.yunke.util.LogUtils.a.c("移动到推荐频道-------");
        com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity v0_5 = this.w;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v0_5.getData().get(p3)).f(4);
        this.m0(p3, p4);
        return;
    }

    public final com.yunke.common.net.request.MaterialLabelSettingBody c0(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "mList");
        com.yunke.common.net.request.MaterialLabelSettingBody v0_2 = new com.yunke.common.net.request.MaterialLabelSettingBody();
        com.yunke.helper.ui.materialHome.MaterialLabelUtil v1 = com.yunke.helper.ui.materialHome.MaterialLabelUtil.a;
        v0_2.setAuGroups(v1.f(p4));
        v0_2.setHideGroups(v1.d(p4));
        v0_2.setDelGroupIds(new java.util.ArrayList());
        return v0_2;
    }

    public void d(com.chad.library.adapter.base.viewholder.BaseViewHolder p3)
    {
        com.yunke.util.LogUtils.a.c("onStarDrag-------");
        this.B = 1;
        androidx.recyclerview.widget.ItemTouchHelper v0_2 = this.y;
        if (v0_2 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
            v0_2.startDrag(p3);
        }
        return;
    }

    public final com.yunke.common.net.entity.MaterialGroupNameEntity d0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.common.net.entity.MaterialGroupNameEntity v0_2 = new com.yunke.common.net.entity.MaterialGroupNameEntity();
        v0_2.setName(p2);
        v0_2.setIsSort(1);
        return v0_2;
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

    public final void e0(int p4)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("---getGroupLabel---");
        v1_2.append(p4);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        com.yunke.common.net.d.witchNewWxz().a(new com.yunke.common.net.request.material.NameBody().setName("")).enqueue(new com.yunke.helper.dialog.HomeMaterialLabelDialog$getGroupLabel$1(this));
        return;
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
        String v2_1 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v0_9.get(p4)).b();
        if ((v2_1 == null) || (v2_1.getIsSort() != 0)) {
            int v0_3 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v0_9.get(p5)).b();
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
                this.B = 1;
                if ((p4 >= 0) && (p5 >= 0)) {
                    this.m0(p4, p5);
                }
            }
            return;
        } else {
            return;
        }
    }

    protected int getImplLayoutId()
    {
        return 2131559104;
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
        return this.F;
    }

    public final void n0()
    {
        com.yunke.util.LogUtils.a.c("----refresh-----");
        this.e0(2);
        return;
    }

    public final com.yunke.helper.dialog.HomeMaterialLabelDialog o0(com.yunke.helper.dialog.HomeMaterialLabelDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.x = p2;
        return this;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.F = p2;
        return;
    }
}
