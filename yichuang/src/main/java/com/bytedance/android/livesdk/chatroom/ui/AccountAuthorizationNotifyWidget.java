package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.auth.AccountAuthHelper;
import com.bytedance.android.livesdk.chatroom.authroutine.impl.DelayAuthActionRoutine;
import com.bytedance.android.livesdk.chatroom.ui.AccountAuthorizationFragment;
import com.bytedance.android.livesdk.config.AccountAuthConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: AccountAuthorizationNotifyWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J,\u0010\u0013\u001a\u00020\u00142\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0016J\b\u0010\u001d\u001a\u00020\u0014H\u0016J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0004H\u0016J\u0010\u0010 \u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationNotifyWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationFragment$DialogCallback;", "isScreenPortrait", "", "(Z)V", "dialogFragment", "Landroidx/fragment/app/DialogFragment;", "getDialogFragment", "()Landroid/support/v4/app/DialogFragment;", "setDialogFragment", "(Landroid/support/v4/app/DialogFragment;)V", "()Z", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "addCommonParams", "", "map", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "logGuidShow", "logGuideClick", "isAgree", "onDestroy", "onDialogClickAuthorize", "onDialogDismiss", "isClick", "showNotifyDialog", "room", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AccountAuthorizationNotifyWidget extends LiveWidget implements AccountAuthorizationFragment.b {
    public static final a a = new a(null);
    private DialogFragment b;
    private Room c;
    private final boolean d;

    public AccountAuthorizationNotifyWidget(boolean z) {
        this.d = z;
    }

    /* compiled from: AccountAuthorizationNotifyWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/AccountAuthorizationNotifyWidget$Companion;", "", "()V", "FRAGMENT_TAG", "", "TAG", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        DialogFragment dialogFragment = this.b;
        if (dialogFragment != null) {
            try {
                dialogFragment.dismiss();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.b = (DialogFragment) ZeusTransformUtils.preCheckCast((Object) null, DialogFragment.class, "com.byted.broadcast.lite");
            DelayAuthActionRoutine.a.a(false);
        }
    }

    public final void a(Room room) {
        String a2;
        this.c = room;
        if (com.bytedance.android.livesdk.slideuptip.b.a()) {
            return;
        }
        com.bytedance.android.livesdk.c a3 = com.bytedance.android.livesdk.c_.a();
        kotlin.jvm.internal.l.b(a3, "DialogManager.getInstance()");
        if (a3.d()) {
            return;
        }
        if (AccountAuthHelper.a.a()) {
            SettingKey<AccountAuthConfig> settingKey = LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE");
            a2 = ((AccountAuthConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), AccountAuthConfig.class, "com.byted.broadcast.lite")).getB();
        } else {
            SettingKey<AccountAuthConfig> settingKey2 = LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE;
            kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE");
            a2 = ((AccountAuthConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), AccountAuthConfig.class, "com.byted.broadcast.lite")).getA();
        }
        AccountAuthorizationFragment a4 = AccountAuthorizationFragment.c.a((AccountAuthorizationFragment.b) ZeusTransformUtils.preCheckCast(this, AccountAuthorizationFragment.b.class, "com.byted.broadcast.lite"), a2);
        Widget.a aVar = this.widgetCallback;
        kotlin.jvm.internal.l.b(aVar, "widgetCallback");
        com.bytedance.ies.sdk.widgets.h a5 = aVar.a();
        kotlin.jvm.internal.l.b(a5, "widgetCallback.widgetManager");
        a4.showNow(a5.getChildFragmentManager(), "account_authorization_notify");
        DelayAuthActionRoutine.a.a(true);
        this.b = (DialogFragment) ZeusTransformUtils.preCheckCast(a4, DialogFragment.class, "com.byted.broadcast.lite");
        b();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AccountAuthorizationFragment.b
    public void a() {
        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setSource("guide").build()).subscribe((Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), Observer.class, "com.byted.broadcast.lite"));
        this.b = (DialogFragment) ZeusTransformUtils.preCheckCast((Object) null, DialogFragment.class, "com.byted.broadcast.lite");
        DelayAuthActionRoutine.a.a(false);
        b(true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AccountAuthorizationFragment.b
    public void a(boolean z) {
        this.b = (DialogFragment) ZeusTransformUtils.preCheckCast((Object) null, DialogFragment.class, "com.byted.broadcast.lite");
        DelayAuthActionRoutine.a.a(false);
        if (z) {
            b(false);
        }
    }

    private final void b() {
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_aweme_authorization_guide_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{com.bytedance.android.livesdk.log.model.j.a()});
    }

    private final void b(boolean z) {
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("button_type", z ? "authorization" : "cancel");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_aweme_authorization_guide_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{com.bytedance.android.livesdk.log.model.j.a()});
    }

    private final void a(HashMap<String, String> hashMap) {
        Room room = this.c;
        if (room != null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String ownerUserId = room.getOwnerUserId();
            kotlin.jvm.internal.l.b(ownerUserId, "it.ownerUserId");
            map.put("anchor_id", ownerUserId);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String idStr = room.getIdStr();
            kotlin.jvm.internal.l.b(idStr, "it.idStr");
            map2.put(DefaultLivePlayerActivity.ROOM_ID, idStr);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String requestId = room.getRequestId();
            kotlin.jvm.internal.l.b(requestId, "it.requestId");
            map3.put("request_id", requestId);
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String log_pb = room.getLog_pb();
            kotlin.jvm.internal.l.b(log_pb, "it.log_pb");
            map4.put(DefaultLivePlayerActivity.LOG_PB, log_pb);
        }
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
        if (a2 != null) {
            Map map5 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
            map5.put("enter_from_merge", str);
            Map map6 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
            map6.put("enter_method", str2 != null ? str2 : "");
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_type", AccountAuthHelper.a.b());
    }
}
