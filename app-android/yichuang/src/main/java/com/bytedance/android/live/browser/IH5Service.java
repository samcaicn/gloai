package com.bytedance.android.live.browser;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.c.fragment.AnnieFragment;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import com.bytedance.android.live.browser.webview.IWebViewRecord;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.ies.web.jsbridge2.e;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;

/* compiled from: IH5Service.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H&J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\b\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u001cH&J2\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"0!2\u0006\u0010%\u001a\u00020&H&J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006)"}, d2 = {"Lcom/bytedance/android/live/browser/IH5Service;", "", "appendCommonParams", "", "url", "createBrowserFragment", "Lcom/bytedance/android/livesdkapi/base/ILiveBrowserFragment;", "bundle", "Landroid/os/Bundle;", "createFullScreenWebPageBuilder", "Lcom/bytedance/android/live/browser/webview/IFullScreenWebPageBuilder;", "context", "Landroid/content/Context;", "createFullScreenWebViewDialog", "Lcom/bytedance/android/live/core/widget/BaseDialogFragment;", "fromLabel", "createProxyAnnieFragment", "Lcom/bytedance/android/annie/container/fragment/AnnieFragment;", "createSimpleBrowserFragment", "createWebViewRecord", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "activity", "Landroid/app/Activity;", "pageFinishedListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "pageErrorListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "dismissAllWebDialogs", "", "initWebViewMonitor", "provideCalendarMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "permissionResponse", "Lio/reactivex/subjects/PublishSubject;", "Landroid/util/Pair;", "", "", "fragment", "Landroidx/fragment/app/Fragment;", "showWebViewDownloadConfirm", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IH5Service {
    IWebViewRecord a(Activity activity, IBrowserService.d dVar, IBrowserService.c cVar);

    com.bytedance.android.live.core.widget.a a(Context context, String str, String str2);

    ILiveBrowserFragment a(Bundle bundle);

    e.b a(Context context, PublishSubject<Pair<Integer, int[]>> publishSubject, Fragment fragment);

    String a(String str);

    IFullScreenWebPageBuilder b(Context context, String str);

    ILiveBrowserFragment b(Bundle bundle);

    void b();

    boolean b(String str);

    void c();

    AnnieFragment d();
}
