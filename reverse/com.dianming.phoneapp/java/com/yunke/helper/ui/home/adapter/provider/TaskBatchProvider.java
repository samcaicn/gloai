package com.yunke.helper.ui.home.adapter.provider;
public final class TaskBatchProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskBatchProvider()
    {
        return;
    }

    public TaskBatchProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p12, com.yunke.helper.entity.TaskMultiEntity p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "item");
        if (!kotlin.jvm.internal.Intrinsics.areEqual("7", p13.getTaskEntity().getTaskType())) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual("8", p13.getTaskEntity().getTaskType())) {
                if (kotlin.jvm.internal.Intrinsics.areEqual("9", p13.getTaskEntity().getTaskType())) {
                    p12.setImageResource(2131363351, 2131231367);
                    Integer v0_17 = p13.getTaskEntity().getTaskQuan();
                    StringBuilder v8_4 = new StringBuilder();
                    v8_4.append("涉及到");
                    v8_4.append(v0_17);
                    v8_4.append("个好友数据");
                    p12.setText(2131365280, v8_4.toString());
                    String v13_14 = String.format("%s / %s", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(p13.getTaskEntity().getDoneQuan()), Integer.valueOf(p13.getTaskEntity().getTaskQuan())}), 2));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_14, "format(format, *args)");
                    p12.setText(2131365942, v13_14);
                }
                return;
            } else {
                p12.setImageResource(2131363351, 2131231367);
                Integer v0_25 = p13.getTaskEntity().getTaskQuan();
                StringBuilder v8_6 = new StringBuilder();
                v8_6.append("涉及到");
                v8_6.append(v0_25);
                v8_6.append("个好友数据");
                p12.setText(2131365280, v8_6.toString());
                String v13_2 = String.format("%s / %s", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(p13.getTaskEntity().getDoneQuan()), Integer.valueOf(p13.getTaskEntity().getTaskQuan())}), 2));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_2, "format(format, *args)");
                p12.setText(2131365942, v13_2);
                return;
            }
        } else {
            p12.setImageResource(2131363351, 2131231368);
            Integer v0_4 = p13.getTaskEntity().getTaskQuan();
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("涉及到");
            v8_1.append(v0_4);
            v8_1.append("个好友数据");
            p12.setText(2131365280, v8_1.toString());
            String v13_8 = String.format("%s / %s", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(p13.getTaskEntity().getDoneQuan()), Integer.valueOf(p13.getTaskEntity().getTaskQuan())}), 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_8, "format(format, *args)");
            p12.setText(2131365942, v13_8);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 0;
    }

    public int getLayoutId()
    {
        return 2131559704;
    }
}
