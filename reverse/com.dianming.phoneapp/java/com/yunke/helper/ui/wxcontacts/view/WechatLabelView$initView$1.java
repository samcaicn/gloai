package com.yunke.helper.ui.wxcontacts.view;
public final class WechatLabelView$initView$1 extends com.zhy.view.flowlayout.b {
    final synthetic com.yunke.helper.ui.wxcontacts.view.WechatLabelView d;

    WechatLabelView$initView$1(com.yunke.helper.ui.wxcontacts.view.WechatLabelView p1, java.util.ArrayList p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.k(p1, p2, ((com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity) p3));
    }

    public android.view.View k(com.zhy.view.flowlayout.FlowLayout p3, int p4, com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity p5)
    {
        boolean v3_1 = com.yunke.helper.ui.wxcontacts.view.WechatLabelView.c(this.d);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        boolean v3_7 = v3_1.get(p4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "dataList!![position]");
        boolean v3_8 = ((com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity) v3_7);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_8.a(), "点击添加标签")) {
            android.view.View v4_6 = android.view.LayoutInflater.from(this.d.getContext()).inflate(2131559506, 0);
            android.widget.CheckedTextView v5_3 = ((android.widget.CheckedTextView) v4_6.findViewById(2131365595));
            v5_3.setText(v3_8.a());
            v5_3.setChecked(v3_8.b());
            return v4_6;
        } else {
            boolean v3_6 = android.view.LayoutInflater.from(this.d.getContext()).inflate(2131559505, 0);
            ((android.widget.CheckedTextView) v3_6.findViewById(2131365595)).setText("新建标签");
            return v3_6;
        }
    }
}
