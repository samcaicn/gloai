package com.bytedance.android.livesdk.chatroom.viewmodule;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: EmptyGiftWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\bJ\b\u0010\n\u001a\u00020\u0004H\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/EmptyGiftWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "EmptyGiftJsBridgeMethodFactory", "EmptyGiftMethod", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EmptyGiftWidget extends LiveRecyclableWidget {
    public void a(Object[] objArr) {
    }

    public void a_() {
    }

    public void b(Object[] objArr) {
        ((y) ZeusTransformUtils.preCheckCast(((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).registerExternalMethodFactory((com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory) ZeusTransformUtils.preCheckCast(a.a, com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a();
    }

    /* compiled from: EmptyGiftWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J$\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n0\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/EmptyGiftWidget$EmptyGiftJsBridgeMethodFactory;", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "()V", "provideStatefulMethods", "", "", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "manager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "provideStatelessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory {
        public static final a a = new a();

        /* compiled from: EmptyGiftWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/EmptyGiftWidget$EmptyGiftMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.EmptyGiftWidget$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class C0077a implements e.b {
            public static final C0077a a = new C0077a();

            C0077a() {
            }

            public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
                return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
            }

            public final b a() {
                return new b();
            }
        }

        /* compiled from: EmptyGiftWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/EmptyGiftWidget$EmptyGiftMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b implements e.b {
            public static final b a = new b();

            b() {
            }

            public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
                return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
            }

            public final b a() {
                return new b();
            }
        }

        private a() {
        }

        public Map<String, e.b> c(com.bytedance.android.live.browser.jsbridge.IJsBridgeManager dVar) {
            kotlin.jvm.internal.l.d((com.bytedance.android.live.browser.jsbridge.IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.browser.jsbridge.IJsBridgeManager.class, "com.byted.broadcast.lite"), "manager");
            return ak.a(new kotlin.n[]{t.a("sendProps", C0077a.a), t.a("sendGift", b.a)});
        }

        public Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> b(com.bytedance.android.live.browser.jsbridge.IJsBridgeManager dVar) {
            kotlin.jvm.internal.l.d((com.bytedance.android.live.browser.jsbridge.IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.browser.jsbridge.IJsBridgeManager.class, "com.byted.broadcast.lite"), "manager");
            return ak.a();
        }
    }

    /* compiled from: EmptyGiftWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0094\u0002J\b\u0010\t\u001a\u00020\u0005H\u0014¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/EmptyGiftWidget$EmptyGiftMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "", "()V", "invoke", "", "p0", "p1", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.bytedance.ies.web.jsbridge2.e<Object, Object> {
        public void onTerminate() {
        }

        public void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
            kotlin.jvm.internal.l.d(obj, "p0");
            kotlin.jvm.internal.l.d(gVar, "p1");
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_gift_not_support, "string", "ttlive_gift_not_support"));
        }
    }
}
