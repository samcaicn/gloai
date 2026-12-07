package com.yunke.helper.ui.materialHome.adapter.provider;
public final class HomeMaterialNewsProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeMaterialNewsProvider()
    {
        return;
    }

    public HomeMaterialNewsProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.common.net.entity.MaterialPageListEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        String v7_4 = p7.getMsgs();
        p6.setText(2131365770, "");
        android.widget.LinearLayout v0_2 = ((android.widget.LinearLayout) p6.getView(2131364175));
        v0_2.removeAllViews();
        if (com.yunke.helper.u0.a(0)) {
            p6.setGone(2131362621, 1);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "msgsList");
        java.util.Iterator v6_2 = v7_4.iterator();
        while (v6_2.hasNext()) {
            String v7_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6_2.next());
            com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v2_3 = v7_3.getType();
            if (v2_3 != null) {
                switch (v2_3.hashCode()) {
                    case 49:
                        if (v2_3.equals("1")) {
                            com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v2_15 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextGroupView(this.getContext());
                            String v7_8 = v7_3.getContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "it.content");
                            v2_15.updateView("", v7_8);
                            v0_2.addView(v2_15);
                        }
                        break;
                    case 50:
                        if (v2_3.equals("2")) {
                            com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v2_12 = new com.yunke.helper.ui.materialHome.view.MaterialNewsPicGroupView(this.getContext());
                            String v7_7 = v7_3.getContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_7, "it.content");
                            v2_12.updateView("", v7_7);
                            v0_2.addView(v2_12);
                        }
                        break;
                    case 51:
                        if (v2_3.equals("3")) {
                            com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v2_9 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVideoGroupView(this.getContext());
                            String v7_6 = v7_3.getContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "it.content");
                            v2_9.updateView("", v7_6);
                            v0_2.addView(v2_9);
                        }
                        break;
                    case 52:
                    default:
                        break;
                    case 53:
                        if (v2_3.equals("5")) {
                            com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView v2_6 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView(this.getContext());
                            String v3_4 = v7_3.getContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "it.content");
                            v2_6.updateView("", v3_4, v7_3.getDesc());
                            v0_2.addView(v2_6);
                        }
                        break;
                }
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.MaterialPageListEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559609;
    }
}
