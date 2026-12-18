package com.bytedance.android.livesdk.kickout;

import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.kickout.api.BannedApiV2;
import com.bytedance.common.utility.collection.WeakHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;

/* compiled from: BannedPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements WeakHandler.IHandler {
    private b a;
    private WeakHandler b = new WeakHandler(this);
    private boolean c = true;

    public void a(b bVar) {
        this.a = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public void handleMsg(Message message) {
        int i = message.what;
        if (i == 1) {
            if (ZeusTransformUtils.instanceOf(message.obj, Exception.class)) {
                this.a.a(true, (Exception) ZeusTransformUtils.preCheckCast(message.obj, Exception.class, "com.byted.broadcast.lite"));
                return;
            } else {
                this.a.b(true);
                return;
            }
        }
        if (i == 2) {
            if (ZeusTransformUtils.instanceOf(message.obj, Exception.class)) {
                this.a.a(false, (Exception) ZeusTransformUtils.preCheckCast(message.obj, Exception.class, "com.byted.broadcast.lite"));
                return;
            } else {
                this.a.b(false);
                return;
            }
        }
        if (i != 3) {
            return;
        }
        b bVar = this.a;
        if (bVar != null) {
            bVar.b();
        }
        if (ZeusTransformUtils.instanceOf(message.obj, Exception.class)) {
            Exception exc = (Exception) ZeusTransformUtils.preCheckCast(message.obj, Exception.class, "com.byted.broadcast.lite");
            b bVar2 = this.a;
            if (bVar2 != null) {
                bVar2.a((com.bytedance.android.livesdk.kickout.b_.a) null, exc);
                return;
            }
            return;
        }
        com.bytedance.android.livesdk.kickout.b_.a aVar = (com.bytedance.android.livesdk.kickout.b_.a) ZeusTransformUtils.preCheckCast(message.obj, com.bytedance.android.livesdk.kickout.b_.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            b bVar3 = this.a;
            if (bVar3 != null) {
                bVar3.a(aVar, (Exception) null);
            }
            this.c = aVar.hasMore;
        }
    }

    public void a(boolean z, long j, String str, String str2) {
        Observable<d<Void>> unKickOut;
        if (z) {
            unKickOut = ((BannedApiV2) ZeusTransformUtils.preCheckCast(h.k().b().a(BannedApiV2.class), BannedApiV2.class, "com.byted.broadcast.lite")).kickOut(j, str, str2);
        } else {
            unKickOut = ((BannedApiV2) ZeusTransformUtils.preCheckCast(h.k().b().a(BannedApiV2.class), BannedApiV2.class, "com.byted.broadcast.lite")).unKickOut(j, str, str2);
        }
        final int i = z ? 1 : 2;
        unKickOut.compose(j.a()).subscribe(new Consumer<d<Void>>() { // from class: com.bytedance.android.livesdk.kickout.a_.1
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
            }

            public void a(d<Void> dVar) {
                if (a.this.b != null) {
                    a.this.b.sendMessage(a.this.b.obtainMessage(i));
                }
            }
        }, new Consumer<Throwable>() { // from class: com.bytedance.android.livesdk.kickout.a_.2
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public void a(Throwable th) {
                if (!ZeusTransformUtils.instanceOf(th, Exception.class) || a.this.b == null) {
                    return;
                }
                Message obtainMessage = a.this.b.obtainMessage(i);
                obtainMessage.obj = th;
                a.this.b.sendMessage(obtainMessage);
            }
        });
    }

    public void a(long j, String str, int i, int i2) {
        Observable<com.bytedance.android.live.network.response.b<Object, com.bytedance.android.livesdk.kickout.b_.a>> bannedTalkList;
        if (this.c) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a();
            }
            if (TextUtils.equals("activity_kick_out", str)) {
                bannedTalkList = ((BannedApiV2) ZeusTransformUtils.preCheckCast(h.k().b().a(BannedApiV2.class), BannedApiV2.class, "com.byted.broadcast.lite")).getKickedOutList(j, i2, i);
            } else {
                bannedTalkList = ((BannedApiV2) ZeusTransformUtils.preCheckCast(h.k().b().a(BannedApiV2.class), BannedApiV2.class, "com.byted.broadcast.lite")).getBannedTalkList(j, i2, i);
            }
            bannedTalkList.compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.kickout.-$$Lambda$a$cx8-2eCcJF7uyxzdJkqzrWO9jsw
                public final void accept(Object obj) {
                    a.this.a((com.bytedance.android.live.network.response.b) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.kickout.-$$Lambda$a$71urEeuk249DJ40fOzWc8Lr5hCY
                public final void accept(Object obj) {
                    a.this.a((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        WeakHandler weakHandler = this.b;
        if (weakHandler != null) {
            Message obtainMessage = weakHandler.obtainMessage(3);
            obtainMessage.obj = bVar.extra;
            this.b.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        WeakHandler weakHandler;
        if (!ZeusTransformUtils.instanceOf(th, Exception.class) || (weakHandler = this.b) == null) {
            return;
        }
        Message obtainMessage = weakHandler.obtainMessage(3);
        obtainMessage.obj = th;
        this.b.sendMessage(obtainMessage);
    }
}
