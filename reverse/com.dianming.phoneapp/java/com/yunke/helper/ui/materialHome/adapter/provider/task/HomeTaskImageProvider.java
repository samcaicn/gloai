package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class HomeTaskImageProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeTaskImageProvider()
    {
        return;
    }

    public HomeTaskImageProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p19, com.yunke.helper.entity.TaskMultiEntity p20)
    {
        int v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "item");
        int v1_4 = com.yunke.util.LogUtils.a;
        v1_4.c("----HomeTaskImageProvider-----immmmm");
        com.yunke.common.net.entity.TaskEntity v2_0 = p20.getTaskEntity();
        if (v2_0.getPics() == null) {
            v3_1 = 0;
        } else {
            v3_1 = v2_0.getPics().size();
        }
        int v7_3;
        if (v3_1 > 4) {
            v7_3 = 0;
        } else {
            v7_3 = 1;
        }
        int v7_4;
        p19.setGone(2131365696, v7_3);
        if (v3_1 <= 4) {
            v7_4 = "#00000000";
        } else {
            v7_4 = "#80000000";
        }
        int v7_6;
        p19.setBackgroundColor(2131365696, android.graphics.Color.parseColor(v7_4));
        if (v3_1 <= 4) {
            v7_6 = "";
        } else {
            v7_6 = Integer.valueOf(v3_1);
        }
        com.yunke.helper.ui.materialHome.adapter.provider.task.HomeTaskImageProvider v9_1 = new StringBuilder();
        v9_1.append("共");
        v9_1.append(v7_6);
        v9_1.append("张");
        p19.setText(2131365696, v9_1.toString());
        if (v3_1 <= 1) {
            p19.setGone(2131363282, 1);
            p19.setGone(2131363663, 0);
            if (v3_1 == 1) {
                com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, this.getContext(), ((String) v2_0.getPics().get(0)), ((android.widget.ImageView) p19.getView(2131363663)), 1084227584, 0, 16, 0);
            }
        } else {
            com.yunke.helper.ui.materialHome.adapter.provider.task.HomeTaskImageProvider v9_4 = new StringBuilder();
            v9_4.append("taskEntity.pics.size: ");
            v9_4.append(v3_1);
            v1_4.c(v9_4.toString());
            p19.setGone(2131363282, 0);
            p19.setGone(2131363663, 1);
            int v1_1 = 0;
            while (v1_1 < 4) {
                String v8_3 = new StringBuilder();
                v8_3.append("i in 0--");
                v8_3.append(v1_1);
                com.yunke.util.LogUtils.a.c(v8_3.toString());
                android.widget.ImageView v13_2 = this.b(p19, v1_1);
                if (v13_2 != null) {
                    if ((v3_1 - 1) < v1_1) {
                        v13_2.setVisibility(8);
                    } else {
                        v13_2.setVisibility(0);
                        com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, this.getContext(), ((String) v2_0.getPics().get(v1_1)), v13_2, 1084227584, 0, 16, 0);
                    }
                }
                v1_1++;
            }
        }
        return;
    }

    public final android.widget.ImageView b(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        if (p3 == 0) {
            return ((android.widget.ImageView) p2.getView(2131363396));
        } else {
            if (p3 == 1) {
                return ((android.widget.ImageView) p2.getView(2131363397));
            } else {
                if (p3 == 2) {
                    return ((android.widget.ImageView) p2.getView(2131363398));
                } else {
                    if (p3 == 3) {
                        return ((android.widget.ImageView) p2.getView(2131363399));
                    } else {
                        return 0;
                    }
                }
            }
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.f();
    }

    public int getLayoutId()
    {
        return 2131559616;
    }
}
