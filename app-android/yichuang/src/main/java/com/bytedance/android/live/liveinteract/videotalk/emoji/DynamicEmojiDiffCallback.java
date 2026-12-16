package com.bytedance.android.live.liveinteract.videotalk.emoji;

import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDummyEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DynamicEmojiDiffCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0002\u0010\u0006J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\"\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/DynamicEmojiDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "oldDatas", "", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomBaseEmoji;", "newDatas", "(Ljava/util/List;Ljava/util/List;)V", "getNewDatas", "()Ljava/util/List;", "setNewDatas", "(Ljava/util/List;)V", "getOldDatas", "setOldDatas", "areContentsTheSame", "", "oldItemPosition", "", "newItemPosition", "areItemsTheSame", "getNewListSize", "getOldListSize", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DynamicEmojiDiffCallback extends DiffUtil.Callback {
    private List<? extends TalkRoomBaseEmoji> newDatas;
    private List<? extends TalkRoomBaseEmoji> oldDatas;

    public DynamicEmojiDiffCallback(List<? extends TalkRoomBaseEmoji> list, List<? extends TalkRoomBaseEmoji> list2) {
        List<? extends TalkRoomBaseEmoji> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<? extends TalkRoomBaseEmoji> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        l.d(list4, "newDatas");
        this.oldDatas = list3;
        this.newDatas = list4;
    }

    public final List<TalkRoomBaseEmoji> getNewDatas() {
        return this.newDatas;
    }

    public final List<TalkRoomBaseEmoji> getOldDatas() {
        return this.oldDatas;
    }

    public final void setNewDatas(List<? extends TalkRoomBaseEmoji> list) {
        List<? extends TalkRoomBaseEmoji> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.newDatas = list2;
    }

    public final void setOldDatas(List<? extends TalkRoomBaseEmoji> list) {
        this.oldDatas = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        List<? extends TalkRoomBaseEmoji> list = this.oldDatas;
        TalkRoomBaseEmoji talkRoomBaseEmoji = list != null ? (TalkRoomBaseEmoji) ZeusTransformUtils.preCheckCast(list.get(oldItemPosition), TalkRoomBaseEmoji.class, "com.byted.broadcast.lite") : null;
        TalkRoomBaseEmoji talkRoomBaseEmoji2 = (TalkRoomBaseEmoji) ZeusTransformUtils.preCheckCast(this.newDatas.get(newItemPosition), TalkRoomBaseEmoji.class, "com.byted.broadcast.lite");
        if ((talkRoomBaseEmoji != null ? talkRoomBaseEmoji.type : null) != (talkRoomBaseEmoji2 != null ? talkRoomBaseEmoji2.type : null)) {
            return false;
        }
        return (ZeusTransformUtils.instanceOf(talkRoomBaseEmoji, TalkRoomDynamicEmoji.class) && ZeusTransformUtils.instanceOf(talkRoomBaseEmoji2, TalkRoomDynamicEmoji.class) && ((TalkRoomDynamicEmoji) ZeusTransformUtils.preCheckCast(talkRoomBaseEmoji, TalkRoomDynamicEmoji.class, "com.byted.broadcast.lite")).emojiId != ((TalkRoomDynamicEmoji) ZeusTransformUtils.preCheckCast(talkRoomBaseEmoji2, TalkRoomDynamicEmoji.class, "com.byted.broadcast.lite")).emojiId) ? false : true;
    }

    public int getOldListSize() {
        List<? extends TalkRoomBaseEmoji> list = this.oldDatas;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public int getNewListSize() {
        return this.newDatas.size();
    }

    public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
        List<? extends TalkRoomBaseEmoji> list = this.oldDatas;
        TalkRoomBaseEmoji talkRoomBaseEmoji = list != null ? (TalkRoomBaseEmoji) ZeusTransformUtils.preCheckCast(list.get(oldItemPosition), TalkRoomBaseEmoji.class, "com.byted.broadcast.lite") : null;
        TalkRoomBaseEmoji talkRoomBaseEmoji2 = (TalkRoomBaseEmoji) ZeusTransformUtils.preCheckCast(this.newDatas.get(newItemPosition), TalkRoomBaseEmoji.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(talkRoomBaseEmoji, TalkRoomDummyEmoji.class) && ZeusTransformUtils.instanceOf(talkRoomBaseEmoji2, TalkRoomDummyEmoji.class)) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(talkRoomBaseEmoji, TalkRoomDynamicEmoji.class) && ZeusTransformUtils.instanceOf(talkRoomBaseEmoji2, TalkRoomDynamicEmoji.class) && l.a(((TalkRoomDynamicEmoji) ZeusTransformUtils.preCheckCast(talkRoomBaseEmoji, TalkRoomDynamicEmoji.class, "com.byted.broadcast.lite")).emojiName, ((TalkRoomDynamicEmoji) ZeusTransformUtils.preCheckCast(talkRoomBaseEmoji2, TalkRoomDynamicEmoji.class, "com.byted.broadcast.lite")).emojiName) && ((TalkRoomDynamicEmoji) ZeusTransformUtils.preCheckCast(talkRoomBaseEmoji, TalkRoomDynamicEmoji.class, "com.byted.broadcast.lite")).emojiImage.equalsOnlyUri(((TalkRoomDynamicEmoji) ZeusTransformUtils.preCheckCast(talkRoomBaseEmoji2, TalkRoomDynamicEmoji.class, "com.byted.broadcast.lite")).emojiImage);
    }
}
