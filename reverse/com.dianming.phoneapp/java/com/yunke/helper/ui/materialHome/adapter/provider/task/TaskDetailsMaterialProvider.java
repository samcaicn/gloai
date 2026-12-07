package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class TaskDetailsMaterialProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskDetailsMaterialProvider()
    {
        return;
    }

    public TaskDetailsMaterialProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.entity.TaskMultiEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        p6.setGone(2131362621, 1);
        java.util.Iterator v7_2 = p7.getTaskEntity().getMaterial().getMsgs();
        if ((v7_2 != null) && (v7_2.size() != 0)) {
            android.widget.LinearLayout v6_2 = ((android.widget.LinearLayout) p6.getView(2131364175));
            v6_2.removeAllViews();
            java.util.Iterator v7_3 = v7_2.iterator();
            while (v7_3.hasNext()) {
                String v0_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_3.next());
                com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v1_0 = v0_6.getType();
                if (v1_0 != null) {
                    switch (v1_0.hashCode()) {
                        case 49:
                            if (v1_0.equals("1")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v1_13 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextGroupView(this.getContext());
                                String v0_11 = v0_6.getContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "it.content");
                                v1_13.updateView("", v0_11);
                                v1_13.hidePhoto();
                                v6_2.addView(v1_13);
                            }
                            break;
                        case 50:
                            if (v1_0.equals("2")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v1_10 = new com.yunke.helper.ui.materialHome.view.MaterialImageGroupView(this.getContext());
                                String v0_10 = v0_6.getPics();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "it.pics");
                                v1_10.c(v0_10);
                                v6_2.addView(v1_10);
                            }
                            break;
                        case 51:
                            if (v1_0.equals("3")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v1_7 = new com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView(this.getContext());
                                String v0_9 = v0_6.getFirstVideoUrl();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "it.firstVideoUrl");
                                v1_7.updateView(v0_9);
                                v6_2.addView(v1_7);
                            }
                            break;
                        case 52:
                        default:
                            break;
                        case 53:
                            if (v1_0.equals("5")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v1_3 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView(this.getContext());
                                String v2_3 = v0_6.getContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "it.content");
                                v1_3.updateView("", v2_3, v0_6.getDesc());
                                v1_3.hidePhoto();
                                v6_2.addView(v1_3);
                            }
                            break;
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
        return 2131559607;
    }
}
