package com.android.internal.view;

import android.view.InputQueue;
import android.view.PendingInsetsController;
import android.view.SurfaceHolder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface RootViewSurfaceTaker {
    void onRootViewScrollYChanged(int i);

    PendingInsetsController providePendingInsetsController();

    void setSurfaceFormat(int i);

    void setSurfaceKeepScreenOn(boolean z);

    void setSurfaceType(int i);

    InputQueue.Callback willYouTakeTheInputQueue();

    SurfaceHolder.Callback2 willYouTakeTheSurface();
}
