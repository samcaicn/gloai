package com.bytedance.android.livesdk.chatroom.viewmodule.hybird;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.LynxCallback;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: IActivityHybridComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0007H&J@\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\b\u0010\u0018\u001a\u00020\u0019H&J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0017H&J\b\u0010\u001b\u001a\u00020\u0011H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020 H&J0\u0010\u001d\u001a\u00020\u0003\"\u0004\b\u0000\u0010!\"\u0004\b\u0001\u0010\"2\u0006\u0010\u001e\u001a\u00020\u00072\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H!\u0012\u0004\u0012\u0002H\"0$H&J\b\u0010%\u001a\u00020\u0003H&J(\u0010&\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010(H\u0016J'\u0010)\u001a\u00020\u0003\"\b\b\u0000\u0010**\u00020\u00012\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u0002H*H&¢\u0006\u0002\u0010-¨\u0006."}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;", "", "createH5Hybrid", "", "activity", "Landroid/app/Activity;", IHostAction.BUNDLE_URL, "", "pageFinishedListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "pageErrorListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "sourceSpm", "createLynxHybrid", "presetWidth", "", "loadTaro", "", "threadStrategy", "Lcom/bytedance/android/live/browser/LynxThreadStrategy;", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "getCurrentWrapView", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "hybridView", "isCreateSuccess", "loadUrl", "registerMethod", "name", "provider", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "render", "m", "", "sendJsEvent", "T", "event", "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IActivityHybridComponent {
    View a();

    void a(Activity activity, int i, String str, boolean z, x xVar, w wVar);

    void a(Activity activity, String str, IBrowserService.d dVar, IBrowserService.c cVar, String str2);

    void a(String str);

    void a(String str, e.b bVar);

    <T> void a(String str, T t);

    void a(String str, Map<String, ? extends Object> map);

    b.b b();

    View c();

    void d();

    /* compiled from: IActivityHybridComponent.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public static /* synthetic */ void a(IActivityHybridComponent iActivityHybridComponent, Activity activity, String str, IBrowserService.d dVar, IBrowserService.c cVar, String str2, int i, Object obj) {
            IActivityHybridComponent iActivityHybridComponent2 = (IActivityHybridComponent) ZeusTransformUtils.wrapperContextForParams(iActivityHybridComponent, IActivityHybridComponent.class, "com.byted.broadcast.lite");
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            IBrowserService.d dVar2 = (IBrowserService.d) ZeusTransformUtils.wrapperContextForParams(dVar, IBrowserService.d.class, "com.byted.broadcast.lite");
            IBrowserService.c cVar2 = (IBrowserService.c) ZeusTransformUtils.wrapperContextForParams(cVar, IBrowserService.c.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createH5Hybrid");
            }
            if ((i & 8) != 0) {
                cVar2 = (IBrowserService.c) ZeusTransformUtils.preCheckCast((Object) null, IBrowserService.c.class, "com.byted.broadcast.lite");
            }
            IBrowserService.c cVar3 = cVar2;
            if ((i & 16) != 0) {
                str2 = "";
            }
            iActivityHybridComponent2.a(activity2, str, dVar2, cVar3, str2);
        }
    }
}
