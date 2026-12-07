package com.yunke.helper.card;
 class AddressBookCard$a implements android.view.View$OnClickListener {
    final synthetic com.yunke.common.net.request.AddressBookEntity a;
    final synthetic com.yunke.helper.card.AddressBookCard b;

    AddressBookCard$a(com.yunke.helper.card.AddressBookCard p1, com.yunke.common.net.request.AddressBookEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        com.yunke.helper.card.AddressBookCard.e(this.b).setChecked((com.yunke.helper.card.AddressBookCard.e(this.b).isChecked() ^ 1));
        this.a.setFlag(com.yunke.helper.card.AddressBookCard.e(this.b).isChecked());
        this.a.isFlag();
        return;
    }
}
