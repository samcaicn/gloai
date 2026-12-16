package com.bytedance.android.live.textmessage.g;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.textmessage.api.ITextMessageView;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

/* compiled from: RoomMessageShowManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private boolean a;
    private Disposable b;
    private final boolean c;
    private ITextMessageView d;
    private Room e;

    public a(ITextMessageView iTextMessageView, boolean z, Room room) {
        ITextMessageView iTextMessageView2 = (ITextMessageView) ZeusTransformUtils.wrapperContextForParams(iTextMessageView, ITextMessageView.class, "com.byted.broadcast.lite");
        this.a = true;
        this.d = iTextMessageView2;
        this.c = z;
        this.e = room;
    }

    public void a(i iVar) {
        if (c() || !ZeusTransformUtils.instanceOf(iVar, dy.class) || !this.a || e()) {
            return;
        }
        this.a = false;
        d();
        ITextMessageView iTextMessageView = this.d;
        if (iTextMessageView != null) {
            iTextMessageView.c();
        }
        this.b = Observable.timer(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.textmessage.g.-$$Lambda$a$VPrVVJVH0ogXu2aLGeNy2HemFA0
            public final void accept(Object obj) {
                a.this.a((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        ITextMessageView iTextMessageView = this.d;
        if (iTextMessageView != null) {
            iTextMessageView.d();
        }
    }

    private boolean c() {
        Room room = this.e;
        if (room == null) {
            return false;
        }
        return room.isMediaRoom();
    }

    private void d() {
        com.bytedance.ies.e.a a;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null || (a = com.bytedance.ies.e.a.a(context)) == null) {
            return;
        }
        a.b(this.c ? "live.pref.ROOM_MESSAGE_SHOW_TIME_ANCHOR" : "live.pref.ROOM_MESSAGE_SHOW_TIME_AUDIENCE", Long.valueOf(SystemClock.elapsedRealtime()));
    }

    private boolean e() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        com.bytedance.ies.e.a a = context != null ? com.bytedance.ies.e.a.a(context) : null;
        long j = -1;
        if (a != null) {
            j = a.a(this.c ? "live.pref.ROOM_MESSAGE_SHOW_TIME_ANCHOR" : "live.pref.ROOM_MESSAGE_SHOW_TIME_AUDIENCE", -1L);
        }
        return j >= 0 && SystemClock.elapsedRealtime() - j < 86400000;
    }

    public ITextMessageView a() {
        return this.d;
    }

    public void b() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
            this.b = null;
        }
        this.d = null;
        this.e = null;
    }
}
