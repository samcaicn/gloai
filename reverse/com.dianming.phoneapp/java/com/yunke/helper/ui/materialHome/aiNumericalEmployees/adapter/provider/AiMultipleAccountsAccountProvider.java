package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.provider;
public final class AiMultipleAccountsAccountProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiMultipleAccountsAccountProvider()
    {
        return;
    }

    public AiMultipleAccountsAccountProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.repository.db.table.AppInstanceModel p6)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        int v0_10 = p6.getErrorType();
        if (v0_10 == 1) {
            v0_1 = "未登录";
        } else {
            if (v0_10 == 2) {
                v0_1 = "获取失败";
            } else {
                if (v0_10 == 3) {
                    v0_1 = "暂无";
                } else {
                    if (v0_10 == 4) {
                        v0_1 = "未安装";
                    } else {
                        v0_1 = p6.getName();
                    }
                }
            }
        }
        com.yunke.common.h v1_0;
        p5.setText(2131365595, v0_1);
        int v3_4 = ((android.widget.TextView) p5.getView(2131365595));
        v3_4.setText(v0_1);
        v3_4.setSelected(p6.getSelect());
        p5.setGone(2131363478, (p6.getSelect() ^ 1));
        int v0_7 = p5.getView(2131363770);
        if ((p6.getErrorType() != 1) && (p6.getErrorType() != 2)) {
            v1_0 = 8;
        } else {
            v1_0 = 0;
        }
        Integer v6_2;
        ((android.widget.ImageView) v0_7).setVisibility(v1_0);
        com.yunke.common.h v1_2 = ((android.widget.ImageView) p5.getView(2131363452));
        v1_2.setScaleType(android.widget.ImageView$ScaleType.CENTER_CROP);
        v1_2.setImageDrawable(0);
        com.yunke.common.h v1_3 = com.yunke.common.h.a();
        android.content.Context v2_3 = this.getContext();
        if (!p6.getSelect()) {
            v6_2 = 2131232180;
        } else {
            v6_2 = 2131232182;
        }
        v1_3.h(v2_3, Integer.valueOf(v6_2), ((android.widget.ImageView) p5.getView(2131363452)));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.repository.db.table.AppInstanceModel) p2));
        return;
    }

    public int getItemViewType()
    {
        return 2;
    }

    public int getLayoutId()
    {
        return 2131559535;
    }
}
