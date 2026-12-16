package com.bytedance.android.livesdkapi.roomplayer;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;

/* compiled from: ILivePlayerStatusController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerStatusController;", "", "changeLayoutParams", "", "layoutParams", "Landroid/view/ViewGroup$LayoutParams;", "getCurrentStatusView", "Landroid/view/View;", "observeLiveStatus", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerStatusController {
    void changeLayoutParams(ViewGroup.LayoutParams layoutParams);

    View getCurrentStatusView();

    void observeLiveStatus(ILivePlayerClient client);
}
