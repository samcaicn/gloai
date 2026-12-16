package com.youth.banner.holder;

import android.view.ViewGroup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface IViewHolder<T, VH> {
    void onBindView(VH vh, T t2, int i2, int i3);

    VH onCreateHolder(ViewGroup viewGroup, int i2);
}
