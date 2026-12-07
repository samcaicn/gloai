package com.yunke.helper.ui;
 class SearchAddActivity$2 extends com.yunke.helper.ui.SearchAddFriendRecyclerAdapter {
    final synthetic com.yunke.helper.ui.SearchAddActivity c;

    SearchAddActivity$2(com.yunke.helper.ui.SearchAddActivity p1, android.content.Context p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    protected com.yunke.helper.card.SearchAddFriendCard d(android.view.ViewGroup p2, int p3)
    {
        return new com.yunke.helper.card.SearchAddFriendCard(p2, this.c);
    }
}
