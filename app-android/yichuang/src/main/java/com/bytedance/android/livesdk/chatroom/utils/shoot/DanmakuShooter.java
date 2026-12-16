package com.bytedance.android.livesdk.chatroom.utils.shoot;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DanmakuShooter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\tH\u0016J\u000f\u0010\r\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\tJ\b\u0010\u0010\u001a\u00020\tH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/shoot/DanmakuShooter;", "T", "", "danmakuReceiver", "Lcom/bytedance/android/livesdk/chatroom/utils/shoot/IDanmakuReceiver;", "(Lcom/bytedance/android/livesdk/chatroom/utils/shoot/IDanmakuReceiver;)V", "canShoot", "", "filling", "", "danmaku", "(Ljava/lang/Object;)V", "load", "take", "()Ljava/lang/Object;", "tryShoot", "unload", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.n.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class DanmakuShooter<T> {
    private final IDanmakuReceiver<T> a;

    public abstract T b();

    public void e() {
    }

    public void f() {
    }

    public DanmakuShooter(IDanmakuReceiver<T> iDanmakuReceiver) {
        IDanmakuReceiver<T> iDanmakuReceiver2 = (IDanmakuReceiver) ZeusTransformUtils.wrapperContextForParams(iDanmakuReceiver, IDanmakuReceiver.class, "com.byted.broadcast.lite");
        l.d(iDanmakuReceiver2, "danmakuReceiver");
        this.a = iDanmakuReceiver2;
    }

    public boolean c() {
        return this.a.a();
    }

    public final void d() {
        T b;
        if (!c() || (b = b()) == null) {
            return;
        }
        this.a.a(b);
    }
}
