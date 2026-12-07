package com.yunke.helper.ui.contacts.adapter.provider;
public class ContactsProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public ContactsProvider()
    {
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.contacts.adapter.provider.ContactsProvider p2, android.view.View p3)
    {
        p2.context.startActivity(new android.content.Intent(p2.context, com.yunke.helper.ui.contacts.AddContactsActivity));
        return;
    }

    public static synthetic void b(com.yunke.helper.entity.ContactsMultiEntity p0, android.widget.CheckBox p1, android.view.View p2)
    {
        p0.getData().setCheck(p1.isChecked());
        return;
    }

    public void c(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.helper.entity.ContactsMultiEntity p6)
    {
        if ((p6 != 0) && (p6.getData() != null)) {
            int v0_6;
            p5.setGone(2131362078, (p6.getData().ismFlag() ^ 1));
            if (!android.text.TextUtils.isEmpty(p6.getData().getCustomerName())) {
                v0_6 = p6.getData().getCustomerName();
            } else {
                v0_6 = "未知客户";
            }
            p5.setText(2131365595, v0_6);
            int v0_8 = ((android.widget.CheckBox) p5.getView(2131362078));
            v0_8.setChecked(p6.getData().isCheck());
            v0_8.setOnClickListener(new e3.a(p6, v0_8));
            p5.getView(2131365984).setOnClickListener(new e3.b(this));
            if ((android.text.TextUtils.isEmpty(p6.getData().getUserKey())) || (!android.text.TextUtils.equals(p6.getData().getUserKey(), com.yunke.login.m1.a().userId))) {
                if ((android.text.TextUtils.isEmpty(p6.getData().getEditorID())) || (android.text.TextUtils.isEmpty(com.yunke.login.m1.a().userId))) {
                    p5.setVisible(2131365457, 0);
                } else {
                    if (!p6.getData().getEditorID().contains(com.yunke.login.m1.a().userId)) {
                        p5.setVisible(2131365457, 0);
                        return;
                    } else {
                        p5.setVisible(2131365457, 1);
                        p5.setText(2131365457, "协助客户");
                        p5.setTextColor(2131365457, androidx.core.content.ContextCompat.getColor(this.context, 2131100680));
                        p5.setBackgroundResource(2131365457, 2131230870);
                        return;
                    }
                }
            } else {
                p5.setVisible(2131365457, 1);
                p5.setText(2131365457, "跟进客户");
                p5.setTextColor(2131365457, androidx.core.content.ContextCompat.getColor(this.context, 2131100681));
                p5.setBackgroundResource(2131365457, 2131230890);
                return;
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.c(p1, ((com.yunke.helper.entity.ContactsMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559574;
    }
}
