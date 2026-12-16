package com.bytedance.android.live.liveinteract.multianchor.layout;

import android.content.Context;
import com.bytedance.android.live.liveinteract.multianchor.utils.h;
import com.bytedance.android.live.liveinteract.multianchor.utils.i;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WindowLayoutUpdater.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\n\u0010\u001c\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010\u001d\u001a\u0004\u0018\u00010\u0019J\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0015R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/layout/WindowLayoutUpdater;", "", "context", "Landroid/content/Context;", "isAnchor", "", "liveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;ZLcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "callback", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/WindowLayoutUpdaterCallback;", "getCallback", "()Lcom/bytedance/android/live/liveinteract/multianchor/layout/WindowLayoutUpdaterCallback;", "setCallback", "(Lcom/bytedance/android/live/liveinteract/multianchor/layout/WindowLayoutUpdaterCallback;)V", "getContext", "()Landroid/content/Context;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "()Z", "isPortrait", "Ljava/lang/Boolean;", "layout", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowLayout;", "getLiveMode", "()Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "createNewLayout", "getCurrentLayout", "updateConfig", "", "updateOrientation", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.e.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WindowLayoutUpdater {

    /* renamed from: a, reason: collision with root package name */
    private Boolean f5629a;

    /* renamed from: b, reason: collision with root package name */
    private IWindowLayout f5630b;

    /* renamed from: c, reason: collision with root package name */
    private WindowLayoutUpdaterCallback f5631c;
    private final Context d;
    private final boolean e;
    private final LiveMode f;
    private final a g;

    public WindowLayoutUpdater(Context context, boolean z, LiveMode liveMode, a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(liveMode, "liveMode");
        l.d(aVar, "dataCenter");
        this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.e = z;
        this.f = liveMode;
        this.g = aVar;
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getD() {
        return this.d;
    }

    public final void a(WindowLayoutUpdaterCallback windowLayoutUpdaterCallback) {
        this.f5631c = (WindowLayoutUpdaterCallback) ZeusTransformUtils.wrapperContextForParams(windowLayoutUpdaterCallback, WindowLayoutUpdaterCallback.class, "com.byted.broadcast.lite");
    }

    public final void a(boolean z) {
        if (l.a(Boolean.valueOf(z), this.f5629a)) {
            return;
        }
        this.f5629a = Boolean.valueOf(z);
        IWindowLayout c2 = c();
        this.f5630b = c2;
        WindowLayoutUpdaterCallback windowLayoutUpdaterCallback = this.f5631c;
        if (windowLayoutUpdaterCallback != null) {
            windowLayoutUpdaterCallback.a(c2);
        }
    }

    public final void a() {
        IWindowLayout c2 = c();
        this.f5630b = c2;
        WindowLayoutUpdaterCallback windowLayoutUpdaterCallback = this.f5631c;
        if (windowLayoutUpdaterCallback != null) {
            windowLayoutUpdaterCallback.a(c2);
        }
    }

    private final IWindowLayout c() {
        Boolean bool = this.f5629a;
        if (bool == null) {
            return null;
        }
        return InteractLayoutFactory.f5625a.a(new LayoutCreatorParam(this.e, bool.booleanValue(), h.a(this.f), i.a(), this.g));
    }

    /* renamed from: b, reason: from getter */
    public final IWindowLayout getF5630b() {
        return this.f5630b;
    }
}
