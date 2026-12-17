package com.bytedance.android.livesdk.chatroom.authroutine.impl;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.format.DateUtils;
import android.view.KeyEvent;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.base.model.user.l;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.auth.AccountAuthHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.authroutine.IAuthActionRoutine;
import com.bytedance.android.livesdk.chatroom.ui.AccountAuthorizationNotifyWidget;
import com.bytedance.android.livesdk.config.AccountAuthConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.uicomponent.modaldialog.Action;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: DelayAuthActionRoutine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000f\u001a\u00020\u00102\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\b\u0010\u001e\u001a\u00020\u001cH\u0002J\u0006\u0010\u001f\u001a\u00020\u001cJ \u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0002J \u0010%\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$H\u0002J \u0010+\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J\u0018\u0010,\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/authroutine/impl/DelayAuthActionRoutine;", "Lcom/bytedance/android/livesdk/chatroom/authroutine/IAuthActionRoutine;", "()V", "ACCOUNT_AUTH_GUIDE_SHOW_TIME_STAMP", "", "ACCOUNT_AUTH_GUIDE_TODAY_SHOW_TIME", "AUTH_GUIDE_TEST_CENTER_MODE", "", "AUTH_GUIDE_TEST_TOP_GUIDE_MODE", "currentShowDialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "mAccountAuthNotifyWidget", "Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationNotifyWidget;", "sharedPrefHelper", "Lcom/bytedance/ies/utility/SharedPrefHelper;", "addEnterSource", "", "map", "", "finishCurrentActivity", "context", "Landroid/content/Context;", "getAuthInterceptActionList", "", "Lcom/bytedance/android/uicomponent/modaldialog/Action;", "listener", "Lcom/bytedance/android/livesdk/auth/AccountAuthHelper$OnAuthListener;", "isNeedShowAccountAuthGuide", "", "maxShowTime", "isShowCenterModalDialog", "isShowTopGuide", "logAccountAuth", "eventName", "isCancel", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "prepareWidgetFinished", "widgetManager", "Lcom/bytedance/ies/sdk/widgets/WidgetManager;", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "showAccountAuthInterceptDialog", "showAccountAuthNotifyWidget", "showAuthInterceptDialog", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.b.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DelayAuthActionRoutine implements IAuthActionRoutine {
    public static final a a = new a(null);
    private static boolean i = true;
    private static boolean j;
    private AccountAuthorizationNotifyWidget b;
    private final String c;
    private final String d;
    private final int e;
    private final int f;
    private com.bytedance.ies.e.a g;
    private com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelayAuthActionRoutine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "userEvent", "Lcom/bytedance/android/live/base/model/user/UserEvent;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.b.a.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Predicate<l> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((l) ZeusTransformUtils.preCheckCast(obj, l.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(l lVar) {
            kotlin.jvm.internal.l.d(lVar, "userEvent");
            return lVar.c() == h.a.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelayAuthActionRoutine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/UserEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.b.a.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<l> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((l) ZeusTransformUtils.preCheckCast(obj, l.class, "com.byted.broadcast.lite"));
        }

        public final void a(l lVar) {
            com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar = DelayAuthActionRoutine.this.h;
            if (bVar != null) {
                bVar.dismiss();
            }
            DelayAuthActionRoutine.this.h = (com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: DelayAuthActionRoutine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/authroutine/impl/DelayAuthActionRoutine$Companion;", "", "()V", "isAuthDialogShowing", "", "()Z", "setAuthDialogShowing", "(Z)V", "isFirstEnterLiveRoom", "firstEnterLiveRoom", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.b.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a() {
            DelayAuthActionRoutine.i = true;
        }

        public final void a(boolean z) {
            DelayAuthActionRoutine.j = z;
        }

        public final boolean b() {
            return DelayAuthActionRoutine.j;
        }
    }

    public static final /* synthetic */ void a(DelayAuthActionRoutine delayAuthActionRoutine, Context context) {
        delayAuthActionRoutine.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.authroutine.IAuthActionRoutine
    public void a(Context context, com.bytedance.ies.sdk.widgets.h hVar, RoomContext roomContext) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(hVar, "widgetManager");
        kotlin.jvm.internal.l.d(roomContext, "roomContext");
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            return;
        }
        if (c()) {
            a(context2, (Room) ZeusTransformUtils.preCheckCast(roomContext.a().a(), Room.class, "com.byted.broadcast.lite"));
        } else if (a()) {
            b(context2, hVar, roomContext);
        }
    }

    private final void b(Context context, com.bytedance.ies.sdk.widgets.h hVar, RoomContext roomContext) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        IEnterConfigManager.a a3 = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a();
        if (a3 == null || !a3.getJ()) {
            SettingKey<Integer> settingKey = LiveSettingKeys.OPEN_SDK_LITE_AUTH_SHOW_TIME;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.OPEN_SDK_LITE_AUTH_SHOW_TIME");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveSettingKeys.OPEN_SDK_LITE_AUTH_SHOW_TIME.value");
            if (a(context2, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue())) {
                if (this.b == null) {
                    this.b = new AccountAuthorizationNotifyWidget(((Boolean) ZeusTransformUtils.preCheckCast(roomContext.c().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                }
                AccountAuthorizationNotifyWidget accountAuthorizationNotifyWidget = this.b;
                if (accountAuthorizationNotifyWidget != null) {
                    hVar.a((Widget) ZeusTransformUtils.preCheckCast(accountAuthorizationNotifyWidget, Widget.class, "com.byted.broadcast.lite"));
                    accountAuthorizationNotifyWidget.a((Room) ZeusTransformUtils.preCheckCast(roomContext.a().a(), Room.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* compiled from: DelayAuthActionRoutine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/chatroom/authroutine/impl/DelayAuthActionRoutine$showAccountAuthInterceptDialog$1", "Lcom/bytedance/android/livesdk/auth/AccountAuthHelper$OnAuthListener;", "onAuth", "", "onCancel", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.b.a.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements AccountAuthHelper.a {
        final /* synthetic */ DelayAuthActionRoutine a;
        final /* synthetic */ Room b;
        final /* synthetic */ Context c;

        d(DelayAuthActionRoutine delayAuthActionRoutine, Room room, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = delayAuthActionRoutine;
            this.b = room;
            this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.auth.AccountAuthHelper.a
        public void a() {
            this.a.a("livesdk_aweme_play_authorization_popup_click", false, this.b);
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(this.c, LoginParams.a().setSource("guide").build()).subscribe((Observer) ZeusTransformUtils.preCheckCast(new a(), Observer.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: DelayAuthActionRoutine.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"com/bytedance/android/livesdk/chatroom/authroutine/impl/DelayAuthActionRoutine$showAccountAuthInterceptDialog$1$onAuth$1", "Lcom/bytedance/android/livesdk/user/LiveEmptyObserver;", "Lcom/bytedance/android/live/base/model/user/IUser;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.b.a.a$d$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends com.bytedance.android.livesdk.user.g<com.bytedance.android.live.base.model.user.h> {
            a() {
            }
        }

        @Override // com.bytedance.android.livesdk.auth.AccountAuthHelper.a
        public void b() {
            this.a.a("livesdk_aweme_play_authorization_popup_click", true, this.b);
        }
    }

    private final void a(Context context, Room room) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a("livesdk_aweme_play_authorization_popup_show", false, room);
        a(context2, (AccountAuthHelper.a) ZeusTransformUtils.preCheckCast(new d(this, room, context2), AccountAuthHelper.a.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, boolean z, Room room) {
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("anchor_id", room.getOwnerUserId());
        map.put(DefaultLivePlayerActivity.ROOM_ID, room.getIdStr());
        map.put("action_type", "click");
        map.put("request_id", room.getRequestId());
        map.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        map.put("user_type", AccountAuthHelper.a.b());
        if (kotlin.jvm.internal.l.a("livesdk_aweme_play_authorization_popup_click", str)) {
            map.put("button_type", z ? "cancel" : "confirm");
        }
        a(map);
        com.bytedance.android.livesdk.log.h.a().a(str, map, new Object[0]);
    }

    private final void a(Map<String, String> map) {
        String str;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        String str2 = "";
        if (a2 != null) {
            str2 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            str = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
        } else {
            str = "";
        }
        map2.put("enter_from_merge", str2);
        map2.put("enter_method", str);
    }

    private final boolean c() {
        SettingKey<Integer> settingKey = LiveSettingKeys.OPEN_SDK_LITE_AUTH_MODE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.OPEN_SDK_LITE_AUTH_MODE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        return num != null && num.intValue() == this.f;
    }

    public final boolean a() {
        SettingKey<Integer> settingKey = LiveSettingKeys.OPEN_SDK_LITE_AUTH_MODE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.OPEN_SDK_LITE_AUTH_MODE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        return num != null && num.intValue() == this.e;
    }

    private final boolean a(Context context, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        boolean z = false;
        if (!i) {
            return false;
        }
        i = false;
        if (this.g == null) {
            this.g = com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.e.a aVar = this.g;
        if (aVar != null) {
            long a2 = aVar.a(this.c, 0L);
            int a3 = aVar.a(this.d, 0);
            boolean isToday = DateUtils.isToday(a2);
            if (!isToday) {
                a3 = 0;
            }
            if ((!isToday && i2 > 0) || (isToday && a3 < i2)) {
                z = true;
            }
            if (z) {
                aVar.b(this.d, Integer.valueOf(a3 + 1));
                aVar.b(this.c, Long.valueOf(System.currentTimeMillis()));
            }
        }
        return z;
    }

    private final void a(Context context, AccountAuthHelper.a aVar) {
        String c2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        AccountAuthHelper.a aVar2 = (AccountAuthHelper.a) ZeusTransformUtils.wrapperContextForParams(aVar, AccountAuthHelper.a.class, "com.byted.broadcast.lite");
        if (AccountAuthHelper.a.a()) {
            SettingKey<AccountAuthConfig> settingKey = LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE");
            c2 = ((AccountAuthConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), AccountAuthConfig.class, "com.byted.broadcast.lite")).getD();
        } else {
            SettingKey<AccountAuthConfig> settingKey2 = LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE;
            kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE");
            c2 = ((AccountAuthConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), AccountAuthConfig.class, "com.byted.broadcast.lite")).getC();
        }
        com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog k = new b.a(context2).a(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_account_auth_title, "string", "ttlive_account_auth_title"))).b(c2).a(b(context2, aVar2)).b(false).k();
        this.h = k;
        if (k != null) {
            k.setOnKeyListener((DialogInterface.OnKeyListener) ZeusTransformUtils.preCheckCast(new e(this, context2), DialogInterface.OnKeyListener.class, "com.byted.broadcast.lite"));
        }
        Disposable subscribe = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().i().onBackpressureLatest().filter((Predicate) ZeusTransformUtils.preCheckCast(g.a, Predicate.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar = this.h;
        if (bVar != null) {
            bVar.setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new f(subscribe), DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelayAuthActionRoutine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "keyCode", "", "<anonymous parameter 2>", "Landroid/view/KeyEvent;", "onKey"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.b.a.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements DialogInterface.OnKeyListener {
        final /* synthetic */ DelayAuthActionRoutine a;
        final /* synthetic */ Context b;

        e(DelayAuthActionRoutine delayAuthActionRoutine, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = delayAuthActionRoutine;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4) {
                return false;
            }
            DelayAuthActionRoutine.a(this.a, this.b);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelayAuthActionRoutine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.b.a.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements DialogInterface.OnDismissListener {
        final /* synthetic */ Disposable a;

        f(Disposable disposable) {
            this.a = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.a.dispose();
        }
    }

    private final List<com.bytedance.android.uicomponent.modaldialog.Action> b(Context context, AccountAuthHelper.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        AccountAuthHelper.a aVar2 = (AccountAuthHelper.a) ZeusTransformUtils.wrapperContextForParams(aVar, AccountAuthHelper.a.class, "com.byted.broadcast.lite");
        com.bytedance.android.uicomponent.modaldialog.Action aVar3 = new com.bytedance.android.uicomponent.modaldialog.Action();
        aVar3.a(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_account_auth_later, "string", "ttlive_account_auth_later")));
        aVar3.a((a.a) ZeusTransformUtils.preCheckCast(new b(this, aVar2, context2), a.a.class, "com.byted.broadcast.lite"));
        com.bytedance.android.uicomponent.modaldialog.Action aVar4 = new com.bytedance.android.uicomponent.modaldialog.Action();
        aVar4.a(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_account_auth, "string", "ttlive_account_auth")));
        aVar4.a((a.a) ZeusTransformUtils.preCheckCast(new c(aVar2), a.a.class, "com.byted.broadcast.lite"));
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(aVar3);
        arrayList.add(aVar4);
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: DelayAuthActionRoutine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/authroutine/impl/DelayAuthActionRoutine$getAuthInterceptActionList$1", "Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "onAction", "", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.b.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements a.a {
        final /* synthetic */ DelayAuthActionRoutine a;
        final /* synthetic */ AccountAuthHelper.a b;
        final /* synthetic */ Context c;

        b(DelayAuthActionRoutine delayAuthActionRoutine, AccountAuthHelper.a aVar, Context context) {
            AccountAuthHelper.a aVar2 = (AccountAuthHelper.a) ZeusTransformUtils.wrapperContextForParams(aVar, AccountAuthHelper.a.class, "com.byted.broadcast.lite");
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = delayAuthActionRoutine;
            this.b = aVar2;
            this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public void onAction(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
            kotlin.jvm.internal.l.d(bVar, "dialog");
            bVar.dismiss();
            this.b.b();
            DelayAuthActionRoutine.a(this.a, this.c);
        }
    }

    /* compiled from: DelayAuthActionRoutine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/authroutine/impl/DelayAuthActionRoutine$getAuthInterceptActionList$2", "Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "onAction", "", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.b.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements a.a {
        final /* synthetic */ AccountAuthHelper.a a;

        c(AccountAuthHelper.a aVar) {
            this.a = (AccountAuthHelper.a) ZeusTransformUtils.wrapperContextForParams(aVar, AccountAuthHelper.a.class, "com.byted.broadcast.lite");
        }

        public void onAction(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
            kotlin.jvm.internal.l.d(bVar, "dialog");
            this.a.a();
        }
    }

    private final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            context2 = null;
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            activity.finish();
        }
    }
}
