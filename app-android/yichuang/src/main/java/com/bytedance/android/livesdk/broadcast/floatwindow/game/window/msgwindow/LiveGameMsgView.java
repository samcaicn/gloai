package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.j;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdk.message.model.bk;
import com.bytedance.android.livesdk.message.model.ee;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.utils.u;
import com.bytedance.android.livesdk.widget.LiveOuterTabLayout;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: LiveGameMsgView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 D2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0002DEB%\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u00102\u001a\u000203H\u0002J\b\u00104\u001a\u000203H\u0002J\u0006\u00105\u001a\u000203J>\u00106\u001a&\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'08\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0807j\u0002`92\u0010\u0010:\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'08H\u0002J\b\u0010;\u001a\u000203H\u0002J\u0012\u0010<\u001a\u0002032\b\u0010=\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010>\u001a\u0002032\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J<\u0010A\u001a\u0002032\u0006\u0010B\u001a\u00020\u001c2*\u0010C\u001a&\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'08\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0807j\u0002`9H\u0002R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020$0#j\b\u0012\u0004\u0012\u00020$`%X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010&\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0#j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'`%X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010(\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u0018R\u000e\u0010,\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\f0#j\b\u0012\u0004\u0012\u00020\f`%X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010/\u001a\u00020.2\u0006\u0010\u0015\u001a\u00020.@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b0\u00101¨\u0006F"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgView;", "Landroid/widget/LinearLayout;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "context", "Landroid/content/Context;", "adapter", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;", "callback", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/FloatMsgViewCallback;", "initState", "", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/FloatMsgViewCallback;I)V", "getCallback", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/FloatMsgViewCallback;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "currentMsgCount", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "value", "diggCount", "setDiggCount", "(I)V", "gameMsgCtx", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgContext;", "giftPanelEnable", "", "maxExpandedHeight", "maxListSize", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "messageManagerBinded", "methodList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "msgList", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "state", "getState", "()I", "setState", "textPresenterBinded", "typeList", "", "userCount", "setUserCount", "(J)V", "bindMessageManager", "", "bindTextPresenter", "dismiss", "filterValidatedMsg", "Lkotlin/Pair;", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/MsgGiftList;", "messageList", "initMessage", "onChanged", "kvData", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "updateShowMsg", "clear", "msgGiftList", "Companion", "MsgViewPagerAdapter", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGameMsgView extends LinearLayout implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c_.g {
    public static final a a = new a(null);
    private final int b;
    private final boolean c;
    private final CompositeDisposable d;
    private com.ss.ugc.live.b.a.c_.d e;
    private final com.bytedance.ies.sdk.widgets.a f;
    private final int g;
    private long h;
    private int i;
    private LiveGameMsgContext j;
    private int k;
    private int l;
    private final ArrayList<com.bytedance.android.livesdk.chatroom.textmessage.b<?>> m;
    private final ArrayList<Integer> n;
    private final ArrayList<String> o;
    private boolean p;
    private boolean q;
    private final FloatMsgViewCallback r;
    private HashMap s;

    public View a(int i) {
        if (this.s == null) {
            this.s = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.s.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.s.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: LiveGameMsgView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.e$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class AnonymousClass2 extends m implements Function1<Integer, ab> {
        public static final AnonymousClass2 a = new AnonymousClass2();

        AnonymousClass2() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }

        public final void a(int i) {
            if (i == 0) {
                FloatWindowEvents.a.a();
            } else {
                FloatWindowEvents.a.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameMsgView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"bar", "", "size", "", "state", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.e$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class AnonymousClass3 extends m implements Function2<Integer, Integer, ab> {
        AnonymousClass3() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }

        public static /* synthetic */ void a(AnonymousClass3 anonymousClass3, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = ((List) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.j.a().a(), List.class, "com.byted.broadcast.lite")).size();
            }
            if ((i3 & 2) != 0) {
                i2 = LiveGameMsgView.this.getK();
            }
            anonymousClass3.a(i, i2);
        }

        public final void a(int i, int i2) {
            if (i2 == 1) {
                RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.bar_container, "id", "bar_container")), RelativeLayout.class, "com.byted.broadcast.lite");
                l.b(relativeLayout, "bar_container");
                ay.c((View) ZeusTransformUtils.preCheckCast(relativeLayout, View.class, "com.byted.broadcast.lite"));
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView, "iv_arrow");
                ay.c((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"));
                ((ImageView) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_arrow_up, "drawable", "ttlive_ic_float_window_arrow_up"));
                return;
            }
            if (i2 != 2) {
                if (i2 == 3 || i2 == 4) {
                    RelativeLayout relativeLayout2 = (RelativeLayout) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.bar_container, "id", "bar_container")), RelativeLayout.class, "com.byted.broadcast.lite");
                    l.b(relativeLayout2, "bar_container");
                    ay.a((View) ZeusTransformUtils.preCheckCast(relativeLayout2, View.class, "com.byted.broadcast.lite"));
                    ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite");
                    l.b(imageView2, "iv_arrow");
                    ay.b((View) ZeusTransformUtils.preCheckCast(imageView2, View.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            RelativeLayout relativeLayout3 = (RelativeLayout) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.bar_container, "id", "bar_container")), RelativeLayout.class, "com.byted.broadcast.lite");
            l.b(relativeLayout3, "bar_container");
            ay.c((View) ZeusTransformUtils.preCheckCast(relativeLayout3, View.class, "com.byted.broadcast.lite"));
            ((ImageView) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_arrow_down, "drawable", "ttlive_ic_float_window_arrow_down"));
            if (i > 1) {
                ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView3, "iv_arrow");
                ay.c((View) ZeusTransformUtils.preCheckCast(imageView3, View.class, "com.byted.broadcast.lite"));
            } else {
                ImageView imageView4 = (ImageView) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.iv_arrow, "id", "iv_arrow")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView4, "iv_arrow");
                ay.b((View) ZeusTransformUtils.preCheckCast(imageView4, View.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameMsgView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"tabContainer", "", "state", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.e$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class AnonymousClass4 extends m implements Function1<Integer, ab> {
        AnonymousClass4() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }

        public final void a(int i) {
            if (LiveGameMsgView.this.c) {
                if (i == 1) {
                    View a = LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.v_divider, "id", "v_divider"));
                    l.b(a, "v_divider");
                    ay.c(a);
                    LiveOuterTabLayout liveOuterTabLayout = (LiveOuterTabLayout) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.tl_float_window_msg, "id", "tl_float_window_msg")), LiveOuterTabLayout.class, "com.byted.broadcast.lite");
                    l.b(liveOuterTabLayout, "tl_float_window_msg");
                    ay.c((View) ZeusTransformUtils.preCheckCast(liveOuterTabLayout, View.class, "com.byted.broadcast.lite"));
                    LiveOuterViewPager2 liveOuterViewPager2 = (LiveOuterViewPager2) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.vp_float_window_msg, "id", "vp_float_window_msg")), LiveOuterViewPager2.class, "com.byted.broadcast.lite");
                    l.b(liveOuterViewPager2, "vp_float_window_msg");
                    liveOuterViewPager2.setUserInputEnabled(true);
                    return;
                }
                if (i == 2 || i == 3 || i == 4) {
                    View a2 = LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.v_divider, "id", "v_divider"));
                    l.b(a2, "v_divider");
                    ay.a(a2);
                    LiveOuterTabLayout liveOuterTabLayout2 = (LiveOuterTabLayout) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.tl_float_window_msg, "id", "tl_float_window_msg")), LiveOuterTabLayout.class, "com.byted.broadcast.lite");
                    l.b(liveOuterTabLayout2, "tl_float_window_msg");
                    ay.a((View) ZeusTransformUtils.preCheckCast(liveOuterTabLayout2, View.class, "com.byted.broadcast.lite"));
                    LiveOuterViewPager2 liveOuterViewPager22 = (LiveOuterViewPager2) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.vp_float_window_msg, "id", "vp_float_window_msg")), LiveOuterViewPager2.class, "com.byted.broadcast.lite");
                    l.b(liveOuterViewPager22, "vp_float_window_msg");
                    liveOuterViewPager22.setUserInputEnabled(false);
                    ((LiveOuterViewPager2) ZeusTransformUtils.preCheckCast(LiveGameMsgView.this.a(ZeusTransformUtils.mapRes(R.id.vp_float_window_msg, "id", "vp_float_window_msg")), LiveOuterViewPager2.class, "com.byted.broadcast.lite")).a(0, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameMsgView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\"\u0010\u0002\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004 \u0005*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "list", "", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                return;
            }
            LiveGameMsgView.this.m.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
            int size = LiveGameMsgView.this.m.size() - LiveGameMsgView.this.b;
            if (size > 0) {
                LiveGameMsgView.this.m.subList(0, size).clear();
                LiveGameMsgView liveGameMsgView = LiveGameMsgView.this;
                liveGameMsgView.a(true, (n<? extends List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>>, ? extends List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>>>) LiveGameMsgView.a(liveGameMsgView, (List) ZeusTransformUtils.preCheckCast(liveGameMsgView.m, List.class, "com.byted.broadcast.lite")));
            } else {
                LiveGameMsgView liveGameMsgView2 = LiveGameMsgView.this;
                liveGameMsgView2.a(false, (n<? extends List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>>, ? extends List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>>>) LiveGameMsgView.a(liveGameMsgView2, list2));
            }
        }
    }

    public static final /* synthetic */ n a(LiveGameMsgView liveGameMsgView, List list) {
        return liveGameMsgView.a((List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: getCallback, reason: from getter */
    public final FloatMsgViewCallback getR() {
        return this.r;
    }

    /* compiled from: LiveGameMsgView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgView$Companion;", "", "()V", "STATE_COLLAPSED", "", "STATE_EXPANDED", "STATE_FORCE_SHOW", "STATE_SNAPPED", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveGameMsgView(android.content.Context r8, com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a r9, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.FloatMsgViewCallback r10, int r11) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.LiveGameMsgView.<init>(android.content.Context, com.bytedance.android.livesdk.broadcast.floatwindow.game.g$a, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.a, int):void");
    }

    private final void setUserCount(long j) {
        if (this.h == j) {
            return;
        }
        this.h = j;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_count, "id", "tv_count")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_count");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(j.a(j), CharSequence.class, "com.byted.broadcast.lite"));
    }

    private final void setDiggCount(int i) {
        if (this.i == i) {
            return;
        }
        this.i = i;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_star, "id", "tv_star")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_star");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(j.a(i), CharSequence.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGameMsgView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgContext;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<LiveGameMsgContext> {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i) {
            super(0);
            this.a = i;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveGameMsgContext invoke() {
            return new LiveGameMsgContext(this.a);
        }
    }

    /* renamed from: getState, reason: from getter */
    public final int getK() {
        return this.k;
    }

    public final void setState(int i) {
        if (i == this.k) {
            return;
        }
        this.k = i;
        this.j.c().a(Integer.valueOf(i));
        this.r.a(this.k);
    }

    private final void b() {
        this.f.b("data_room_text_message_presenter", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.f.b("data_message_manager", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        d();
        c();
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if ((dVar != null ? dVar.b() : null) == null) {
            return;
        }
        if (l.a(dVar.a(), "data_room_text_message_presenter")) {
            c();
        } else if (l.a(dVar.a(), "data_message_manager")) {
            d();
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        MessageType messageType;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, i.class) && (messageType = ((i) ZeusTransformUtils.preCheckCast(bVar2, i.class, "com.byted.broadcast.lite")).getMessageType()) != null) {
            int i = glide.a[messageType.ordinal()];
            if (i == 1) {
                if (ZeusTransformUtils.instanceOf(bVar2, bk.class)) {
                    setDiggCount(((bk) ZeusTransformUtils.preCheckCast(bVar2, bk.class, "com.byted.broadcast.lite")).d);
                }
            } else {
                if (i == 2) {
                    if (!ZeusTransformUtils.instanceOf(bVar2, ee.class) || u.a()) {
                        return;
                    }
                    setUserCount(((ee) ZeusTransformUtils.preCheckCast(bVar2, ee.class, "com.byted.broadcast.lite")).a);
                    return;
                }
                if (i == 3 && ZeusTransformUtils.instanceOf(bVar2, RoomStatsMessage.class) && u.a()) {
                    setUserCount(((RoomStatsMessage) ZeusTransformUtils.preCheckCast(bVar2, RoomStatsMessage.class, "com.byted.broadcast.lite")).total);
                }
            }
        }
    }

    private final void c() {
        if (this.p) {
            com.bytedance.android.live.core.b_.a.e("LiveGameMsgView", "bindTextPresenter already binded");
            return;
        }
        com.bytedance.android.a_.a aVar = (com.bytedance.android.a_.a) ZeusTransformUtils.preCheckCast(this.f.b("data_room_text_message_presenter", (Object) null), com.bytedance.android.a_.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            Observable e = aVar.e();
            if (e == null) {
                com.bytedance.android.live.core.b_.a.e("LiveGameMsgView", "bindTextPresenter observeFloatWindowMsgList return null");
                return;
            }
            this.p = true;
            this.d.add(e.observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.rxutils.j.b()));
        }
    }

    private final void d() {
        com.ss.ugc.live.b.a.c_.d dVar;
        if (this.q || (dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.f.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.q = true;
        this.e = dVar;
        dVar.a(MessageType.LIKE_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        dVar.a(MessageType.USER_SEQ.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        dVar.a(MessageType.ROOM_STATS.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, n<? extends List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>>, ? extends List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> nVar) {
        try {
            ArrayList arrayList = new ArrayList((Collection) ZeusTransformUtils.preCheckCast(this.j.a().a(), Collection.class, "com.byted.broadcast.lite"));
            ArrayList arrayList2 = new ArrayList((Collection) ZeusTransformUtils.preCheckCast(this.j.b().a(), Collection.class, "com.byted.broadcast.lite"));
            if (z) {
                arrayList.clear();
                arrayList2.clear();
            }
            arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(nVar.a(), Collection.class, "com.byted.broadcast.lite"));
            arrayList2.addAll((Collection) ZeusTransformUtils.preCheckCast(nVar.b(), Collection.class, "com.byted.broadcast.lite"));
            this.j.a().a(arrayList);
            this.j.b().a(arrayList2);
            int i = this.l;
            int size = arrayList.size();
            this.l = size;
            if (this.k == 1 && i < size) {
                LiveOuterViewPager2 liveOuterViewPager2 = (LiveOuterViewPager2) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.vp_float_window_msg, "id", "vp_float_window_msg")), LiveOuterViewPager2.class, "com.byted.broadcast.lite");
                l.b(liveOuterViewPager2, "vp_float_window_msg");
                if (liveOuterViewPager2.getMeasuredHeight() < ((Number) ZeusTransformUtils.preCheckCast(this.j.d().a(), Number.class, "com.byted.broadcast.lite")).intValue()) {
                    this.r.b();
                }
            }
            this.r.a();
        } catch (Throwable th) {
            Logger.e(th.getMessage());
        }
    }

    private final n<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>, List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> a(List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
            i t = bVar.t();
            l.b(t, "it.message");
            int intType = t.getIntType();
            i t2 = bVar.t();
            l.b(t2, "it.message");
            String messageMethod = t2.getMessageMethod();
            if (this.n.contains(Integer.valueOf(intType)) || this.o.contains(messageMethod)) {
                if (intType == MessageType.GIFT.getIntType() || intType == MessageType.DOODLE_GIFT.getIntType() || intType == MessageType.FANS_CLUB.getIntType() || l.a(messageMethod, MessageType.GIFT_GROUP.getWsMethod())) {
                    arrayList2.add(bVar);
                }
                arrayList.add(bVar);
            }
        }
        return t.a(arrayList, arrayList2);
    }

    public final void a() {
        this.d.dispose();
        com.ss.ugc.live.b.a.c_.d dVar = this.e;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        this.f.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGameMsgView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgView$MsgViewPagerAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/GameMsgPagerViewHolder;", "context", "Landroid/content/Context;", "msgCtx", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgContext;", "giftPanelEnable", "", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgContext;Z)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class b extends LiveOuterRecyclerView.a<GameMsgPagerViewHolder> {
        private final Context a;
        private final LiveGameMsgContext b;
        private final boolean c;

        public /* synthetic */ void a(LiveOuterRecyclerView.v vVar, int i) {
            a((GameMsgPagerViewHolder) ZeusTransformUtils.preCheckCast(vVar, GameMsgPagerViewHolder.class, "com.byted.broadcast.lite"), i);
        }

        public /* synthetic */ LiveOuterRecyclerView.v b(ViewGroup viewGroup, int i) {
            return (LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(a(viewGroup, i), LiveOuterRecyclerView.v.class, "com.byted.broadcast.lite");
        }

        public b(Context context, LiveGameMsgContext liveGameMsgContext, boolean z) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(liveGameMsgContext, "msgCtx");
            this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.b = liveGameMsgContext;
            this.c = z;
        }

        public GameMsgPagerViewHolder a(ViewGroup viewGroup, int i) {
            l.d(viewGroup, "parent");
            LiveGameMsgContext liveGameMsgContext = this.b;
            boolean z = this.c;
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.a), ZeusTransformUtils.mapRes(R.layout.ttlive_float_window_msg_list, "layout", "ttlive_float_window_msg_list"), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(cont…_msg_list, parent, false)");
            return new GameMsgPagerViewHolder(liveGameMsgContext, z, inflate);
        }

        public int b() {
            return this.c ? 2 : 1;
        }

        public void a(GameMsgPagerViewHolder gameMsgPagerViewHolder, int i) {
            l.d(gameMsgPagerViewHolder, "holder");
            gameMsgPagerViewHolder.a(this.a, i == 0);
        }
    }
}
