package com.bytedance.android.livesdk.feed.preview.roomdetector;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdkapi.ping.PingResult;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* compiled from: LivePingController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements WeakHandler.IHandler {
    private final Handler a;
    private final long b;
    private final long c;
    private final String d;
    private final boolean e;
    private final a f;
    private boolean g;
    private Gson h;
    private long i;

    /* compiled from: LivePingController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(int i);

        void a(long j, long j2);

        boolean c();

        void d();

        void e();
    }

    public b(long j, long j2, String str, boolean z, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.a = new WeakHandler(this);
        this.g = false;
        this.i = ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.AUDIENCE_PING_INTERVAL.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.b = j;
        this.c = j2;
        this.d = str;
        this.e = z;
        this.f = aVar2;
        this.h = GsonHelper.get();
    }

    public void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        c();
    }

    public void b() {
        if (this.g) {
            this.g = false;
            this.a.removeCallbacksAndMessages(null);
        }
    }

    public void handleMsg(Message message) {
        if (this.g) {
            int i = message.what;
            if (i == 7) {
                a(message.obj);
            } else {
                if (i != 8) {
                    return;
                }
                c();
            }
        }
    }

    private void c() {
        if (!this.g || !this.f.c()) {
            b();
            return;
        }
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).sendPlayingPing(this.b, 1).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.preview.roomdetector.-$$Lambda$b$X1gYncUMfE4Ts7oYYMAHXBOS2Ro
            public final void accept(Object obj) {
                b.this.a((d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.preview.roomdetector.-$$Lambda$b$whq-G0KlV5D0LcB1YUCzcOt9G-o
            public final void accept(Object obj) {
                b.this.a((Throwable) obj);
            }
        });
        long j = this.i;
        if (j <= 0 || j < ((Integer) ZeusTransformUtils.preCheckCast(LiveFeedSettings.AUDIENCE_PING_INTERVAL.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
            return;
        }
        this.a.sendMessageDelayed(this.a.obtainMessage(8), this.i * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar) throws Exception {
        Handler handler = this.a;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(7);
            obtainMessage.obj = dVar.data;
            this.a.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        Handler handler = this.a;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(7);
            obtainMessage.obj = th;
            this.a.sendMessage(obtainMessage);
        }
    }

    private void a(Object obj) {
        if (this.g) {
            if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.live.base.c.b.class)) {
                int b = ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b();
                Logger.d("LivePingController", "ping replay api exception, error code: " + b);
                if (30001 == b || 30003 == b || 30004 == b) {
                    this.f.a(b);
                    return;
                } else {
                    if (50002 == b) {
                        this.f.e();
                        return;
                    }
                    return;
                }
            }
            if (ZeusTransformUtils.instanceOf(obj, PingResult.class)) {
                long currentTimeMillis = System.currentTimeMillis();
                com.bytedance.android.live.core.b.a.a(4, "pingresult", this.h.toJson(obj));
                com.bytedance.android.live.core.b.a.c("pingresultCostTime", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
                PingResult pingResult = (PingResult) ZeusTransformUtils.preCheckCast(obj, PingResult.class, "com.byted.broadcast.lite");
                this.i = pingResult.getNextPingInterval();
                if (4 == pingResult.getRoomStatus() && pingResult.getRoomId() == this.b) {
                    this.f.d();
                } else if (pingResult.getMosaicStatus() != 0) {
                    this.f.a(pingResult.getRoomId(), pingResult.getMosaicStatus());
                }
            }
        }
    }
}
