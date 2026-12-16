package com.bytedance.android.live.liveinteract.videotalk.adapter;

import android.graphics.drawable.Animatable;
import android.widget.TextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.facebook.drawee.b.c;
import com.facebook.fresco.animation.b.a;
import com.facebook.fresco.animation.b.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VideoCameraRoomWindowAdapterV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$realStartCityAnimation$controller$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "", "onFinalImageSet", "", "id", "", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$realStartCityAnimation$controller$1 extends c<Object> {
    final /* synthetic */ VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$realStartCityAnimation$controller$1(VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder baseAudioGuestViewHolder) {
        this.this$0 = baseAudioGuestViewHolder;
    }

    public void onFinalImageSet(String id, Object imageInfo, Animatable animatable) {
        final Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
        l.d(id, "id");
        if (ZeusTransformUtils.instanceOf(animatable2, a.class)) {
            ((a) ZeusTransformUtils.preCheckCast(animatable2, a.class, "com.byted.broadcast.lite")).a((b) ZeusTransformUtils.preCheckCast(new com.facebook.fresco.animation.b.c(this, animatable2) { // from class: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$realStartCityAnimation$controller$1$onFinalImageSet$1
                final /* synthetic */ Animatable $animatable;
                private int lastFrame;
                final /* synthetic */ VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$realStartCityAnimation$controller$1 this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    Animatable animatable3 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable2, Animatable.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.$animatable = animatable3;
                    this.lastFrame = -1;
                }

                public void onAnimationStop(a aVar) {
                    HSImageView hSImageView;
                    TextView textView;
                    HSImageView hSImageView2;
                    DynamicEmojiView dynamicEmojiView;
                    l.d(aVar, "drawable");
                    hSImageView = this.this$0.this$0.mCityAnimView;
                    hSImageView.setVisibility(8);
                    textView = this.this$0.this$0.mCityName;
                    textView.setVisibility(8);
                    hSImageView2 = this.this$0.this$0.mBgMaskLayer;
                    hSImageView2.setVisibility(8);
                    dynamicEmojiView = this.this$0.this$0.mDynamicEmojiView;
                    if (dynamicEmojiView != null) {
                        dynamicEmojiView.setVisibility(0);
                    }
                    this.this$0.this$0.this$0.mCallback.cityAnimationFinished();
                }

                public void onAnimationFrame(a aVar, int i) {
                    l.d(aVar, "drawable");
                    if (i < this.lastFrame) {
                        this.$animatable.stop();
                    }
                    this.lastFrame = i;
                }
            }, b.class, "com.byted.broadcast.lite"));
        }
    }
}
