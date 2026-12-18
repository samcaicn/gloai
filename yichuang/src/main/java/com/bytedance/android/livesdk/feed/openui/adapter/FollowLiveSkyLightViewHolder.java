package com.bytedance.android.livesdk.feed.openui.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.feed.LiveFeedAdParams;
import com.bytedance.android.livesdk.feed.log.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.live.ExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.AvatarBorderViewController;
import com.bytedance.android.livesdkapi.view.LiveCircleView;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: HorizontalListAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0095\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u00128\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0002\u0010\u0018J\u001a\u0010(\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J:\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u00162&\u0010,\u001a\"\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00160-j\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0016`.H\u0002J\u0006\u0010/\u001a\u00020\u0014J\u001c\u00100\u001a\u00020\u00162\b\u00101\u001a\u0004\u0018\u00010\u00162\b\u00102\u001a\u0004\u0018\u00010\u0016H\u0002J(\u00103\u001a\u00020\u00142\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u0001052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0002J\u0006\u00106\u001a\u00020\u0014J\u0010\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020\u0014H\u0002J\u0006\u0010;\u001a\u00020\u0014R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u0012\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u0010\u0010!\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/adapter/FollowLiveSkyLightViewHolder;", "Lcom/bytedance/android/live/core/viewholder/BaseViewHolder;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "Lcom/bytedance/android/livesdk/feed/openui/util/SkylightLiveAnimUpdateListener;", "itemView", "Landroid/view/View;", "itemBg", "", "liveTagBg", "liveTagRadius", "liveTvNicknameColor", "liveUseNewStyle", "animationController", "Lcom/bytedance/android/live/base/api/ILiveBorderAnimControllerWrapper;", "onItemClick", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "room", "position", "", "enterFromMerge", "", "enterMethod", "(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/bytedance/android/live/base/api/ILiveBorderAnimControllerWrapper;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;)V", "context", "Landroid/content/Context;", "data", "Ljava/lang/Integer;", "liveTag", "Landroid/widget/TextView;", "liveTagLayout", "Landroid/widget/LinearLayout;", "mAvatarBorderViewController", "mCover", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mCurrentPosInList", "mLiveCircleView", "Lcom/bytedance/android/livesdkapi/view/LiveCircleView;", "mTvName", "bind", "configAdLiveSdkInfoExtra", "", "liveSDKInfoExtra", "map", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "endAnimation", "getIESLiveEffectAdTrackExtraServiceKey", "logExtra", "creativeID", "injectAdKV", "extra", "", "logLiveShow", "onAnimUpdate", "fraction", "", "setupTextStyle", "startAnimation", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FollowLiveSkyLightViewHolder extends com.bytedance.android.live.core.g.a<Room> {
    private HSImageView a;
    private TextView b;
    private Context c;
    private LiveCircleView d;
    private LinearLayout e;
    private TextView f;
    private ILiveBorderAnimControllerWrapper g;
    private Room h;
    private int i;
    private final Integer j;
    private final Integer k;
    private final Integer l;
    private final Integer m;
    private final Integer n;
    private final ILiveBorderAnimControllerWrapper o;
    private final Function2<Room, Integer, ab> p;
    private final String q;
    private final String r;

    public /* synthetic */ void a(Object obj, int i) {
        a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowLiveSkyLightViewHolder(View view, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper, Function2<? super Room, ? super Integer, ab> function2, String str, String str2) {
        super(view);
        ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper2 = (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveBorderAnimControllerWrapper, ILiveBorderAnimControllerWrapper.class, "com.byted.broadcast.lite");
        Function2<Room, Integer, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(view, "itemView");
        l.d(function22, "onItemClick");
        l.d(str, "enterFromMerge");
        l.d(str2, "enterMethod");
        this.j = num;
        this.k = num2;
        this.l = num3;
        this.m = num4;
        this.n = num5;
        this.o = iLiveBorderAnimControllerWrapper2;
        this.p = function22;
        this.q = str;
        this.r = str2;
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_cover, "id", "iv_cover")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "itemView.iv_cover");
        this.a = hSImageView;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "itemView.tv_name");
        this.b = textView;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "itemView.context");
        this.c = ZeusTransformUtils.wrapperContext(context, "com.byted.broadcast.lite");
        LiveCircleView liveCircleView = (LiveCircleView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_live_circle, "id", "iv_live_circle")), LiveCircleView.class, "com.byted.broadcast.lite");
        l.b(liveCircleView, "itemView.iv_live_circle");
        this.d = liveCircleView;
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_tag_layout, "id", "live_tag_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout, "itemView.live_tag_layout");
        this.e = linearLayout;
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_live_tag, "id", "tv_live_tag")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "itemView.tv_live_tag");
        this.f = textView2;
        this.i = -1;
        Drawable background = this.e.getBackground();
        if (!ZeusTransformUtils.instanceOf(background, GradientDrawable.class) || num == null) {
            return;
        }
        ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
        ((GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite")).setStroke(ZeusTransformUtils.getResources(this.c, "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_feed_follow_sky_live_tag_border, "dimen", "ttlive_feed_follow_sky_live_tag_border")), num.intValue());
        if (num3 != null) {
            ((GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite")).setCornerRadius(((Number) ZeusTransformUtils.preCheckCast(num3, Number.class, "com.byted.broadcast.lite")).intValue());
        }
        if (num2 != null) {
            ((GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite")).setColor(num2.intValue());
            this.d.setColors(num2.intValue(), num2.intValue());
        } else {
            this.d.setColors(Color.parseColor("#FF1764"), Color.parseColor("#ED3495"));
        }
        this.e.setBackground(background);
    }

    public void a(Room room, int i) {
        User owner;
        this.h = room;
        View view = this.itemView;
        l.b(view, "itemView");
        view.setScaleX(1.0f);
        View view2 = this.itemView;
        l.b(view2, "itemView");
        view2.setScaleY(1.0f);
        this.i = i;
        this.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(room, i), View.OnClickListener.class, "com.byted.broadcast.lite"));
        if (room != null && (owner = room.getOwner()) != null) {
            if (owner.getAvatarThumb() != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(this.a, ImageView.class, "com.byted.broadcast.lite"), owner.getAvatarThumb(), this.a.getWidth(), this.a.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
            } else {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.a, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
            }
            this.b.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        i();
        this.d.setVisibility(0);
        ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper = this.o;
        if (iLiveBorderAnimControllerWrapper != null && this.g == null) {
            this.g = iLiveBorderAnimControllerWrapper;
        } else if (this.g == null) {
            AvatarBorderViewController avatarBorderViewController = new AvatarBorderViewController(true, (View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"), (View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"), this.d);
            avatarBorderViewController.mEventType = "homepage_follow";
            ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper2 = (ILiveBorderAnimControllerWrapper) ZeusTransformUtils.preCheckCast(avatarBorderViewController, ILiveBorderAnimControllerWrapper.class, "com.byted.broadcast.lite");
            this.g = iLiveBorderAnimControllerWrapper2;
            if (!ZeusTransformUtils.instanceOf(iLiveBorderAnimControllerWrapper2, AvatarBorderViewController.class)) {
                iLiveBorderAnimControllerWrapper2 = null;
            }
            AvatarBorderViewController avatarBorderViewController2 = (AvatarBorderViewController) ZeusTransformUtils.preCheckCast(iLiveBorderAnimControllerWrapper2, AvatarBorderViewController.class, "com.byted.broadcast.lite");
            if (avatarBorderViewController2 != null) {
                avatarBorderViewController2.setCloseAnim(false);
            }
            ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper3 = this.g;
            if (!ZeusTransformUtils.instanceOf(iLiveBorderAnimControllerWrapper3, AvatarBorderViewController.class)) {
                iLiveBorderAnimControllerWrapper3 = null;
            }
            AvatarBorderViewController avatarBorderViewController3 = (AvatarBorderViewController) ZeusTransformUtils.preCheckCast(iLiveBorderAnimControllerWrapper3, AvatarBorderViewController.class, "com.byted.broadcast.lite");
            if (avatarBorderViewController3 != null) {
                avatarBorderViewController3.setIsFollowSkyLiveAnimScene(true);
            }
        }
        if (ZeusTransformUtils.instanceOf(this.g, AvatarBorderViewController.class)) {
            ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper4 = this.g;
            if (iLiveBorderAnimControllerWrapper4 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.view.AvatarBorderViewController");
            }
            ((AvatarBorderViewController) ZeusTransformUtils.preCheckCast(iLiveBorderAnimControllerWrapper4, AvatarBorderViewController.class, "com.byted.broadcast.lite")).bind((User) null, getClass());
        }
        this.itemView.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HorizontalListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ Room b;
        final /* synthetic */ int c;

        a(Room room, int i) {
            this.b = room;
            this.c = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.b != null) {
                FollowLiveSkyLightViewHolder.this.p.invoke(this.b, Integer.valueOf(this.c));
            }
        }
    }

    public final void f() {
        String str;
        String str2;
        String str3;
        Room room;
        ExtraInfo extraInfo;
        ExtraInfo extraInfo2;
        String log_pb;
        int i = this.i;
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("enter_from_merge", this.q);
        map.put("enter_method", this.r);
        Room room2 = this.h;
        String str4 = "";
        if (room2 == null || (str = room2.getOwnerUserId()) == null) {
            str = "";
        }
        map.put("anchor_id", str);
        Room room3 = this.h;
        if (room3 == null || (str2 = String.valueOf(room3.getId())) == null) {
            str2 = "";
        }
        map.put(DefaultLivePlayerActivity.ROOM_ID, str2);
        map.put("action_type", "click");
        Room room4 = this.h;
        if (room4 == null || (str3 = room4.getRequestId()) == null) {
            str3 = "";
        }
        map.put("request_id", str3);
        Room room5 = this.h;
        if (room5 != null && (log_pb = room5.getLog_pb()) != null) {
            str4 = log_pb;
        }
        map.put(DefaultLivePlayerActivity.LOG_PB, str4);
        Room room6 = this.h;
        if ((room6 != null ? room6.extra : null) != null && ((room = this.h) == null || (extraInfo2 = room.extra) == null || extraInfo2.xiguaUid != 0)) {
            Room room7 = this.h;
            String valueOf = String.valueOf((room7 == null || (extraInfo = room7.extra) == null) ? null : Long.valueOf(extraInfo.xiguaUid));
            l.b(valueOf, "java.lang.String.valueOf(data?.extra?.xiguaUid)");
            map.put("xg_uid", valueOf);
        }
        Room room8 = this.h;
        if (room8 == null || room8.appId != 0) {
            Room room9 = this.h;
            String valueOf2 = String.valueOf(room9 != null ? Long.valueOf(room9.appId) : null);
            l.b(valueOf2, "java.lang.String.valueOf(data?.appId)");
            map.put("anchor_aid", valueOf2);
        }
        a(map, this.h);
        b.a().a("livesdk_live_show", map);
        Room room10 = this.h;
        if (room10 == null || !PangleAdLogger.a.a().a(room10.getId())) {
            return;
        }
        PangleAdLogger.a.a().a(room10, "banner_ad", Integer.valueOf(i));
    }

    private final void a(Map<String, String> map, Room room) {
        String a2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null || room == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room.adRawString, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        try {
            String str = PangleAdLogger.a.a().a(room.getRoomId()) ? "union_ad" : "effective_ad";
            map2.put("is_other_channel", str);
            LiveFeedAdParams liveFeedAdParams = (LiveFeedAdParams) ZeusTransformUtils.preCheckCast(new Gson().fromJson(room.adRawString, LiveFeedAdParams.class), LiveFeedAdParams.class, "com.byted.broadcast.lite");
            if (liveFeedAdParams != null) {
                HashMap<String, String> hashMap = new HashMap<>();
                if (a(liveFeedAdParams.getLiveSDKInfoExtra(), hashMap)) {
                    a2 = a((String) ZeusTransformUtils.preCheckCast(hashMap.get("log_extra"), String.class, "com.byted.broadcast.lite"), liveFeedAdParams.getCreativeId());
                } else {
                    a2 = a(liveFeedAdParams.getLogExtra(), liveFeedAdParams.getCreativeId());
                }
                map2.put("IESLiveEffectAdTrackExtraServiceKey", a2);
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(hashMap.get("is_other_channel"), CharSequence.class, "com.byted.broadcast.lite"))) {
                    return;
                }
                com.bytedance.android.live.core.b_.a.e("FollowLiveSkyLightViewHolder", "adRawString is_other_channel unexpected: isOtherChannel=" + str + ", remote=" + ((String) ZeusTransformUtils.preCheckCast(hashMap.get("is_other_channel"), String.class, "com.byted.broadcast.lite")) + "; set as remote");
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(hashMap.get("is_other_channel"), CharSequence.class, "com.byted.broadcast.lite"))) {
                    return;
                }
                String str2 = hashMap.get("is_other_channel");
                if (str2 == null) {
                    l.a();
                }
                map2.put("is_other_channel", (String) ZeusTransformUtils.preCheckCast(str2, String.class, "com.byted.broadcast.lite"));
            }
        } catch (Exception e) {
            j.b().a("FollowLiveSkyLightViewHolder", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    private final boolean a(String str, HashMap<String, String> hashMap) {
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString("is_other_channel", "");
                String optString2 = jSONObject.optString("log_extra", "");
                String optString3 = jSONObject.optString("value", "");
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString2, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString3, CharSequence.class, "com.byted.broadcast.lite"))) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                        l.b(str2, "next");
                        map.put(str2, jSONObject.optString(str2));
                    }
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }
        return true;
    }

    private final String a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            jSONObject.put("log_extra", str);
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            jSONObject.put("creativeID", str2);
        }
        String jSONObject2 = jSONObject.toString();
        l.b(jSONObject2, "extJson.toString()");
        return jSONObject2;
    }

    private final void i() {
        Resources resources = ZeusTransformUtils.getResources(this.c, "com.byted.broadcast.lite");
        if (resources == null || resources.getConfiguration() == null) {
            return;
        }
        Integer num = this.m;
        this.b.setTextColor(num != null ? num.intValue() : ZeusTransformUtils.getResources(this.c, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_feed_open_d2_68, "color", "ttlive_feed_open_d2_68")));
    }

    public final void g() {
        ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper = this.g;
        if (iLiveBorderAnimControllerWrapper != null) {
            iLiveBorderAnimControllerWrapper.startAnimation((ImageView) ZeusTransformUtils.preCheckCast(this.a, ImageView.class, "com.byted.broadcast.lite"), (View) ZeusTransformUtils.preCheckCast(this.d, View.class, "com.byted.broadcast.lite"));
        }
    }

    public final void h() {
        ILiveBorderAnimControllerWrapper iLiveBorderAnimControllerWrapper = this.g;
        if (iLiveBorderAnimControllerWrapper != null) {
            iLiveBorderAnimControllerWrapper.endAnimation((ImageView) ZeusTransformUtils.preCheckCast(this.a, ImageView.class, "com.byted.broadcast.lite"), (View) ZeusTransformUtils.preCheckCast(this.d, View.class, "com.byted.broadcast.lite"));
        }
    }
}
