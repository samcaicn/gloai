package com.bytedance.android.livesdk.broadcast.game;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.api.Callback;
import com.bytedance.android.live.base.api.IOuterBroadcastDialog;
import com.bytedance.android.live.base.api.IOuterBroadcastDialogCallback;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.broadcast.dialog.GameAlertDialog;
import com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastCountDownDialog;
import com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastFinishDialog;
import com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastJumpDouyinDialog;
import com.bytedance.android.livesdk.broadcast.dialog.PrePrivacyDialog;
import com.bytedance.android.livesdk.broadcast.dialog.PreSettingsDialog;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.PublicScreenFloatWindowManager;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.GamePlayDataSource;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.RoomGameEntranceResp;
import com.bytedance.android.livesdk.broadcast.lottery.LotteryService;
import com.bytedance.android.livesdk.broadcast.presettings.PreBroadcastEvents;
import com.bytedance.android.livesdk.broadcast.presettings.PreSettingModel;
import com.bytedance.android.livesdk.broadcast.presettings.PreSettingsContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.base.ILiveBrowserActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.w;
import org.json.JSONObject;

/* compiled from: LiveBroadcastDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0016J\"\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u001c\u0010\u001a\u001a\u00020\u00122\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J$\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u001c\u0010 \u001a\u00020\u00122\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u0014H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00030\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/game/LiveBroadcastDialog;", "Lcom/bytedance/android/live/base/api/IOuterBroadcastDialog;", "activity", "Landroid/app/Activity;", "isGame", "", "callback", "Lcom/bytedance/android/live/base/api/IOuterBroadcastDialogCallback;", "(Landroid/app/Activity;ZLcom/bytedance/android/live/base/api/IOuterBroadcastDialogCallback;)V", "callerActivity", "getCallerActivity", "()Landroid/app/Activity;", "callerActivityRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "floatWindow", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/IBroadcastFloatWindow;", "beginBroadcast", "", "config", "Lorg/json/JSONObject;", "destroy", "showBroadcastFloatWindow", "data", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/RoomGameEntranceResp;", "teamPlayOpened", "showContinueBroadcastDialog", "Lcom/bytedance/android/live/base/api/Callback;", "", "showJumpDouyinDialog", "type", "", "showPrePrivacyDialog", "showPreSettingsDialog", "Landroid/app/Dialog;", "createInfo", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBroadcastDialog implements IOuterBroadcastDialog {
    private IBroadcastFloatWindow a;
    private final WeakReference<Activity> b;
    private final boolean c;
    private final IOuterBroadcastDialogCallback d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/RoomGameEntranceResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends m implements Function1<RoomGameEntranceResp, ab> {
        final /* synthetic */ w.d b;
        final /* synthetic */ JSONObject c;
        final /* synthetic */ w.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(w.d dVar, JSONObject jSONObject, w.a aVar) {
            super(1);
            this.b = dVar;
            this.c = jSONObject;
            this.d = aVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$c$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function0<ab> {
            final /* synthetic */ c a;
            final /* synthetic */ IBroadcastFloatWindow b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(c cVar, IBroadcastFloatWindow iBroadcastFloatWindow) {
                super(0);
                IBroadcastFloatWindow iBroadcastFloatWindow2 = (IBroadcastFloatWindow) ZeusTransformUtils.wrapperContextForParams(iBroadcastFloatWindow, IBroadcastFloatWindow.class, "com.byted.broadcast.lite");
                this.a = cVar;
                this.b = iBroadcastFloatWindow2;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                IBroadcastFloatWindow iBroadcastFloatWindow = this.b;
                if (iBroadcastFloatWindow == null) {
                    this.a.d.a = true;
                } else {
                    iBroadcastFloatWindow.b().a("data_live_anchor_float_window_team_play_status", true);
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((RoomGameEntranceResp) ZeusTransformUtils.preCheckCast(obj, RoomGameEntranceResp.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(RoomGameEntranceResp roomGameEntranceResp) {
            IBroadcastFloatWindow iBroadcastFloatWindow = LiveBroadcastDialog.this.a;
            if (iBroadcastFloatWindow == null) {
                this.b.a = roomGameEntranceResp;
            } else {
                iBroadcastFloatWindow.b().a("data_live_anchor_game_play_float_window_data", roomGameEntranceResp);
            }
            GamePlayDataSource.a.a(this.c.optLong(DefaultLivePlayerActivity.ROOM_ID), this.c.getJSONObject("hostConfigInfo"), roomGameEntranceResp, (Function0<ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass1(this, iBroadcastFloatWindow), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function1<Boolean, ab> {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(JSONObject jSONObject) {
            super(1);
            this.b = jSONObject;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return ab.a;
        }

        public final void a(boolean z) {
            IBroadcastFloatWindow iBroadcastFloatWindow = LiveBroadcastDialog.this.a;
            if (iBroadcastFloatWindow == null) {
                this.b.put("promotePermission", z);
            } else {
                iBroadcastFloatWindow.b().a("data_live_anchor_game_promote_float_window_show", Boolean.valueOf(z));
            }
        }
    }

    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function2<Integer, String, ab> {
        b() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            LiveBroadcastDialog.this.d.onInternalError(i, str);
        }
    }

    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function2<Integer, String, ab> {
        d() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            LiveBroadcastDialog.this.d.onInternalError(i, str);
        }
    }

    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dialog", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameAlertDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends m implements Function1<GameAlertDialog, ab> {
        final /* synthetic */ Callback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Callback callback) {
            super(1);
            this.a = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GameAlertDialog) ZeusTransformUtils.preCheckCast(obj, GameAlertDialog.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GameAlertDialog gameAlertDialog) {
            l.d(gameAlertDialog, "dialog");
            gameAlertDialog.dismiss();
            this.a.invoke(false);
        }
    }

    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dialog", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameAlertDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends m implements Function1<GameAlertDialog, ab> {
        final /* synthetic */ Callback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Callback callback) {
            super(1);
            this.a = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GameAlertDialog) ZeusTransformUtils.preCheckCast(obj, GameAlertDialog.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GameAlertDialog gameAlertDialog) {
            l.d(gameAlertDialog, "dialog");
            gameAlertDialog.dismiss();
            this.a.invoke(true);
        }
    }

    public LiveBroadcastDialog(Activity activity, boolean z, IOuterBroadcastDialogCallback iOuterBroadcastDialogCallback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IOuterBroadcastDialogCallback iOuterBroadcastDialogCallback2 = (IOuterBroadcastDialogCallback) ZeusTransformUtils.wrapperContextForParams(iOuterBroadcastDialogCallback, IOuterBroadcastDialogCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(iOuterBroadcastDialogCallback2, "callback");
        this.c = z;
        this.d = iOuterBroadcastDialogCallback2;
        this.b = new WeakReference<>(activity2);
        PreBroadcastEvents.a.a(z);
        FloatWindowEvents.a.a(z);
    }

    private final Activity a() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(this.b.get(), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            if (!(activity.isDestroyed() || activity.isFinishing())) {
                return activity;
            }
        }
        this.d.onError(-1, "activity is finished");
        return null;
    }

    public Dialog showPreSettingsDialog(JSONObject createInfo) {
        l.d(createInfo, "createInfo");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null) {
            return null;
        }
        String optString = createInfo.optString("cover");
        String optString2 = createInfo.optString(IHostAction.BUNDLE_TITLE);
        JSONObject optJSONObject = createInfo.optJSONObject("bannerSettings");
        Context context = (Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite");
        boolean z = this.c;
        l.b(optString2, IHostAction.BUNDLE_TITLE);
        l.b(optString, "cover");
        PreSettingsDialog preSettingsDialog = new PreSettingsDialog(context, z, optString2, optString, optJSONObject, (PreSettingsDialog.a) ZeusTransformUtils.preCheckCast(new k(), PreSettingsDialog.a.class, "com.byted.broadcast.lite"));
        preSettingsDialog.show();
        return (Dialog) ZeusTransformUtils.preCheckCast(preSettingsDialog, Dialog.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001e\u0010\t\u001a\u00020\u00032\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/broadcast/game/LiveBroadcastDialog$showPreSettingsDialog$1", "Lcom/bytedance/android/livesdk/broadcast/dialog/PreSettingsDialog$Listener;", "onClose", "", "onError", "errorCode", "", "errorMsg", "", "onStartBroadcast", "config", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k implements PreSettingsDialog.a {

        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke", "com/bytedance/android/livesdk/broadcast/game/LiveBroadcastDialog$showPreSettingsDialog$1$onStartBroadcast$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$k$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a extends m implements Function2<Integer, String, ab> {
            final /* synthetic */ PreSettingModel a;
            final /* synthetic */ k b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(PreSettingModel preSettingModel, k kVar) {
                super(2);
                this.a = preSettingModel;
                this.b = kVar;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(int i, String str) {
                this.a.e().setValue(false);
                LiveBroadcastDialog.this.d.onInternalError(i, str);
            }
        }

        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "success", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$k$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b extends m implements Function1<Boolean, ab> {
            final /* synthetic */ PreSettingModel a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(PreSettingModel preSettingModel) {
                super(1);
                this.a = preSettingModel;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return ab.a;
            }

            public final void a(boolean z) {
                this.a.e().setValue(Boolean.valueOf(z));
            }
        }

        k() {
        }

        @Override // com.bytedance.android.livesdk.broadcast.dialog.PreSettingsDialog.a
        public void a() {
            LiveBroadcastDialog.this.d.onCancel();
        }

        @Override // com.bytedance.android.livesdk.broadcast.dialog.PreSettingsDialog.a
        public void a(int i, String str) {
            LiveBroadcastDialog.this.d.onInternalError(i, str);
        }

        @Override // com.bytedance.android.livesdk.broadcast.dialog.PreSettingsDialog.a
        public void a(Map<String, String> map) {
            r<PreSettingModel> a2;
            PreSettingModel preSettingModel;
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            l.d(map2, "config");
            PreSettingsContext a3 = PreSettingsContext.b.a();
            if (a3 != null && (a2 = a3.a()) != null && (preSettingModel = (PreSettingModel) ZeusTransformUtils.preCheckCast(a2.c(), PreSettingModel.class, "com.byted.broadcast.lite")) != null) {
                boolean a4 = l.a((Boolean) ZeusTransformUtils.preCheckCast(preSettingModel.c().getValue(), Boolean.class, "com.byted.broadcast.lite"), true);
                boolean a5 = l.a((Boolean) ZeusTransformUtils.preCheckCast(preSettingModel.e().getValue(), Boolean.class, "com.byted.broadcast.lite"), true);
                if (a4 && a5) {
                    com.bytedance.android.livesdk.broadcast.game.a.b((Function1) ZeusTransformUtils.preCheckCast(new b(preSettingModel), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new a(preSettingModel, this), Function2.class, "com.byted.broadcast.lite"));
                }
            }
            LiveBroadcastDialog.this.d.onCreate(map2);
        }
    }

    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/broadcast/game/LiveBroadcastDialog$showPrePrivacyDialog$1", "Lcom/bytedance/android/livesdk/broadcast/dialog/PrePrivacyDialog$Listener;", "onAgree", "", "onClose", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements PrePrivacyDialog.a {
        final /* synthetic */ Callback a;

        j(Callback callback) {
            this.a = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.broadcast.dialog.PrePrivacyDialog.a
        public void a() {
            this.a.invoke(false);
        }

        @Override // com.bytedance.android.livesdk.broadcast.dialog.PrePrivacyDialog.a
        public void b() {
            this.a.invoke(true);
        }
    }

    public void showPrePrivacyDialog(Callback<Boolean, Object> callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        l.d(callback2, "callback");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            new PrePrivacyDialog((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"), (PrePrivacyDialog.a) ZeusTransformUtils.preCheckCast(new j(callback2), PrePrivacyDialog.a.class, "com.byted.broadcast.lite")).show();
        }
    }

    public void showContinueBroadcastDialog(Callback<Boolean, Object> callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        l.d(callback2, "callback");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            new GameAlertDialog.a(activity).a("直播意外中断了").b("应用关闭导致直播中断，建议使用官方关播流程，避免中断导致观众流失").b("取消", (Function1) ZeusTransformUtils.preCheckCast(new g(callback2), Function1.class, "com.byted.broadcast.lite")).a("恢复直播", (Function1) ZeusTransformUtils.preCheckCast(new h(callback2), Function1.class, "com.byted.broadcast.lite")).h();
        }
    }

    public void beginBroadcast(JSONObject config) {
        r<PreSettingModel> a2;
        PreSettingModel preSettingModel;
        l.d(config, "config");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            if (config.optBoolean("resume_room")) {
                String optString = config.optString(DefaultLivePlayerActivity.ROOM_ID);
                if (this.c) {
                    com.bytedance.android.livesdk.broadcast.game.a.a((Function1<? super Boolean, ab>) ZeusTransformUtils.preCheckCast(new a(config), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new b(), Function2.class, "com.byted.broadcast.lite"));
                    config.put("gamePromoting", com.bytedance.android.livesdk.broadcast.game.a.a(optString));
                }
                LotteryService lotteryService = LotteryService.a;
                l.b(optString, "roomId");
                lotteryService.a(optString);
            } else {
                PreBroadcastEvents.a.d();
                PreBroadcastEvents.a.c();
                PreSettingsContext a3 = PreSettingsContext.b.a();
                if (a3 != null && (a2 = a3.a()) != null && (preSettingModel = (PreSettingModel) ZeusTransformUtils.preCheckCast(a2.c(), PreSettingModel.class, "com.byted.broadcast.lite")) != null) {
                    boolean a4 = l.a((Boolean) ZeusTransformUtils.preCheckCast(preSettingModel.c().getValue(), Boolean.class, "com.byted.broadcast.lite"), true);
                    boolean a5 = l.a((Boolean) ZeusTransformUtils.preCheckCast(preSettingModel.e().getValue(), Boolean.class, "com.byted.broadcast.lite"), true);
                    config.put("promotePermission", a4);
                    config.put("gamePromoting", a5);
                    com.bytedance.android.livesdk.broadcast.game.a.a(config.optString(DefaultLivePlayerActivity.ROOM_ID), a5);
                }
            }
            w.d dVar = new w.d();
            dVar.a = (RoomGameEntranceResp) ZeusTransformUtils.preCheckCast((Object) null, RoomGameEntranceResp.class, "com.byted.broadcast.lite");
            w.a aVar = new w.a();
            aVar.a = false;
            if (this.c) {
                String optString2 = config.optString("open_room_id");
                GamePlayDataSource gamePlayDataSource = GamePlayDataSource.a;
                l.b(optString2, "openRoomId");
                gamePlayDataSource.a(optString2, (Function1<? super RoomGameEntranceResp, ab>) ZeusTransformUtils.preCheckCast(new c(dVar, config, aVar), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new d(), Function2.class, "com.byted.broadcast.lite"));
            }
            LiveBroadcastCountDownDialog liveBroadcastCountDownDialog = new LiveBroadcastCountDownDialog((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"), this.c);
            liveBroadcastCountDownDialog.setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new e(config, dVar, aVar), DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
            liveBroadcastCountDownDialog.show();
        }
    }

    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements DialogInterface.OnDismissListener {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ w.d c;
        final /* synthetic */ w.a d;

        e(JSONObject jSONObject, w.d dVar, w.a aVar) {
            this.b = jSONObject;
            this.c = dVar;
            this.d = aVar;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            LiveBroadcastDialog.this.a(this.b, (RoomGameEntranceResp) ZeusTransformUtils.preCheckCast(this.c.a, RoomGameEntranceResp.class, "com.byted.broadcast.lite"), this.d.a);
        }
    }

    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0002J+\u0010\t\u001a\u00020\u00072!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J+\u0010\u0013\u001a\u00020\u00072!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0016J+\u0010\u0014\u001a\u00020\u00072!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0002¨\u0006\u0015"}, d2 = {"com/bytedance/android/livesdk/broadcast/game/LiveBroadcastDialog$showBroadcastFloatWindow$1", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/IBroadcastFloatWindow$IBroadcastFloatWindowCallback;", "canAttach", "", "activity", "Landroid/app/Activity;", "clickMore", "", "close", "closeGamePromote", "onResult", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "success", "endBroadcast", "onEvent", "code", "", "startGamePromote", "startGamePromoteInner", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements IBroadcastFloatWindow.a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$f$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends m implements Function0<ab> {
            public static final a a = new a();

            a() {
                super(0);
            }

            public final void a() {
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$f$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends m implements Function2<Integer, String, ab> {
            b() {
                super(2);
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(int i, String str) {
                LiveBroadcastDialog.this.d.onInternalError(i, str);
            }
        }

        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$f$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class c extends m implements Function0<ab> {
            final /* synthetic */ Function1 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Function1 function1) {
                super(0);
                this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                this.a.invoke(true);
            }
        }

        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$f$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class d extends m implements Function2<Integer, String, ab> {
            final /* synthetic */ f a;
            final /* synthetic */ Function1 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(f fVar, Function1 function1) {
                super(2);
                Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
                this.a = fVar;
                this.b = function12;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(int i, String str) {
                this.b.invoke(false);
                LiveBroadcastDialog.this.d.onInternalError(i, str);
            }
        }

        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$f$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class e extends m implements Function1<Boolean, ab> {
            final /* synthetic */ f a;
            final /* synthetic */ IBroadcastFloatWindow b;
            final /* synthetic */ Function1 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(f fVar, IBroadcastFloatWindow iBroadcastFloatWindow, Function1 function1) {
                super(1);
                IBroadcastFloatWindow iBroadcastFloatWindow2 = (IBroadcastFloatWindow) ZeusTransformUtils.wrapperContextForParams(iBroadcastFloatWindow, IBroadcastFloatWindow.class, "com.byted.broadcast.lite");
                Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
                this.a = fVar;
                this.b = iBroadcastFloatWindow2;
                this.c = function12;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return ab.a;
            }

            public final void a(boolean z) {
                if (z) {
                    this.b.b().a("data_live_anchor_game_promote_baned", false);
                    glide.a(this.a, this.c);
                } else {
                    this.c.invoke(false);
                }
            }
        }

        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$f$f, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class C0046f extends m implements Function2<Integer, String, ab> {
            final /* synthetic */ f a;
            final /* synthetic */ Function1 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0046f(f fVar, Function1 function1) {
                super(2);
                Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
                this.a = fVar;
                this.b = function12;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(int i, String str) {
                this.b.invoke(false);
                LiveBroadcastDialog.this.d.onInternalError(i, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$f$g */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class g extends m implements Function1<Boolean, ab> {
            final /* synthetic */ Function1 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            g(Function1 function1) {
                super(1);
                this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            }

            public /* synthetic */ Object invoke(Object obj) {
                a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return ab.a;
            }

            public final void a(boolean z) {
                this.a.invoke(Boolean.valueOf(z));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$f$h */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class h extends m implements Function2<Integer, String, ab> {
            final /* synthetic */ f a;
            final /* synthetic */ Function1 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(f fVar, Function1 function1) {
                super(2);
                Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
                this.a = fVar;
                this.b = function12;
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(int i, String str) {
                this.b.invoke(false);
                LiveBroadcastDialog.this.d.onInternalError(i, str);
            }
        }

        f() {
        }

        public static final /* synthetic */ void a(f fVar, Function1 function1) {
            fVar.c((Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow.a
        public void a(Function1<? super Boolean, ab> function1) {
            Function1<? super Boolean, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            l.d(function12, "onResult");
            IBroadcastFloatWindow iBroadcastFloatWindow = LiveBroadcastDialog.this.a;
            if (iBroadcastFloatWindow != null) {
                Object b2 = iBroadcastFloatWindow.b().b("data_live_anchor_game_promote_baned", false);
                l.b(b2, "floatWindow.getDataCente…AME_PROMOTE_BANED, false)");
                if (((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    com.bytedance.android.livesdk.broadcast.game.a.a((Function1<? super Boolean, ab>) ZeusTransformUtils.preCheckCast(new e(this, iBroadcastFloatWindow, function12), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new C0046f(this, function12), Function2.class, "com.byted.broadcast.lite"));
                } else {
                    c(function12);
                }
            }
        }

        private final void c(Function1<? super Boolean, ab> function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            com.bytedance.android.livesdk.broadcast.game.a.a(currentRoom != null ? currentRoom.getIdStr() : null, (Function1<? super Boolean, ab>) ZeusTransformUtils.preCheckCast(new g(function12), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new h(this, function12), Function2.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow.a
        public void b(Function1<? super Boolean, ab> function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            l.d(function12, "onResult");
            IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            com.bytedance.android.livesdk.broadcast.game.a.a(currentRoom != null ? currentRoom.getIdStr() : null, (Function0<ab>) ZeusTransformUtils.preCheckCast(new c(function12), Function0.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new d(this, function12), Function2.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow.a
        public void a() {
            c();
            LiveBroadcastDialog.this.d.onClose();
        }

        private final void c() {
            com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
            l.b(mVar, "roomService");
            Room currentRoom = mVar.getCurrentRoom();
            String idStr = currentRoom != null ? currentRoom.getIdStr() : null;
            com.bytedance.android.livesdk.broadcast.game.a.a(idStr, (Function0<ab>) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new b(), Function2.class, "com.byted.broadcast.lite"));
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(idStr, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                return;
            }
            mVar.setCurrentRoom((Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite"));
            IBroadcastFloatWindow iBroadcastFloatWindow = LiveBroadcastDialog.this.a;
            Activity activity = iBroadcastFloatWindow != null ? (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iBroadcastFloatWindow.c(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite") : null;
            if (activity != null) {
                if (activity.isDestroyed() || activity.isFinishing()) {
                    return;
                }
                new LiveBroadcastFinishDialog((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"), LiveBroadcastDialog.this.c, idStr).show();
            }
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow.a
        public void a(int i) {
            c();
            LiveBroadcastDialog.this.d.onEvent(i);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow.a
        public void b() {
            LiveBroadcastDialog.this.d.clickMore();
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow.a
        public boolean a(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            l.d(activity2, "activity");
            if (ZeusTransformUtils.instanceOf(activity2, ILiveBrowserActivity.class)) {
                return false;
            }
            return LiveBroadcastDialog.this.d.canAttach(activity2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONObject jSONObject, RoomGameEntranceResp roomGameEntranceResp, boolean z) {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            PublicScreenFloatWindowManager publicScreenFloatWindowManager = new PublicScreenFloatWindowManager(activity, (IBroadcastFloatWindow.a) ZeusTransformUtils.preCheckCast(new f(), IBroadcastFloatWindow.a.class, "com.byted.broadcast.lite"));
            publicScreenFloatWindowManager.a(jSONObject);
            publicScreenFloatWindowManager.b().a("data_live_anchor_game_play_float_window_data", roomGameEntranceResp).a("data_live_anchor_float_window_team_play_status", Boolean.valueOf(z));
            this.a = (IBroadcastFloatWindow) ZeusTransformUtils.preCheckCast(publicScreenFloatWindowManager, IBroadcastFloatWindow.class, "com.byted.broadcast.lite");
        }
    }

    public void showJumpDouyinDialog(int type, Callback<Boolean, Object> callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        l.d(callback2, "callback");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            new LiveBroadcastJumpDouyinDialog((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"), this.c, type, (LiveBroadcastJumpDouyinDialog.a) ZeusTransformUtils.preCheckCast(new i(callback2), LiveBroadcastJumpDouyinDialog.a.class, "com.byted.broadcast.lite")).show();
        }
    }

    /* compiled from: LiveBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/broadcast/game/LiveBroadcastDialog$showJumpDouyinDialog$1", "Lcom/bytedance/android/livesdk/broadcast/dialog/LiveBroadcastJumpDouyinDialog$Listener;", "onCancel", "", "onJump", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements LiveBroadcastJumpDouyinDialog.a {
        final /* synthetic */ Callback a;

        i(Callback callback) {
            this.a = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastJumpDouyinDialog.a
        public void a() {
            this.a.invoke(false);
        }

        @Override // com.bytedance.android.livesdk.broadcast.dialog.LiveBroadcastJumpDouyinDialog.a
        public void b() {
            this.a.invoke(true);
        }
    }

    public void destroy() {
        IBroadcastFloatWindow iBroadcastFloatWindow = this.a;
        if (iBroadcastFloatWindow != null) {
            iBroadcastFloatWindow.a();
        }
        this.a = (IBroadcastFloatWindow) ZeusTransformUtils.preCheckCast((Object) null, IBroadcastFloatWindow.class, "com.byted.broadcast.lite");
    }
}
