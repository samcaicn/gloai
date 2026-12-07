package com.yunke.helper.ui.home.adapter.provider;
public final class TaskAddFriendsProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskAddFriendsProvider()
    {
        return;
    }

    public TaskAddFriendsProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.helper.entity.TaskMultiEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        if (!android.text.TextUtils.equals(p5.getTaskEntity().getTaskTypeQ(), "1")) {
            p4.setText(2131364978, "手机号总个数");
            p4.setTextColor(2131365977, androidx.core.content.ContextCompat.getColor(this.getContext(), 2131100682));
            p4.setBackgroundResource(2131365977, 2131233112);
        } else {
            p4.setText(2131364978, "手机号/微信号总个数");
            p4.setTextColor(2131365977, androidx.core.content.ContextCompat.getColor(this.getContext(), 2131100683));
            p4.setBackgroundResource(2131365977, 2131233113);
        }
        String v5_6 = String.format("%s / %s", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(p5.getTaskEntity().getDoneQuan()), Integer.valueOf(p5.getTaskEntity().getTaskQuan())}), 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "format(format, *args)");
        p4.setText(2131364979, v5_6);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 6;
    }

    public int getLayoutId()
    {
        return 2131559703;
    }
}
