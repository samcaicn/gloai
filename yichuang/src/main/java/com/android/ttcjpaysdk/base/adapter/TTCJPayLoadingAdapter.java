package com.android.ttcjpaysdk.base.adapter;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface TTCJPayLoadingAdapter<T> {
    T initLoadingView(Context context, String str);

    void onHide(T t);

    void onShow(T t);
}
