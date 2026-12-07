package com.yunke.helper.ui.tiktok;
public final class TiktokChooseLabelDialogFragment extends com.lxj.xpopup.core.BottomPopupView implements com.yunke.helper.ui.materialHome.listener.OnChannelDragListener {
    public static final int H = 8;
    private boolean A;
    private final int B;
    private androidx.recyclerview.widget.RecyclerView C;
    private java.util.List D;
    private String E;
    private com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity F;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener G;
    private com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter w;
    private com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment$OnClickListener x;
    private androidx.recyclerview.widget.ItemTouchHelper y;
    private boolean z;

    static TiktokChooseLabelDialogFragment()
    {
        return;
    }

    public TiktokChooseLabelDialogFragment(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.z = 1;
        super.B = 360;
        super.D = new java.util.ArrayList();
        super.E = "";
        super.G = new com.yunke.helper.ui.tiktok.d(super);
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment.f0(p0, p1);
        return;
    }

    public static synthetic boolean W(android.widget.EditText p0, com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment p1, int p2, android.view.View p3, android.widget.TextView p4, int p5, android.view.KeyEvent p6)
    {
        return com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment.h0(p0, p1, p2, p3, p4, p5, p6);
    }

    public static synthetic void X(com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment.g0(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter Y(com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment p0)
    {
        return p0.w;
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

    private final android.view.animation.TranslateAnimation c0(float p12, float p13)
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

    private final void d0()
    {
        this.w = new com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter(this.z);
        androidx.recyclerview.widget.ItemTouchHelper v0_10 = new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3);
        androidx.recyclerview.widget.RecyclerView v1_13 = this.C;
        if (v1_13 != null) {
            v1_13.setLayoutManager(v0_10);
        }
        androidx.recyclerview.widget.RecyclerView v1_1 = this.C;
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v2_0 = 0;
        if (v1_1 != null) {
            int v4_0 = this.w;
            if (v4_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_0 = 0;
            }
            v1_1.setAdapter(v4_0);
        }
        v0_10.setSpanSizeLookup(new com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment$initRv$1(this));
        androidx.recyclerview.widget.ItemTouchHelper v0_2 = this.C;
        if (v0_2 != null) {
            v0_2.addItemDecoration(new com.yunke.helper.utils.SpaceItemDecoration(13, 0));
        }
        androidx.recyclerview.widget.ItemTouchHelper v0_3 = this.w;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v1_7 = new int[8];
        v1_7 = {2131365296, 2131363425, 2131363389, 2131362534, 2131363723, 2131363532, 2131363669, 2131362946};
        v0_3.addChildClickViewIds(v1_7);
        androidx.recyclerview.widget.ItemTouchHelper v0_4 = this.w;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.setOnItemChildClickListener(this.G);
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

    private static final void f0(com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.j0().t();
        return;
    }

    private static final void g0(com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment p11, com.chad.library.adapter.base.BaseQuickAdapter p12, android.view.View p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "view");
        Integer v9 = 0;
        switch (p13.getId()) {
            case 2131362534:
                if (p11.z) {
                    int v12_21 = p11.w;
                    if (v12_21 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v12_21 = 0;
                    }
                    int v12_25 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v12_21.getData().get(p14)).b();
                    if ((v12_25 == 0) || (v12_25.isSort() != 0)) {
                        int v12_27 = com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil.a;
                        int v13_14 = p11.w;
                        if (v13_14 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v13_14 = 0;
                        }
                        java.util.List v3_9;
                        int v13_16 = v12_27.c(v13_14.getData());
                        int v0_11 = (v13_16 - 2);
                        java.util.List v3_8 = p11.C;
                        if (v3_8 == null) {
                            v3_9 = 0;
                        } else {
                            v3_9 = v3_8.getLayoutManager();
                        }
                        Integer v4_8;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_9);
                        java.util.List v3_10 = v3_9.findViewByPosition(v0_11);
                        Integer v4_7 = p11.C;
                        if (v4_7 == null) {
                            v4_8 = 0;
                        } else {
                            v4_8 = v4_7.getLayoutManager();
                        }
                        java.util.List v5_5;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_8);
                        Integer v4_9 = v4_8.findViewByPosition(p14);
                        java.util.List v5_4 = p11.C;
                        if (v5_4 == null) {
                            v5_5 = 0;
                        } else {
                            v5_5 = Integer.valueOf(v5_4.indexOfChild(v3_10));
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_5);
                        if ((v5_5.intValue() < 0) || (v0_11 == -1)) {
                            p11.a(p14, v13_16);
                            return;
                        } else {
                            int v0_13;
                            int v0_12 = p11.C;
                            if (v0_12 == 0) {
                                v0_13 = 0;
                            } else {
                                v0_13 = v0_12.getLayoutManager();
                            }
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                            int v0_15 = ((androidx.recyclerview.widget.GridLayoutManager) v0_13).getSpanCount();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_10);
                            int v1_6 = (v3_10.getLeft() + v3_10.getWidth());
                            int v2_12 = v3_10.getTop();
                            java.util.List v3_11 = p11.w;
                            if (v3_11 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                v3_11 = 0;
                            }
                            if ((v12_27.e(v3_11.getData()) % v0_15) == 0) {
                                int v12_32 = p11.C;
                                if (v12_32 != 0) {
                                    v9 = v12_32.getLayoutManager();
                                }
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v9);
                                int v12_34 = v9.findViewByPosition((v13_16 - 3));
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_34);
                                v1_6 = v12_34.getLeft();
                                v2_12 = (v12_34.getTop() + v12_34.getHeight());
                            }
                            p11.a(p14, v13_16);
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_9);
                            p11.l0(v4_9, v1_6, v2_12);
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    p12.removeAt(p14);
                    return;
                }
            case 2131362946:
                com.yunke.util.LogUtils.a.c("-----edit-------");
                int v12_19 = p12.getViewByPosition(p14, 2131362946);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_19, "null cannot be cast to non-null type android.widget.EditText");
                int v12_20 = ((android.widget.EditText) v12_19);
                v12_20.requestFocus();
                v12_20.setOnEditorActionListener(new com.yunke.helper.ui.tiktok.c(v12_20, p11, p14, p13));
                return;
            case 2131363389:
                if (p11.z) {
                    int v12_3 = p11.w;
                    if (v12_3 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v12_3 = 0;
                    }
                    int v12_7 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v12_3.getData().get(p14)).b();
                    int v13_5 = com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil.a;
                    int v0_2 = p11.w;
                    if (v0_2 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_2 = 0;
                    }
                    int v0_4 = v13_5.c(v0_2.getData());
                    if ((p11.z) && ((v12_7 == 0) || (v12_7.isSort() != 0))) {
                        int v12_10;
                        int v12_9 = p11.C;
                        if (v12_9 == 0) {
                            v12_10 = 0;
                        } else {
                            v12_10 = v12_9.getLayoutManager();
                        }
                        java.util.List v3_6;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v12_10);
                        int v12_11 = v12_10.findViewByPosition((v0_4 + 1));
                        java.util.List v3_5 = p11.C;
                        if (v3_5 == null) {
                            v3_6 = 0;
                        } else {
                            v3_6 = v3_5.getLayoutManager();
                        }
                        Integer v4_2;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_6);
                        java.util.List v3_7 = v3_6.findViewByPosition(p14);
                        Integer v4_1 = p11.C;
                        if (v4_1 == null) {
                            v4_2 = 0;
                        } else {
                            v4_2 = Integer.valueOf(v4_1.indexOfChild(v12_11));
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
                        if ((v4_2.intValue() < 0) || (v0_4 == -1)) {
                            p11.c(p14, v0_4);
                            return;
                        } else {
                            int v2_7;
                            int v2_6 = p11.C;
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
                            if ((v13_5.e(v5_2.getData()) % v1_4) == 1) {
                                if (v4_5 != null) {
                                    int v13_9 = v4_5.intValue();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_11);
                                    v9 = Integer.valueOf((v13_9 - v12_11.getHeight()));
                                }
                                v4_5 = v9;
                            }
                            p11.c(p14, v0_4);
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_7);
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_9);
                            int v12_16 = v2_9.intValue();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5);
                            p11.l0(v3_7, v12_16, v4_5.intValue());
                            return;
                        }
                    } else {
                        void v11_5 = p11.w;
                        if (v11_5 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v11_5 = 0;
                        }
                        void v11_9 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v11_5.getData().get(p14)).b();
                        if (v11_9 != 0) {
                            v9 = Integer.valueOf(v11_9.isSort());
                        }
                        void v11_12 = new StringBuilder();
                        v11_12.append("-------");
                        v11_12.append(v9);
                        com.yunke.util.LogUtils.a.c(v11_12.toString());
                        return;
                    }
                } else {
                    p12.removeAt(p14);
                    return;
                }
            case 2131363425:
                int v0_20 = com.yunke.util.LogUtils.a;
                v0_20.c("-----edit-------");
                int v12_1 = p12.getViewByPosition(p14, 2131362946);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_1, "null cannot be cast to non-null type android.widget.EditText");
                int v12_2 = ((android.widget.EditText) v12_1);
                int v1_1 = v12_2.getText().toString();
                if (!android.text.TextUtils.isEmpty(v1_1)) {
                    int v2_2 = new StringBuilder();
                    v2_2.append("inputContent:");
                    v2_2.append(v1_1);
                    v0_20.c(v2_2.toString());
                    int v0_1 = p11.b0(v1_1);
                    int v1_2 = p11.w;
                    if (v1_2 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_2 = 0;
                    }
                    v1_2.getData().add((p14 + 1), new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(3, v0_1));
                    p11.A = 1;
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
            case 2131363532:
                if (p11.z) {
                } else {
                    p12.removeAt(p14);
                }
                break;
            case 2131363669:
                if (p11.z) {
                } else {
                    p12.removeAt(p14);
                    return;
                }
            case 2131365296:
                StringBuilder v14_2 = "完成";
                if (kotlin.jvm.internal.Intrinsics.areEqual(((android.widget.TextView) p13).getText().toString(), "完成")) {
                    v14_2 = "删除";
                }
                int v12_18 = kotlin.jvm.internal.Intrinsics.areEqual(v14_2, "删除");
                p11.z = v12_18;
                if (v12_18 == 0) {
                    int v12_28 = p11.w;
                    if (v12_28 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v12_28 = 0;
                    }
                    int v12_29 = v12_28.getData();
                    int v1_7 = p11.F;
                    if (v1_7 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addView");
                        v1_7 = 0;
                    }
                    v12_29.remove(v1_7);
                } else {
                    int v12_36 = p11.w;
                    if (v12_36 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v12_36 = 0;
                    }
                    int v12_37 = v12_36.getData();
                    int v2_13 = p11.w;
                    if (v2_13 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v2_13 = 0;
                    }
                    int v1_9 = com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil.a.a(v2_13.getData());
                    int v2_15 = p11.F;
                    if (v2_15 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addView");
                        v2_15 = 0;
                    }
                    v12_37.add(v1_9, v2_15);
                }
                ((android.widget.TextView) p13).setText(v14_2);
                int v12_38 = p11.w;
                if (v12_38 != 0) {
                    v9 = v12_38;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v9.setIsEdit(p11.z);
                if (p11.z) {
                } else {
                    int v12_41 = com.yunke.util.LogUtils.a;
                    int v13_17 = p11.A;
                    StringBuilder v14_4 = new StringBuilder();
                    v14_4.append("--isModify--");
                    v14_4.append(v13_17);
                    v12_41.c(v14_4.toString());
                    if (!p11.A) {
                        v12_41.c("--当前没有修改，无需改动");
                        return;
                    } else {
                        p11.j0().A = 0;
                        return;
                    }
                }
            default:
        }
        return;
    }

    private final void getList()
    {
        java.util.List v0_1 = new java.util.ArrayList();
        v0_1.add(new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(1, this.b0("已选关键词")));
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v1_0 = new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(3, this.b0("添加View¥¥##"));
        this.F = v1_0;
        if (this.z) {
            v0_1.add(v1_0);
        }
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v1_1 = this.D;
        if ((v1_1 != null) && (!v1_1.isEmpty())) {
            com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v1_5 = this.D.iterator();
            while (v1_5.hasNext()) {
                v0_1.add(new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(3, ((com.yunke.repository.db.table.TokerTiktokLabelModel) v1_5.next())));
            }
        }
        v0_1.add(new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(2, this.b0("所有关键词")));
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v2_7 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "mContext");
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v1_11 = com.yunke.repository.db.AppDB.Companion.get(v2_7).getTokerTiktokLabelHistoryDao().queryLookHistoryBeanList(0, this.E);
        if ((v1_11 != null) && (!v1_11.isEmpty())) {
            com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v2_11 = v1_11.iterator();
            while (v2_11.hasNext()) {
                v0_1.add(new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(4, ((com.yunke.repository.db.table.TokerTiktokLabelModel) v2_11.next())));
            }
        }
        com.yunke.util.j.a("抖音拓客评论筛选词1", com.yunke.util.GsonUtils.a.d(v1_11));
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v1_14 = this.w;
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v2_14 = 0;
        if (v1_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_14 = 0;
        }
        v1_14.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v0_1));
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v1_15 = this.w;
        if (v1_15 != null) {
            v2_14 = v1_15;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2_14.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v0_1));
        return;
    }

    private static final boolean h0(android.widget.EditText p5, com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment p6, int p7, android.view.View p8, android.widget.TextView p9, int p10, android.view.KeyEvent p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$editText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$view");
        if (p10 != 4) {
            return 0;
        } else {
            com.yunke.repository.db.table.TokerTiktokLabelModel v9_2 = p5.getText().toString();
            if (!android.text.TextUtils.isEmpty(v9_2)) {
                String v2_1 = new StringBuilder();
                v2_1.append("inputContent:");
                v2_1.append(v9_2);
                com.yunke.util.LogUtils.a.c(v2_1.toString());
                com.yunke.repository.db.table.TokerTiktokLabelModel v9_4 = p6.b0(v9_2);
                java.util.List v10_3 = p6.w;
                if (v10_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v10_3 = 0;
                }
                v10_3.getData().add((p7 + 1), new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(3, v9_4));
                p6.A = 1;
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

    private final void i0(int p5, int p6)
    {
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v0_0 = this.w;
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v0_1 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) v0_0.getData().get(p5));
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
        com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter v0_2 = this.w;
        if (v0_2 != null) {
            v1 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1.notifyItemMoved(p5, p6);
        return;
    }

    private final void j0()
    {
        String v0_1 = new java.util.ArrayList();
        String v1_0 = com.yunke.helper.ui.tiktok.TiktokMaterialLabelUtil.a;
        String v2_2 = this.w;
        StringBuilder v3_0 = 0;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_2 = 0;
        }
        String v2_1 = v1_0.f(v2_2.getData(), this.E);
        String v5_1 = this.w;
        if (v5_1 != null) {
            v3_0 = v5_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        String v1_1 = v1_0.d(v3_0.getData(), this.E);
        StringBuilder v3_2 = this.x;
        if (v3_2 != null) {
            v3_2.a(v2_1);
        }
        v0_1.addAll(v2_1);
        v0_1.addAll(v1_1);
        StringBuilder v3_3 = com.yunke.repository.db.AppDB.Companion;
        android.app.Application v4_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
        v3_3.get(v4_1).getTokerTiktokLabelHistoryDao().delTypeList(this.E);
        if (!v0_1.isEmpty()) {
            android.app.Application v4_5 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "mContext");
            v3_3.get(v4_5).getTokerTiktokLabelHistoryDao().insertAll(v0_1);
            StringBuilder v3_6 = com.yunke.util.GsonUtils.a;
            String v2_3 = v3_6.d(v2_1);
            String v1_2 = v3_6.d(v1_1);
            String v0_2 = v3_6.d(v0_1);
            StringBuilder v3_8 = new StringBuilder();
            v3_8.append(v2_3);
            v3_8.append("---");
            v3_8.append(v1_2);
            v3_8.append("---");
            v3_8.append(v0_2);
            com.yunke.util.j.a("抖音拓客评论筛选词", v3_8.toString());
            return;
        } else {
            return;
        }
    }

    private final void l0(android.view.View p8, int p9, int p10)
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
        android.view.animation.TranslateAnimation v9_3 = this.c0(((float) (p9 - p8.getLeft())), ((float) (p10 - p8.getTop())));
        p8.setVisibility(4);
        v1_1.startAnimation(v9_3);
        v9_3.setAnimationListener(new com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment$startAnimation$1(v0_2, v1_1, p8));
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.ImageView) this.findViewById(2131363491)).setOnClickListener(new com.yunke.helper.ui.tiktok.e(this));
        this.C = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.d0();
        this.getList();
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
        this.i0(p4, p5);
        return;
    }

    public final void a0(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.D = kotlin.collections.CollectionsKt.toMutableList(p2);
        return;
    }

    public final com.yunke.repository.db.table.TokerTiktokLabelModel b0(String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "name");
        com.yunke.repository.db.table.TokerTiktokLabelModel v1_0 = new com.yunke.repository.db.table.TokerTiktokLabelModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        v1_0.setName(p15);
        v1_0.setSort(1);
        return v1_0;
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
        this.i0(p3, p4);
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

    public boolean e(int p2)
    {
        int v0_0 = this.w;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        return v0_0.canMove(p2);
    }

    public final void e0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        this.z = 1;
        this.E = p2;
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
                    this.i0(p4, p5);
                }
            }
            return;
        } else {
            return;
        }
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
        return this.G;
    }

    public final String getTypeStr()
    {
        return this.E;
    }

    public final com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment k0(com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.x = p2;
        return this;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.G = p2;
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
        this.j0();
        return;
    }
}
