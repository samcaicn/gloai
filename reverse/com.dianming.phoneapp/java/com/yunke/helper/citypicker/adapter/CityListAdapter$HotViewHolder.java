package com.yunke.helper.citypicker.adapter;
public class CityListAdapter$HotViewHolder extends com.yunke.helper.citypicker.adapter.CityListAdapter$c {
    androidx.recyclerview.widget.RecyclerView a;

    CityListAdapter$HotViewHolder(android.view.View p7)
    {
        super(p7);
        androidx.recyclerview.widget.RecyclerView v0_4 = ((androidx.recyclerview.widget.RecyclerView) p7.findViewById(2131362857));
        super.a = v0_4;
        v0_4.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(p7.getContext(), 3, 1, 0));
        super.a.addItemDecoration(new com.yunke.helper.citypicker.adapter.decoration.GridItemDecoration(3, p7.getContext().getResources().getDimensionPixelSize(2131165290)));
        return;
    }
}
