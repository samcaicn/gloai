package com.bytedance.android.livesdk.chatroom.utils.shoot;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dc;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Deque;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PrivilegeDanmakuShooter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/shoot/PrivilegeDanmakuShooter;", "Lcom/bytedance/android/livesdk/chatroom/utils/shoot/DanmakuShooter;", "Lcom/bytedance/android/livesdk/message/model/PrivilegeScreenChatMessage;", "danmakuReceiver", "Lcom/bytedance/android/livesdk/chatroom/utils/shoot/IDanmakuReceiver;", "(Lcom/bytedance/android/livesdk/chatroom/utils/shoot/IDanmakuReceiver;)V", "waitPrivilegeBarrageList", "Ljava/util/Deque;", "filling", "", "danmaku", "take", "Companion", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.n.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PrivilegeDanmakuShooter extends DanmakuShooter<dc> {
    public static final a a = new a(null);
    private final Deque<dc> b;

    /* compiled from: PrivilegeDanmakuShooter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/shoot/PrivilegeDanmakuShooter$Companion;", "", "()V", "MESSAGE_MAX_SIZE", "", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.n.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PrivilegeDanmakuShooter(com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver<com.bytedance.android.livesdk.message.model.dc> r3) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.n.a.d> r0 = com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.chatroom.n.a.d r3 = (com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver) r3
            java.lang.String r0 = "danmakuReceiver"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            java.util.LinkedList r3 = new java.util.LinkedList
            r3.<init>()
            java.lang.Class<java.util.Deque> r0 = java.util.Deque.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r0, r1)
            java.util.Deque r3 = (java.util.Deque) r3
            r2.b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.utils.shoot.PrivilegeDanmakuShooter.<init>(com.bytedance.android.livesdk.chatroom.n.a.d):void");
    }

    public void a(dc dcVar) {
        l.d(dcVar, "danmaku");
        if (this.b.size() >= 200) {
            this.b.removeFirst();
        }
        this.b.add(dcVar);
        d();
    }

    @Override // com.bytedance.android.livesdk.chatroom.utils.shoot.DanmakuShooter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public dc b() {
        return (dc) ZeusTransformUtils.preCheckCast(this.b.pollFirst(), dc.class, "com.byted.broadcast.lite");
    }
}
