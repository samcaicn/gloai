package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.live.base.api.ILiveOuterPreviewCoverViewWrapper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import kotlin.Metadata;

/* compiled from: ILivePreviewCoverView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePreviewCoverView;", "Lcom/bytedance/android/live/base/api/ILiveOuterPreviewCoverViewWrapper;", IPerformanceManager.MODULE_STREAM, "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePreviewCoverView extends ILiveOuterPreviewCoverViewWrapper {
    void stream(Room room);
}
