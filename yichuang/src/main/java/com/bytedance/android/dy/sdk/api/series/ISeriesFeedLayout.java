package com.bytedance.android.dy.sdk.api.series;

import android.view.View;
import com.bytedance.android.dy.sdk.api.feed.api.ILifeCycleInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface ISeriesFeedLayout extends ILifeCycleInterface {
    void deliverHiddenChanged(boolean z);

    View getView();

    boolean onActivityBackPressed();

    boolean onBackPressed();
}
