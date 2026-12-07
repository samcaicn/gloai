package com.yunke.helper.ui.contacts.adapter.provider;
public class ContactsTitleProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public ContactsTitleProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.entity.ContactsMultiEntity p3)
    {
        if ((p3 != null) && (!android.text.TextUtils.isEmpty(p3.getTitle()))) {
            p2.setText(2131366050, p3.getTitle());
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.ContactsMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 0;
    }

    public int getLayoutId()
    {
        return 2131559576;
    }
}
