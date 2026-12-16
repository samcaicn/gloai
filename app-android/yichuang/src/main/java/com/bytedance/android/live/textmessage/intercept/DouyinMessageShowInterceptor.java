package com.bytedance.android.live.textmessage.intercept;

import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdk.message.model.an;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.ei;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DouyinMessageShowInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0014\u0010\u0010\u001a\u00020\u00032\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/textmessage/intercept/DouyinMessageShowInterceptor;", "Lcom/bytedance/android/live/textmessage/intercept/IMessageShowInterceptor;", "giftIntercept", "", "fansIntercept", "shareIntercept", "followIntercept", "(ZZZZ)V", "getFansIntercept", "()Z", "getFollowIntercept", "getGiftIntercept", "getShareIntercept", "isSelf", "fromUserId", "", "onIntercepted", "textMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.d.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DouyinMessageShowInterceptor implements IMessageShowInterceptor {
    private final boolean a;
    private final boolean b;
    private final boolean c;
    private final boolean d;

    public DouyinMessageShowInterceptor(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override // com.bytedance.android.live.textmessage.intercept.IMessageShowInterceptor
    public boolean a(b<?> bVar) {
        l.d(bVar, "textMessage");
        String w = bVar.w();
        l.b(w, "textMessage.userId");
        if (a(w)) {
            return false;
        }
        Object t = bVar.t();
        if ((ZeusTransformUtils.instanceOf(t, bb.class) || ZeusTransformUtils.instanceOf(t, az.class) || ZeusTransformUtils.instanceOf(t, af.class)) && this.a) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(t, an.class) && this.b && (((an) ZeusTransformUtils.preCheckCast(t, an.class, "com.byted.broadcast.lite")).a == 1 || ((an) ZeusTransformUtils.preCheckCast(t, an.class, "com.byted.broadcast.lite")).a == 2)) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(t, ei.class) && this.c && ((ei) ZeusTransformUtils.preCheckCast(t, ei.class, "com.byted.broadcast.lite")).a() == 3) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(t, ei.class) && this.d && (((ei) ZeusTransformUtils.preCheckCast(t, ei.class, "com.byted.broadcast.lite")).a() == 1 || ((ei) ZeusTransformUtils.preCheckCast(t, ei.class, "com.byted.broadcast.lite")).a() == ((long) 2));
    }

    private final boolean a(String str) {
        return l.a(str, ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
    }
}
