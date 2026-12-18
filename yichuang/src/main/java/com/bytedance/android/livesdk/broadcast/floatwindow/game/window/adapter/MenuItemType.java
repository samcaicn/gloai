package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.broadcast.lottery.LotteryService;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfo;
import com.bytedance.android.livesdk.broadcast.lottery.model.j;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.prefs.Property;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveGameControlMenuListAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0015\u0016\u0017\u0018\u0019\u001aB7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u001a\u0010\u000f\u001a\u00020\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u0082\u0001\u0006\u001b\u001c\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "", "priority", "", "defaultImg", "defaultText", "checkedImg", "checkedText", "(IIIII)V", "getCheckedImg", "()I", "getCheckedText", "getDefaultImg", "getDefaultText", "getPriority", "showRedDot", "", "getShowRedDot", "()Z", "setShowRedDot", "(Z)V", "MenuTypeClose", "MenuTypeGamePlay", "MenuTypeLottery", "MenuTypeMore", "MenuTypeMsg", "MenuTypePromote", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeMsg;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypePromote;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeLottery;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeGamePlay;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeClose;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeMore;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class MenuItemType {
    private boolean a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;

    private MenuItemType(int i, int i2, int i3, int i4, int i5) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public /* synthetic */ MenuItemType(int i, int i2, int i3, int i4, int i5, g gVar) {
        this(i, i2, i3, i4, i5);
    }

    /* renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final int getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final int getF() {
        return this.f;
    }

    public void a(boolean z) {
        this.a = z;
    }

    /* renamed from: a, reason: from getter */
    public boolean getA() {
        return this.a;
    }

    /* compiled from: LiveGameControlMenuListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeMsg;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "()V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends MenuItemType {
        public static final e a = new e();

        private e() {
            super(0, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_msg_on, "drawable", "ttlive_ic_float_window_msg_on"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_msg_enable, "string", "ttlive_float_window_msg_enable"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_msg_off, "drawable", "ttlive_ic_float_window_msg_off"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_msg_disable, "string", "ttlive_float_window_msg_disable"), null);
        }
    }

    /* compiled from: LiveGameControlMenuListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypePromote;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "()V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends MenuItemType {
        public static final f a = new f();

        private f() {
            super(1, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_game_promote_on, "drawable", "ttlive_ic_float_window_game_promote_on"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_game_promote_start, "string", "ttlive_float_window_game_promote_start"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_game_promote_off, "drawable", "ttlive_ic_float_window_game_promote_off"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_game_promote_close, "string", "ttlive_float_window_game_promote_close"), null);
        }
    }

    /* compiled from: LiveGameControlMenuListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0005R\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00058Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeLottery;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "Lcom/bytedance/android/livesdk/broadcast/lottery/LotteryService$OnLotteryStatusChangedListener;", "()V", "lotteryButton", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/widget/ControlButton;", "getLotteryButton", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/widget/ControlButton;", "lotteryButtonRef", "Ljava/lang/ref/WeakReference;", "onLotteryStatusChanged", "", "lotteryInfo", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "onTimerTick", "timeRemainInSecond", "", "setLotteryButton", "button", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends MenuItemType implements LotteryService.a {
        public static final c a = new c();
        private static WeakReference<com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a> b;

        public static final /* synthetic */ WeakReference a(c cVar) {
            return b;
        }

        private c() {
            super(2, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_lottery_off, "drawable", "ttlive_ic_float_window_lottery_off"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_game_lottery_create, "string", "ttlive_float_window_game_lottery_create"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_lottery_on, "drawable", "ttlive_ic_float_window_lottery_on"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_game_lottery_draw, "string", "ttlive_float_window_game_lottery_draw"), null);
        }

        public final void a(com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a aVar) {
            l.d(aVar, "button");
            WeakReference a2 = a(this);
            if ((a2 != null ? (com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a) ZeusTransformUtils.preCheckCast(a2.get(), com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a_.class, "com.byted.broadcast.lite") : null) == aVar) {
                return;
            }
            b = new WeakReference<>(aVar);
            LotteryService.a.a((LotteryService.a) ZeusTransformUtils.preCheckCast(this, LotteryService.a.class, "com.byted.broadcast.lite"), true);
        }

        @Override // com.bytedance.android.livesdk.broadcast.lottery.LotteryService.a
        public void a(LotteryInfo lotteryInfo) {
            WeakReference a2 = a(this);
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a aVar = a2 != null ? (com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a) ZeusTransformUtils.preCheckCast(a2.get(), com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a_.class, "com.byted.broadcast.lite") : null;
            if (aVar != null) {
                if (lotteryInfo == null) {
                    aVar.setChecked(false);
                    return;
                }
                aVar.setChecked(true);
                int status = lotteryInfo.getStatus();
                if (status == 1) {
                    a(j.a(lotteryInfo));
                    return;
                }
                if (status == 2) {
                    aVar.setDescText("发放结束");
                } else if (status == 4) {
                    aVar.setDescText("审核中");
                } else {
                    if (status != 5) {
                        return;
                    }
                    aVar.setDescText("00:00");
                }
            }
        }

        @Override // com.bytedance.android.livesdk.broadcast.lottery.LotteryService.a
        public void a(long j) {
            WeakReference a2 = a(this);
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a aVar = a2 != null ? (com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a) ZeusTransformUtils.preCheckCast(a2.get(), com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a_.class, "com.byted.broadcast.lite") : null;
            if (aVar != null) {
                aVar.setDescText(LotteryService.a(j));
            }
        }
    }

    /* compiled from: LiveGameControlMenuListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B?\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012H\u0002J\u0006\u0010\u0013\u001a\u00020\u0014R\u001c\u0010\u000b\u001a\u00020\f8VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0002\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeGamePlay;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "priority", "", "spKey", "", "defaultImg", "defaultText", "checkedImg", "checkedText", "(ILjava/lang/String;IIII)V", "showRedDot", "", "getShowRedDot", "()Z", "setShowRedDot", "(Z)V", "getSp", "Lcom/bytedance/android/livesdkapi/depend/prefs/Property;", "onBtnClicked", "", "MenuTypeInteractionPlay", "MenuTypeTeamPlay", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeGamePlay$MenuTypeTeamPlay;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeGamePlay$MenuTypeInteractionPlay;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class b extends MenuItemType {
        private boolean a;
        private final String b;

        public /* synthetic */ b(int i, String str, int i2, int i3, int i4, int i5, g gVar) {
            this(i, str, i2, i3, i4, i5);
        }

        private b(int i, String str, int i2, int i3, int i4, int i5) {
            super(i, i2, i3, i4, i5, null);
            this.b = str;
        }

        private final Property<Boolean> h() {
            return (Property) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.ao.c(this.b, true), Property.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.MenuItemType
        public void a(boolean z) {
            this.a = z;
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.MenuItemType
        /* renamed from: a */
        public boolean getA() {
            if (this.a) {
                Object value = h().getValue();
                l.b(value, "getSp().value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    return true;
                }
            }
            return false;
        }

        public final void g() {
            h().setValue(false);
        }

        /* compiled from: LiveGameControlMenuListAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeGamePlay$MenuTypeTeamPlay;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeGamePlay;", "()V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.c$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0048b extends b {
            public static final C0048b a = new C0048b();

            private C0048b() {
                super(3, "float_window_team_play_red_dot_show", ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_team_play_off, "drawable", "ttlive_ic_float_window_team_play_off"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_team_play, "string", "ttlive_float_window_team_play"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_team_play_on, "drawable", "ttlive_ic_float_window_team_play_on"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_team_play, "string", "ttlive_float_window_team_play"), null);
            }
        }

        /* compiled from: LiveGameControlMenuListAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeGamePlay$MenuTypeInteractionPlay;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeGamePlay;", "()V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.c$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends b {
            public static final a a = new a();

            private a() {
                super(4, "float_window_interaction_play_red_dot_show", ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_interaction_play, "drawable", "ttlive_ic_float_window_interaction_play"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_interaction_play, "string", "ttlive_float_window_interaction_play"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_interaction_play, "drawable", "ttlive_ic_float_window_interaction_play"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_interaction_play, "string", "ttlive_float_window_interaction_play"), null);
            }
        }
    }

    /* compiled from: LiveGameControlMenuListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeClose;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "()V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends MenuItemType {
        public static final a a = new a();

        private a() {
            super(9, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_close, "drawable", "ttlive_ic_float_window_close"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_end_broadcast, "string", "ttlive_float_window_end_broadcast"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_close, "drawable", "ttlive_ic_float_window_close"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_end_broadcast, "string", "ttlive_float_window_end_broadcast"), null);
        }
    }

    /* compiled from: LiveGameControlMenuListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType$MenuTypeMore;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "()V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends MenuItemType {
        public static final d a = new d();

        private d() {
            super(10, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_more, "drawable", "ttlive_ic_float_window_more"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_more, "string", "ttlive_float_window_more"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_float_window_more, "drawable", "ttlive_ic_float_window_more"), ZeusTransformUtils.mapRes(R.string.ttlive_float_window_more, "string", "ttlive_float_window_more"), null);
        }
    }
}
