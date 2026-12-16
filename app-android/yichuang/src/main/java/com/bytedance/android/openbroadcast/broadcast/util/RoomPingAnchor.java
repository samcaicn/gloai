package com.bytedance.android.openbroadcast.broadcast.util;

import com.bytedance.android.openbroadcast.broadcast.BroadcastImpl;
import com.bytedance.android.openbroadcast.broadcast.util.AppBackgroundState;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;

/* compiled from: RoomPingAnchor.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\r\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/util/RoomPingAnchor;", "Lcom/bytedance/android/openbroadcast/broadcast/util/AppBackgroundState$AppBackgroundObserver;", "Ljava/lang/Runnable;", "()V", "isAppForeground", "", "openRoomId", "", "onAppBackground", "", "onAppForeground", "run", "start", "stop", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.a.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RoomPingAnchor implements AppBackgroundState.a, Runnable {
    private boolean a;
    private String b;

    @Override // com.bytedance.android.openbroadcast.broadcast.util.AppBackgroundState.a
    public void a() {
        this.a = true;
        run();
    }

    @Override // com.bytedance.android.openbroadcast.broadcast.util.AppBackgroundState.a
    public void b() {
        this.a = false;
        e.a(new a());
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a) {
            e.a(5000L, this);
            e.a(new b());
        }
    }

    public final void a(String str) {
        this.b = str;
        AppBackgroundState.a.a(this);
        a();
    }

    public final void c() {
        this.a = false;
        AppBackgroundState.a.b(this);
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$runInBackground$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BroadcastImpl.a.pauseBroadcast(RoomPingAnchor.this.b);
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$runInBackground$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.a.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BroadcastImpl.a.resumeBroadcast(RoomPingAnchor.this.b);
        }
    }
}
