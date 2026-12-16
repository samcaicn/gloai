package com.bytedance.android.live.textmessage.ui;

import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.textmessage.viewholder.RoomIntroViewHolder;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PinnedMessageDecoration.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends RecyclerView.ItemDecoration {
    private a a;

    /* compiled from: PinnedMessageDecoration.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void handlePinned(View view, long j);
    }

    public b(a aVar) {
        this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        View childAt;
        Object tag;
        super.onDrawOver(canvas, recyclerView, state);
        if (this.a == null || (childAt = recyclerView.getChildAt(0)) == null || (tag = childAt.getTag()) == null || !ZeusTransformUtils.instanceOf(tag, RoomIntroViewHolder.PinnedParam.class)) {
            return;
        }
        RoomIntroViewHolder.PinnedParam pinnedParam = (RoomIntroViewHolder.PinnedParam) ZeusTransformUtils.preCheckCast(tag, RoomIntroViewHolder.PinnedParam.class, "com.byted.broadcast.lite");
        long a2 = a(pinnedParam.getWhenShow());
        if (!pinnedParam.getNeedPinned() || a2 <= 3000) {
            return;
        }
        this.a.handlePinned(childAt, a2);
    }

    private long a(long j) {
        return (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ROOM_INTRO_MESSAGE_PINNED_DURATION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() * 1000) - (SystemClock.elapsedRealtime() - j);
    }
}
