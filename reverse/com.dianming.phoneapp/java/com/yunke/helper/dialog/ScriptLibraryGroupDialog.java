package com.yunke.helper.dialog;
public final class ScriptLibraryGroupDialog extends com.lxj.xpopup.core.BottomPopupView implements com.yunke.helper.ui.materialHome.listener.OnChannelDragListener {
    public static final int G = 8;
    private boolean A;
    private boolean B;
    private final int C;
    private android.widget.TextView D;
    private androidx.recyclerview.widget.RecyclerView E;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener F;
    private com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter w;
    private com.yunke.helper.dialog.ScriptLibraryGroupDialog$OnClickListener x;
    private androidx.recyclerview.widget.ItemTouchHelper y;
    private String z;

    static ScriptLibraryGroupDialog()
    {
        return;
    }

    public ScriptLibraryGroupDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userType");
        super(p2);
        super.z = p3;
        super.C = 360;
        super.F = new com.yunke.helper.dialog.x2(super, p2);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.ScriptLibraryGroupDialog p0, android.content.Context p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        com.yunke.helper.dialog.ScriptLibraryGroupDialog.l0(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.ScriptLibraryGroupDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.ScriptLibraryGroupDialog.i0(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.ScriptLibraryGroupDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.ScriptLibraryGroupDialog.k0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.dialog.ScriptLibraryGroupDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.ScriptLibraryGroupDialog.j0(p0, p1);
        return;
    }

    public static synthetic boolean Z(android.widget.EditText p0, com.yunke.helper.dialog.ScriptLibraryGroupDialog p1, android.content.Context p2, int p3, android.view.View p4, android.widget.TextView p5, int p6, android.view.KeyEvent p7)
    {
        return com.yunke.helper.dialog.ScriptLibraryGroupDialog.m0(p0, p1, p2, p3, p4, p5, p6, p7);
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter a0(com.yunke.helper.dialog.ScriptLibraryGroupDialog p0)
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

    private final android.view.animation.TranslateAnimation g0(float p12, float p13)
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

    private final void h0()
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
        v0_10.setSpanSizeLookup(new com.yunke.helper.dialog.ScriptLibraryGroupDialog$initRv$1(this));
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
        if (v0_9 != null) {
            androidx.recyclerview.widget.RecyclerView v1_6 = this.E;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
            v0_9.attachToRecyclerView(v1_6);
        }
        return;
    }

    private static final void i0(com.yunke.helper.dialog.ScriptLibraryGroupDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void j0(com.yunke.helper.dialog.ScriptLibraryGroupDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.ScriptLibraryGroupDialog$OnClickListener v0_1 = p0.x;
        if (v0_1 != null) {
            v0_1.a(1);
        }
        return;
    }

    private static final void k0(com.yunke.helper.dialog.ScriptLibraryGroupDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.ScriptLibraryGroupDialog$OnClickListener v0_1 = p0.x;
        if (v0_1 != null) {
            v0_1.a(2);
        }
        return;
    }

    private static final void l0(com.yunke.helper.dialog.ScriptLibraryGroupDialog p11, android.content.Context p12, com.chad.library.adapter.base.BaseQuickAdapter p13, android.view.View p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "view");
        Integer v10 = 0;
        switch (p14.getId()) {
            case 2131362534:
                if (!p11.A) {
                } else {
                    int v12_23 = p11.w;
                    if (v12_23 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v12_23 = 0;
                    }
                    int v12_27 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v12_23.getData().get(p15)).b();
                    if ((v12_27 == 0) || (v12_27.getIsSort() != 0)) {
                        int v12_29 = com.yunke.helper.ui.materialHome.MaterialLabelUtil.a;
                        int v13_14 = p11.w;
                        if (v13_14 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v13_14 = 0;
                        }
                        int v15_3;
                        int v13_16 = v12_29.c(v13_14.getData());
                        int v14_5 = (v13_16 - 2);
                        int v15_2 = p11.E;
                        if (v15_2 == 0) {
                            v15_3 = 0;
                        } else {
                            v15_3 = v15_2.getLayoutManager();
                        }
                        android.view.View v0_13;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v15_3);
                        int v15_4 = v15_3.findViewByPosition(v14_5);
                        android.view.View v0_12 = p11.E;
                        if (v0_12 == null) {
                            v0_13 = 0;
                        } else {
                            v0_13 = v0_12.getLayoutManager();
                        }
                        Integer v3_8;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13);
                        android.view.View v0_14 = v0_13.findViewByPosition(p15);
                        Integer v3_7 = p11.E;
                        if (v3_7 == null) {
                            v3_8 = 0;
                        } else {
                            v3_8 = Integer.valueOf(v3_7.indexOfChild(v15_4));
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_8);
                        if ((v3_8.intValue() < 0) || (v14_5 == -1)) {
                            p11.a(p15, v13_16);
                        } else {
                            int v14_7;
                            int v14_6 = p11.E;
                            if (v14_6 == 0) {
                                v14_7 = 0;
                            } else {
                                v14_7 = v14_6.getLayoutManager();
                            }
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v14_7, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                            int v14_9 = ((androidx.recyclerview.widget.GridLayoutManager) v14_7).getSpanCount();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v15_4);
                            int v1_9 = (v15_4.getLeft() + v15_4.getWidth());
                            int v15_5 = v15_4.getTop();
                            com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter v2_8 = p11.w;
                            if (v2_8 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                v2_8 = 0;
                            }
                            if ((v12_29.e(v2_8.getData()) % v14_9) == 0) {
                                int v12_34 = p11.E;
                                if (v12_34 != 0) {
                                    v10 = v12_34.getLayoutManager();
                                }
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v10);
                                int v12_36 = v10.findViewByPosition((v13_16 - 3));
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_36);
                                v1_9 = v12_36.getLeft();
                                v15_5 = (v12_36.getTop() + v12_36.getHeight());
                            }
                            p11.a(p15, (v13_16 - 1));
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_14);
                            p11.q0(v0_14, v1_9, v15_5);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            case 2131362946:
                com.yunke.util.LogUtils.a.c("-----edit-------");
                int v13_13 = p13.getViewByPosition(p15, 2131362946);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v13_13, "null cannot be cast to non-null type android.widget.EditText");
                String v5_8 = ((android.widget.EditText) v13_13);
                v5_8.requestFocus();
                v5_8.setOnEditorActionListener(new com.yunke.helper.dialog.b3(v5_8, p11, p12, p15, p14));
                return;
            case 2131363389:
                int v12_6 = p11.w;
                if (v12_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v12_6 = 0;
                }
                int v12_10 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v12_6.getData().get(p15)).b();
                int v13_5 = com.yunke.helper.ui.materialHome.MaterialLabelUtil.a;
                int v14_1 = p11.w;
                if (v14_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v14_1 = 0;
                }
                int v14_3 = v13_5.c(v14_1.getData());
                if ((p11.A) && ((v12_10 == 0) || (v12_10.getIsSort() != 0))) {
                    int v12_13;
                    int v12_12 = p11.E;
                    if (v12_12 == 0) {
                        v12_13 = 0;
                    } else {
                        v12_13 = v12_12.getLayoutManager();
                    }
                    android.view.View v0_8;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_13);
                    int v12_14 = v12_13.findViewByPosition((v14_3 + 1));
                    android.view.View v0_7 = p11.E;
                    if (v0_7 == null) {
                        v0_8 = 0;
                    } else {
                        v0_8 = v0_7.getLayoutManager();
                    }
                    Integer v3_2;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
                    android.view.View v0_10 = v0_8.findViewByPosition(p15);
                    Integer v3_1 = p11.E;
                    if (v3_1 == null) {
                        v3_2 = 0;
                    } else {
                        v3_2 = Integer.valueOf(v3_1.indexOfChild(v12_14));
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
                    if ((v3_2.intValue() < 0) || (v14_3 == -1)) {
                        p11.c(p15, v14_3);
                        return;
                    } else {
                        com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter v2_3;
                        com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter v2_2 = p11.E;
                        if (v2_2 == null) {
                            v2_3 = 0;
                        } else {
                            v2_3 = v2_2.getLayoutManager();
                        }
                        com.yunke.helper.ui.materialHome.adapter.MaterialLabelAdapter v2_5;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                        int v1_7 = ((androidx.recyclerview.widget.GridLayoutManager) v2_3).getSpanCount();
                        if (v12_14 == 0) {
                            v2_5 = 0;
                        } else {
                            v2_5 = Integer.valueOf(v12_14.getLeft());
                        }
                        Integer v3_5;
                        if (v12_14 == 0) {
                            v3_5 = 0;
                        } else {
                            v3_5 = Integer.valueOf(v12_14.getTop());
                        }
                        java.util.List v4_1 = com.yunke.util.LogUtils.a;
                        String v5_2 = new StringBuilder();
                        v5_2.append("targetX:");
                        v5_2.append(v2_5);
                        v4_1.c(v5_2.toString());
                        String v5_5 = new StringBuilder();
                        v5_5.append("targetY:");
                        v5_5.append(v3_5);
                        v4_1.c(v5_5.toString());
                        java.util.List v4_2 = p11.w;
                        if (v4_2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v4_2 = 0;
                        }
                        if ((v13_5.e(v4_2.getData()) % v1_7) == 1) {
                            if (v3_5 != null) {
                                int v13_9 = v3_5.intValue();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_14);
                                v10 = Integer.valueOf((v13_9 - v12_14.getHeight()));
                            }
                            v3_5 = v10;
                        }
                        p11.c(p15, v14_3);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_5);
                        int v12_19 = v2_5.intValue();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_5);
                        p11.q0(v0_10, v12_19, v3_5.intValue());
                        return;
                    }
                } else {
                    void v11_5 = p11.w;
                    if (v11_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v11_5 = 0;
                    }
                    void v11_9 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v11_5.getData().get(p15)).b();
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
                int v12_1 = com.yunke.util.LogUtils.a;
                v12_1.c("-----edit-------");
                int v13_3 = p13.getViewByPosition(p15, 2131362946);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v13_3, "null cannot be cast to non-null type android.widget.EditText");
                int v13_4 = ((android.widget.EditText) v13_3);
                android.view.View v0_2 = v13_4.getText().toString();
                if (!android.text.TextUtils.isEmpty(v0_2)) {
                    int v1_3 = new StringBuilder();
                    v1_3.append("inputContent:");
                    v1_3.append(v0_2);
                    v12_1.c(v1_3.toString());
                    int v12_2 = p11.d0(v0_2);
                    android.view.View v0_3 = p11.w;
                    if (v0_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_3 = 0;
                    }
                    v0_3.getData().add(p15, new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(3, v12_2));
                    p11.B = 1;
                    void v11_1 = p11.w;
                    if (v11_1 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v11_1 = 0;
                    }
                    v11_1.notifyDataSetChanged();
                }
                void v11_3 = p14.getContext().getSystemService("input_method");
                kotlin.jvm.internal.Intrinsics.checkNotNull(v11_3, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((android.view.inputmethod.InputMethodManager) v11_3).hideSoftInputFromWindow(v13_4.getWindowToken(), 0);
                v13_4.setText(0);
                v13_4.clearFocus();
                return;
            case 2131365296:
                int v13_6 = "编辑";
                if (kotlin.jvm.internal.Intrinsics.areEqual(((android.widget.TextView) p14).getText().toString(), "编辑")) {
                    v13_6 = "完成";
                }
                int v12_21 = kotlin.jvm.internal.Intrinsics.areEqual(v13_6, "完成");
                p11.A = v12_21;
                if (v12_21 == 0) {
                    int v12_30 = p11.w;
                    if (v12_30 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v12_30 = 0;
                    }
                    int v12_31 = v12_30.getData();
                    android.view.View v0_16 = p11.w;
                    if (v0_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_16 = 0;
                    }
                    v12_31.remove(com.yunke.helper.ui.materialHome.MaterialLabelUtil.a.g(v0_16.getData()));
                } else {
                    int v12_38 = p11.w;
                    if (v12_38 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v12_38 = 0;
                    }
                    int v12_39 = v12_38.getData();
                    android.view.View v0_18 = p11.w;
                    if (v0_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_18 = 0;
                    }
                    v12_39.add(com.yunke.helper.ui.materialHome.MaterialLabelUtil.a.a(v0_18.getData()), new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(3, p11.d0("添加View¥¥##")));
                }
                ((android.widget.TextView) p14).setText(v13_6);
                int v12_40 = p11.w;
                if (v12_40 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v12_40 = 0;
                }
                v12_40.setIsEdit(p11.A);
                if (p11.A) {
                } else {
                    int v12_42 = com.yunke.util.LogUtils.a;
                    int v13_19 = p11.B;
                    int v14_12 = new StringBuilder();
                    v14_12.append("--isModify--");
                    v14_12.append(v13_19);
                    v12_42.c(v14_12.toString());
                    if (!p11.B) {
                        v12_42.c("--当前没有修改，无需改动");
                        return;
                    } else {
                        int v12_43 = p11.x;
                        if (v12_43 != 0) {
                            int v13_22 = p11.w;
                            if (v13_22 != 0) {
                                v10 = v13_22;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            }
                            v12_43.b(p11.c0(v10.getData()));
                        }
                        p11.B = 0;
                        return;
                    }
                }
            default:
        }
        return;
    }

    private static final boolean m0(android.widget.EditText p6, com.yunke.helper.dialog.ScriptLibraryGroupDialog p7, android.content.Context p8, int p9, android.view.View p10, android.widget.TextView p11, int p12, android.view.KeyEvent p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$editText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$view");
        if (p12 != 4) {
            return 0;
        } else {
            java.util.List v11_2 = p6.getText().toString();
            if (!android.text.TextUtils.isEmpty(v11_2)) {
                int v12_2 = p7.w;
                if (v12_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v12_2 = 0;
                }
                int v12_5;
                int v12_3 = v12_2.getData();
                if ((v12_3 == 0) || (!v12_3.isEmpty())) {
                    int v12_4 = v12_3.iterator();
                    while (v12_4.hasNext()) {
                        boolean v3_5;
                        boolean v3_4 = ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) v12_4.next()).b();
                        if (!v3_4) {
                            v3_5 = 0;
                        } else {
                            v3_5 = v3_4.getName();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_5, v11_2)) {
                            v12_5 = 1;
                        }
                    }
                    v12_5 = 0;
                }
                String v4_1 = new StringBuilder();
                v4_1.append("inputContent:");
                v4_1.append(v11_2);
                com.yunke.util.LogUtils.a.c(v4_1.toString());
                if (v12_5 == 0) {
                    com.yunke.common.net.entity.MaterialGroupNameEntity v8_1 = p7.d0(v11_2);
                    java.util.List v11_6 = p7.w;
                    if (v11_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v11_6 = 0;
                    }
                    v11_6.getData().add(p9, new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(3, v8_1));
                    p7.B = 1;
                    int v7_1 = p7.w;
                    if (v7_1 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v7_1 = 0;
                    }
                    v7_1.notifyDataSetChanged();
                } else {
                    com.yunke.common.util.a.b(p8, "该分组重复");
                }
            }
            int v7_4 = p10.getContext().getSystemService("input_method");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((android.view.inputmethod.InputMethodManager) v7_4).hideSoftInputFromWindow(p6.getWindowToken(), 0);
            p6.setText(0);
            p6.clearFocus();
            return 1;
        }
    }

    private final void n0(int p5, int p6)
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

    private final void q0(android.view.View p8, int p9, int p10)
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
        android.view.animation.TranslateAnimation v9_3 = this.g0(((float) (p9 - p8.getLeft())), ((float) (p10 - p8.getTop())));
        p8.setVisibility(4);
        v1_1.startAnimation(v9_3);
        v9_3.setAnimationListener(new com.yunke.helper.dialog.ScriptLibraryGroupDialog$startAnimation$1(v0_2, v1_1, p8));
        return;
    }

    protected void J()
    {
        com.yunke.helper.dialog.a3 v1_7;
        super.J();
        com.yunke.helper.dialog.a3 v1_0 = this.z;
        String v2_1 = new StringBuilder();
        v2_1.append("---userType: ");
        v2_1.append(v1_0);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        this.E = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.D = ((android.widget.TextView) this.findViewById(2131366050));
        this.h0();
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(new com.yunke.helper.dialog.y2(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362615)).setOnClickListener(new com.yunke.helper.dialog.z2(this));
        int v0_15 = ((android.widget.TextView) this.findViewById(2131365452));
        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", this.z)) {
            v1_7 = 0;
        } else {
            v1_7 = 8;
        }
        v0_15.setVisibility(v1_7);
        v0_15.setOnClickListener(new com.yunke.helper.dialog.a3(this));
        this.e0(2);
        return;
    }

    protected void M()
    {
        com.yunke.util.LogUtils.a.c("----onShow-----onShow");
        super.M();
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
        this.n0(p4, p5);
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
        this.n0(p3, p4);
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
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("---getGroupLabel---");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        com.yunke.common.net.d.witchNewWxz().p().enqueue(new com.yunke.helper.dialog.ScriptLibraryGroupDialog$getGroupLabel$1(this));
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
                    this.n0(p4, p5);
                }
            }
            return;
        } else {
            return;
        }
    }

    public final com.yunke.common.net.entity.MaterialGroupNameEntity f0(com.yunke.common.net.entity.ScriptGroupEntity p5)
    {
        int v1_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        com.yunke.common.net.entity.MaterialGroupNameEntity v0_2 = new com.yunke.common.net.entity.MaterialGroupNameEntity();
        v0_2.setName(p5.getName());
        v0_2.setId(String.valueOf(p5.getId()));
        int v2_0 = Boolean.TRUE;
        int v3 = 1;
        v0_2.setIsAuth((kotlin.jvm.internal.Intrinsics.areEqual(p5.getAdd(), v2_0) ^ 1));
        v0_2.setIsDelete((kotlin.jvm.internal.Intrinsics.areEqual(p5.getAdd(), v2_0) ^ 1));
        if (p5.getId() >= 0) {
            v1_8 = 1;
        } else {
            v1_8 = 0;
        }
        v0_2.setIsSort(v1_8);
        if (p5.getId() > 0) {
            v3 = 0;
        }
        v0_2.setIsDefault(v3);
        return v0_2;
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

    public final void o0()
    {
        com.yunke.util.LogUtils.a.c("----refresh-----");
        return;
    }

    public final com.yunke.helper.dialog.ScriptLibraryGroupDialog p0(com.yunke.helper.dialog.ScriptLibraryGroupDialog$OnClickListener p2)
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
