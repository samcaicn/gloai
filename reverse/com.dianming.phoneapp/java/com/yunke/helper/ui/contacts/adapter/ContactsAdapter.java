package com.yunke.helper.ui.contacts.adapter;
public class ContactsAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int CONTACTS_ITEM = 1;
    public static final int CONTACTS_TITLE;

    public ContactsAdapter()
    {
        this.addItemProvider(new com.yunke.helper.ui.contacts.adapter.provider.ContactsTitleProvider());
        this.addItemProvider(new com.yunke.helper.ui.contacts.adapter.provider.ContactsProvider());
        return;
    }

    protected int getItemType(java.util.List p1, int p2)
    {
        return ((com.yunke.helper.entity.ContactsMultiEntity) p1.get(p2)).getType();
    }
}
