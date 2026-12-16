package com.bytedance.android.live.liveinteract.chatroom.chatroom.util;

import android.content.Context;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog.TalkOnlineGuestClickOptionDialog;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAbConfig;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.live.liveinteract.plantform.a.l;
import com.bytedance.android.live.liveinteract.plantform.a.n;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: InviteFriendsUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u001a\u0006\u0010\u0007\u001a\u00020\b\u001aw\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\u0010\u001a¨\u0006\u001b"}, d2 = {"isInviteFriendGuideEnabled", "", "isAnchor", "isInviteFriendsEnabled", "obtainVideoLinkUserInfoCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "showInviteFriendOrPermitDialog", "", "showInviteFriendsDialog", "context", "Landroid/content/Context;", "isAudio", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "position", "", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "isOnline", "isKtvOn", "isGuideShowing", "allowChangePosition", "allowInviteFriends", "updateLinkedPosition", "Lkotlin/Function1;", "(Landroid/content/Context;ZLcom/bytedance/android/livesdkapi/depend/model/live/Room;ILio/reactivex/disposables/CompositeDisposable;ZZZLjava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;)V", "liveinteract-impl_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InviteFriendsUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "option", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/TalkOnlineGuestClickOptionDialog$Option;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends m implements Function1<TalkOnlineGuestClickOptionDialog.a, ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f4775a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4776b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, int i) {
            super(1);
            this.f4775a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.f4776b = i;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TalkOnlineGuestClickOptionDialog.a) ZeusTransformUtils.preCheckCast(obj, TalkOnlineGuestClickOptionDialog.a.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TalkOnlineGuestClickOptionDialog.a aVar) {
            if (aVar == null) {
                return;
            }
            int i = c.f4777a[aVar.ordinal()];
            if (i == 1) {
                this.f4775a.invoke(Integer.valueOf(this.f4776b + 1));
            } else {
                if (i != 2) {
                    return;
                }
                InviteFriendsLogger.f4774a.a(false, true, false);
                b.a();
            }
        }
    }

    public static final void a(Context context, boolean z, Room room, int i, CompositeDisposable compositeDisposable, boolean z2, boolean z3, boolean z4, Boolean bool, Boolean bool2, Function1<? super Integer, ab> function1) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(room, "room");
        l.d(compositeDisposable, "compositeDisposable");
        l.d(function12, "updateLinkedPosition");
        new TalkOnlineGuestClickOptionDialog(context2, bool, bool2, (Function1) ZeusTransformUtils.preCheckCast(new a(function12, i), Function1.class, "com.byted.broadcast.lite")).show();
    }

    public static final void a() {
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.b()) {
            com.bytedance.android.live.liveinteract.plantform.a.l a2 = com.bytedance.android.live.liveinteract.plantform.a.l.a.a();
            if (a2 != null) {
                l.b.a(a2, 0, "seat", 0, 4, (Object) null);
                return;
            }
            return;
        }
        n a3 = n.b.a();
        if (a3 != null) {
            a3.showInviteDialog("seat");
        }
    }

    public static final h<d> b() {
        h<d> linkUserInfoCenter;
        com.bytedance.android.live.liveinteract.plantform.a.l a2 = com.bytedance.android.live.liveinteract.plantform.a.l.a.a();
        if (a2 == null || (linkUserInfoCenter = a2.getLinkUserInfoCenter()) == null) {
            com.bytedance.android.live.liveinteract.plantform.a.m a3 = com.bytedance.android.live.liveinteract.plantform.a.m.a.a();
            linkUserInfoCenter = a3 != null ? a3.getLinkUserInfoCenter() : null;
        }
        if (linkUserInfoCenter != null) {
            return linkUserInfoCenter;
        }
        n a4 = n.b.a();
        if (a4 != null) {
            return a4.getLinkUserInfoCenter();
        }
        return null;
    }

    public static final boolean a(boolean z) {
        if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.d() == 4) {
            return InteractAudienceAbConfig.f5377a.c();
        }
        if (z) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_ENABLE_ANCHOR_INVITE_FRIENDS;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…BLE_ANCHOR_INVITE_FRIENDS");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…CHOR_INVITE_FRIENDS.value");
            return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_ENABLE_AUDIENCE_INVITE_FRIENDS;
        kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LI…E_AUDIENCE_INVITE_FRIENDS");
        Object value2 = settingKey2.getValue();
        kotlin.jvm.internal.l.b(value2, "LiveConfigSettingKeys.LI…ENCE_INVITE_FRIENDS.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
