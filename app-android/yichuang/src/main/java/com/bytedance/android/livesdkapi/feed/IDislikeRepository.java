package com.bytedance.android.livesdkapi.feed;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import kotlin.Metadata;

/* compiled from: OpenRepisotory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/IDislikeRepository;", "", "detach", "", AppConstants.BUNDLE_DISLIKE, "", "enterParams", "Lcom/bytedance/android/livesdkapi/feed/EnterParams;", "openRoom", "Lcom/bytedance/android/livesdkapi/depend/model/open/OpenRoom;", "callback", "Lcom/bytedance/android/livesdkapi/feed/CommonCallback;", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IDislikeRepository {
    void detach();

    boolean dislike(EnterParams enterParams, OpenRoom openRoom, CommonCallback callback);
}
