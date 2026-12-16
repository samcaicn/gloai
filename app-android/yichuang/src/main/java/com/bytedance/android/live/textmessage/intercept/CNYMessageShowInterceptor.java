package com.bytedance.android.live.textmessage.intercept;

import android.text.TextUtils;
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

/* compiled from: CNYMessageShowInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0002J\u0014\u0010\u000b\u001a\u00020\u00032\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/textmessage/intercept/CNYMessageShowInterceptor;", "Lcom/bytedance/android/live/textmessage/intercept/IMessageShowInterceptor;", "isCNYRoom", "", "isAnchor", "(ZZ)V", "()Z", "isFilterOthersMsgOnCNY", "isSelf", "fromUserId", "", "onIntercepted", "textMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.d.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CNYMessageShowInterceptor implements IMessageShowInterceptor {
    private final boolean a;
    private final boolean b;
    private final boolean c;

    public CNYMessageShowInterceptor(boolean z, boolean z2) {
        this.b = z;
        this.c = z2;
    }

    @Override // com.bytedance.android.live.textmessage.intercept.IMessageShowInterceptor
    public boolean a(b<?> bVar) {
        l.d(bVar, "textMessage");
        if (this.c || !this.a || !this.b) {
            return false;
        }
        String w = bVar.w();
        l.b(w, "textMessage.userId");
        if (a(w)) {
            return false;
        }
        Object t = bVar.t();
        if (ZeusTransformUtils.instanceOf(t, bb.class) || ZeusTransformUtils.instanceOf(t, az.class) || ZeusTransformUtils.instanceOf(t, af.class)) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(t, an.class) && (((an) ZeusTransformUtils.preCheckCast(t, an.class, "com.byted.broadcast.lite")).a == 1 || ((an) ZeusTransformUtils.preCheckCast(t, an.class, "com.byted.broadcast.lite")).a == 2)) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(t, ei.class) && (((ei) ZeusTransformUtils.preCheckCast(t, ei.class, "com.byted.broadcast.lite")).a() == 1 || ((ei) ZeusTransformUtils.preCheckCast(t, ei.class, "com.byted.broadcast.lite")).a() == ((long) 2) || ((ei) ZeusTransformUtils.preCheckCast(t, ei.class, "com.byted.broadcast.lite")).a() == ((long) 3));
    }

    private final boolean a(String str) {
        return TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), CharSequence.class, "com.byted.broadcast.lite"));
    }
}
