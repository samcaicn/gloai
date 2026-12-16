package com.bytedance.android.live.browser.webview;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.bytedance.android.live.core.monitor.LiveHybridMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;

/* compiled from: FullScreenWebPageBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010!\u001a\u00020\"H\u0016J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010%\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010&\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010'\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010(\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u001a\u0010)\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010*\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u0017H\u0016J\u0010\u0010-\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\bH\u0016J\u0010\u0010.\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\bH\u0016J\u0010\u0010/\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\bH\u0016J\u0012\u00100\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u00101\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u00102\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\bH\u0016J\u0012\u00103\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u00020\bH\u0016J\u0010\u00106\u001a\u00020\u00012\u0006\u00107\u001a\u00020\bH\u0016J\b\u00108\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/bytedance/android/live/browser/webview/FullScreenWebPageBuilder;", "Lcom/bytedance/android/live/browser/webview/IFullScreenWebPageBuilder;", "context", "Landroid/content/Context;", "url", "", "(Landroid/content/Context;Ljava/lang/String;)V", "enableShare", "", "hideNavBar", "hidePoster", "hideStatusBar", "isOutUrl", "mUseAnnie", "oriScheme", "<set-?>", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "prefetchProcessor", "getPrefetchProcessor", "()Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "setPrefetchProcessor", "(Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;)V", "requestCode", "", "rotate", "scene", "showBack", "showProgress", "statusBarBgColor", "statusBarTextColor", "supportExchangeTheme", "title", "transparentStatusBar", "jump", "", "params", "Lcom/bytedance/android/live/schema/vo/WebHybridParamVo;", "setEnableShare", "setHideNavBar", "setHidePoster", "setHideStatusBar", "setIsOutUrlAndScene", "setOriginalScheme", "setRequestCode", "code", "setRotate", "setShowBack", "setShowProgress", "setStatusBarBgColor", "setStatusBarTextColor", "setSupportExchangeTheme", "setTitle", "setTransparentStatusBar", "isTransparent", "setUseAnnie", "useAnnie", "shouldIntercept", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FullScreenWebPageBuilder implements IFullScreenWebPageBuilder {

    /* renamed from: a, reason: collision with root package name */
    public IPrefetchProcessor f3148a;

    /* renamed from: b, reason: collision with root package name */
    private String f3149b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3150c;
    private boolean d;
    private boolean e;
    private String f;
    private String g;
    private boolean h;
    private boolean i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private String p;
    private String q;
    private final Context r;
    private final String s;

    public FullScreenWebPageBuilder(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "url");
        this.r = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.s = str;
        BrowserServiceImpl.INSTANCE.a().c().a(this);
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public /* synthetic */ IFullScreenWebPageBuilder b(String str) {
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(a(str), IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public /* synthetic */ IFullScreenWebPageBuilder b(boolean z) {
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(a(z), IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public /* synthetic */ IFullScreenWebPageBuilder d(String str) {
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(c(str), IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public /* synthetic */ IFullScreenWebPageBuilder d(boolean z) {
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(c(z), IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public /* synthetic */ IFullScreenWebPageBuilder f(String str) {
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(e(str), IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Inject
    public final void a(IPrefetchProcessor iPrefetchProcessor) {
        IPrefetchProcessor iPrefetchProcessor2 = (IPrefetchProcessor) ZeusTransformUtils.wrapperContextForParams(iPrefetchProcessor, IPrefetchProcessor.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iPrefetchProcessor2, "<set-?>");
        this.f3148a = iPrefetchProcessor2;
    }

    public FullScreenWebPageBuilder a(boolean z) {
        this.f3150c = z;
        return this;
    }

    public FullScreenWebPageBuilder c(boolean z) {
        this.d = z;
        return this;
    }

    public FullScreenWebPageBuilder a(String str) {
        this.f3149b = str;
        return this;
    }

    public FullScreenWebPageBuilder c(String str) {
        this.f = str;
        return this;
    }

    public FullScreenWebPageBuilder e(String str) {
        this.g = str;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public IFullScreenWebPageBuilder e(boolean z) {
        this.i = z;
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(this, IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public IFullScreenWebPageBuilder a(int i) {
        this.j = i;
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(this, IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public IFullScreenWebPageBuilder f(boolean z) {
        this.l = z;
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(this, IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public IFullScreenWebPageBuilder g(boolean z) {
        this.k = z;
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(this, IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public IFullScreenWebPageBuilder h(boolean z) {
        this.n = z;
        return (IFullScreenWebPageBuilder) ZeusTransformUtils.preCheckCast(this, IFullScreenWebPageBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public void a() {
        if (b()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_h5_can_not_jump, "string", "ttlive_live_interact_h5_can_not_jump"));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_fullscreen", true);
        bundle.putBoolean("hide_nav_bar", this.f3150c);
        bundle.putBoolean("hide_status_bar", this.d);
        bundle.putBoolean("trans_status_bar", this.m);
        bundle.putBoolean("hide_system_video_poster", this.i);
        bundle.putString("title", this.f3149b);
        bundle.putBoolean("show_progress", this.e);
        bundle.putBoolean("bundle_user_webview_title", true);
        bundle.putString("status_bar_color", this.f);
        bundle.putString("status_bar_bg_color", this.g);
        bundle.putInt("bundle_web_view_background_color", an.b(ZeusTransformUtils.mapRes(R.color.ttlive_bg_feed, "color", "ttlive_bg_feed")));
        bundle.putInt("request_code", this.j);
        bundle.putBoolean("show_back", this.l);
        bundle.putBoolean("enable_share", this.k);
        bundle.putString("is_external_scene", this.p);
        bundle.putBoolean("is_external_url", this.o);
        bundle.putString("original_scheme", this.q);
        bundle.putBoolean("use_annie", this.n);
        bundle.putBoolean("support_exchange_theme", this.h);
        IPrefetchProcessor iPrefetchProcessor = this.f3148a;
        if (iPrefetchProcessor == null) {
            kotlin.jvm.internal.l.c("prefetchProcessor");
        }
        iPrefetchProcessor.a(this.s);
        LiveHybridMonitor.a(this.n ? "annie" : "web", null, this.s, "FullScreenWebPageBuilder#jump()", 0, null, null, TTCJPayResult.TT_CJ_PAY_H5_CALL_HOST_APP, null);
        ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).openLiveBrowser(this.s, bundle, this.r);
    }

    @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
    public void a(WebHybridParamVo webHybridParamVo) {
        if (b()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_h5_can_not_jump, "string", "ttlive_live_interact_h5_can_not_jump"));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("hybrid_web_vo", (Parcelable) ZeusTransformUtils.preCheckCast(webHybridParamVo, Parcelable.class, "com.byted.broadcast.lite"));
        bundle.putParcelable("hybrid_pop_vo", (Parcelable) ZeusTransformUtils.preCheckCast(webHybridParamVo != null ? webHybridParamVo.getCommonHybridParam() : null, Parcelable.class, "com.byted.broadcast.lite"));
        bundle.putBoolean("use_annie", webHybridParamVo != null ? webHybridParamVo.getJ() : this.n);
        bundle.putString("original_scheme", this.q);
        IPrefetchProcessor iPrefetchProcessor = this.f3148a;
        if (iPrefetchProcessor == null) {
            kotlin.jvm.internal.l.c("prefetchProcessor");
        }
        iPrefetchProcessor.a(this.s);
        ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).openLiveBrowser(this.s, bundle, this.r);
    }

    private final boolean b() {
        com.bytedance.android.livesdk.user.f user;
        Room currentRoom;
        User owner;
        SettingKey settingKey = LiveSettingKeys.LIVE_FLOAT_WINDOW_INSIDE_ENABLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_FLOAT_WINDOW_INSIDE_ENABLE");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_FLO…INDOW_INSIDE_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.live.liveinteract.api.a.a.a a2 = com.bytedance.android.live.liveinteract.api.a.a.a.a();
            kotlin.jvm.internal.l.b(a2, "LinkPlayerState.inst()");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 2) {
                com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
                String str = null;
                String id = (mVar == null || (currentRoom = mVar.getCurrentRoom()) == null || (owner = currentRoom.getOwner()) == null) ? null : owner.getId();
                com.bytedance.android.live.user.b bVar = (com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite");
                if (bVar != null && (user = bVar.user()) != null) {
                    str = user.b();
                }
                if (!kotlin.jvm.internal.l.a(id, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
