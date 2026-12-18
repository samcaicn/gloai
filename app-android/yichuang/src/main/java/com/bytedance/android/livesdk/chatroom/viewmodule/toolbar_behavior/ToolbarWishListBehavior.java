package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.rxutils.k;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.schema.interfaces.d;
import com.bytedance.android.livesdk.schema.interfaces.IWebViewActionHandler;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ToolbarWishListBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarWishListBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "()V", "lastPanelDisposable", "Lio/reactivex/disposables/Disposable;", "mRootView", "Landroid/view/View;", "getActionHandler", "Lcom/bytedance/android/livesdk/schema/interfaces/ILiveActionHandler;", "onClick", "", v.a, "onLoad", "view", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "openWebView", "schemaUrl", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ak, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarWishListBehavior implements n.b {
    private View a;
    private Disposable b;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        n.b.CC.$default$b(this, view, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public ToolbarWishListBehavior() {
        Disposable disposed = Disposables.disposed();
        l.b(disposed, "Disposables.disposed()");
        this.b = disposed;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        this.a = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        l.d(v, v.a);
        c<Boolean> cVar = b.ch;
        l.b(cVar, "LivePluginProperties.RED_DOT_WISH_LIST_SHOWN");
        cVar.setValue(true);
        SettingKey<String> settingKey = LiveSettingKeys.LIVE_WISH_LIST_URL;
        l.b(settingKey, "LiveSettingKeys.LIVE_WISH_LIST_URL");
        a((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
    }

    private final void a(String str) {
        this.b.dispose();
        Uri parse = Uri.parse(new UrlBuilder(str).build());
        d handler = a().getHandler(parse);
        if (handler == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.schema.interfaces.IWebViewActionHandler");
        }
        com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment a = ((f) ZeusTransformUtils.preCheckCast(handler, glide.class, "com.byted.broadcast.lite")).a(parse);
        if (a != null) {
            try {
                View view = this.a;
                if (view == null) {
                    l.a();
                }
                a.show((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            } catch (Throwable th) {
                j.b().a(6, "ttlive_lottery", th);
                return;
            }
        }
        this.b = (Disposable) ZeusTransformUtils.preCheckCast(k.a((DialogFragment) ZeusTransformUtils.preCheckCast(a, DialogFragment.class, "com.byted.broadcast.lite")), Disposable.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.livesdk.schema.interfaces.b a() {
        IService a = e.a(com.bytedance.android.livesdk.schema.interfaces.b.class);
        l.b(a, "ServiceManager.getServic…ctionHandler::class.java)");
        return (com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite");
    }
}
