package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class HomeTaskNewsProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeTaskNewsProvider()
    {
        return;
    }

    public HomeTaskNewsProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p7, com.yunke.helper.entity.TaskMultiEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        java.util.Iterator v8_4 = p8.getTaskEntity().getMaterial().getMsgs();
        String v0_1 = v8_4.size();
        String v1_1 = new StringBuilder();
        v1_1.append("- 该组对话共包含");
        v1_1.append(v0_1);
        v1_1.append("条消息 -");
        p7.setText(2131365604, v1_1.toString());
        p7.setText(2131365207, "");
        android.widget.LinearLayout v7_2 = ((android.widget.LinearLayout) p7.getView(2131364175));
        v7_2.removeAllViews();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "msgsList");
        java.util.Iterator v8_1 = v8_4.iterator();
        while (v8_1.hasNext()) {
            String v0_11 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v8_1.next());
            com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView v2_4 = v0_11.getType();
            if (v2_4 != null) {
                android.content.Context v3_2 = v2_4.hashCode();
                if (v3_2 == 53) {
                    if (v2_4.equals("5")) {
                        com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView v2_7 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView(this.getContext());
                        android.content.Context v3_5 = v0_11.getContent();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "it.content");
                        v2_7.updateView("", v3_5, v0_11.getDesc());
                        v7_2.addView(v2_7);
                        v7_2.requestLayout();
                    }
                } else {
                    if (v3_2 == 1568) {
                        if (!v2_4.equals("11")) {
                        }
                    } else {
                        switch (v3_2) {
                            case 49:
                                if (!v2_4.equals("1")) {
                                }
                                break;
                            case 50:
                                if (v2_4.equals("2")) {
                                    com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView v2_14 = new com.yunke.helper.ui.materialHome.view.MaterialNewsPicGroupView(this.getContext());
                                    String v0_14 = v0_11.getContent();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "it.content");
                                    v2_14.updateView("", v0_14);
                                    v7_2.addView(v2_14);
                                    v7_2.requestLayout();
                                }
                                break;
                            case 51:
                                if (v2_4.equals("3")) {
                                    com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView v2_11 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView(this.getContext());
                                    String v0_13 = v0_11.getContent();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "it.content");
                                    v2_11.updateView("", v0_13);
                                    v7_2.addView(v2_11);
                                    v7_2.requestLayout();
                                }
                                break;
                            default:
                        }
                    }
                    com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView v2_2 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextGroupView(this.getContext());
                    String v0_2 = v0_11.getContent();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "it.content");
                    v2_2.updateView("", v0_2);
                    v7_2.addView(v2_2);
                    v7_2.requestLayout();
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
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.i();
    }

    public int getLayoutId()
    {
        return 2131559619;
    }
}
