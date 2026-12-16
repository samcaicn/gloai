package com.bytedance.android.live.liveinteract.videotalk.emoji.widget;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Deprecated;
import kotlin.Metadata;

/* compiled from: DynamicEmojiView.kt */
@Deprecated(message = "监听动画进度方式替换，为了扩展监听多个动画节点")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/EmojiAnimationListener;", "", "onEnd", "", "coreInfo", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface EmojiAnimationListener {
    void onEnd(DynamicEmojiCoreInfo coreInfo);
}
