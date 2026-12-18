package com.bytedance.android.livesdk.chatroom.room.task;

import android.content.Context;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.HostInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;

/* compiled from: UserInfoSecretTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0016R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/UserInfoSecretTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "mUserInfoSecretCallback", "com/bytedance/android/livesdk/chatroom/room/task/UserInfoSecretTask$mUserInfoSecretCallback$1", "Lcom/bytedance/android/livesdk/chatroom/room/task/UserInfoSecretTask$mUserInfoSecretCallback$1;", "process", "", "extra", "", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class UserInfoSecretTask extends IRoomTask {
    private final a a;
    private final RoomSession b;

    public UserInfoSecretTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.b = roomSession;
        this.a = new a();
    }

    public void process(Map<String, ? extends Object> extra) {
        RoomAuthStatus roomAuthStatus;
        kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite"), "extra");
        Room m = this.b.getM();
        if (m != null && (roomAuthStatus = m.getRoomAuthStatus()) != null && !roomAuthStatus.isEnableUserCard()) {
            com.bytedance.android.live.base.d.b.a((com.bytedance.android.live.base.d.a) ZeusTransformUtils.preCheckCast(this.a, com.bytedance.android.live.base.d.a_.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a an = this.b.getAn();
        if (an != null) {
            an.a("data_user_info_callback", this.a);
        }
    }

    /* compiled from: UserInfoSecretTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\fH\u0002R\u0014\u0010\u0002\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/chatroom/room/task/UserInfoSecretTask$mUserInfoSecretCallback$1", "Lcom/bytedance/android/live/base/secret/UserInfoSecretCallback;", "isAnchorOrAdmin", "", "()Z", "getProtectedName", "", "user", "Lcom/bytedance/android/live/base/model/user/HostInfo;", "Lcom/bytedance/android/live/base/model/user/User;", "nameProtected", "shouldProtect", "Lcom/bytedance/android/live/base/model/user/IUserIdProvider;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements com.bytedance.android.live.base.d.a {
        a() {
        }

        public boolean a() {
            Room m;
            RoomAuthStatus roomAuthStatus;
            return (b() || (m = UserInfoSecretTask.this.b.getM()) == null || (roomAuthStatus = m.getRoomAuthStatus()) == null || roomAuthStatus.isEnableUserCard()) ? false : true;
        }

        public String a(User user) {
            kotlin.jvm.internal.l.d(user, "user");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(user.getRealNickName(), CharSequence.class, "com.byted.broadcast.lite")) || ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UserInfoSecretTask.this.b.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite") == null) {
                return "";
            }
            if (a((com.bytedance.android.live.base.model.user.i) ZeusTransformUtils.preCheckCast(user, com.bytedance.android.live.base.model.user.i.class, "com.byted.broadcast.lite"))) {
                StringBuilder sb = new StringBuilder();
                String realNickName = user.getRealNickName();
                kotlin.jvm.internal.l.b(realNickName, "user.realNickName");
                Objects.requireNonNull(realNickName, "null cannot be cast to non-null type java.lang.String");
                String substring = realNickName.substring(0, 1);
                kotlin.jvm.internal.l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                sb.append(substring);
                sb.append(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_user_info_secret, "string", "ttlive_user_info_secret")));
                return sb.toString();
            }
            String realNickName2 = user.getRealNickName();
            kotlin.jvm.internal.l.b(realNickName2, "user.realNickName");
            return realNickName2;
        }

        public String a(HostInfo hostInfo) {
            kotlin.jvm.internal.l.d(hostInfo, "user");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(hostInfo.getRealNickName(), CharSequence.class, "com.byted.broadcast.lite")) || ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UserInfoSecretTask.this.b.getAj(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite") == null) {
                return "";
            }
            if (a((com.bytedance.android.live.base.model.user.i) ZeusTransformUtils.preCheckCast(hostInfo, com.bytedance.android.live.base.model.user.i.class, "com.byted.broadcast.lite"))) {
                StringBuilder sb = new StringBuilder();
                String realNickName = hostInfo.getRealNickName();
                kotlin.jvm.internal.l.b(realNickName, "user.realNickName");
                Objects.requireNonNull(realNickName, "null cannot be cast to non-null type java.lang.String");
                String substring = realNickName.substring(0, 1);
                kotlin.jvm.internal.l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                sb.append(substring);
                sb.append(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_user_info_secret, "string", "ttlive_user_info_secret")));
                return sb.toString();
            }
            String realNickName2 = hostInfo.getRealNickName();
            kotlin.jvm.internal.l.b(realNickName2, "user.realNickName");
            return realNickName2;
        }

        private final boolean b() {
            User owner;
            com.bytedance.android.live.base.model.user.k userAttr;
            com.bytedance.android.live.base.model.user.h a = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            kotlin.jvm.internal.l.b(a, "ServiceManager.getServic….java).user().currentUser");
            com.bytedance.android.live.base.model.user.k userAttr2 = a.getUserAttr();
            if (userAttr2 == null) {
                return false;
            }
            Room m = UserInfoSecretTask.this.b.getM();
            String str = null;
            if ((m != null ? m.getOwner() : null) == null) {
                return false;
            }
            if (userAttr2.b()) {
                return true;
            }
            com.bytedance.ies.sdk.widgets.a an = UserInfoSecretTask.this.b.getAn();
            User user = an != null ? (User) ZeusTransformUtils.preCheckCast(an.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite") : null;
            if (user != null && (userAttr = user.getUserAttr()) != null && userAttr.b()) {
                return true;
            }
            String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            Room m2 = UserInfoSecretTask.this.b.getM();
            if (m2 != null && (owner = m2.getOwner()) != null) {
                str = owner.getId();
            }
            return kotlin.jvm.internal.l.a(b, str);
        }

        private final boolean a(com.bytedance.android.live.base.model.user.i iVar) {
            User owner;
            com.bytedance.android.live.base.model.user.i iVar2 = (com.bytedance.android.live.base.model.user.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.bytedance.android.live.base.model.user.i.class, "com.byted.broadcast.lite");
            Room m = UserInfoSecretTask.this.b.getM();
            String str = null;
            if ((m != null ? m.getOwner() : null) == null) {
                return false;
            }
            String userId = iVar2.getUserId();
            Room m2 = UserInfoSecretTask.this.b.getM();
            if (kotlin.jvm.internal.l.a(userId, m2 != null ? m2.getOwnerUserId() : null)) {
                return false;
            }
            com.bytedance.android.live.base.model.user.h a = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            kotlin.jvm.internal.l.b(a, "ServiceManager.getServic….java).user().currentUser");
            com.bytedance.android.live.base.model.user.k userAttr = a.getUserAttr();
            if (userAttr != null) {
                if (userAttr.b()) {
                    return false;
                }
                String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
                Room m3 = UserInfoSecretTask.this.b.getM();
                if (m3 != null && (owner = m3.getOwner()) != null) {
                    str = owner.getId();
                }
                if (kotlin.jvm.internal.l.a(b, str) || kotlin.jvm.internal.l.a(iVar2.getUserId(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                    return false;
                }
            }
            return true;
        }
    }
}
