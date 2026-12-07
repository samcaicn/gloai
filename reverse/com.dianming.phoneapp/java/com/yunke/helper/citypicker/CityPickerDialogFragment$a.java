package com.yunke.helper.citypicker;
 class CityPickerDialogFragment$a extends androidx.recyclerview.widget.RecyclerView$OnScrollListener {
    final synthetic com.yunke.helper.citypicker.CityPickerDialogFragment a;

    CityPickerDialogFragment$a(com.yunke.helper.citypicker.CityPickerDialogFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView p1, int p2)
    {
        if (p2 == 0) {
            com.yunke.helper.citypicker.CityPickerDialogFragment.m(this.a).e();
        }
        return;
    }

    public void onScrolled(androidx.recyclerview.widget.RecyclerView p1, int p2, int p3)
    {
        return;
    }
}
