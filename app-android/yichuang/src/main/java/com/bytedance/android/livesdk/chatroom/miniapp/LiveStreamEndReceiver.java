package com.bytedance.android.livesdk.chatroom.miniapp;

import android.content.Context;
import android.content.Intent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveStreamEndReceiver.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/miniapp/LiveStreamEndReceiver;", "Landroid/content/BroadcastReceiver;", "liveWindow", "Lcom/bytedance/android/livesdk/chatroom/miniapp/AppBrandLiveWindow;", "(Lcom/bytedance/android/livesdk/chatroom/miniapp/AppBrandLiveWindow;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.miniapp.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveStreamEndReceiver extends PluginBroadcastReceiver {
    public static final a a = new a(null);
    private final com.bytedance.android.livesdk.chatroom.miniapp.a b;

    public LiveStreamEndReceiver(com.bytedance.android.livesdk.chatroom.miniapp.a aVar) {
        l.d(aVar, "liveWindow");
        this.b = aVar;
    }

    public void onReceive(Context context, Intent intent) {
        this.b.d();
        this.b.showEndView();
    }

    /* compiled from: LiveStreamEndReceiver.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/miniapp/LiveStreamEndReceiver$Companion;", "", "()V", "ACTION_NAME", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.miniapp.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
