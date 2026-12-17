package com.bytedance.android.livesdk.chatroom;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.aa;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.live.datacontext.MemberDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: RoomPermissionContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002R'\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/RoomPermissionContext;", "Lcom/bytedance/live/datacontext/DataContext;", "()V", "currentPermissions", "Lcom/bytedance/live/datacontext/IMutableNonNull;", "", "Lcom/bytedance/android/livesdk/chatroom/LiveRoomPermission;", "getCurrentPermissions", "()Lcom/bytedance/live/datacontext/IMutableNonNull;", "currentPermissions$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "shouldRefinePermission", "Lcom/bytedance/live/datacontext/IConstantNonNull;", "", "getShouldRefinePermission", "()Lcom/bytedance/live/datacontext/IConstantNonNull;", "shouldRefinePermission$delegate", "Companion", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomPermissionContext extends com.bytedance.live.datacontext.DataContext {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomPermissionContext.class), "shouldRefinePermission", "getShouldRefinePermission()Lcom/bytedance/live/datacontext/IConstantNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RoomPermissionContext.class), "currentPermissions", "getCurrentPermissions()Lcom/bytedance/live/datacontext/IMutableNonNull;")), kotlin.c.h.class, "com.byted.broadcast.lite")};
    public static final a b = new a(null);
    private final z c = com.bytedance.live.datacontext.a.a(this, false, (Function1) null, 2, (Object) null);
    private final z d = aa.a(this, s.a(), (Function1) null, 2, (Object) null);

    public final q<Boolean> a() {
        return (q) ZeusTransformUtils.preCheckCast(this.c.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[0]), q.class, "com.byted.broadcast.lite");
    }

    public final w<List<LiveRoomPermission>> b() {
        return (w) ZeusTransformUtils.preCheckCast(this.d.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[1]), w.class, "com.byted.broadcast.lite");
    }

    /* compiled from: RoomPermissionContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010\t\u001a\u00020\nJ\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/RoomPermissionContext$Companion;", "", "()V", "AB_KEY_REFINE", "", "TAG", "getRefinePermissionEnabled", "", "hasPermission", "permission", "Lcom/bytedance/android/livesdk/chatroom/LiveRoomPermission;", "hasPermissionAsyn", "Lio/reactivex/Observable;", "instance", "Lcom/bytedance/android/livesdk/chatroom/RoomPermissionContext;", "setRefinePermissionState", "", "context", "abMap", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean a() {
            com.bytedance.live.datacontext.IMutableNullable<RoomPermissionContext> u;
            RoomPermissionContext roomPermissionContext;
            RoomContext a = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
            if (a == null || (u = a.u()) == null || (roomPermissionContext = (RoomPermissionContext) ZeusTransformUtils.preCheckCast(u.a(), RoomPermissionContext.class, "com.byted.broadcast.lite")) == null) {
                return false;
            }
            return ((Boolean) ZeusTransformUtils.preCheckCast(roomPermissionContext.a().c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }

        public final boolean a(LiveRoomPermission liveRoomPermission) {
            RoomContext a;
            com.bytedance.live.datacontext.IMutableNullable<RoomPermissionContext> u;
            RoomPermissionContext roomPermissionContext;
            l.d(liveRoomPermission, "permission");
            if (!((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a() || (a = RoomContext.a.a(RoomContext.b, null, 0L, 3, null)) == null || (u = a.u()) == null || (roomPermissionContext = (RoomPermissionContext) ZeusTransformUtils.preCheckCast(u.a(), RoomPermissionContext.class, "com.byted.broadcast.lite")) == null) {
                return false;
            }
            return ((List) ZeusTransformUtils.preCheckCast(roomPermissionContext.b().a(), List.class, "com.byted.broadcast.lite")).contains(liveRoomPermission);
        }
    }
}
