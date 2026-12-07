package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class TaskHomePhraseryProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskHomePhraseryProvider()
    {
        return;
    }

    public TaskHomePhraseryProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p7, com.yunke.helper.entity.TaskMultiEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        if (p8.getTaskEntity() != null) {
            java.util.Iterator v8_1 = p8.getTaskEntity().getPhrasery();
            if (v8_1 != null) {
                android.content.Context v0_3 = v8_1.getMsgs();
                if ((v0_3 != null) && (v0_3.size() != 0)) {
                    java.util.Iterator v8_4;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_1.getCompanyCode(), "personal")) {
                        v8_4 = 2131231571;
                    } else {
                        v8_4 = 2131231570;
                    }
                    java.util.Iterator v8_6;
                    p7.setImageResource(2131363770, v8_4);
                    if (v0_3.size() > 2) {
                        v8_6 = 0;
                    } else {
                        v8_6 = 1;
                    }
                    java.util.Iterator v8_9;
                    p7.setGone(2131365573, v8_6);
                    android.widget.LinearLayout v7_2 = ((android.widget.LinearLayout) p7.getView(2131364175));
                    v7_2.removeAllViews();
                    if (v0_3.size() <= 2) {
                        v8_9 = kotlin.collections.CollectionsKt.toMutableList(v0_3);
                    } else {
                        v8_9 = kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.take(v0_3, 2));
                    }
                    if (!v8_9.isEmpty()) {
                        java.util.Iterator v8_11 = v8_9.iterator();
                        while (v8_11.hasNext()) {
                            android.content.Context v0_10 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v8_11.next());
                            com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView v1_11 = v0_10.getType();
                            if (v1_11 != null) {
                                android.content.Context v2_6 = v1_11.hashCode();
                                android.content.Context v4 = "";
                                if (v2_6 == 53) {
                                    if (v1_11.equals("5")) {
                                        com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView v1_14 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView(this.getContext());
                                        android.content.Context v2_9 = v0_10.getDesc();
                                        if (v2_9 != null) {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "it.desc ?: \"\"");
                                            v4 = v2_9;
                                        }
                                        v1_14.updateViewNew(v4, v0_10.getDesc());
                                        v7_2.addView(v1_14);
                                    }
                                } else {
                                    if (v2_6 == 1568) {
                                        if (!v1_11.equals("11")) {
                                        }
                                    } else {
                                        switch (v2_6) {
                                            case 49:
                                                if (!v1_11.equals("1")) {
                                                }
                                                break;
                                            case 50:
                                                if (v1_11.equals("2")) {
                                                    com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView v1_3 = new com.yunke.helper.ui.materialHome.view.MaterialNewsPicGroupView(this.getContext());
                                                    android.content.Context v0_2 = v0_10.getContent();
                                                    if (v0_2 != null) {
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "it.content ?: \"\"");
                                                    } else {
                                                        v0_2 = "";
                                                    }
                                                    v1_3.updateView("", v0_2);
                                                    v7_2.addView(v1_3);
                                                }
                                                break;
                                            case 51:
                                                if (v1_11.equals("3")) {
                                                    com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView v1_0 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView(this.getContext());
                                                    android.content.Context v0_1 = v0_10.getContent();
                                                    if (v0_1 != null) {
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "it.content ?: \"\"");
                                                    } else {
                                                        v0_1 = "";
                                                    }
                                                    v1_0.updateView("", v0_1);
                                                    v7_2.addView(v1_0);
                                                }
                                                break;
                                            default:
                                        }
                                    }
                                    com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView v1_6 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextGroupView(this.getContext());
                                    android.content.Context v0_4 = v0_10.getContent();
                                    if (v0_4 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "it.content ?: \"\"");
                                    } else {
                                        v0_4 = "";
                                    }
                                    v1_6.updateView("", v0_4);
                                    v7_2.addView(v1_6);
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.j();
    }

    public int getLayoutId()
    {
        return 2131559620;
    }
}
