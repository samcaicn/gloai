package com.yunke.helper.card;
 class AddressBookCard$b implements android.view.View$OnClickListener {
    final synthetic com.yunke.common.net.request.AddressBookEntity a;
    final synthetic com.yunke.helper.card.AddressBookCard b;

    AddressBookCard$b(com.yunke.helper.card.AddressBookCard p1, com.yunke.common.net.request.AddressBookEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        this.a.isFlag();
        if (this.a.isFlag()) {
            com.yunke.helper.card.AddressBookCard.e(this.b).setChecked(0);
            this.a.setFlag(0);
            return;
        } else {
            com.yunke.helper.card.AddressBookCard.e(this.b).setChecked(1);
            this.a.setFlag(1);
            return;
        }
    }
}
