package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class TaskDetailsPhraseryProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskDetailsPhraseryProvider()
    {
        return;
    }

    public TaskDetailsPhraseryProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.entity.TaskMultiEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        if (p7.getTaskEntity() != null) {
            java.util.Iterator v7_1 = p7.getTaskEntity().getPhrasery();
            if (v7_1 != null) {
                java.util.Iterator v7_2 = v7_1.getMsgs();
                if ((v7_2 != null) && (v7_2.size() != 0)) {
                    android.widget.LinearLayout v6_2 = ((android.widget.LinearLayout) p6.getView(2131364175));
                    v6_2.removeAllViews();
                    if (!v7_2.isEmpty()) {
                        java.util.Iterator v7_3 = v7_2.iterator();
                        while (v7_3.hasNext()) {
                            String v0_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_3.next());
                            com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v1_0 = v0_8.getType();
                            if (v1_0 != null) {
                                switch (v1_0.hashCode()) {
                                    case 49:
                                        if (v1_0.equals("1")) {
                                            com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v1_12 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextGroupView(this.getContext());
                                            String v0_1 = v0_8.getContent();
                                            if (v0_1 != null) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "it.content ?: \"\"");
                                            } else {
                                                v0_1 = "";
                                            }
                                            v1_12.updateView("", v0_1);
                                            v6_2.addView(v1_12);
                                        }
                                        break;
                                    case 50:
                                        if (v1_0.equals("2")) {
                                            com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v1_9 = new com.yunke.helper.ui.materialHome.view.MaterialNewsPicGroupView(this.getContext());
                                            String v0_12 = v0_8.getContent();
                                            if (v0_12 != null) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "it.content ?: \"\"");
                                            } else {
                                                v0_12 = "";
                                            }
                                            v1_9.updateView("", v0_12);
                                            v6_2.addView(v1_9);
                                        }
                                        break;
                                    case 51:
                                        if (v1_0.equals("3")) {
                                            com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v1_6 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView(this.getContext());
                                            String v0_11 = v0_8.getContent();
                                            if (v0_11 != null) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "it.content ?: \"\"");
                                            } else {
                                                v0_11 = "";
                                            }
                                            v1_6.updateView("", v0_11);
                                            v6_2.addView(v1_6);
                                        }
                                        break;
                                    case 52:
                                    default:
                                        break;
                                    case 53:
                                        if (v1_0.equals("5")) {
                                            com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v1_3 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView(this.getContext());
                                            String v2_3 = v0_8.getDesc();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "it.desc");
                                            v1_3.updateViewNew(v2_3, v0_8.getDesc());
                                            v6_2.addView(v1_3);
                                        }
                                        break;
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
        return 2131559612;
    }
}
