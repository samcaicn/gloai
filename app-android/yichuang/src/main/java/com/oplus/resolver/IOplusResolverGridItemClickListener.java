package com.oplus.resolver;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusResolverGridItemClickListener {
    void onItemClick(int i, int i2);

    void onItemLongClick(int i, int i2);

    default void onItemLongClick(int pagerNumber, int position, View icon) {
    }
}
