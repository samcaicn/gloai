package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.event.am;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.ShortTermIndicatorUtils;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.da;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.rank.model.g;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.c.a.r;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.w;
import kotlin.u;

/* compiled from: PopularCardWidget.kt */
@Deprecated(message = "See PopularCardIconModel")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u001f\u0010\u001b\u001a\u00020\u00192\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00192\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\u0012\u0010!\u001a\u00020\u00192\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0019H\u0016J\b\u0010%\u001a\u00020\u0019H\u0002J\u0018\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/PopularCardWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "ENTRY_URL", "", "kotlin.jvm.PlatformType", "animator", "Landroid/animation/ValueAnimator;", "disposable", "Lio/reactivex/disposables/Disposable;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "shortTermIcon", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "shortTermIndicatorManager", "Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "timeCountTv", "Landroid/widget/TextView;", "timeDownDisposable", "getLayoutId", "", "logPopularCardEntryEvent", "", "eventName", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "queryPopularCardInfo", "showPropertyInfo", "endTime", "", "now", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PopularCardWidget extends LiveRecyclableWidget implements com.ss.ugc.live.b.a.c.g {
    public static final a a = new a(null);
    private final String b;
    private TextView c;
    private com.ss.ugc.live.b.a.c.d d;
    private Disposable e;
    private Room f;
    private ValueAnimator g;
    private Disposable h;
    private IShortTermIndicatorManager i;
    private ShortTermIcon j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PopularCardWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012F\u0010\u0002\u001aB\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/livesdk/rank/model/PopularCardResponse;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/Extra;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.b<com.bytedance.android.livesdk.rank.model.g, Extra>> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.b<com.bytedance.android.livesdk.rank.model.g, Extra> bVar) {
            com.bytedance.android.livesdk.rank.model.g gVar;
            List a = (bVar == null || (gVar = (com.bytedance.android.livesdk.rank.model.g) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.livesdk.rank.model.g.class, "com.byted.broadcast.lite")) == null) ? null : gVar.a();
            if (a == null || !(!((Collection) ZeusTransformUtils.preCheckCast(a, Collection.class, "com.byted.broadcast.lite")).isEmpty()) || a.get(0) == null) {
                return;
            }
            Object obj = a.get(0);
            kotlin.jvm.internal.l.b(obj, "cards[0]");
            if (((g.a) ZeusTransformUtils.preCheckCast(obj, g.a.class, "com.byted.broadcast.lite")).b() == 1) {
                g.a aVar = (g.a) ZeusTransformUtils.preCheckCast(a.get(0), g.a.class, "com.byted.broadcast.lite");
                PopularCardWidget popularCardWidget = PopularCardWidget.this;
                kotlin.jvm.internal.l.b(aVar, "cardInfo");
                popularCardWidget.a(aVar.a(), bVar.extra.now);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PopularCardWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "error", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.livesdk.u.j b = com.bytedance.android.livesdk.u.j.b();
            kotlin.jvm.internal.l.b(th, "error");
            b.a(6, th.getStackTrace());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PopularCardWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "increase", "apply", "(Ljava/lang/Long;)J"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T, R> implements Function<T, R> {
        final /* synthetic */ w.c a;

        e(w.c cVar) {
            this.a = cVar;
        }

        public /* synthetic */ Object apply(Object obj) {
            return Long.valueOf(a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")));
        }

        public final long a(Long l) {
            kotlin.jvm.internal.l.d(l, "increase");
            return this.a.a - l.longValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PopularCardWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "left", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Long> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            IShortTermIndicatorManager iShortTermIndicatorManager;
            TextView e = PopularCardWidget.e(PopularCardWidget.this);
            kotlin.jvm.internal.l.b(l, "left");
            e.setText((CharSequence) ZeusTransformUtils.preCheckCast(br.a(l.longValue()), CharSequence.class, "com.byted.broadcast.lite"));
            if (l.longValue() <= 0) {
                ShortTermIcon shortTermIcon = PopularCardWidget.this.j;
                if (shortTermIcon != null && (iShortTermIndicatorManager = PopularCardWidget.this.i) != null) {
                    iShortTermIndicatorManager.remove(shortTermIcon);
                }
                ViewGroup viewGroup = PopularCardWidget.this.containerView;
                kotlin.jvm.internal.l.b(viewGroup, "containerView");
                viewGroup.setVisibility(8);
            }
        }
    }

    /* compiled from: PopularCardWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/PopularCardWidget$Companion;", "", "()V", "ANIMATION_DURATION", "", "DEFAULT_MARGIN_TOP", "", "WEBVIEW_HEIGHT", "", "WEBVIEW_HEIGHT_DOUYIN", "WEBVIEW_WIDTH", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public PopularCardWidget() {
        SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_POPULARITY_CARD_URL;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_POPULARITY_CARD_URL");
        this.b = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ TextView e(PopularCardWidget popularCardWidget) {
        TextView textView = popularCardWidget.c;
        if (textView == null) {
            kotlin.jvm.internal.l.c("timeCountTv");
        }
        return textView;
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(bVar2, da.class) || ((da) ZeusTransformUtils.preCheckCast(bVar2, da.class, "com.byted.broadcast.lite")).a() == null) {
            return;
        }
        da.a a2 = ((da) ZeusTransformUtils.preCheckCast(bVar2, da.class, "com.byted.broadcast.lite")).a();
        kotlin.jvm.internal.l.b(a2, "message.popularCardInfo");
        if (a2.a() == 0) {
            da.a a3 = ((da) ZeusTransformUtils.preCheckCast(bVar2, da.class, "com.byted.broadcast.lite")).a();
            kotlin.jvm.internal.l.b(a3, "message.popularCardInfo");
            a(a3.b(), ((da) ZeusTransformUtils.preCheckCast(bVar2, da.class, "com.byted.broadcast.lite")).timestamp);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_popular_card, "layout", "ttlive_view_popular_card");
    }

    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.time_count_tv, "id", "time_count_tv"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.time_count_tv)");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        this.contentView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PopularCardWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            User owner;
            IShortTermIndicatorManager iShortTermIndicatorManager = PopularCardWidget.this.i;
            ShortTermIcon shortTermIcon = PopularCardWidget.this.j;
            if (iShortTermIndicatorManager != null && shortTermIcon != null) {
                ShortTermIndicatorUtils.b(shortTermIcon, iShortTermIndicatorManager.indexOf(shortTermIcon));
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(PopularCardWidget.this.b, CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            UrlBuilder urlBuilder = new UrlBuilder(PopularCardWidget.this.b);
            Room room = PopularCardWidget.this.f;
            if (room == null || (owner = room.getOwner()) == null || (str = owner.getId()) == null) {
                str = "";
            }
            urlBuilder.addParam("anchor_id", str);
            Room room2 = PopularCardWidget.this.f;
            urlBuilder.addParam(DefaultLivePlayerActivity.ROOM_ID, room2 != null ? room2.getId() : 0L);
            com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
            kotlin.jvm.internal.l.b(g, "TTLiveSDKContext.getHostService().user()");
            com.bytedance.android.live.base.model.user.h a = g.a();
            kotlin.jvm.internal.l.b(a, "TTLiveSDKContext.getHost…vice().user().currentUser");
            if (a != null) {
                urlBuilder.addParam("user_id", a.getId());
            }
            am amVar = new am(urlBuilder.build(), "", 17, 280, 253, 2);
            amVar.a(false);
            com.bytedance.android.livesdk.ak.a.a().a(amVar);
            PopularCardWidget.this.a("popular_card_icon_click");
        }
    }

    public void b(Object[] objArr) {
        r<IShortTermIndicatorManager> k;
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        this.d = dVar;
        if (dVar != null) {
            dVar.a(MessageType.POPULAR_CARD_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
        this.f = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        ViewGroup viewGroup = this.containerView;
        kotlin.jvm.internal.l.b(viewGroup, "containerView");
        viewGroup.setVisibility(8);
        b();
        com.bytedance.c.a.g a2 = com.bytedance.c.a.j.a(Integer.valueOf(this.dataCenter.hashCode()));
        IShortTermIndicatorManager iShortTermIndicatorManager = null;
        if (!ZeusTransformUtils.instanceOf(a2, RoomContext.class)) {
            a2 = null;
        }
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((com.bytedance.c.a.g) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a2, RoomContext.class, "com.byted.broadcast.lite"), com.bytedance.c.a.g.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null && (k = roomContext.k()) != null) {
            iShortTermIndicatorManager = (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(k.c(), IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        }
        this.i = iShortTermIndicatorManager;
        if (iShortTermIndicatorManager != null) {
            View view = this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            if (view.getParent() != null) {
                View view2 = this.contentView;
                kotlin.jvm.internal.l.b(view2, "contentView");
                ViewParent parent = view2.getParent();
                if (parent == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(this.contentView);
                int i = ShortTermIndicatorConfig.ElementType.PopularCard.typeId;
                View view3 = this.contentView;
                kotlin.jvm.internal.l.b(view3, "contentView");
                this.j = new ShortTermIcon(i, view3, 0L, (String) null, 12, (kotlin.jvm.internal.g) null);
            }
        }
    }

    private final void b() {
        String str;
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        long id = room != null ? room.getId() : 0L;
        if (room == null || (str = room.getOwnerUserId()) == null) {
            str = "";
        }
        String str2 = str;
        if (id == 0 || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        this.h = ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).queryPopularCardInfo(id, str2, 0L, 1L).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        Disposable disposable;
        Disposable disposable2;
        com.ss.ugc.live.b.a.c.d dVar = this.d;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
        ViewGroup viewGroup = this.containerView;
        kotlin.jvm.internal.l.b(viewGroup, "containerView");
        if (viewGroup.getVisibility() == 0) {
            ViewGroup viewGroup2 = this.containerView;
            kotlin.jvm.internal.l.b(viewGroup2, "containerView");
            viewGroup2.setVisibility(8);
        }
        Disposable disposable3 = this.e;
        if (disposable3 != null) {
            if (disposable3 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (!disposable3.isDisposed() && (disposable2 = this.e) != null) {
                disposable2.dispose();
            }
        }
        Disposable disposable4 = this.h;
        if (disposable4 != null) {
            if (disposable4 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (!disposable4.isDisposed() && (disposable = this.h) != null) {
                disposable.dispose();
            }
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        IShortTermIndicatorManager iShortTermIndicatorManager = this.i;
        ShortTermIcon shortTermIcon = this.j;
        if (iShortTermIndicatorManager != null && shortTermIcon != null) {
            iShortTermIndicatorManager.remove(shortTermIcon);
        }
        this.i = (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast((Object) null, IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        this.j = (ShortTermIcon) ZeusTransformUtils.preCheckCast((Object) null, ShortTermIcon.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j, long j2) {
        IShortTermIndicatorManager iShortTermIndicatorManager;
        Disposable disposable;
        IShortTermIndicatorManager iShortTermIndicatorManager2;
        long j3 = 1000;
        long j4 = j * j3;
        if (j4 - System.currentTimeMillis() > 0) {
            ViewGroup viewGroup = this.containerView;
            kotlin.jvm.internal.l.b(viewGroup, "containerView");
            viewGroup.setVisibility(0);
            ShortTermIcon shortTermIcon = this.j;
            if (shortTermIcon != null && (iShortTermIndicatorManager2 = this.i) != null) {
                iShortTermIndicatorManager2.add(shortTermIcon);
            }
            w.c cVar = new w.c();
            cVar.a = (j4 - System.currentTimeMillis()) / j3;
            Disposable disposable2 = this.e;
            if (disposable2 != null) {
                if (disposable2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (!disposable2.isDisposed() && (disposable = this.e) != null) {
                    disposable.dispose();
                }
            }
            TextView textView = this.c;
            if (textView == null) {
                kotlin.jvm.internal.l.c("timeCountTv");
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(br.a(cVar.a), CharSequence.class, "com.byted.broadcast.lite"));
            this.e = com.bytedance.android.livesdk.utils.c.b.a(1L, TimeUnit.SECONDS).take(cVar.a + 1).map((Function) ZeusTransformUtils.preCheckCast(new e(cVar), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"));
            ValueAnimator valueAnimator = this.g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(500L);
            this.g = duration;
            if (duration != null) {
                duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            }
            View view = this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            view.setAlpha(0.0f);
            ValueAnimator valueAnimator2 = this.g;
            if (valueAnimator2 != null) {
                valueAnimator2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new g(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            }
            ValueAnimator valueAnimator3 = this.g;
            if (valueAnimator3 != null) {
                valueAnimator3.start();
            }
            a("popular_card_icon_show");
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        kotlin.jvm.internal.l.b(viewGroup2, "containerView");
        if (viewGroup2.getVisibility() == 0) {
            ViewGroup viewGroup3 = this.containerView;
            kotlin.jvm.internal.l.b(viewGroup3, "containerView");
            viewGroup3.setVisibility(8);
        }
        ShortTermIcon shortTermIcon2 = this.j;
        if (shortTermIcon2 == null || (iShortTermIndicatorManager = this.i) == null) {
            return;
        }
        iShortTermIndicatorManager.remove(shortTermIcon2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PopularCardWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
            View view = PopularCardWidget.this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = (int) (an.a(80.0f) * (1 - floatValue));
            View view2 = PopularCardWidget.this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            view2.setAlpha(floatValue);
            PopularCardWidget.this.contentView.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        String str2;
        String ownerUserId;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Room room = this.f;
        String str3 = "";
        if (room == null || (str2 = room.getIdStr()) == null) {
            str2 = "";
        }
        map.put(DefaultLivePlayerActivity.ROOM_ID, str2);
        Room room2 = this.f;
        if (room2 != null && (ownerUserId = room2.getOwnerUserId()) != null) {
            str3 = ownerUserId;
        }
        map.put("anchor_id", str3);
        com.bytedance.android.livesdk.u.h.a().a(str, map, new Object[0]);
    }
}
