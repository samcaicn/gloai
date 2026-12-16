package com.bytedance.android.live.textmessage.foldstrategy;

import com.bytedance.android.live.textmessage.foldstrategy.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultFoldStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\"\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cH\u0004R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/textmessage/foldstrategy/DefaultFoldStrategy;", "Lcom/bytedance/android/live/textmessage/foldstrategy/IFoldStrategy;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isAnchor", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Z)V", "()Z", "mLastIntervalPushEnterMessageCount", "", "getMLastIntervalPushEnterMessageCount", "()I", "setMLastIntervalPushEnterMessageCount", "(I)V", "mLastPushEnterMessage2CommentTime", "", "getMLastPushEnterMessage2CommentTime", "()J", "setMLastPushEnterMessage2CommentTime", "(J)V", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isMsgDataTypeNeedFold", "message", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "mRoom", "needFoldMemberMessage", "enterMessage", "Lcom/bytedance/android/livesdk/message/model/WebcastEnterMessage;", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DefaultFoldStrategy implements b {
    private long a;
    private int b;
    private final Room c;
    private final boolean d;

    @Override // com.bytedance.android.live.textmessage.foldstrategy.b
    public /* synthetic */ void a(boolean z, boolean z2) {
        b.CC.$default$a(this, z, z2);
    }

    @Override // com.bytedance.android.live.textmessage.foldstrategy.b
    public /* synthetic */ boolean a() {
        return b.CC.$default$a(this);
    }

    @Override // com.bytedance.android.live.textmessage.foldstrategy.b
    public /* synthetic */ boolean b() {
        return b.CC.$default$b(this);
    }

    public DefaultFoldStrategy(Room room, boolean z) {
        l.d(room, "room");
        this.c = room;
        this.d = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0163, code lost:
    
        if (kotlin.jvm.internal.l.a(r2 != null ? r2.getId() : null, r0) != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019d, code lost:
    
        if (kotlin.jvm.internal.l.a(r1.getId(), r0) != false) goto L93;
     */
    @Override // com.bytedance.android.live.textmessage.foldstrategy.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(com.bytedance.android.livesdk.message.model.i r8, com.bytedance.android.livesdkapi.depend.model.live.Room r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.textmessage.foldstrategy.DefaultFoldStrategy.a(com.bytedance.android.livesdk.message.model.i, com.bytedance.android.livesdkapi.depend.model.live.Room, boolean):boolean");
    }

    public final boolean a(ex exVar) {
        l.d(exVar, "enterMessage");
        boolean z = !this.d ? exVar.baseMessage.foldType == 0 : exVar.baseMessage.anchorFoldType == 2 || exVar.baseMessage.anchorFoldType == 0;
        if (z) {
            return z;
        }
        if (System.currentTimeMillis() - this.a > 1000) {
            this.b = 0;
            this.a = System.currentTimeMillis();
        }
        int i = exVar.isTooMuchMsg() ? 0 : 3;
        int i2 = this.b;
        if (i2 >= i) {
            return true;
        }
        this.b = i2 + 1;
        return false;
    }
}
