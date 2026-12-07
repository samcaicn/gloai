package com.yunke.helper.ui.wxWindows.adapter.provider;
public final class ItemLastMessageFileProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static ItemLastMessageFileProvider()
    {
        return;
    }

    public ItemLastMessageFileProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.helper.entity.LastMessageMqttItemEntity p10)
    {
        int v10_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        String v0_2 = p10.getFile_url().substring((kotlin.text.StringsKt.lastIndexOf$default(p10.getFile_url(), "/", 0, 0, 6, 0) + 1), kotlin.text.StringsKt.lastIndexOf$default(p10.getFile_url(), ".", 0, 0, 6, 0));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "this as java.lang.String…ing(startIndex, endIndex)");
        String v1_4 = new StringBuilder();
        v1_4.append("「");
        v1_4.append(v0_2);
        v1_4.append("」");
        String v0_4 = v1_4.toString();
        String v1_5 = p10.getAnswer();
        String v2_5 = new StringBuilder();
        v2_5.append(v0_4);
        v2_5.append(v1_5);
        String v1_6 = v2_5.toString();
        String v2_7 = new android.text.SpannableStringBuilder(v1_6);
        v2_7.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#247EFF")), 0, v0_4.length(), 33);
        v2_7.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#333333")), v0_4.length(), v1_6.length(), 33);
        p9.setText(2131365517, p10.getAnswer());
        int v10_3 = p10.getFile_url().substring((kotlin.text.StringsKt.lastIndexOf$default(p10.getFile_url(), ".", 0, 0, 6, 0) + 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "this as java.lang.String).substring(startIndex)");
        int v10_4 = com.yunke.helper.ui.wxWindows.FileBigEnum.c.a(v10_3);
        if (v10_4 == 0) {
            v10_5 = 2131232203;
        } else {
            v10_5 = v10_4.intValue();
        }
        p9.setImageResource(2131363584, v10_5);
        p9.setText(2131365301, "文件内容不可编辑");
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.LastMessageMqttItemEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 3;
    }

    public int getLayoutId()
    {
        return 2131559638;
    }
}
