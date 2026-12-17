package com.bytedance.android.live.liveinteract.videotalk;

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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a;
import com.bytedance.android.live.liveinteract.api.b.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.multianchor.g.g;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.EmojiAnimationListener;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.p;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdk.utils.o;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.common.utility.Lists;
import com.facebook.drawee.backends.pipeline.c;
import com.facebook.drawee.backends.pipeline.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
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

/* compiled from: EqualTalkRoomAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004CDEFBc\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0002\u0010\u0012J\u000e\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\nJ\u0018\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010\nJ\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\b\u0010*\u001a\u00020\u000fH\u0016J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000fH\u0016J\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u000fH\u0016J&\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u000f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020201H\u0016J\u0018\u00103\u001a\u00020\u00022\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u000fH\u0016J\u0010\u00107\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0002H\u0016J\u0014\u00108\u001a\u00020.2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0016\u0010:\u001a\u00020.2\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u000101J\u0006\u0010<\u001a\u00020.J\u0016\u0010=\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\n2\u0006\u0010>\u001a\u00020?J\u001a\u0010@\u001a\u00020.2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0BR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR,\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001d¨\u0006G"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "mGuestList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "callback", "Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter$Callback;", "surfaceCache", "", "", "Landroid/view/View;", "isAnchor", "", "windowWidth", "", "windowHight", "showFrom", "(Ljava/util/List;Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter$Callback;Ljava/util/Map;ZIII)V", "()Z", "setAnchor", "(Z)V", "mCallback", "mLockList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/multianchor/model/LinkmicPositionItem;", "getShowFrom", "()I", "setShowFrom", "(I)V", "getSurfaceCache", "()Ljava/util/Map;", "setSurfaceCache", "(Ljava/util/Map;)V", "getWindowHight", "setWindowHight", "getWindowWidth", "setWindowWidth", "findLinkMicUserPosition", "userId", "linkmicId", "getGuestList", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "", "holder", "payloads", "", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewDetachedFromWindow", "setGuestListWithDiffUpdate", "guestList", "setLockList", "lockList", "tryFilterSelfFromGuestList", "updateGuestTicketAndReturnPosition", "ticket", "", "updateTalkState", "talkStateMap", "Ljava/util/HashMap;", "BaseGuestViewHolder", "Callback", "Companion", "EmptyStubViewHolder", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EqualTalkRoomAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int FEED_DOUYIIN_CITY = 1;
    public static final int FEED_DOUYIIN_SEARCH = 4;
    public static final int FEED_FULL_SCREEN = 3;
    public static final int FEED_HOTSOON_FOLLOW_AND_CITY = 2;
    public static final int NOT_FEED = 0;
    private static final int VIEW_TYPE_EMPTY = 0;
    private static final int VIEW_TYPE_GUEST = 1;
    private boolean isAnchor;
    private final Callback mCallback;
    private List<? extends d> mGuestList;
    private final ArrayList<g> mLockList;
    private int showFrom;
    private Map<String, ? extends View> surfaceCache;
    private int windowHight;
    private int windowWidth;

    /* compiled from: EqualTalkRoomAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0006H&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter$Callback;", "", "cityAnimationFinished", "", "endCountDown", "needCountDown", "", "onDynamicEmojiPlayEnd", "emojiMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicDynamicEmojiMessage;", "onEmptyStubClick", "position", "", "userInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "onGuestRankClick", "onGuestStubClick", "onGuestTalkStateChanged", "isTalking", "startOrEnqueueCityAnimation", "cityEffect", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/CityEffect;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface Callback {
        void cityAnimationFinished();

        void endCountDown();

        boolean needCountDown();

        void onDynamicEmojiPlayEnd(by byVar);

        void onEmptyStubClick(int i, d dVar);

        void onGuestRankClick(d dVar);

        void onGuestStubClick(d dVar);

        void onGuestTalkStateChanged(int position, boolean isTalking);

        void startOrEnqueueCityAnimation(CityEffect cityEffect);
    }

    public /* synthetic */ EqualTalkRoomAdapter(List list, Callback callback, Map map, boolean z, int i, int i2, int i3, int i4, kotlin.jvm.internal.g gVar) {
        this((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i4 & 2) != 0 ? (Callback) ZeusTransformUtils.preCheckCast((Object) null, Callback.class, "com.byted.broadcast.lite") : (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite"), (i4 & 4) != 0 ? (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, "com.byted.broadcast.lite") : (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? 0 : i, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? 0 : i3);
    }

    public EqualTalkRoomAdapter(List<? extends d> list, Callback callback, Map<String, ? extends View> map, boolean z, int i, int i2, int i3) {
        List<? extends d> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        Map<String, ? extends View> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(list2, "mGuestList");
        this.mGuestList = list2;
        this.surfaceCache = map2;
        this.isAnchor = z;
        this.windowWidth = i;
        this.windowHight = i2;
        this.showFrom = i3;
        this.mCallback = callback2;
        this.mLockList = new ArrayList<>();
    }

    public final int getShowFrom() {
        return this.showFrom;
    }

    public final Map<String, View> getSurfaceCache() {
        return this.surfaceCache;
    }

    public final int getWindowHight() {
        return this.windowHight;
    }

    public final int getWindowWidth() {
        return this.windowWidth;
    }

    /* renamed from: isAnchor, reason: from getter */
    public final boolean getIsAnchor() {
        return this.isAnchor;
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    public final void setShowFrom(int i) {
        this.showFrom = i;
    }

    public final void setSurfaceCache(Map<String, ? extends View> map) {
        this.surfaceCache = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public final void setWindowHight(int i) {
        this.windowHight = i;
    }

    public final void setWindowWidth(int i) {
        this.windowWidth = i;
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        l.d(parent, "parent");
        if (viewType == 0) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(parent.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_video_equal_talkroom_window_empty_stub, "layout", "ttlive_item_video_equal_talkroom_window_empty_stub"), parent, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(pare…mpty_stub, parent, false)");
            inflate.getLayoutParams().width = this.windowWidth;
            inflate.getLayoutParams().height = this.windowHight;
            int i = this.showFrom;
            if (i == 1 || i == 2) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_empty_tips, "id", "tv_empty_tips")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView, "view.tv_empty_tips");
                textView.setTextSize(6.0f);
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.plus, "id", "plus")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView, "view.plus");
                imageView.getLayoutParams().width = an.a(10.0f);
                ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.plus, "id", "plus")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView2, "view.plus");
                imageView2.getLayoutParams().height = an.a(10.0f);
                ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_lock, "id", "iv_lock")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView3, "view.iv_lock");
                imageView3.getLayoutParams().width = an.a(20.0f);
                ImageView imageView4 = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_lock, "id", "iv_lock")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView4, "view.iv_lock");
                imageView4.getLayoutParams().height = an.a(20.0f);
            }
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new EmptyStubViewHolder(this, inflate), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        }
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(parent.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_video_equal_talkroom_window_guest_stub, "layout", "ttlive_item_video_equal_talkroom_window_guest_stub"), parent, false, "com.byted.broadcast.lite");
        l.b(inflate2, "LayoutInflater.from(pare…(layoutId, parent, false)");
        inflate2.getLayoutParams().width = this.windowWidth;
        inflate2.getLayoutParams().height = this.windowHight;
        int i2 = this.showFrom;
        if (i2 == 1 || i2 == 2) {
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.guest_name, "id", "guest_name")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "view.guest_name");
            textView2.setTextSize(6.0f);
        }
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new BaseGuestViewHolder(this, inflate2), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public int getItemViewType(int position) {
        String d = ((d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(position), d.class, "com.byted.broadcast.lite")).d();
        return (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_MALE, CharSequence.class, "com.byted.broadcast.lite"))) ? 0 : 1;
    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        l.d(holder, "holder");
        if (ZeusTransformUtils.instanceOf(holder, EmptyStubViewHolder.class)) {
            ((EmptyStubViewHolder) ZeusTransformUtils.preCheckCast(holder, EmptyStubViewHolder.class, "com.byted.broadcast.lite")).bind((d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(position), d.class, "com.byted.broadcast.lite"), position);
        } else if (ZeusTransformUtils.instanceOf(holder, BaseGuestViewHolder.class)) {
            ((BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseGuestViewHolder.class, "com.byted.broadcast.lite")).bind((d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(position), d.class, "com.byted.broadcast.lite"), position);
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
        if (ZeusTransformUtils.instanceOf(holder, BaseGuestViewHolder.class)) {
            Object obj = list.get(0);
            if (obj == null) {
                throw new u("null cannot be cast to non-null type android.os.Bundle");
            }
            Bundle bundle = (Bundle) ZeusTransformUtils.preCheckCast(obj, Bundle.class, "com.byted.broadcast.lite");
            ((BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseGuestViewHolder.class, "com.byted.broadcast.lite")).updateGuestInfo((d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(position), d.class, "com.byted.broadcast.lite"));
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1823813192:
                            if (!str.equals(DiffCallBack.PAYLOAD_KEY_FAN_TICKET)) {
                                break;
                            } else {
                                ((BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseGuestViewHolder.class, "com.byted.broadcast.lite")).updateFanTicketCount(bundle.getLong(DiffCallBack.PAYLOAD_KEY_FAN_TICKET));
                                break;
                            }
                        case -656849637:
                            if (!str.equals(DiffCallBack.PAYLOAD_KEY_AVATAR_MEDIUM)) {
                                break;
                            } else {
                                ((BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseGuestViewHolder.class, "com.byted.broadcast.lite")).updateAvatarMedium();
                                break;
                            }
                        case -39481008:
                            if (!str.equals(DiffCallBack.PAYLOAD_KEY_SILENCE_STATUS)) {
                                break;
                            } else {
                                ((BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseGuestViewHolder.class, "com.byted.broadcast.lite")).updateSilenceStatus(bundle.getInt(DiffCallBack.PAYLOAD_KEY_SILENCE_STATUS));
                                break;
                            }
                        case 1939875509:
                            if (!str.equals(DiffCallBack.PAYLOAD_KEY_MEDIA_TYPE)) {
                                break;
                            } else {
                                ((BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseGuestViewHolder.class, "com.byted.broadcast.lite")).onMediaTypeChanged(bundle.getInt(DiffCallBack.PAYLOAD_KEY_MEDIA_TYPE));
                                break;
                            }
                    }
                }
            }
        }
    }

    public void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        l.d(holder, "holder");
        if (ZeusTransformUtils.instanceOf(holder, BaseGuestViewHolder.class)) {
            ((BaseGuestViewHolder) ZeusTransformUtils.preCheckCast(holder, BaseGuestViewHolder.class, "com.byted.broadcast.lite")).onViewDetachedFromWindow();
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
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.mLockList, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            g gVar = (g) ZeusTransformUtils.preCheckCast(it.next(), g.class, "com.byted.broadcast.lite");
            ((d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(gVar.a), d.class, "com.byted.broadcast.lite")).z = gVar.b;
        }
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
                Callback callback = this.mCallback;
                if (callback != null) {
                    callback.onGuestTalkStateChanged(i, dVar.b());
                }
            }
        }
    }

    public final int findLinkMicUserPosition(String userId, String linkmicId) {
        l.d(userId, "userId");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.mGuestList, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.mGuestList.get(i), d.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(userId, CharSequence.class, "com.byted.broadcast.lite"))) {
                User a = dVar.a();
                if (l.a(a != null ? a.getId() : null, userId)) {
                    return i;
                }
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

    public final void setLockList(List<g> lockList) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(lockList, List.class, "com.byted.broadcast.lite");
        this.mLockList.clear();
        if (list != null) {
            this.mLockList.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: EqualTalkRoomAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0003H\u0002J\u0018\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)H\u0007J\b\u0010*\u001a\u00020$H\u0002J\u0010\u0010+\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0014H\u0002J\u0006\u0010,\u001a\u00020$J\u000e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u0002002\u0006\u00102\u001a\u00020.J\b\u00103\u001a\u00020\u001cH\u0002J\u0010\u00104\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0014H\u0002J\u000e\u00105\u001a\u00020$2\u0006\u00106\u001a\u00020)J\u000e\u00107\u001a\u00020$2\u0006\u00108\u001a\u000200J\u000e\u00109\u001a\u00020$2\u0006\u0010:\u001a\u00020\u001cJ\u0006\u0010;\u001a\u00020$J\b\u0010<\u001a\u00020$H\u0002J\u0010\u0010=\u001a\u00020$2\u0006\u0010>\u001a\u00020?H\u0002J\u0006\u0010@\u001a\u00020$J\u000e\u0010A\u001a\u00020$2\u0006\u0010B\u001a\u00020CJ\u0006\u0010D\u001a\u00020$J\b\u0010E\u001a\u00020$H\u0002J\u000e\u0010F\u001a\u00020$2\u0006\u0010>\u001a\u00020?J\u0010\u0010G\u001a\u00020$2\u0006\u0010>\u001a\u00020?H\u0002J\u0010\u0010H\u001a\u00020$2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010I\u001a\u00020$H\u0002J\u0010\u0010J\u001a\u00020$2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010K\u001a\u00020$H\u0002J\b\u0010L\u001a\u00020$H\u0002J\b\u0010M\u001a\u00020$H\u0002J\b\u0010N\u001a\u00020$H\u0002J\u0010\u0010O\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0014H\u0002J\u0006\u0010P\u001a\u00020$J\u0010\u0010Q\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0014H\u0002J\u000e\u0010R\u001a\u00020$2\u0006\u0010S\u001a\u00020TJ\u000e\u0010U\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0014J\u0010\u0010V\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0014H\u0002J\u000e\u0010W\u001a\u00020$2\u0006\u0010X\u001a\u00020)R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Y"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter$BaseGuestViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter;Landroid/view/View;)V", "identityImageView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mAnimationView", "mBgMaskLayer", "mCityAnimView", "mCityName", "Landroid/widget/TextView;", "mCityNameTimerDisposable", "Lio/reactivex/disposables/Disposable;", "mDynamicEmojiView", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiView;", "mGuestAvatar", "Landroid/widget/ImageView;", "mGuestBg", "mGuestInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getMGuestInfo", "()Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "setMGuestInfo", "(Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;)V", "mGuestName", "mHostLabel", "mIsLinkSucAnimFinished", "", "mPreviewTimeDownSubscribe", "mRadioEffect", "mSilenceVideo", "mSurfaceContainer", "Landroid/widget/FrameLayout;", "mViewDetached", "addSurfaceView", "", "view", "bind", "guestInfo", "position", "", "bindGuestInfo", "bindLinkSuccessGuestInfo", "endCountDown", "getDynamicEmojiCoreMsg", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "message", "Lcom/bytedance/android/livesdk/message/model/LinkMicDynamicEmojiMessage;", "getLinkMicDynamicEmojiMessage", "coreInfo", "isAnchor", "linkSucAnimationSelf", "onMediaTypeChanged", "media", "onReceiveDynamicEmojiMessage", "emojiMessage", "onTalkStateChanged", "isTalking", "onViewDetachedFromWindow", "prepareMatchAnimation2", "realStartCityAnimation", "cityEffect", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/CityEffect;", "removeSurfaceView", "setCountdownText", "countDownText", "", "startAnimation", "startAudioAnimation", "startCityAnimation", "startCityNameAnimation", "startCityNameAnimationTimer", "startGuestNameAnimation", "startMaskLayerAnimation", "startMatchFinishAnimation", "startMatchingAnimation", "startUserNameAnimation", "stopAudioAnimation", "updateAnimationStates", "updateAvatarMedium", "updateCountDownStatus", "updateFanTicketCount", "fanTicketCount", "", "updateGuestInfo", "updateHostLabel", "updateSilenceStatus", "silenceStatus", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class BaseGuestViewHolder extends RecyclerView.ViewHolder {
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
        private final View mHostLabel;
        private boolean mIsLinkSucAnimFinished;
        private Disposable mPreviewTimeDownSubscribe;
        private final HSImageView mRadioEffect;
        private final View mSilenceVideo;
        private final FrameLayout mSurfaceContainer;
        private boolean mViewDetached;
        final /* synthetic */ EqualTalkRoomAdapter this$0;

        /* compiled from: EqualTalkRoomAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$2, reason: invalid class name */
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
                Callback callback = BaseGuestViewHolder.this.this$0.mCallback;
                if (callback != null) {
                    callback.onGuestStubClick(BaseGuestViewHolder.this.getMGuestInfo());
                }
            }
        }

        /* compiled from: EqualTalkRoomAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$3, reason: invalid class name */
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
                Callback callback = BaseGuestViewHolder.this.this$0.mCallback;
                if (callback != null) {
                    callback.onGuestStubClick(BaseGuestViewHolder.this.getMGuestInfo());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseGuestViewHolder(EqualTalkRoomAdapter equalTalkRoomAdapter, View view) {
            super(view);
            l.d(view, "itemView");
            this.this$0 = equalTalkRoomAdapter;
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
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.dynamic_emoji_view, "id", "dynamic_emoji_view"));
            l.b(findViewById5, "itemView.findViewById(R.id.dynamic_emoji_view)");
            DynamicEmojiView dynamicEmojiView = (DynamicEmojiView) ZeusTransformUtils.preCheckCast(findViewById5, DynamicEmojiView.class, "com.byted.broadcast.lite");
            this.mDynamicEmojiView = dynamicEmojiView;
            View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.surface_container, "id", "surface_container"));
            l.b(findViewById6, "itemView.findViewById(R.id.surface_container)");
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById6, FrameLayout.class, "com.byted.broadcast.lite");
            this.mSurfaceContainer = frameLayout;
            View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.silence_video, "id", "silence_video"));
            l.b(findViewById7, "itemView.findViewById(R.id.silence_video)");
            this.mSilenceVideo = findViewById7;
            View findViewById8 = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_identity, "id", "iv_identity"));
            l.b(findViewById8, "itemView.findViewById(R.id.iv_identity)");
            this.identityImageView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById8, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById9 = view.findViewById(ZeusTransformUtils.mapRes(R.id.empty_anim_view, "id", "empty_anim_view"));
            l.b(findViewById9, "itemView.findViewById(R.id.empty_anim_view)");
            this.mAnimationView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById9, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById10 = view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_host_label, "id", "tv_host_label"));
            l.b(findViewById10, "itemView.findViewById(R.id.tv_host_label)");
            this.mHostLabel = findViewById10;
            View findViewById11 = view.findViewById(ZeusTransformUtils.mapRes(R.id.guest_bg_mask_layer, "id", "guest_bg_mask_layer"));
            l.b(findViewById11, "itemView.findViewById(R.id.guest_bg_mask_layer)");
            this.mBgMaskLayer = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById11, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById12 = view.findViewById(ZeusTransformUtils.mapRes(R.id.empty_city_anim_view, "id", "empty_city_anim_view"));
            l.b(findViewById12, "itemView.findViewById(R.id.empty_city_anim_view)");
            this.mCityAnimView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById12, HSImageView.class, "com.byted.broadcast.lite");
            View findViewById13 = view.findViewById(ZeusTransformUtils.mapRes(R.id.city_name, "id", "city_name"));
            l.b(findViewById13, "itemView.findViewById(R.id.city_name)");
            this.mCityName = (TextView) ZeusTransformUtils.preCheckCast(findViewById13, TextView.class, "com.byted.broadcast.lite");
            if (equalTalkRoomAdapter.getShowFrom() == 0) {
                view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.BaseGuestViewHolder.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Callback callback = BaseGuestViewHolder.this.this$0.mCallback;
                        if (callback != null) {
                            callback.onGuestStubClick(BaseGuestViewHolder.this.getMGuestInfo());
                        }
                    }
                }, View.OnClickListener.class, "com.byted.broadcast.lite"));
                frameLayout.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
                imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass3(), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            if (dynamicEmojiView != null) {
                dynamicEmojiView.setOnEmojiAnimationListener((EmojiAnimationListener) ZeusTransformUtils.preCheckCast(new EmojiAnimationListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.BaseGuestViewHolder.4
                    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.widget.EmojiAnimationListener
                    public void onEnd(DynamicEmojiCoreInfo coreInfo) {
                        Callback callback;
                        if (coreInfo == null || !coreInfo.getDynamicEmoji().isRandomEmoji || (callback = BaseGuestViewHolder.this.this$0.mCallback) == null) {
                            return;
                        }
                        callback.onDynamicEmojiPlayEnd(BaseGuestViewHolder.this.getLinkMicDynamicEmojiMessage(coreInfo));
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

        /* JADX WARN: Removed duplicated region for block: B:11:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x00b4  */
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
                if (r1 == 0) goto L68
                java.lang.Class<com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2> r1 = com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r1 = (com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2) r1
                com.bytedance.android.live.base.model.user.User r3 = r7.a()
                java.lang.String r4 = "guestInfo.user"
                kotlin.jvm.internal.l.b(r3, r4)
                java.lang.String r3 = r3.getId()
                java.lang.String r5 = "guestInfo.user.id"
                kotlin.jvm.internal.l.b(r3, r5)
                boolean r1 = r1.k(r3)
                if (r1 != 0) goto L68
                r6.updateAnimationStates(r7)
                java.lang.Class<com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2> r1 = com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r0 = (com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2) r0
                com.bytedance.android.live.base.model.user.User r1 = r7.a()
                kotlin.jvm.internal.l.b(r1, r4)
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
                r6.updateHostLabel(r7)
                r6.updateCountDownStatus(r7)
                java.lang.String r0 = r7.K
                java.lang.Class<java.lang.CharSequence> r1 = java.lang.CharSequence.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                if (r0 == 0) goto L90
                boolean r0 = kotlin.e.n.a(r0)
                if (r0 == 0) goto L91
            L90:
                r8 = 1
            L91:
                if (r8 != 0) goto Lb4
                com.facebook.drawee.backends.pipeline.e r8 = com.facebook.drawee.backends.pipeline.c.a()
                java.lang.String r7 = r7.K
                com.facebook.drawee.backends.pipeline.e r7 = r8.a(r7)
                com.facebook.drawee.b.a r7 = r7.j()
                java.lang.String r8 = "Fresco.newDraweeControll…fo.cornerMarkUrl).build()"
                kotlin.jvm.internal.l.b(r7, r8)
                java.lang.Class<com.facebook.drawee.g.a> r8 = com.facebook.drawee.g.a.class
                java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r2)
                com.facebook.drawee.g.a r7 = (com.facebook.drawee.g.a) r7
                com.bytedance.android.live.core.widget.HSImageView r8 = r6.identityImageView
                r8.setController(r7)
                goto Lba
            Lb4:
                com.bytedance.android.live.core.widget.HSImageView r7 = r6.identityImageView
                r8 = 0
                r7.setImageDrawable(r8)
            Lba:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter.BaseGuestViewHolder.bind(com.bytedance.android.live.liveinteract.plantform.model.d, int):void");
        }

        private final void updateAnimationStates(d dVar) {
            linkSucAnimationSelf(dVar);
        }

        private final void linkSucAnimationSelf(d dVar) {
            if (!this.mIsLinkSucAnimFinished && dVar.E == b.c.a()) {
                bindLinkSuccessGuestInfo(dVar);
            } else {
                bindGuestInfo();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void bindGuestInfo() {
            User a;
            User a2;
            String nickName;
            User a3;
            ImageView imageView = this.mGuestAvatar;
            d dVar = this.mGuestInfo;
            ImageModel imageModel = null;
            com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, (dVar == null || (a3 = dVar.a()) == null) ? null : a3.getAvatarMedium());
            TextView textView = this.mGuestName;
            d dVar2 = this.mGuestInfo;
            textView.setText((CharSequence) ((dVar2 == null || (a2 = dVar2.a()) == null || (nickName = a2.getNickName()) == null) ? ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite") : ZeusTransformUtils.preCheckCast(nickName, CharSequence.class, "com.byted.broadcast.lite")));
            HSImageView hSImageView = this.mGuestBg;
            d dVar3 = this.mGuestInfo;
            if (dVar3 != null && (a = dVar3.a()) != null) {
                imageModel = a.getAvatarMedium();
            }
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, imageModel, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(15), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
        }

        private final void bindLinkSuccessGuestInfo(d dVar) {
            if (dVar.I && dVar.H) {
                a a = a.a();
                l.b(a, "LinkPlayerState.inst()");
                if (a.f()) {
                    Callback callback = this.this$0.mCallback;
                    if (callback != null) {
                        callback.startOrEnqueueCityAnimation(dVar.G);
                        return;
                    }
                    return;
                }
            }
            startAnimation();
        }

        public final void startAnimation() {
            if (this.mViewDetached) {
                return;
            }
            DynamicEmojiView dynamicEmojiView = this.mDynamicEmojiView;
            if (dynamicEmojiView != null) {
                dynamicEmojiView.setVisibility(8);
            }
            this.mSilenceVideo.setVisibility(8);
            startMatchingAnimation();
            this.mGuestName.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_waiting, "string", "ttlive_live_radio_interact_waiting"));
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mGuestName, "alpha", 0.5f, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mGuestName, "translationY", 0.0f, 30.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.setDuration(300L);
            animatorSet.start();
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$startAnimation$1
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
                    EqualTalkRoomAdapter.BaseGuestViewHolder.this.prepareMatchAnimation2();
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
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$startGuestNameAnimation$1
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
                    EqualTalkRoomAdapter.BaseGuestViewHolder.this.startUserNameAnimation();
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
            com.facebook.drawee.b.a j = ((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(a.a(com.bytedance.android.livesdk.chatroom.utils.l.c(imageModel)), e.class, "com.byted.broadcast.lite")).c(true), e.class, "com.byted.broadcast.lite")).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new EqualTalkRoomAdapter$BaseGuestViewHolder$startMatchingAnimation$controller$1(this), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), e.class, "com.byted.broadcast.lite")).j();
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
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$startUserNameAnimation$2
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
                    EqualTalkRoomAdapter.Callback callback;
                    d mGuestInfo = EqualTalkRoomAdapter.BaseGuestViewHolder.this.getMGuestInfo();
                    if (mGuestInfo == null || (cityEffect = mGuestInfo.G) == null || (callback = EqualTalkRoomAdapter.BaseGuestViewHolder.this.this$0.mCallback) == null) {
                        return;
                    }
                    callback.startOrEnqueueCityAnimation(cityEffect);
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
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$startMatchFinishAnimation$2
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
                    EqualTalkRoomAdapter.BaseGuestViewHolder.this.mIsLinkSucAnimFinished = true;
                    EqualTalkRoomAdapter.BaseGuestViewHolder.this.bindGuestInfo();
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
            ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new Animator.AnimatorListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$startMaskLayerAnimation$1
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
                    EqualTalkRoomAdapter.BaseGuestViewHolder.this.realStartCityAnimation(cityEffect);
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
            com.facebook.drawee.b.a j = ((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(c.a().a(com.bytedance.android.livesdk.chatroom.utils.l.c(cityEffect.cityEffect)), e.class, "com.byted.broadcast.lite")).c(true), e.class, "com.byted.broadcast.lite")).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new EqualTalkRoomAdapter$BaseGuestViewHolder$realStartCityAnimation$controller$1(this), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), e.class, "com.byted.broadcast.lite")).j();
            l.b(j, "Fresco.newDraweeControll…\n                .build()");
            this.mCityAnimView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            this.mCityAnimView.setVisibility(0);
            this.mCityName.setVisibility(4);
            startCityNameAnimationTimer(cityEffect);
        }

        private final void startCityNameAnimationTimer(final CityEffect cityEffect) {
            this.mCityNameTimerDisposable = com.bytedance.android.livesdk.utils.c.b.a(1250L, TimeUnit.MILLISECONDS).take(1L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$startCityNameAnimationTimer$1
                public /* synthetic */ void accept(Object obj) {
                    accept((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void accept(Long l) {
                    EqualTalkRoomAdapter.BaseGuestViewHolder.this.startCityNameAnimation(cityEffect);
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void startCityNameAnimation(CityEffect cityEffect) {
            this.mCityName.setText((CharSequence) ZeusTransformUtils.preCheckCast(cityEffect.city, CharSequence.class, "com.byted.broadcast.lite"));
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mCityName, "alpha", 0.0f, 0.2f, 0.5f, 1.0f);
            l.b(ofFloat, "alphaAnim");
            ofFloat.setDuration(500L);
            ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofFloat.start();
            this.mCityName.setVisibility(0);
        }

        private final void updateCountDownStatus(d dVar) {
            String id;
            Callback callback;
            Disposable disposable = this.mPreviewTimeDownSubscribe;
            if (disposable != null) {
                disposable.dispose();
            }
            User a = dVar.a();
            if (a == null || (id = a.getId()) == null) {
                return;
            }
            if (!l.a(id, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                id = null;
            }
            if (id == null || (callback = this.this$0.mCallback) == null || !callback.needCountDown()) {
                return;
            }
            this.mPreviewTimeDownSubscribe = com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(6L).map((Function) ZeusTransformUtils.preCheckCast(new Function<T, R>() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$updateCountDownStatus$2$1
                public final long apply(long j) {
                    return 5 - j;
                }

                public /* synthetic */ Object apply(Object obj) {
                    return Long.valueOf(apply(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue()));
                }
            }, Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$updateCountDownStatus$$inlined$let$lambda$1
                public /* synthetic */ void accept(Object obj) {
                    accept(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue());
                }

                public final void accept(long j) {
                    EqualTalkRoomAdapter.BaseGuestViewHolder.this.setCountdownText(String.valueOf(j));
                    if (j == 0) {
                        EqualTalkRoomAdapter.BaseGuestViewHolder.this.endCountDown();
                        EqualTalkRoomAdapter.Callback callback2 = EqualTalkRoomAdapter.BaseGuestViewHolder.this.this$0.mCallback;
                        if (callback2 != null) {
                            callback2.endCountDown();
                        }
                    }
                }
            }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$BaseGuestViewHolder$updateCountDownStatus$2$3
                public final void accept(Throwable th) {
                }

                public /* synthetic */ void accept(Object obj) {
                    accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }

        private final void updateHostLabel(d dVar) {
            r<IVideoTalkRoomSubScene> r;
            IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
            SwitchSceneWithPlayModeEvent a;
            List<Integer> b;
            View view = this.itemView;
            l.b(view, "itemView");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_host_label, "id", "tv_host_label")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "itemView.tv_host_label");
            textView.setVisibility(8);
            RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
            if (roomContext == null || (r = roomContext.r()) == null || (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) == null || (a = iVideoTalkRoomSubScene.a()) == null || (b = a.b()) == null) {
                return;
            }
            if (!b.contains(1)) {
                b = null;
            }
            if (b != null) {
                User a2 = dVar.a();
                if ((a2 != null ? a2.getId() : null) != null) {
                    User a3 = dVar.a();
                    String id = a3 != null ? a3.getId() : null;
                    User owner = ((Room) ZeusTransformUtils.preCheckCast(roomContext.a().a(), Room.class, "com.byted.broadcast.lite")).getOwner();
                    if (l.a(id, owner != null ? owner.getId() : null)) {
                        View view2 = this.itemView;
                        l.b(view2, "itemView");
                        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_host_label, "id", "tv_host_label")), TextView.class, "com.byted.broadcast.lite");
                        l.b(textView2, "itemView.tv_host_label");
                        textView2.setVisibility(0);
                        return;
                    }
                }
                View view3 = this.itemView;
                l.b(view3, "itemView");
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.tv_host_label, "id", "tv_host_label")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, "itemView.tv_host_label");
                textView3.setVisibility(8);
            }
        }

        private final boolean isAnchor() {
            User a;
            w<Room> a2;
            Room room;
            RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
            String str = null;
            String ownerUserId = (roomContext == null || (a2 = roomContext.a()) == null || (room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) == null) ? null : room.getOwnerUserId();
            d dVar = this.mGuestInfo;
            if (dVar != null && (a = dVar.a()) != null) {
                str = a.getId();
            }
            return l.a(ownerUserId, str);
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
                this.mSilenceVideo.setVisibility(0);
            } else {
                this.mSilenceVideo.setVisibility(4);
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
            d dVar = this.mGuestInfo;
            if (dVar != null && dVar.y == 2) {
                SettingKey<p> settingKey = LiveConfigSettingKeys.LIVE_KTV_VOLUME_ANIM_CONFIG;
                l.b(settingKey, "LiveConfigSettingKeys.LIVE_KTV_VOLUME_ANIM_CONFIG");
                p pVar = (p) ZeusTransformUtils.preCheckCast(settingKey.getValue(), p.class, "com.byted.broadcast.lite");
                int i = 0;
                this.mRadioEffect.setVisibility(0);
                e a2 = c.a();
                d dVar2 = this.mGuestInfo;
                if (dVar2 != null && (a = dVar2.a()) != null) {
                    i = a.getGender();
                }
                com.facebook.drawee.b.a j = ((e) ZeusTransformUtils.preCheckCast(a2.a(pVar.a(i)).c(true), e.class, "com.byted.broadcast.lite")).j();
                l.b(j, "Fresco.newDraweeControll…                 .build()");
                this.mRadioEffect.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
                return;
            }
            this.mRadioEffect.setVisibility(4);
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
                if (surfaceCache != null) {
                    d dVar = this.mGuestInfo;
                    View view2 = (View) ZeusTransformUtils.preCheckCast(surfaceCache.get(dVar != null ? dVar.d() : null), View.class, "com.byted.broadcast.lite");
                    if (view2 != null) {
                        addSurfaceView(view2);
                    }
                }
            } else if (media == 2) {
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

        public final void endCountDown() {
            View view = this.itemView;
            l.b(view, "itemView");
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.countdown_preview, "id", "countdown_preview")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "itemView.countdown_preview");
            frameLayout.setVisibility(4);
        }

        public final void setCountdownText(String countDownText) {
            l.d(countDownText, "countDownText");
            View view = this.itemView;
            l.b(view, "itemView");
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.countdown_preview, "id", "countdown_preview")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "itemView.countdown_preview");
            if (frameLayout.getVisibility() == 4) {
                View view2 = this.itemView;
                l.b(view2, "itemView");
                FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.countdown_preview, "id", "countdown_preview")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout2, "itemView.countdown_preview");
                frameLayout2.setVisibility(0);
            }
            View view3 = this.itemView;
            l.b(view3, "itemView");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.tv_count_down, "id", "tv_count_down")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "itemView.tv_count_down");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(countDownText, CharSequence.class, "com.byted.broadcast.lite"));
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

    /* compiled from: EqualTalkRoomAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter$EmptyStubViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/bytedance/android/live/liveinteract/videotalk/EqualTalkRoomAdapter;Landroid/view/View;)V", "mGuestInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "getMGuestInfo", "()Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "setMGuestInfo", "(Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;)V", "bind", "", "linkPlayerInfo", "position", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class EmptyStubViewHolder extends RecyclerView.ViewHolder {
        private d mGuestInfo;
        final /* synthetic */ EqualTalkRoomAdapter this$0;

        /* compiled from: EqualTalkRoomAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.videotalk.EqualTalkRoomAdapter$EmptyStubViewHolder$1, reason: invalid class name */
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
                Callback callback = EmptyStubViewHolder.this.this$0.mCallback;
                if (callback != null) {
                    callback.onEmptyStubClick(EmptyStubViewHolder.this.getLayoutPosition(), EmptyStubViewHolder.this.getMGuestInfo());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyStubViewHolder(EqualTalkRoomAdapter equalTalkRoomAdapter, View view) {
            super(view);
            l.d(view, "itemView");
            this.this$0 = equalTalkRoomAdapter;
            if (equalTalkRoomAdapter.getShowFrom() == 0) {
                view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
        }

        public final d getMGuestInfo() {
            return this.mGuestInfo;
        }

        public final void setMGuestInfo(d dVar) {
            this.mGuestInfo = dVar;
        }

        public final void bind(d dVar, int i) {
            l.d(dVar, "linkPlayerInfo");
            this.mGuestInfo = dVar;
            if (dVar.z == g.a.b.ordinal()) {
                View view = this.itemView;
                l.b(view, "itemView");
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_lock, "id", "iv_lock")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView, "itemView.iv_lock");
                imageView.setVisibility(0);
                View view2 = this.itemView;
                l.b(view2, "itemView");
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.ll_empty_container, "id", "ll_empty_container")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout, "itemView.ll_empty_container");
                linearLayout.setVisibility(8);
                return;
            }
            View view3 = this.itemView;
            l.b(view3, "itemView");
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.iv_lock, "id", "iv_lock")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView2, "itemView.iv_lock");
            imageView2.setVisibility(8);
            View view4 = this.itemView;
            l.b(view4, "itemView");
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.ll_empty_container, "id", "ll_empty_container")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout2, "itemView.ll_empty_container");
            linearLayout2.setVisibility(0);
            if (this.this$0.getIsAnchor()) {
                View view5 = this.itemView;
                l.b(view5, "itemView");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.guest_pos_empty, "id", "guest_pos_empty")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView, "itemView.guest_pos_empty");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i + 1), CharSequence.class, "com.byted.broadcast.lite"));
                View view6 = this.itemView;
                l.b(view6, "itemView");
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.guest_pos_empty, "id", "guest_pos_empty")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView2, "itemView.guest_pos_empty");
                textView2.setVisibility(0);
                View view7 = this.itemView;
                l.b(view7, "itemView");
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.tv_empty_tips, "id", "tv_empty_tips")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, "itemView.tv_empty_tips");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_invite_link, "string", "ttlive_live_radio_interact_invite_link")), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            View view8 = this.itemView;
            l.b(view8, "itemView");
            ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.plus, "id", "plus")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView3, "itemView.plus");
            imageView3.setVisibility(0);
            View view9 = this.itemView;
            l.b(view9, "itemView");
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.tv_empty_tips, "id", "tv_empty_tips")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView4, "itemView.tv_empty_tips");
            textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_waiting, "string", "ttlive_live_radio_interact_waiting")), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }
}
