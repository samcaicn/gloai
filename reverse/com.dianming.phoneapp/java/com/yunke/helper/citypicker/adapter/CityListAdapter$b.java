package com.yunke.helper.citypicker.adapter;
 class CityListAdapter$b implements android.view.View$OnClickListener {
    final synthetic int a;
    final synthetic y2.a b;
    final synthetic com.yunke.helper.citypicker.adapter.CityListAdapter c;

    CityListAdapter$b(com.yunke.helper.citypicker.adapter.CityListAdapter p1, int p2, y2.a p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void onClick(android.view.View p3)
    {
        if (com.yunke.helper.citypicker.adapter.CityListAdapter.a(this.c) != null) {
            com.yunke.helper.citypicker.adapter.CityListAdapter.a(this.c).f(this.a, this.b);
        }
        return;
    }
}
