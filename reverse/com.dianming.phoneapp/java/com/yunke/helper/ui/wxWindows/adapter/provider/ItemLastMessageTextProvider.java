package com.yunke.helper.ui.wxWindows.adapter.provider;
public final class ItemLastMessageTextProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static ItemLastMessageTextProvider()
    {
        return;
    }

    public ItemLastMessageTextProvider()
    {
        return;
    }

    public static synthetic void a(android.widget.TextView p0, com.yunke.helper.entity.LastMessageMqttItemEntity p1, android.widget.TextView p2, android.widget.TextView p3)
    {
        com.yunke.helper.ui.wxWindows.adapter.provider.ItemLastMessageTextProvider.d(p0, p1, p2, p3);
        return;
    }

    public static synthetic void b(android.widget.TextView p0, android.widget.TextView p1, com.yunke.helper.entity.LastMessageMqttItemEntity p2, android.widget.TextView p3, android.view.View p4)
    {
        com.yunke.helper.ui.wxWindows.adapter.provider.ItemLastMessageTextProvider.e(p0, p1, p2, p3, p4);
        return;
    }

    private static final void d(android.widget.TextView p5, com.yunke.helper.entity.LastMessageMqttItemEntity p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$tvMessage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "$tvMessageLast");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$tvPull");
        int v0_6 = p5.getLayout();
        if (v0_6 != 0) {
            if (v0_6.getLineCount() <= 3) {
                p8.setVisibility(8);
                p7.setVisibility(8);
                p5.setText(p6.getAnswer());
                p5.setMovementMethod(0);
                return;
            } else {
                int v0_3 = v0_6.getLineEnd(1);
                String v2_2 = p6.getAnswer().substring(0, v0_3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "this as java.lang.String…ing(startIndex, endIndex)");
                p5.setText(kotlin.text.StringsKt.trimEnd(v2_2).toString());
                String v5_2 = p6.getAnswer().substring(v0_3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "this as java.lang.String).substring(startIndex)");
                p7.setText(kotlin.text.StringsKt.trimStart(v5_2).toString());
                p8.setVisibility(0);
                p7.setVisibility(0);
                p8.setSelected(1);
                return;
            }
        } else {
            return;
        }
    }

    private static final void e(android.widget.TextView p2, android.widget.TextView p3, com.yunke.helper.entity.LastMessageMqttItemEntity p4, android.widget.TextView p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$tvPull");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$tvMessage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$tvMessageLast");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2.getText().toString(), "展开全文")) {
            p2.setText("展开全文");
            String v4_2 = p4.getAnswer().substring(0, p3.getLayout().getLineEnd(1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "this as java.lang.String…ing(startIndex, endIndex)");
            p3.setText(kotlin.text.StringsKt.trimEnd(v4_2).toString());
            p5.setVisibility(0);
        } else {
            p2.setText("收起");
            p3.setText(p4.getAnswer());
            p5.setVisibility(8);
        }
        p2.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p2.getText().toString(), "展开全文"));
        return;
    }

    public void c(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.entity.LastMessageMqttItemEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        android.widget.TextView v0_4 = ((android.widget.TextView) p6.getView(2131365535));
        android.widget.TextView v1_1 = ((android.widget.TextView) p6.getView(2131365727));
        android.widget.TextView v2_2 = ((android.widget.TextView) p6.getView(2131365517));
        p6.setGone(2131365759, (p7.getEdit() ^ 1));
        p6.setGone(2131365296, (p7.getEdit() ^ 1));
        v2_2.setText(p7.getAnswer());
        v2_2.post(new g3.a(v2_2, p7, v0_4, v1_1));
        v1_1.setOnClickListener(new g3.b(v1_1, v2_2, p7, v0_4));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.c(p1, ((com.yunke.helper.entity.LastMessageMqttItemEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559640;
    }
}
