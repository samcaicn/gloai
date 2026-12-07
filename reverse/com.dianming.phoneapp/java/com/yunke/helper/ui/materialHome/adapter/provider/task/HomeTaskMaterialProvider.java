package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class HomeTaskMaterialProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeTaskMaterialProvider()
    {
        return;
    }

    public HomeTaskMaterialProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p7, com.yunke.helper.entity.TaskMultiEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        java.util.Iterator v8_4 = p8.getTaskEntity().getMaterial().getMsgs();
        if ((v8_4 != null) && (v8_4.size() != 0)) {
            android.widget.LinearLayout v7_2 = ((android.widget.LinearLayout) p7.getView(2131364175));
            v7_2.removeAllViews();
            java.util.Iterator v8_1 = v8_4.iterator();
            while (v8_1.hasNext()) {
                String v0_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v8_1.next());
                com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView v1_0 = v0_6.getType();
                if (v1_0 != null) {
                    String v2_0 = v1_0.hashCode();
                    if (v2_0 == 53) {
                        if (v1_0.equals("5")) {
                            com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView v1_3 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView(this.getContext());
                            String v2_3 = v0_6.getContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "it.content");
                            v1_3.updateView("", v2_3, v0_6.getDesc());
                            v1_3.hidePhoto();
                            v7_2.addView(v1_3);
                            v7_2.requestLayout();
                        }
                    } else {
                        if (v2_0 == 1568) {
                            if (!v1_0.equals("11")) {
                            }
                        } else {
                            switch (v2_0) {
                                case 49:
                                    if (!v1_0.equals("1")) {
                                    }
                                    break;
                                case 50:
                                    if (v1_0.equals("2")) {
                                        com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView v1_10 = new com.yunke.helper.ui.materialHome.view.MaterialImageGroupView(this.getContext());
                                        String v0_9 = v0_6.getPics();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "it.pics");
                                        v1_10.c(v0_9);
                                        v7_2.addView(v1_10);
                                        v7_2.requestLayout();
                                    }
                                    break;
                                case 51:
                                    if (v1_0.equals("3")) {
                                        com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView v1_7 = new com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView(this.getContext());
                                        String v0_8 = v0_6.getFirstVideoUrl();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "it.firstVideoUrl");
                                        v1_7.updateView(v0_8);
                                        v7_2.addView(v1_7);
                                        v7_2.requestLayout();
                                    }
                                    break;
                                default:
                            }
                        }
                        com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView v1_13 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextGroupView(this.getContext());
                        String v0_10 = v0_6.getContent();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "it.content");
                        v1_13.updateView("", v0_10);
                        v7_2.addView(v1_13);
                        v7_2.requestLayout();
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
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.h();
    }

    public int getLayoutId()
    {
        return 2131559618;
    }
}
