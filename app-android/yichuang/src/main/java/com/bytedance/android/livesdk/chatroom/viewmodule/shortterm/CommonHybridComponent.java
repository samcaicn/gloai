package com.bytedance.android.livesdk.chatroom.viewmodule.shortterm;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.browser.LynxCallback;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.core.utils.ax;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.viewmodule.hybird.ActivityHybridLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent;
import com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.sti.framework.IShortTouchLifeCycle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CommonHybridComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u000eH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonHybridComponent;", "Lcom/bytedance/android/livesdkapi/sti/framework/IShortTouchLifeCycle;", "context", "Landroid/content/Context;", "typeId", "", "(Landroid/content/Context;I)V", "getContext", "()Landroid/content/Context;", "hybridComponent", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/hybird/IActivityHybridComponent;", "getTypeId", "()I", "checkDisableLoadTaro", "", IHostAction.BUNDLE_URL, "", "loadHybridComponent", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconEntryView;", "containerType", "callback", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$HybridComponentCallback;", "onPause", "", "onResume", "sendVisibleJsEvent", "isVisible", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommonHybridComponent implements IShortTouchLifeCycle {
    private IActivityHybridComponent a;
    private final Context b;
    private final int c;

    public CommonHybridComponent(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.c = i;
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getB() {
        return this.b;
    }

    public final CommonIconEntryView a(int i, String str, CommonIconModel.b bVar) {
        CommonIconModel.b bVar2 = (CommonIconModel.b) ZeusTransformUtils.wrapperContextForParams(bVar, CommonIconModel.b.class, "com.byted.broadcast.lite");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(bVar2, "callback");
        CommonIconEntryView commonIconEntryView = new CommonIconEntryView(this.b, null, 0, 6, null);
        if (i == 1) {
            IActivityHybridComponent a2 = ActivityHybridLoader.a();
            if (a2 != null) {
                Context context = this.b;
                if (context != null) {
                    a2.a((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), -1, str, !a(str), x.a, (w) ZeusTransformUtils.preCheckCast(new a(this, bVar2), w.class, "com.byted.broadcast.lite"));
                } else {
                    throw new u("null cannot be cast to non-null type android.app.Activity");
                }
            }
            if (a2 != null) {
                bVar2.a(a2);
                return commonIconEntryView;
            }
        }
        return null;
    }

    /* compiled from: CommonHybridComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonHybridComponent$loadHybridComponent$1", "Lcom/bytedance/android/live/browser/LynxCallback;", "onFallback", "", "onRuntimeReady", "lynxView", "Landroid/view/View;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends w {
        final /* synthetic */ CommonHybridComponent a;
        final /* synthetic */ CommonIconModel.b b;

        a(CommonHybridComponent commonHybridComponent, CommonIconModel.b bVar) {
            CommonIconModel.b bVar2 = (CommonIconModel.b) ZeusTransformUtils.wrapperContextForParams(bVar, CommonIconModel.b.class, "com.byted.broadcast.lite");
            this.a = commonHybridComponent;
            this.b = bVar2;
        }

        public void a() {
            this.b.b();
        }

        public void c(View view) {
            l.d(view, "lynxView");
            this.b.a();
            this.a.a(true);
        }
    }

    private final boolean a(String str) {
        try {
            return ax.a(Uri.parse(str), "load_taro", 1) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z);
            IActivityHybridComponent iActivityHybridComponent = this.a;
            if (iActivityHybridComponent != null) {
                iActivityHybridComponent.a("H5_visibilityChange", (String) jSONObject);
            }
        } catch (JSONException e) {
            com.bytedance.android.live.core.b_.a.b("CommonHybridComponent", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public void onResume() {
        IShortTouchLifeCycle.DefaultImpls.onResume(this);
        com.bytedance.android.live.core.b_.a.b("CommonHybridComponent", "on resume");
        a(true);
    }

    public void onPause() {
        IShortTouchLifeCycle.DefaultImpls.onPause(this);
        com.bytedance.android.live.core.b_.a.b("CommonHybridComponent", "on pause");
        a(false);
    }
}
