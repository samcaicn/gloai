package com.yunke.helper.citypicker.adapter;
 class GridListAdapter$a implements android.view.View$OnClickListener {
    final synthetic int a;
    final synthetic y2.a b;
    final synthetic com.yunke.helper.citypicker.adapter.GridListAdapter c;

    GridListAdapter$a(com.yunke.helper.citypicker.adapter.GridListAdapter p1, int p2, y2.a p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void onClick(android.view.View p3)
    {
        if (com.yunke.helper.citypicker.adapter.GridListAdapter.a(this.c) != null) {
            com.yunke.helper.citypicker.adapter.GridListAdapter.a(this.c).f(this.a, this.b);
        }
        return;
    }
}
