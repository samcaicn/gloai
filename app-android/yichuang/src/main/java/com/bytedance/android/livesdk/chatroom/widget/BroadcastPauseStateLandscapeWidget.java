package com.bytedance.android.livesdk.chatroom.widget;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: BroadcastPauseStateLandscapeWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/BroadcastPauseStateLandscapeWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/BroadcastPauseStateWidget;", "()V", "getLayoutId", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BroadcastPauseStateLandscapeWidget extends BroadcastPauseStateWidget {
    @Override // com.bytedance.android.livesdk.chatroom.widget.BroadcastPauseStateWidget
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_broadcast_voluntary_pause_landscape_layout, "layout", "ttlive_broadcast_voluntary_pause_landscape_layout");
    }
}
