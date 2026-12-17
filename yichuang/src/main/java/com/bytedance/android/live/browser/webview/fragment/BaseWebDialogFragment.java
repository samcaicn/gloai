package com.bytedance.android.live.browser.webview.fragment;

import android.view.View;
import com.bytedance.android.live.browser.LynxCallback;
import com.bytedance.android.live.browser.n;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: IWebDialogBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0005H&¢\u0006\u0002\u0010\tJ\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u001c\u0010\r\u001a\u00020\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000fH&J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0016\u0010\u0014\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H&¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/BaseWebDialogFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "sendJsEvent", "", "T", "name", "", "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "setCustomWebViewMonitor", "customMonitor", "Lcom/bytedance/android/live/browser/ICustomWebViewMonitor;", "setJsBridgeCallback", "callback", "Lkotlin/Function1;", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "setLynxCallback", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "setOnDestroyCallback", "onDestroy", "Lkotlin/Function0;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseWebDialogFragment extends h {

    /* renamed from: a, reason: collision with root package name */
    private HashMap f3165a;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.f3165a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i) {
        if (this.f3165a == null) {
            this.f3165a = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f3165a.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f3165a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public abstract void a(n nVar);

    public abstract void a(LynxCallback lynxCallback);

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
