package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.c;
import com.bytedance.android.live.liveinteract.plantform.a.j;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.c.b;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

/* compiled from: InteractDialogPKInvitePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends c.a {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f5045a;

    /* renamed from: b, reason: collision with root package name */
    private a f5046b;

    public c(c.b bVar, a aVar) {
        super(bVar);
        this.f5046b = aVar;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.c.a
    public void a(final int i) {
        this.f5045a = ((y) ZeusTransformUtils.preCheckCast(b.a(0L, 1L, TimeUnit.SECONDS).take(i + 1).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$c$LWS21qh7bhvQfuBVqzWGFEGZfFU
            public final Object apply(Object obj) {
                Long a2;
                a2 = c.a(i, (Long) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$c$oG7yyYFRpTURkBt3ZtPOsqWEL98
            public final void accept(Object obj) {
                c.this.a((Long) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$tWRYP2xEoU01SjWrHIO6bjJBeXE
            public final void accept(Object obj) {
                c.this.logThrowable((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long a(int i, Long l) throws Exception {
        return Long.valueOf(i - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        ((c.b) ZeusTransformUtils.preCheckCast(this.mView, c.b.class, "com.byted.broadcast.lite")).a(l.intValue());
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.c.a
    public void a() {
        Disposable disposable = this.f5045a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.c.a
    public void a(int i, long j, long j2, User user) {
        if (user == null) {
            return;
        }
        if (j.e.a() != null && j.e.a().h() != null) {
            j.e.a().h().a(j, j2, i, user.getId());
        }
        ((c.b) ZeusTransformUtils.preCheckCast(this.mView, c.b.class, "com.byted.broadcast.lite")).a();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.c.a
    public void a(long j, long j2, String str, long j3, String str2, String str3) {
        i iVar = new i();
        if (this.mDataHolder.j > 0) {
            iVar.d(str).a(com.bytedance.android.live.linkpk.c.h().g);
        }
        h.a().a("match_cancel_click", new Object[]{iVar, com.bytedance.android.live.linkpk.c.h().l(), Room.class});
        if (j.e.a() == null || j.e.a().h() == null) {
            return;
        }
        j.e.a().h().a(j, j3, str, str2, 0, str3);
    }
}
