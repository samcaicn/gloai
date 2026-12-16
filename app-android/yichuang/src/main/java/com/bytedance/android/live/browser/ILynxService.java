package com.bytedance.android.live.browser;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.container.ILiveHybridContainer;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ILynxService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J*\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&JG\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0002\u0010\u001aJ?\u0010\u000f\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u001dJG\u0010\u001e\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0002\u0010!J\"\u0010\"\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H&J$\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010)\u001a\u00020*2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&J\u001a\u0010+\u001a\n\u0012\u0004\u0012\u0002H-\u0018\u00010,\"\b\b\u0000\u0010-*\u00020.H&J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u000201002\u0006\u00102\u001a\u000203H&J\b\u00104\u001a\u00020\u0007H&J\b\u00105\u001a\u00020\u000eH&J*\u00106\u001a\u0004\u0018\u00010\u00012\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001082\b\u00109\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010:\u001a\u00020\u00072\b\u0010;\u001a\u0004\u0018\u00010\u0003H&J2\u0010<\u001a\u00020\u00072\u0006\u00102\u001a\u0002032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u00142\b\u0010?\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u000eH&J\u0010\u0010B\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\"\u0010C\u001a\u00020\u00072\u0006\u00102\u001a\u0002032\u0006\u00107\u001a\u00020\u00012\b\b\u0002\u0010D\u001a\u00020\u000eH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006E"}, d2 = {"Lcom/bytedance/android/live/browser/ILynxService;", "", "lynxVersion", "", "getLynxVersion", "()Ljava/lang/String;", "addHybridDebugTool", "", "context", "Landroid/content/Context;", "viewGroup", "Landroid/view/ViewGroup;", "url", "isLynx", "", "create", "Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "activity", "Landroid/app/Activity;", "presetWidth", "", "threadStrategy", "Lcom/bytedance/android/live/browser/LynxThreadStrategy;", "oriScheme", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "(Landroid/app/Activity;Ljava/lang/Integer;Ljava/lang/String;Lcom/bytedance/android/live/browser/LynxThreadStrategy;Ljava/lang/String;Lcom/bytedance/android/live/browser/LynxCallback;)Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "Lcom/bytedance/android/live/lynx/api/IOpenLynxComponent;", "resPrefix", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/bytedance/android/live/browser/LynxThreadStrategy;Lcom/bytedance/android/live/browser/LynxCallback;Ljava/lang/String;)Lcom/bytedance/android/live/lynx/api/IOpenLynxComponent;", "createAndLoad", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "(Lcom/bytedance/android/live/container/ILiveHybridContainer;Ljava/lang/String;Ljava/lang/Integer;Lcom/bytedance/android/live/browser/LynxThreadStrategy;Ljava/lang/String;Lcom/bytedance/android/live/browser/LynxCallback;)Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "createHybrideCard", "uri", "Landroid/net/Uri;", "commonLifecycle", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "createLynxFragment", "Landroidx/fragment/app/Fragment;", "bundle", "Landroid/os/Bundle;", "createTestWidgetClass", "Ljava/lang/Class;", "T", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "getJsbMonitors", "", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "lynxView", "Landroid/view/View;", "initLynxConfig", "isEnableDevtoolDebug", "map2TemplateData", "data", "", "markStateName", "prepareRemoteDebug", "result", "reportLynxFetchJsbError", "method", "statusCode", "errorMessage", "setEnableDevtoolDebug", "enableDevtool", "tryInitEnvIfNeeded", "updateData", "markReadonly", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.r, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILynxService {
    Fragment a(Context context, Bundle bundle, LynxCallback lynxCallback);

    com.bytedance.android.live.lynx.a.a a(Activity activity, Integer num, String str, LynxThreadStrategy lynxThreadStrategy, String str2, LynxCallback lynxCallback);

    com.bytedance.android.live.lynx.a.a a(ILiveHybridContainer iLiveHybridContainer, String str, Integer num, LynxThreadStrategy lynxThreadStrategy, String str2, LynxCallback lynxCallback);

    com.bytedance.android.live.lynx.a.b a(Context context, Integer num, LynxThreadStrategy lynxThreadStrategy, LynxCallback lynxCallback, String str);

    Object a(Map<String, ? extends Object> map, String str);

    String a();

    void a(Context context);

    void a(Context context, ViewGroup viewGroup, String str, boolean z);

    void a(View view, Object obj, boolean z);

    void a(View view, String str, String str2, int i, String str3);

    void a(String str);

    void a(boolean z);

    <T extends LiveRecyclableWidget> Class<T> b();

    boolean c();

    void d();

    /* compiled from: ILynxService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.r$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public static /* synthetic */ void a(ILynxService iLynxService, View view, Object obj, boolean z, int i, Object obj2) {
            ILynxService iLynxService2 = (ILynxService) ZeusTransformUtils.wrapperContextForParams(iLynxService, ILynxService.class, "com.byted.broadcast.lite");
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateData");
            }
            if ((i & 4) != 0) {
                z = true;
            }
            iLynxService2.a(view, obj, z);
        }
    }
}
