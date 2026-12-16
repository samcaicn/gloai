package com.bytedance.android.livesdkapi.feed.manager;

import android.content.Context;
import com.bytedance.android.livesdkapi.feed.model.OpenFeedParams;
import kotlin.Metadata;

/* compiled from: ILiveListManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/manager/ILiveListManager;", "", "requestAndGetView", "", "context", "Landroid/content/Context;", "openFeedParams", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "callback", "Lcom/bytedance/android/livesdkapi/feed/manager/ILiveListCardCallback;", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveListManager {
    void requestAndGetView(Context context, OpenFeedParams openFeedParams, ILiveListCardCallback callback);
}
