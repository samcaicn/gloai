package com.bytedance.android.live.liveinteract.videotalk.adapter;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.b.b;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.DiffCallBack;
import com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.EmojiAnimationListener;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.p;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdk.utils.o;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.b.a;
import com.facebook.drawee.backends.pipeline.c;
import com.facebook.drawee.backends.pipeline.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: VideoCameraRoomWindowAdapterV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004:;<=BC\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\nJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\nJ\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\b\u0010\"\u001a\u00020\u001eH\u0016J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0016J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u001eH\u0016J&\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u001e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016J\u0018\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001eH\u0016J\u0010\u0010/\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0002H\u0016J\u0014\u00100\u001a\u00020&2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0006\u00102\u001a\u00020&J\u0016\u00103\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u00104\u001a\u000205J*\u00106\u001a\u00020&2\"\u00107\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r08j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r`9R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006>"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "mGuestList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "callback", "Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$Callback;", "surfaceCache", "", "", "Landroid/view/View;", "isAnchor", "", "layoutManager", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/config/VideoTalkLayoutManagerV2;", "(Ljava/util/List;Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$Callback;Ljava/util/Map;ZLcom/bytedance/android/live/liveinteract/chatroom/chatroom/config/VideoTalkLayoutManagerV2;)V", "()Z", "setAnchor", "(Z)V", "getLayoutManager", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/config/VideoTalkLayoutManagerV2;", "setLayoutManager", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/config/VideoTalkLayoutManagerV2;)V", "mCallback", "getSurfaceCache", "()Ljava/util/Map;", "setSurfaceCache", "(Ljava/util/Map;)V", "findLinkMicUserPosition", "", "userId", "linkmicId", "getGuestList", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "", "holder", "payloads", "", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewDetachedFromWindow", "setGuestListWithDiffUpdate", "guestList", "tryFilterSelfFromGuestList", "updateGuestTicketAndReturnPosition", "ticket", "", "updateTalkState", "talkStateMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "BaseAudioGuestViewHolder", "Callback", "Companion", "EmptyStubViewHolder", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoCameraRoomWindowAdapterV2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final String GUIDE_WEBP = "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/chat_room_invite_anim_v2.webp";
    private static final int VIEW_TYPE_EMPTY = 0;
    private static final int VIEW_TYPE_GUEST = 1;
    private boolean isAnchor;
    private b layoutManager;
    private final Callback mCallback;
    private List<? extends d> mGuestList;
    private Map<String, ? extends View> surfaceCache;

    /* compiled from: VideoCameraRoomWindowAdapterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000bH&J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$Callback;", "", "cityAnimationFinished", "", "onDynamicEmojiPlayEnd", "emojiMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicDynamicEmojiMessage;", "onEmptyStubClick", "position", "", "isGuideAnimating", "", "onGuestRankClick", "userInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "onGuestStubClick", "onGuestTalkStateChanged", "isTalking", "startOrEnqueueCityAnimation", "cityEffect", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/CityEffect;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface Callback {
        void cityAnimationFinished();

        void onDynamicEmojiPlayEnd(by byVar);

        void onEmptyStubClick(int position, boolean isGuideAnimating);

        void onGuestRankClick(d dVar);

        void onGuestStubClick(d dVar);

        void onGuestTalkStateChanged(int position, boolean isTalking);

        void startOrEnqueueCityAnimation(CityEffect cityEffect);
    }

    public final Map<String, View> getSurfaceCache() {
        return this.surfaceCache;
    }

    /* renamed from: isAnchor, reason: from getter */
    public final boolean getIsAnchor() {
        return this.isAnchor;
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    public final void setSurfaceCache(Map<String, ? extends View> map) {
        Map<String, ? extends View> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "<set-?>");
        this.surfaceCache = map2;
    }

    public VideoCameraRoomWindowAdapterV2(List<? extends d> list, Callback callback, Map<String, ? extends View> map, boolean z, b bVar) {
        List<? extends d> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        Map<String, ? extends View> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(list2, "mGuestList");
        l.d(callback2, "callback");
        l.d(map2, "surfaceCache");
        l.d(bVar, "layoutManager");
        this.mGuestList = list2;
        this.surfaceCache = map2;
        this.isAnchor = z;
        this.layoutManager = bVar;
        this.mCallback = callback2;
    }

    public final b getLayoutManager() {
        return this.layoutManager;
    }

    public final void setLayoutManager(b bVar) {
        l.d(bVar, "<set-?>");
        this.layoutManager = bVar;
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        l.d(parent, "parent");
        int a = this.layoutManager.a();
        int b = this.layoutManager.b();
        if (viewType == 0) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(parent.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_video_talkroom_window_empty_stub, "layout", "ttlive_item_video_talkroom_window_empty_stub"), parent, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(pare…mpty_stub, parent, false)");
            UIUtils.updateLayout(inflate, a, b);
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new EmptyStubViewHolder(this, inflate, this.layoutManager.c() - (b * 5)), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        }
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(parent.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_video_cameraroom_window_guest_stub, "layout", "ttlive_item_video_cameraroom_window_guest_stub"), parent, false, "com.byted.broadcast.lite");
        l.b(inflate2, "LayoutInflater.from(pare…(layoutId, parent, false)");
        UIUtils.updateLayout(inflate2, a, b);
        double d = a;
        int i = (int) (0.704d * d);
        UIUtils.updateLayout((FrameLayout) ZeusTransformUtils.preCheckCast(inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.guest_container, "id", "guest_container")), FrameLayout.class, "com.byted.broadcast.lite"), i, i);
        int i2 = (int) (0.71d * d);
        UIUtils.updateLayout((DynamicEmojiView) ZeusTransformUtils.preCheckCast(inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.dynamic_emoji_view, "id", "dynamic_emoji_view")), DynamicEmojiView.class, "com.byted.broadcast.lite"), i2, i2);
        UIUtils.updateLayout((HSImageView) ZeusTransformUtils.preCheckCast(inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.guest_avatar, "id", "guest_avatar")), HSImageView.class, "com.byted.broadcast.lite"), (int) (d * 0.528d), (int) (b * 0.528d));
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new BaseAudioGuestViewHolder(this, inflate2), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public int getItemViewType(int position) {
        String d = ((d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(position), d.class, "com.byted.broadcast.lite")).d();
        return (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite"))) ? 0 : 1;
    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        l.d(holder, "holder");
        if (ZeusTransformUtils.instanceOf(holder, EmptyStubViewHolder.class)) {
            ((EmptyStubViewHolder) ZeusTransformUtils.preCheckCast(holder, EmptyStubViewHolder.class, "com.byted.broadcast.lite")).bind(position, getItemCount());
        } else if (ZeusTransformUtils.instanceOf(holder, BaseAudioGuestViewHolder.class)) {
            ((BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).bind((d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(position), d.class, "com.byted.broadcast.lite"), position);
        }
    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position, List<Object> payloads) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(payloads, List.class, "com.byted.broadcast.lite");
        l.d(holder, "holder");
        l.d(list, "payloads");
        if (Lists.isEmpty(list) || ZeusTransformUtils.instanceOf(holder, EmptyStubViewHolder.class)) {
            onBindViewHolder(holder, position);
            return;
        }
        if (ZeusTransformUtils.instanceOf(holder, BaseAudioGuestViewHolder.class)) {
            Object obj = list.get(0);
            if (obj == null) {
                throw new u("null cannot be cast to non-null type android.os.Bundle");
            }
            Bundle bundle = (Bundle) ZeusTransformUtils.preCheckCast(obj, Bundle.class, "com.byted.broadcast.lite");
            ((BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).updateGuestInfo((d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(position), d.class, "com.byted.broadcast.lite"));
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1823813192:
                            if (!str.equals(DiffCallBack.PAYLOAD_KEY_FAN_TICKET)) {
                                break;
                            } else {
                                ((BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).updateFanTicketCount(bundle.getLong(DiffCallBack.PAYLOAD_KEY_FAN_TICKET));
                                break;
                            }
                        case -656849637:
                            if (!str.equals(DiffCallBack.PAYLOAD_KEY_AVATAR_MEDIUM)) {
                                break;
                            } else {
                                ((BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).updateAvatarMedium();
                                break;
                            }
                        case -39481008:
                            if (!str.equals(DiffCallBack.PAYLOAD_KEY_SILENCE_STATUS)) {
                                break;
                            } else {
                                ((BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).updateSilenceStatus(bundle.getInt(DiffCallBack.PAYLOAD_KEY_SILENCE_STATUS));
                                break;
                            }
                        case 1939875509:
                            if (!str.equals(DiffCallBack.PAYLOAD_KEY_MEDIA_TYPE)) {
                                break;
                            } else {
                                ((BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).onMediaTypeChanged(bundle.getInt(DiffCallBack.PAYLOAD_KEY_MEDIA_TYPE));
                                break;
                            }
                    }
                }
            }
        }
    }

    public void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        l.d(holder, "holder");
        if (ZeusTransformUtils.instanceOf(holder, BaseAudioGuestViewHolder.class)) {
            ((BaseAudioGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseAudioGuestViewHolder.class, "com.byted.broadcast.lite")).onViewDetachedFromWindow();
        } else if (ZeusTransformUtils.instanceOf(holder, EmptyStubViewHolder.class)) {
            ((EmptyStubViewHolder) ZeusTransformUtils.preCheckCast(holder, EmptyStubViewHolder.class, "com.byted.broadcast.lite")).stopInviteGuideEffect();
        }
        super.onViewDetachedFromWindow(holder);
    }

    public int getItemCount() {
        return this.mGuestList.size();
    }

    public final void tryFilterSelfFromGuestList() {
        setGuestListWithDiffUpdate(s.d((Collection) ZeusTransformUtils.preCheckCast(this.mGuestList, Collection.class, "com.byted.broadcast.lite")));
    }

    public final void setGuestListWithDiffUpdate(List<? extends d> guestList) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(guestList, List.class, "com.byted.broadcast.lite");
        l.d(list, "guestList");
        List<? extends d> d = s.d((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
        DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff((DiffUtil.Callback) ZeusTransformUtils.preCheckCast(new DiffCallBack(this.mGuestList, d), DiffUtil.Callback.class, "com.byted.broadcast.lite"), true);
        l.b(calculateDiff, "DiffUtil.calculateDiff(D…tList, filterList), true)");
        this.mGuestList = d;
        calculateDiff.dispatchUpdatesTo((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
    }

    public final List<d> getGuestList() {
        return this.mGuestList;
    }

    public final void updateTalkState(HashMap<String, Boolean> talkStateMap) {
        l.d(talkStateMap, "talkStateMap");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.mGuestList, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(i), d.class, "com.byted.broadcast.lite");
            boolean a = l.a((Boolean) ZeusTransformUtils.preCheckCast(talkStateMap.get(dVar.d().toString()), Boolean.class, "com.byted.broadcast.lite"), true);
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite")) && a != dVar.x) {
                dVar.x = a ? 1 : 0;
                this.mCallback.onGuestTalkStateChanged(i, dVar.b());
            }
        }
    }

    public final int findLinkMicUserPosition(String userId, String linkmicId) {
        l.d(userId, "userId");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.mGuestList, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(i), d.class, "com.byted.broadcast.lite");
            User a = dVar.a();
            if (l.a(a != null ? a.getId() : null, userId)) {
                return i;
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(linkmicId, CharSequence.class, "com.byted.broadcast.lite")) && l.a(dVar.d(), linkmicId)) {
                return i;
            }
        }
        return -1;
    }

    public final int findLinkMicUserPosition(String userId) {
        l.d(userId, "userId");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.mGuestList, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            User a = ((d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(i), d.class, "com.byted.broadcast.lite")).a();
            if (l.a(a != null ? a.getId() : null, userId)) {
                return i;
            }
        }
        return -1;
    }

    public final int updateGuestTicketAndReturnPosition(String userId, long ticket) {
        l.d(userId, "userId");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.mGuestList, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(i), d.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(dVar.d(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite")) && dVar.a() != null) {
                User a = dVar.a();
                l.b(a, "info.user");
                if (l.a(a.getId(), userId)) {
                    ((d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(i), d.class, "com.byted.broadcast.lite")).a(ticket);
                    return i;
                }
            }
        }
        return -1;
    }

    /* compiled from: VideoCameraRoomWindowAdapterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0002J\u0018\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020'H\u0007J\b\u0010(\u001a\u00020\"H\u0002J\u0010\u0010)\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0014H\u0002J\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020+J\u0010\u00100\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0014H\u0002J\u0010\u00101\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0014H\u0002J\u000e\u00102\u001a\u00020\"2\u0006\u00103\u001a\u00020'J\u000e\u00104\u001a\u00020\"2\u0006\u00105\u001a\u00020-J\u000e\u00106\u001a\u00020\"2\u0006\u00107\u001a\u00020\u001bJ\u0006\u00108\u001a\u00020\"J\b\u00109\u001a\u00020\"H\u0002J\u0010\u0010:\u001a\u00020\"2\u0006\u0010;\u001a\u00020<H\u0002J\u0006\u0010=\u001a\u00020\"J\b\u0010>\u001a\u00020\"H\u0002J\b\u0010?\u001a\u00020\"H\u0002J\u000e\u0010@\u001a\u00020\"2\u0006\u0010;\u001a\u00020<J\u0010\u0010A\u001a\u00020\"2\u0006\u0010B\u001a\u00020CH\u0002J\u0010\u0010D\u001a\u00020\"2\u0006\u0010B\u001a\u00020CH\u0002J\b\u0010E\u001a\u00020\"H\u0002J\u0010\u0010F\u001a\u00020\"2\u0006\u0010;\u001a\u00020<H\u0002J\b\u0010G\u001a\u00020\"H\u0002J\b\u0010H\u001a\u00020\"H\u0002J\b\u0010I\u001a\u00020\"H\u0002J\b\u0010J\u001a\u00020\"H\u0002J\u0010\u0010K\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0014H\u0002J\u0006\u0010L\u001a\u00020\"J\u000e\u0010M\u001a\u00020\"2\u0006\u0010N\u001a\u00020OJ\u000e\u0010P\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0014J\u000e\u0010Q\u001a\u00020\"2\u0006\u0010R\u001a\u00020'R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2;Landroid/view/View;)V", "identityImageView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mAnimationView", "mBgMaskLayer", "mCityAnimView", "mCityName", "Landroid/widget/TextView;", "mCityNameTimerDisposable", "Lio/reactivex/disposables/Disposable;", "mDynamicEmojiView", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiView;", "mGuestAvatar", "Landroid/widget/ImageView;", "mGuestBg", "mGuestInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getMGuestInfo", "()Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "setMGuestInfo", "(Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;)V", "mGuestName", "mIsLinkSucAnimFinished", "", "mRadioEffect", "mSilence", "mSurfaceContainer", "Landroid/widget/FrameLayout;", "mViewDetached", "addSurfaceView", "", "view", "bind", "guestInfo", "position", "", "bindGuestInfo", "bindLinkSuccessGuestInfo", "getDynamicEmojiCoreMsg", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "message", "Lcom/bytedance/android/livesdk/message/model/LinkMicDynamicEmojiMessage;", "getLinkMicDynamicEmojiMessage", "coreInfo", "linkSucAnimationGlobal", "linkSucAnimationSelf", "onMediaTypeChanged", "media", "onReceiveDynamicEmojiMessage", "emojiMessage", "onTalkStateChanged", "isTalking", "onViewDetachedFromWindow", "prepareMatchAnimation2", "realStartCityAnimation", "cityEffect", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/CityEffect;", "removeSurfaceView", "startAnimation", "startAudioAnimation", "startCityAnimation", "startCityNameAnimation", "cityName", "", "startCityNameAnimationTimer", "startGuestNameAnimation", "startMaskLayerAnimation", "startMatchFinishAnimation", "startMatchingAnimation", "startUserNameAnimation", "stopAudioAnimation", "updateAnimationStates", "updateAvatarMedium", "updateFanTicketCount", "fanTicketCount", "", "updateGuestInfo", "updateSilenceStatus", "silenceStatus", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class BaseAudioGuestViewHolder extends RecyclerView.ViewHolder {
        private final HSImageView identityImageView;
        private final HSImageView mAnimationView;
        private final HSImageView mBgMaskLayer;
        private final HSImageView mCityAnimView;
        private final TextView mCityName;
        private Disposable mCityNameTimerDisposable;
        private final DynamicEmojiView mDynamicEmojiView;
        private final ImageView mGuestAvatar;
        private final HSImageView mGuestBg;
        private d mGuestInfo;
        private final TextView mGuestName;
        private boolean mIsLinkSucAnimFinished;
        private final HSImageView mRadioEffect;
        private final View mSilence;
        private final FrameLayout mSurfaceContainer;
        private boolean mViewDetached;
        final /* synthetic */ VideoCameraRoomWindowAdapterV2 this$0;

        /* compiled from: VideoCameraRoomWindowAdapterV2.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class AnonymousClass2 extends m implements Function1<View, ab> {
            AnonymousClass2() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                invoke((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void invoke(View view) {
                l.d(view, "it");
                BaseAudioGuestViewHolder.this.this$0.mCallback.onGuestStubClick(BaseAudioGuestViewHolder.this.getMGuestInfo());
            }
        }

        /* compiled from: VideoCameraRoomWindowAdapterV2.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class AnonymousClass3 extends m implements Function1<View, ab> {
            AnonymousClass3() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                invoke((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void invoke(View view) {
                l.d(view, "it");
                BaseAudioGuestViewHolder.this.this$0.mCallback.onGuestStubClick(BaseAudioGuestViewHolder.this.getMGuestInfo());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseAudioGuestViewHolder(VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2, View view) {
            super(view);
            l.d(view, "itemView");
            this.this$0 = videoCameraRoomWindowAdapterV2;
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_avatar, "id", "guest_avatar"));
            l.b(findViewById, "itemView.findViewById(R.id.guest_avatar)");
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
            this.mGuestAvatar = imageView;
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_bg, "id", "guest_bg"));
            l.b(findViewById2, "itemView.findViewById(R.id.guest_bg)");
            this.mGuestBg = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById2, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_name, "id", "guest_name"));
            l.b(findViewById3, "itemView.findViewById(R.id.guest_name)");
            this.mGuestName = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.radio_effect, "id", "radio_effect"));
            l.b(findViewById4, "itemView.findViewById(R.id.radio_effect)");
            this.mRadioEffect = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById4, HSImageView.class, "com.byted.broadcast.lite");
            DynamicEmojiView dynamicEmojiView = (DynamicEmojiView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.dynamic_emoji_view, "id", "dynamic_emoji_view")), DynamicEmojiView.class, "com.byted.broadcast.lite");
            this.mDynamicEmojiView = dynamicEmojiView;
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container"));
            l.b(findViewById5, "itemView.findViewById(R.id.surface_container)");
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById5, FrameLayout.class, "com.byted.broadcast.lite");
            this.mSurfaceContainer = frameLayout;
            View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.silence_video, "id", "silence_video"));
            l.b(findViewById6, "itemView.findViewById(R.id.silence_video)");
            this.mSilence = findViewById6;
            View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_identity, "id", "iv_identity"));
            l.b(findViewById7, "itemView.findViewById(R.id.iv_identity)");
            this.identityImageView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById7, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById8 = view.findViewById(ZeusTransformUtils.mapRes(R.id.empty_anim_view, "id", "empty_anim_view"));
            l.b(findViewById8, "itemView.findViewById(R.id.empty_anim_view)");
            this.mAnimationView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById8, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById9 = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_bg_mask_layer, "id", "guest_bg_mask_layer"));
            l.b(findViewById9, "itemView.findViewById(R.id.guest_bg_mask_layer)");
            this.mBgMaskLayer = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById9, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById10 = view.findViewById(ZeusTransformUtils.mapRes(R.id.empty_city_anim_view, "id", "empty_city_anim_view"));
            l.b(findViewById10, "itemView.findViewById(R.id.empty_city_anim_view)");
            this.mCityAnimView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById10, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById11 = view.findViewById(ZeusTransformUtils.mapRes(R.id.city_name, "id", "city_name"));
            l.b(findViewById11, "itemView.findViewById(R.id.city_name)");
            this.mCityName = (TextView) ZeusTransformUtils.preCheckCast(findViewById11, TextView.class, "com.byted.broadcast.lite");
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseAudioGuestViewHolder.this.this$0.mCallback.onGuestStubClick(BaseAudioGuestViewHolder.this.getMGuestInfo());
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"));
            frameLayout.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
            imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass3(), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
            if (dynamicEmojiView != null) {
                dynamicEmojiView.setOnEmojiAnimationListener((EmojiAnimationListener) ZeusTransformUtils.preCheckCast(new EmojiAnimationListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.4
                    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.widget.EmojiAnimationListener
                    public void onEnd(DynamicEmojiCoreInfo coreInfo) {
                        if (coreInfo == null || !coreInfo.getDynamicEmoji().isRandomEmoji) {
                            return;
                        }
                        BaseAudioGuestViewHolder.this.this$0.mCallback.onDynamicEmojiPlayEnd(BaseAudioGuestViewHolder.this.getLinkMicDynamicEmojiMessage(coreInfo));
                    }
                }, EmojiAnimationListener.class, "com.byted.broadcast.lite"));
            }
        }

        public final d getMGuestInfo() {
            return this.mGuestInfo;
        }

        public final void setMGuestInfo(d dVar) {
            this.mGuestInfo = dVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x00ae  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void bind(com.bytedance.android.live.liveinteract.plantform.model.d r7, int r8) {
            /*
                r6 = this;
                java.lang.String r8 = "guestInfo"
                kotlin.jvm.internal.l.d(r7, r8)
                r6.mGuestInfo = r7
                r8 = 0
                r6.mViewDetached = r8
                java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
                com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.m.e.a(r0)
                java.lang.String r1 = "ServiceManager.getServic…eractService::class.java)"
                kotlin.jvm.internal.l.b(r0, r1)
                java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r1 = com.bytedance.android.live.liveinteract.api.IInteractService.class
                java.lang.String r2 = "com.byted.broadcast.lite"
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
                com.bytedance.android.live.liveinteract.plantform.a.h r0 = r0.getLinkUserInfoCenter()
                java.lang.Class<com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2> r1 = com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.class
                boolean r1 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r1)
                java.lang.String r3 = "guestInfo.user"
                if (r1 == 0) goto L68
                java.lang.Class<com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2> r1 = com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r1 = (com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2) r1
                com.bytedance.android.live.base.model.user.User r4 = r7.a()
                kotlin.jvm.internal.l.b(r4, r3)
                java.lang.String r4 = r4.getId()
                java.lang.String r5 = "guestInfo.user.id"
                kotlin.jvm.internal.l.b(r4, r5)
                boolean r1 = r1.k(r4)
                if (r1 != 0) goto L68
                r6.updateAnimationStates(r7)
                java.lang.Class<com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2> r1 = com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r0 = (com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2) r0
                com.bytedance.android.live.base.model.user.User r1 = r7.a()
                kotlin.jvm.internal.l.b(r1, r3)
                java.lang.String r1 = r1.getId()
                kotlin.jvm.internal.l.b(r1, r5)
                r0.j(r1)
                goto L6b
            L68:
                r6.bindGuestInfo()
            L6b:
                int r0 = r7.d
                r6.updateSilenceStatus(r0)
                r7.c()
                int r0 = r7.y
                r6.onMediaTypeChanged(r0)
                java.lang.String r0 = r7.K
                java.lang.Class<java.lang.CharSequence> r1 = java.lang.CharSequence.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                if (r0 == 0) goto L8a
                boolean r0 = kotlin.e.n.a(r0)
                if (r0 == 0) goto L8b
            L8a:
                r8 = 1
            L8b:
                if (r8 != 0) goto Lae
                com.facebook.drawee.backends.pipeline.e r8 = com.facebook.drawee.backends.pipeline.c.a()
                java.lang.String r0 = r7.K
                com.facebook.drawee.backends.pipeline.e r8 = r8.a(r0)
                com.facebook.drawee.b.a r8 = r8.j()
                java.lang.String r0 = "Fresco.newDraweeControll…fo.cornerMarkUrl).build()"
                kotlin.jvm.internal.l.b(r8, r0)
                java.lang.Class<com.facebook.drawee.g.a> r0 = com.facebook.drawee.g.a.class
                java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r0, r2)
                com.facebook.drawee.g.a r8 = (com.facebook.drawee.g.a) r8
                com.bytedance.android.live.core.widget.HSImageView r0 = r6.identityImageView
                r0.setController(r8)
                goto Lb4
            Lae:
                com.bytedance.android.live.core.widget.HSImageView r8 = r6.identityImageView
                r0 = 0
                r8.setImageDrawable(r0)
            Lb4:
                com.bytedance.android.live.core.widget.HSImageView r8 = r6.mGuestBg
                com.bytedance.android.live.base.model.user.User r7 = r7.a()
                kotlin.jvm.internal.l.b(r7, r3)
                com.bytedance.android.live.base.model.ImageModel r7 = r7.getAvatarMedium()
                com.bytedance.android.livesdk.utils.aj r0 = new com.bytedance.android.livesdk.utils.aj
                r1 = 15
                r0.<init>(r1)
                java.lang.Class<com.facebook.imagepipeline.k.d> r1 = com.facebook.imagepipeline.k.d.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                com.facebook.imagepipeline.k.d r0 = (com.facebook.imagepipeline.k.d) r0
                com.bytedance.android.livesdk.chatroom.utils.l.a(r8, r7, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.bind(com.bytedance.android.live.liveinteract.plantform.model.d, int):void");
        }

        public final void onViewDetachedFromWindow() {
            Disposable disposable;
            this.mViewDetached = true;
            this.mIsLinkSucAnimFinished = false;
            Disposable disposable2 = this.mCityNameTimerDisposable;
            if (disposable2 != null) {
                if (disposable2 == null) {
                    l.a();
                }
                if (disposable2.isDisposed() || (disposable = this.mCityNameTimerDisposable) == null) {
                    return;
                }
                disposable.dispose();
            }
        }

        private final void updateAnimationStates(d dVar) {
            linkSucAnimationSelf(dVar);
        }

        private final void linkSucAnimationSelf(d dVar) {
            if (!this.mIsLinkSucAnimFinished && dVar.E == com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType.c.a()) {
                bindLinkSuccessGuestInfo(dVar);
            } else {
                bindGuestInfo();
            }
        }

        private final void linkSucAnimationGlobal(final d dVar) {
            MatchEffect matchEffect;
            if (!this.mIsLinkSucAnimFinished && (matchEffect = dVar.F) != null && matchEffect.showEffect) {
                bindLinkSuccessGuestInfo(dVar);
                return;
            }
            bindGuestInfo();
            if (dVar.I && dVar.H) {
                this.itemView.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$linkSucAnimationGlobal$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.this.this$0.mCallback.startOrEnqueueCityAnimation(dVar.G);
                    }
                }, Runnable.class, "com.byted.broadcast.lite"));
            }
        }

        private final void bindLinkSuccessGuestInfo(d dVar) {
            startAnimation();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void bindGuestInfo() {
            User a;
            User a2;
            User a3;
            ImageView imageView = this.mGuestAvatar;
            d dVar = this.mGuestInfo;
            ImageModel imageModel = null;
            com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, (dVar == null || (a3 = dVar.a()) == null) ? null : a3.getAvatarMedium());
            TextView textView = this.mGuestName;
            d dVar2 = this.mGuestInfo;
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(d.b((dVar2 == null || (a2 = dVar2.a()) == null) ? null : a2.getNickName()), CharSequence.class, "com.byted.broadcast.lite"));
            HSImageView hSImageView = this.mGuestBg;
            d dVar3 = this.mGuestInfo;
            if (dVar3 != null && (a = dVar3.a()) != null) {
                imageModel = a.getAvatarMedium();
            }
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, imageModel, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(15), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
        }

        private final void startAnimation() {
            if (this.mViewDetached) {
                return;
            }
            DynamicEmojiView dynamicEmojiView = this.mDynamicEmojiView;
            if (dynamicEmojiView != null) {
                dynamicEmojiView.setVisibility(8);
            }
            this.mSilence.setVisibility(8);
            startMatchingAnimation();
            this.mGuestName.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_waiting, "string", "ttlive_live_radio_interact_waiting"));
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mGuestName, "alpha", 0.5f, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mGuestName, "translationY", 0.0f, 30.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.setDuration(300L);
            animatorSet.start();
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$startAnimation$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    l.d(animation, "animation");
                    VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.this.prepareMatchAnimation2();
                }
            }, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void prepareMatchAnimation2() {
            if (this.mViewDetached) {
                return;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mGuestName, "alpha", 0.0f, 1.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mGuestName, "translationY", -20.0f, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.setDuration(100L);
            animatorSet.start();
            this.mGuestName.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_fast_matching, "string", "ttlive_live_fast_matching"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void startGuestNameAnimation() {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mGuestName, "alpha", 1.0f, 0.1f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mGuestName, "translationY", 0.0f, 20.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.setDuration(150L);
            animatorSet.start();
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$startGuestNameAnimation$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    l.d(animation, "animation");
                    VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.this.startUserNameAnimation();
                }
            }, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }

        private final void startMatchingAnimation() {
            MatchEffect matchEffect;
            if (this.mViewDetached) {
                return;
            }
            this.mGuestAvatar.setVisibility(4);
            this.mGuestAvatar.setBackgroundResource(0);
            ImageModel imageModel = null;
            this.mGuestAvatar.setBackground((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, "com.byted.broadcast.lite"));
            e a = c.a();
            d dVar = this.mGuestInfo;
            if (dVar != null && (matchEffect = dVar.F) != null) {
                imageModel = matchEffect.matchEffect;
            }
            a j = ((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(a.a(com.bytedance.android.livesdk.chatroom.utils.l.c(imageModel)), e.class, "com.byted.broadcast.lite")).c(true), e.class, "com.byted.broadcast.lite")).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$startMatchingAnimation$controller$1(this), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), e.class, "com.byted.broadcast.lite")).j();
            l.b(j, "Fresco.newDraweeControll…\n                .build()");
            this.mAnimationView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            this.mAnimationView.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void startUserNameAnimation() {
            User a;
            if (this.mViewDetached) {
                return;
            }
            d dVar = this.mGuestInfo;
            if (dVar != null && (a = dVar.a()) != null) {
                this.mGuestName.setText((CharSequence) ZeusTransformUtils.preCheckCast(d.b(a.getRealNickName()), CharSequence.class, "com.byted.broadcast.lite"));
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mGuestName, "alpha", 0.1f, 1.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mGuestName, "translationY", -10.0f, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.setDuration(200L);
            animatorSet.start();
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$startUserNameAnimation$2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    CityEffect cityEffect;
                    d mGuestInfo = VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.this.getMGuestInfo();
                    if (mGuestInfo == null || (cityEffect = mGuestInfo.G) == null) {
                        return;
                    }
                    VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.this.this$0.mCallback.startOrEnqueueCityAnimation(cityEffect);
                }
            }, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void startMatchFinishAnimation() {
            User a;
            if (this.mViewDetached) {
                return;
            }
            this.mAnimationView.setVisibility(8);
            this.mGuestAvatar.setVisibility(0);
            d dVar = this.mGuestInfo;
            if (dVar != null && (a = dVar.a()) != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.b(this.mGuestAvatar, a.getAvatarThumb());
            }
            int i = 1;
            this.mGuestAvatar.setPivotX(r0.getWidth() >> i);
            this.mGuestAvatar.setPivotY(r0.getHeight() >> i);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mGuestAvatar, "scaleX", 0.0f, 0.36f, 0.72f, 1.1f, 1.05f, 1.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mGuestAvatar, "scaleY", 0.0f, 0.36f, 0.72f, 1.1f, 1.05f, 1.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.mGuestAvatar, "alpha", 0.2f, 0.5f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(500L);
            animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.start();
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$startMatchFinishAnimation$2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    l.d(animation, "animation");
                    VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.this.mIsLinkSucAnimFinished = true;
                    VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.this.bindGuestInfo();
                }
            }, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }

        public final void startCityAnimation(CityEffect cityEffect) {
            l.d(cityEffect, "cityEffect");
            if (this.mViewDetached) {
                return;
            }
            startMaskLayerAnimation(cityEffect);
        }

        private final void startMaskLayerAnimation(final CityEffect cityEffect) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mBgMaskLayer, "alpha", 0.0f, 0.8f);
            l.b(ofFloat, "alphaAnim");
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofFloat.start();
            ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$startMaskLayerAnimation$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    l.d(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    l.d(animation, "animation");
                    VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.this.realStartCityAnimation(cityEffect);
                }
            }, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            this.mBgMaskLayer.setVisibility(0);
            DynamicEmojiView dynamicEmojiView = this.mDynamicEmojiView;
            if (dynamicEmojiView != null) {
                dynamicEmojiView.setVisibility(8);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void realStartCityAnimation(CityEffect cityEffect) {
            a j = ((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(c.a().a(com.bytedance.android.livesdk.chatroom.utils.l.c(cityEffect.cityEffect)), e.class, "com.byted.broadcast.lite")).c(true), e.class, "com.byted.broadcast.lite")).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$realStartCityAnimation$controller$1(this), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), e.class, "com.byted.broadcast.lite")).j();
            l.b(j, "Fresco.newDraweeControll…\n                .build()");
            this.mCityAnimView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            this.mCityAnimView.setVisibility(0);
            this.mCityName.setVisibility(4);
            String str = cityEffect.city;
            l.b(str, "cityEffect.city");
            startCityNameAnimationTimer(str);
        }

        private final void startCityNameAnimationTimer(final String cityName) {
            this.mCityNameTimerDisposable = com.bytedance.android.livesdk.utils.c.b.a(1250L, TimeUnit.MILLISECONDS).take(1L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$BaseAudioGuestViewHolder$startCityNameAnimationTimer$1
                public /* synthetic */ void accept(Object obj) {
                    accept((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void accept(Long l) {
                    VideoCameraRoomWindowAdapterV2.BaseAudioGuestViewHolder.this.startCityNameAnimation(cityName);
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void startCityNameAnimation(String cityName) {
            this.mCityName.setText((CharSequence) ZeusTransformUtils.preCheckCast(cityName, CharSequence.class, "com.byted.broadcast.lite"));
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mCityName, "alpha", 0.0f, 0.2f, 0.5f, 1.0f);
            l.b(ofFloat, "alphaAnim");
            ofFloat.setDuration(500L);
            ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofFloat.start();
            this.mCityName.setVisibility(0);
        }

        public final void updateGuestInfo(d dVar) {
            l.d(dVar, "guestInfo");
            this.mGuestInfo = dVar;
            onMediaTypeChanged(dVar.y);
        }

        public final void updateFanTicketCount(long fanTicketCount) {
            d dVar = this.mGuestInfo;
            if (dVar != null) {
                dVar.a(fanTicketCount);
            }
        }

        public final void updateSilenceStatus(int silenceStatus) {
            if (silenceStatus != 0) {
                this.mSilence.setVisibility(0);
            } else {
                this.mSilence.setVisibility(4);
            }
            d dVar = this.mGuestInfo;
            if (dVar == null || dVar.y != 2) {
                this.mRadioEffect.setVisibility(8);
            } else if (silenceStatus != 0) {
                this.mRadioEffect.setVisibility(8);
            }
        }

        public final void updateAvatarMedium() {
            User a;
            d dVar = this.mGuestInfo;
            if (dVar == null || (a = dVar.a()) == null) {
                return;
            }
            com.bytedance.android.livesdk.chatroom.utils.l.b(this.mGuestAvatar, a.getAvatarThumb());
        }

        private final void startAudioAnimation() {
            User a;
            SettingKey<p> settingKey = LiveConfigSettingKeys.LIVE_KTV_VOLUME_ANIM_CONFIG;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_KTV_VOLUME_ANIM_CONFIG");
            p pVar = (p) ZeusTransformUtils.preCheckCast(settingKey.getValue(), p.class, "com.byted.broadcast.lite");
            int i = 0;
            this.mRadioEffect.setVisibility(0);
            e a2 = c.a();
            d dVar = this.mGuestInfo;
            if (dVar != null && (a = dVar.a()) != null) {
                i = a.getGender();
            }
            a j = ((e) ZeusTransformUtils.preCheckCast(a2.a(pVar.a(i)).c(true), e.class, "com.byted.broadcast.lite")).j();
            l.b(j, "Fresco.newDraweeControll…\n                .build()");
            this.mRadioEffect.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        }

        private final void stopAudioAnimation() {
            this.mRadioEffect.setVisibility(4);
        }

        public final void onTalkStateChanged(boolean isTalking) {
            d dVar;
            if (isTalking && (dVar = this.mGuestInfo) != null && dVar.d == 0) {
                startAudioAnimation();
            } else {
                stopAudioAnimation();
            }
        }

        public final void onMediaTypeChanged(int media) {
            if (media == 1) {
                this.mGuestBg.setVisibility(8);
                View view = this.itemView;
                l.b(view, "itemView");
                FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_container, "id", "guest_container")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout, "itemView.guest_container");
                frameLayout.setVisibility(8);
                Map<String, View> surfaceCache = this.this$0.getSurfaceCache();
                d dVar = this.mGuestInfo;
                View view2 = (View) ZeusTransformUtils.preCheckCast(surfaceCache.get(dVar != null ? dVar.d() : null), View.class, "com.byted.broadcast.lite");
                if (view2 != null) {
                    addSurfaceView(view2);
                }
            } else {
                this.mGuestBg.setVisibility(0);
                View view3 = this.itemView;
                l.b(view3, "itemView");
                FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.guest_container, "id", "guest_container")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout2, "itemView.guest_container");
                frameLayout2.setVisibility(0);
                removeSurfaceView();
            }
            d dVar2 = this.mGuestInfo;
            updateSilenceStatus(dVar2 != null ? dVar2.d : 0);
        }

        private final void addSurfaceView(View view) {
            ViewParent parent;
            if (l.a(view != null ? view.getParent() : null, this.mSurfaceContainer)) {
                return;
            }
            if (view != null && (parent = view.getParent()) != null) {
                if (parent == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(view);
            }
            this.mSurfaceContainer.removeAllViews();
            ViewParent parent2 = view != null ? view.getParent() : null;
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent2, ViewGroup.class) ? parent2 : null, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (view != null) {
                view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            this.mSurfaceContainer.addView(view);
        }

        public final void removeSurfaceView() {
            this.mSurfaceContainer.removeAllViews();
        }

        public final void onReceiveDynamicEmojiMessage(by byVar) {
            l.d(byVar, "emojiMessage");
            DynamicEmojiView dynamicEmojiView = this.mDynamicEmojiView;
            if (dynamicEmojiView != null) {
                dynamicEmojiView.consumeDynamicEmojiMessage(getDynamicEmojiCoreMsg(byVar));
            }
        }

        public final DynamicEmojiCoreInfo getDynamicEmojiCoreMsg(by byVar) {
            l.d(byVar, "message");
            User user = byVar.a;
            l.b(user, "message.fromUser");
            TalkRoomDynamicEmoji talkRoomDynamicEmoji = byVar.c;
            l.b(talkRoomDynamicEmoji, "message.dynamicEmoji");
            ImageModel imageModel = byVar.d;
            l.b(imageModel, "message.randomEmojiImage");
            CommonMessageData commonMessageData = byVar.baseMessage;
            l.b(commonMessageData, "message.baseMessage");
            return new DynamicEmojiCoreInfo(user, talkRoomDynamicEmoji, imageModel, commonMessageData);
        }

        public final by getLinkMicDynamicEmojiMessage(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
            l.d(dynamicEmojiCoreInfo, "coreInfo");
            by byVar = new by();
            byVar.a = dynamicEmojiCoreInfo.getFromUser();
            byVar.c = dynamicEmojiCoreInfo.getDynamicEmoji();
            byVar.d = dynamicEmojiCoreInfo.getRandomEmojiImage();
            byVar.baseMessage = dynamicEmojiCoreInfo.getBaseMessage();
            return byVar;
        }
    }

    /* compiled from: VideoCameraRoomWindowAdapterV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2$EmptyStubViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "lastHeight", "", "(Lcom/bytedance/android/live/liveinteract/videotalk/adapter/VideoCameraRoomWindowAdapterV2;Landroid/view/View;I)V", "getLastHeight", "()I", "setLastHeight", "(I)V", "mEmptyTv", "Landroid/widget/TextView;", "mGuideEffect", "Lcom/bytedance/android/live/core/widget/HSImageView;", "bind", "", "position", "itemCount", "startInviteGuideEffect", "stopInviteGuideEffect", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class EmptyStubViewHolder extends RecyclerView.ViewHolder {
        private int lastHeight;
        private final TextView mEmptyTv;
        private final HSImageView mGuideEffect;
        final /* synthetic */ VideoCameraRoomWindowAdapterV2 this$0;

        /* compiled from: VideoCameraRoomWindowAdapterV2.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.videotalk.adapter.VideoCameraRoomWindowAdapterV2$EmptyStubViewHolder$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class AnonymousClass1 extends m implements Function1<View, ab> {
            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                invoke((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void invoke(View view) {
                l.d(view, "it");
                EmptyStubViewHolder.this.this$0.mCallback.onEmptyStubClick(EmptyStubViewHolder.this.getLayoutPosition(), EmptyStubViewHolder.this.mGuideEffect.a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyStubViewHolder(VideoCameraRoomWindowAdapterV2 videoCameraRoomWindowAdapterV2, View view, int i) {
            super(view);
            l.d(view, "itemView");
            this.this$0 = videoCameraRoomWindowAdapterV2;
            this.lastHeight = i;
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_empty_tips, "id", "tv_empty_tips"));
            l.b(findViewById, "itemView.findViewById(R.id.tv_empty_tips)");
            this.mEmptyTv = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_video_talkroom_effect, "id", "ttlive_video_talkroom_effect"));
            l.b(findViewById2, "itemView.findViewById(R.…ve_video_talkroom_effect)");
            this.mGuideEffect = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById2, HSImageView.class, "com.byted.broadcast.lite");
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }

        public final int getLastHeight() {
            return this.lastHeight;
        }

        public final void setLastHeight(int i) {
            this.lastHeight = i;
        }

        public final void bind(int position, int itemCount) {
            if (this.this$0.getIsAnchor()) {
                this.mEmptyTv.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talkroom_window_want_invite, "string", "ttlive_video_talkroom_window_want_invite")), CharSequence.class, "com.byted.broadcast.lite"));
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.mEmptyTv, View.class, "com.byted.broadcast.lite"), 0);
            } else {
                this.mEmptyTv.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_video_talkroom_window_want_link, "string", "ttlive_video_talkroom_window_want_link")), CharSequence.class, "com.byted.broadcast.lite"));
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.mEmptyTv, View.class, "com.byted.broadcast.lite"), 0);
            }
            if (position == itemCount - 1) {
                View view = this.itemView;
                l.b(view, "itemView");
                UIUtils.updateLayoutMargin((FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.empty_container, "id", "empty_container")), FrameLayout.class, "com.byted.broadcast.lite"), -3, -3, -3, 0);
                UIUtils.updateLayout(this.itemView, -3, this.lastHeight);
            } else {
                View view2 = this.itemView;
                l.b(view2, "itemView");
                UIUtils.updateLayoutMargin((FrameLayout) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.empty_container, "id", "empty_container")), FrameLayout.class, "com.byted.broadcast.lite"), -3, -3, -3, ay.b(1));
            }
            stopInviteGuideEffect();
        }

        public final void startInviteGuideEffect() {
            if (this.mGuideEffect.a()) {
                return;
            }
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.mGuideEffect, View.class, "com.byted.broadcast.lite"), 0);
            a j = ((e) ZeusTransformUtils.preCheckCast(c.a().a(VideoCameraRoomWindowAdapterV2.GUIDE_WEBP).c(true), e.class, "com.byted.broadcast.lite")).j();
            l.b(j, "Fresco.newDraweeControll…\n                .build()");
            this.mGuideEffect.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            if (this.this$0.getIsAnchor()) {
                this.mEmptyTv.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_invite_link, "string", "ttlive_live_radio_interact_invite_link"));
            } else {
                this.mEmptyTv.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_invite_friend, "string", "ttlive_live_radio_interact_invite_friend"));
            }
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b();
        }

        public final void stopInviteGuideEffect() {
            this.mGuideEffect.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.mGuideEffect, View.class, "com.byted.broadcast.lite"), 4);
            if (this.this$0.getIsAnchor()) {
                this.mEmptyTv.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_invite_link, "string", "ttlive_live_radio_interact_invite_link"));
            } else {
                this.mEmptyTv.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_waiting, "string", "ttlive_live_radio_interact_waiting"));
            }
        }
    }
}
