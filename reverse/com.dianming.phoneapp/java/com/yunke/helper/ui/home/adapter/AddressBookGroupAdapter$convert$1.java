package com.yunke.helper.ui.home.adapter;
public final class AddressBookGroupAdapter$convert$1 extends com.zhy.view.flowlayout.b {
    final synthetic java.util.List d;
    final synthetic com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter e;

    AddressBookGroupAdapter$convert$1(java.util.List p1, com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter p2)
    {
        this.d = p1;
        this.e = p2;
        super(p1);
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.k(p1, p2, ((String) p3));
    }

    public android.view.View k(com.zhy.view.flowlayout.FlowLayout p2, int p3, String p4)
    {
        android.view.View v2_3 = android.view.LayoutInflater.from(com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter.access$getContext(this.e)).inflate(2131559511, 0);
        ((android.widget.CheckedTextView) v2_3.findViewById(2131365446)).setText(((CharSequence) this.d.get(p3)));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "rl");
        return v2_3;
    }
}
