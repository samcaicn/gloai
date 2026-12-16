package com.bytedance.android.dy.sdk.api.c2card;

import android.view.View;
import com.bytedance.android.dy.sdk.api.feed.api.ILifeCycleInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IC2CardLayout extends ILifeCycleInterface {
    void deliverHiddenChanged(boolean z);

    View getView();

    boolean onActivityBackPressed();

    boolean onBackPressed();
}
