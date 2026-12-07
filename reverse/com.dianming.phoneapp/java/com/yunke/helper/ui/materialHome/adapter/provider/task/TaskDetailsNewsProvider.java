package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class TaskDetailsNewsProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskDetailsNewsProvider()
    {
        return;
    }

    public TaskDetailsNewsProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p8, com.yunke.helper.entity.TaskMultiEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        p8.setGone(2131362621, 1);
        p8.setGone(2131362707, 1);
        java.util.Iterator v0_3 = p9.getTaskEntity().getMaterial().getMsgs();
        p8.setText(2131365770, "");
        android.widget.LinearLayout v8_2 = ((android.widget.LinearLayout) p8.getView(2131364175));
        v8_2.removeAllViews();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "msgsList");
        java.util.Iterator v0_5 = v0_3.iterator();
        while (v0_5.hasNext()) {
            String v1_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_5.next());
            String v3_7 = v1_8.getType();
            if (v3_7 != null) {
                com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v4_5 = v3_7.hashCode();
                if (v4_5 == 1568) {
                    if (!v3_7.equals("11")) {
                    }
                } else {
                    switch (v4_5) {
                        case 49:
                            if (!v3_7.equals("1")) {
                            }
                            break;
                        case 50:
                            if (v3_7.equals("2")) {
                                String v3_3 = new com.yunke.helper.ui.materialHome.view.MaterialNewsPicGroupView(this.getContext());
                                String v1_1 = v1_8.getContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "it.content");
                                v3_3.updateView("", v1_1);
                                v8_2.addView(v3_3);
                            }
                            break;
                        case 51:
                            if (v3_7.equals("3")) {
                                String v3_0 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView(this.getContext());
                                String v1_0 = v1_8.getContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "it.content");
                                v3_0.updateView("", v1_0);
                                v8_2.addView(v3_0);
                            }
                            break;
                        case 52:
                            if (!v3_7.equals("4")) {
                            }
                            break;
                        case 53:
                            if (v3_7.equals("5")) {
                                String v3_15;
                                if (!p9.getTaskEntity().isPhraserySource()) {
                                    v3_15 = v1_8.getDesc();
                                } else {
                                    v3_15 = v1_8.getContent();
                                }
                                if (android.text.TextUtils.isEmpty(v3_15)) {
                                    v3_15 = v1_8.getContent();
                                }
                                com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v4_13 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView(this.getContext());
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_15, "contentStr");
                                v4_13.updateViewNew(v3_15, v1_8.getDesc());
                                v8_2.addView(v4_13);
                            }
                            break;
                        case 54:
                            if (v3_7.equals("6")) {
                                String v3_11 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView(this.getContext());
                                String v1_10 = v1_8.getContent();
                                if (v1_10 != null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "it.content?:\"\"");
                                } else {
                                    v1_10 = "";
                                }
                                v3_11.setVoiceView(v1_10);
                                v8_2.addView(v3_11);
                            }
                            break;
                        default:
                    }
                }
                String v3_6 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextGroupView(this.getContext());
                String v1_2 = v1_8.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "it.content");
                v3_6.updateView("", v1_2);
                v8_2.addView(v3_6);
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
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.i();
    }

    public int getLayoutId()
    {
        return 2131559609;
    }
}
