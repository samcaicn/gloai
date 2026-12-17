package com.bytedance.android.livesdk.chatroom.viewmodule.hybird;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.LynxCallback;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.debug.BannerDebugUtil;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ActivityAnnieHybrid.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J4\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0016J:\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#H\u0016J0\u0010 \u001a\u00020\u0006\"\u0004\b\u0000\u0010$\"\u0004\b\u0001\u0010%2\u0006\u0010!\u001a\u00020\n2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H$\u0012\u0004\u0012\u0002H%0'H\u0016J\b\u0010(\u001a\u00020\u0006H\u0016J(\u0010)\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+H\u0016J'\u0010-\u001a\u00020\u0006\"\b\b\u0000\u0010.*\u00020,2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u0002H.H\u0016¢\u0006\u0002\u00101R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/ActivityAnnieHybrid;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;", "()V", "mHybridCar", "Lcom/bytedance/android/annie/api/card/HybridCard;", "createH5Hybrid", "", "activity", "Landroid/app/Activity;", IHostAction.BUNDLE_URL, "", "pageFinishedListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "pageErrorListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "sourceSpm", "createLynxHybrid", "presetWidth", "", "loadTaro", "", "threadStrategy", "Lcom/bytedance/android/live/browser/LynxThreadStrategy;", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "getCurrentWrapView", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "hybridView", "isCreateSuccess", "loadUrl", "registerMethod", "name", "provider", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "render", "m", "", "", "sendJsEvent", "T", "event", "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ActivityAnnieHybrid implements IActivityHybridComponent {
    private com.bytedance.android.annie.a.b.a a;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent
    public void a(Activity activity, String str, IBrowserService.d dVar, IBrowserService.c cVar, String str2) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IBrowserService.d dVar2 = (IBrowserService.d) ZeusTransformUtils.wrapperContextForParams(dVar, IBrowserService.d.class, "com.byted.broadcast.lite");
        IBrowserService.c cVar2 = (IBrowserService.c) ZeusTransformUtils.wrapperContextForParams(cVar, IBrowserService.c.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(str2, "sourceSpm");
        this.a = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).getHybridCard((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), com.bytedance.android.annie.a.a.b(str), (com.bytedance.android.annie.a.e.a) ZeusTransformUtils.preCheckCast(new a(cVar2, dVar2, str), com.bytedance.android.annie.a.e.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ActivityAnnieHybrid.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J&\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/hybird/ActivityAnnieHybrid$createH5Hybrid$1", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "onContainerError", "", "view", "Landroid/view/View;", "errorCode", "", "errorMessage", "", "onLoadFail", IHostAction.BUNDLE_URL, "reason", "onLoadSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends com.bytedance.android.annie.a.e.a {
        final /* synthetic */ IBrowserService.c a;
        final /* synthetic */ IBrowserService.d b;
        final /* synthetic */ String c;

        a(IBrowserService.c cVar, IBrowserService.d dVar, String str) {
            IBrowserService.c cVar2 = (IBrowserService.c) ZeusTransformUtils.wrapperContextForParams(cVar, IBrowserService.c.class, "com.byted.broadcast.lite");
            IBrowserService.d dVar2 = (IBrowserService.d) ZeusTransformUtils.wrapperContextForParams(dVar, IBrowserService.d.class, "com.byted.broadcast.lite");
            this.a = cVar2;
            this.b = dVar2;
            this.c = str;
        }

        public void a(View view, String str, String str2) {
            IBrowserService.c cVar;
            super.a(view, str, str2);
            if (view != null && (cVar = this.a) != null) {
                cVar.onReceiveError((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), str != null ? str : "", str2 != null ? str2 : "");
            }
            BannerDebugUtil bannerDebugUtil = BannerDebugUtil.a;
            StringBuilder sb = new StringBuilder();
            sb.append("url: ");
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append("\nreason: ");
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            bannerDebugUtil.b(false, sb.toString());
        }

        public void b(View view) {
            super.b(view);
            IBrowserService.d dVar = this.b;
            if (dVar != null) {
                if (view == null) {
                    throw new u("null cannot be cast to non-null type android.webkit.WebView");
                }
                dVar.onPageFinished((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), this.c);
            }
            BannerDebugUtil.a.b(true, "");
        }

        public void a(View view, int i, String str) {
            l.d(str, "errorMessage");
            super.a(view, i, str);
            BannerDebugUtil.a.a(false, str);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent
    public void a(Activity activity, int i, String str, boolean z, x xVar, w wVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(xVar, "threadStrategy");
        Uri a2 = com.bytedance.android.annie.a.a.a(str);
        a2.buildUpon().appendQueryParameter("lynx_thread", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        this.a = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).getHybridCard((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), a2, (com.bytedance.android.annie.a.e.a) ZeusTransformUtils.preCheckCast(new b(wVar, str), com.bytedance.android.annie.a.e.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ActivityAnnieHybrid.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/hybird/ActivityAnnieHybrid$createLynxHybrid$1", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "onContainerError", "", "view", "Landroid/view/View;", "errorCode", "", "errorMessage", "", "onFallback", "", "onLoadStart", "isOffline", "onLoadSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.bytedance.android.annie.a.e.a {
        final /* synthetic */ w a;
        final /* synthetic */ String b;

        b(w wVar, String str) {
            this.a = wVar;
            this.b = str;
        }

        public boolean b(int i, String str) {
            l.d(str, "errorMessage");
            w wVar = this.a;
            if (wVar != null) {
                wVar.a();
            }
            return super.b(i, str);
        }

        public void a(View view, boolean z) {
            w wVar;
            super.a(view, z);
            if (view == null || (wVar = this.a) == null) {
                return;
            }
            wVar.b(view, this.b);
        }

        public void a(View view, int i, String str) {
            w wVar;
            l.d(str, "errorMessage");
            super.a(view, i, str);
            if (view != null && (wVar = this.a) != null) {
                wVar.c(view, str);
            }
            BannerDebugUtil.a.a(false, str);
        }

        public void b(View view) {
            super.b(view);
            if (view != null) {
                w wVar = this.a;
                if (wVar != null) {
                    wVar.c(view);
                }
                w wVar2 = this.a;
                if (wVar2 != null) {
                    wVar2.b(view);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent
    public View a() {
        com.bytedance.android.annie.a.b.a aVar = this.a;
        if (aVar != null) {
            return aVar.getHybridView();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent
    public b.b b() {
        b.b b2;
        com.bytedance.android.annie.a.b.a aVar = this.a;
        return (aVar == null || (b2 = aVar.b()) == null) ? b.b.a : b2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent
    public View c() {
        return (View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent
    public void a(String str) {
        l.d(str, IHostAction.BUNDLE_URL);
        com.bytedance.android.annie.a.b.a aVar = this.a;
        if (aVar != null) {
            b.a.a(aVar, str, (Map) null, 2, (Object) null);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent
    public void a(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        l.d(str, "name");
        l.d(bVar2, "provider");
        com.bytedance.android.annie.a.b.a aVar = this.a;
        if (aVar != null) {
            aVar.a(str, bVar2);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent
    public <T> void a(String str, T t) {
        l.d(str, "event");
        l.d(t, "params");
        com.bytedance.android.annie.a.b.a aVar = this.a;
        if (aVar != null) {
            aVar.a(str, t);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent
    public void d() {
        com.bytedance.android.annie.a.b.a aVar = this.a;
        if (aVar != null) {
            aVar.b_();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent
    public void a(String str, Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, IHostAction.BUNDLE_URL);
        com.bytedance.android.annie.a.b.a aVar = this.a;
        if (aVar != null) {
            aVar.a(str, map2);
        }
    }
}
