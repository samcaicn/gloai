package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ao;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: NetSpeedMonitorWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003)*+B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u001f\u0010\u001f\u001a\u00020 2\u0010\u0010!\u001a\f\u0012\u0006\b\u0001\u0012\u00020#\u0018\u00010\"H\u0016¢\u0006\u0002\u0010$J\u001f\u0010%\u001a\u00020 2\u0010\u0010!\u001a\f\u0012\u0006\b\u0001\u0012\u00020#\u0018\u00010\"H\u0016¢\u0006\u0002\u0010$J\u000e\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u001eJ\b\u0010(\u001a\u00020 H\u0016R\u001f\u0010\u0003\u001a\u00060\u0004R\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "logger", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$Logger;", "getLogger", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$Logger;", "logger$delegate", "Lkotlin/Lazy;", "networkBroadcastReceiver", "Lcom/bytedance/android/livesdk/utils/LiveNetworkBroadcastReceiver;", "networkStatusListener", "Lcom/bytedance/android/livesdk/utils/LiveNetworkBroadcastReceiver$OnNetworkChangeListener;", "noNet", "", "reminder", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$BadReminder;", "getReminder", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$BadReminder;", "reminder$delegate", "status", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$Status;", "getStatus", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$Status;", "status$delegate", "statusIconIV", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedImageView;", "statusTipTV", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedTextView;", "getLayoutId", "", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onNetworkStatus", "statusValue", "onUnload", "BadReminder", "Logger", "Status", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NetSpeedMonitorWidget extends LiveRecyclableWidget {
    private NetSpeedImageView a;
    private NetSpeedTextView b;
    private boolean f;
    private final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(g.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(f.a, Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
    private final ao g = new ao();
    private final ao.a h = (ao.a) ZeusTransformUtils.preCheckCast(new e(), ao.a.class, "com.byted.broadcast.lite");

    /* compiled from: NetSpeedMonitorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$Status;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function0<c> {
        public static final g a = new g();

        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            return new c();
        }
    }

    /* compiled from: NetSpeedMonitorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$BadReminder;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<a> {
        public static final f a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: NetSpeedMonitorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00060\u0001R\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$Logger;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<b> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            return new b();
        }
    }

    /* compiled from: NetSpeedMonitorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/ss/android/common/util/NetworkUtils$NetworkType;", "kotlin.jvm.PlatformType", "onNetworkTypeChange"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements ao.a {
        e() {
        }

        public final void onNetworkTypeChange(NetworkUtils.NetworkType networkType) {
            NetSpeedMonitorWidget.this.f = networkType == NetworkUtils.NetworkType.NONE;
        }
    }

    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.icon_status_iv, "id", "icon_status_iv"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.icon_status_iv)");
        this.a = (NetSpeedImageView) ZeusTransformUtils.preCheckCast(findViewById, NetSpeedImageView.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.tip_status_tv, "id", "tip_status_tv"));
        kotlin.jvm.internal.l.b(findViewById2, "findViewById(R.id.tip_status_tv)");
        this.b = (NetSpeedTextView) ZeusTransformUtils.preCheckCast(findViewById2, NetSpeedTextView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        ao aoVar = this.g;
        aoVar.a(this.context);
        aoVar.a(this.h);
    }

    public void a_() {
        ao aoVar = this.g;
        aoVar.b(this.h);
        aoVar.a();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_internet_speed_monitor, "layout", "ttlive_widget_internet_speed_monitor");
    }

    /* compiled from: NetSpeedMonitorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$Logger;", "", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget;)V", "netSpeedString", "", "getNetSpeedString", "()Ljava/lang/String;", "setNetSpeedString", "(Ljava/lang/String;)V", "isConnecting", "refreshLog", "", "remindShowLog", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class b {
        public b() {
        }
    }

    /* compiled from: NetSpeedMonitorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$Status;", "", "()V", "status", "", "refresh", "", "statusValue", "toString", "", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c {
        public static final a a = new a(null);
        private int b = 1;

        /* compiled from: NetSpeedMonitorWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$Status$Companion;", "", "()V", "STATUS_BAD", "", "STATUS_BAD_STRING", "", "STATUS_GOOD", "STATUS_GOOD_STRING", "STATUS_STUCK", "STATUS_STUCK_STRING", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }

        public String toString() {
            int i = this.b;
            return i != 1 ? i != 2 ? "stuck" : "bad" : "good";
        }
    }

    /* compiled from: NetSpeedMonitorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$BadReminder;", "", "()V", "lastRemindTime", "", "lastStuckTime", "count", "", "status", "", "closure", "Lkotlin/Function0;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public static final C0079a a = new C0079a(null);

        /* compiled from: NetSpeedMonitorWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/NetSpeedMonitorWidget$BadReminder$Companion;", "", "()V", "STUCK_THRESHOLD", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.NetSpeedMonitorWidget$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0079a {
            private C0079a() {
            }

            public /* synthetic */ C0079a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }
    }
}
