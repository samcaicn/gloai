package com.bytedance.android.live.liveinteract.videotalk.emoji;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DynamicEmojiAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\n \u0007*\u0004\u0018\u00010\u00110\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "getContainer", "()Landroid/support/constraint/ConstraintLayout;", "emoji", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "getEmoji", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "setEmoji", "(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;)V", "emojiIcon", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getEmojiIcon", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DynamicEmojiViewHolder extends RecyclerView.ViewHolder {
    private final ConstraintLayout container;
    private TalkRoomDynamicEmoji emoji;
    private final HSImageView emojiIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicEmojiViewHolder(View view) {
        super(view);
        l.d(view, "view");
        View view2 = this.itemView;
        l.b(view2, "itemView");
        this.container = (ConstraintLayout) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        View view3 = this.itemView;
        l.b(view3, "itemView");
        this.emojiIcon = (HSImageView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.emoji_icon, "id", "emoji_icon")), HSImageView.class, "com.byted.broadcast.lite");
    }

    public final TalkRoomDynamicEmoji getEmoji() {
        return this.emoji;
    }

    public final void setEmoji(TalkRoomDynamicEmoji talkRoomDynamicEmoji) {
        this.emoji = talkRoomDynamicEmoji;
    }

    public final ConstraintLayout getContainer() {
        return this.container;
    }

    public final HSImageView getEmojiIcon() {
        return this.emojiIcon;
    }
}
