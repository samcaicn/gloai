package com.bytedance.android.livesdk.vipim;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.d;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.r;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: VipIMWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B\u0005¢\u0006\u0002\u0010\u0003J'\u0010\u0016\u001a\u0002H\u0017\"\n\b\u0000\u0010\u0017*\u0004\u0018\u00010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001aH\u0016¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000bH\u0002J\b\u0010!\u001a\u00020\u001fH\u0016J\b\u0010\"\u001a\u00020\u001fH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/vipim/VipIMWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "()V", "disposable", "Lio/reactivex/disposables/Disposable;", "getDisposable", "()Lio/reactivex/disposables/Disposable;", "setDisposable", "(Lio/reactivex/disposables/Disposable;)V", "showInShare", "", "getShowInShare", "()Z", "setShowInShare", "(Z)V", "viewModel", "Lcom/bytedance/android/livesdk/vipim/VipIMViewModel;", "getViewModel", "()Lcom/bytedance/android/livesdk/vipim/VipIMViewModel;", "setViewModel", "(Lcom/bytedance/android/livesdk/vipim/VipIMViewModel;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroid/arch/lifecycle/ViewModel;", "getSchema", "", "loadToolbarBehavior", "", "show", "onCreate", "onDestroy", "ToolbarVipIMBehavior", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class VipIMWidget extends LiveWidget implements ViewModelProvider.Factory {
    private VipIMViewModel a;
    private Disposable b;
    private boolean c;

    /* compiled from: VipIMWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/vipim/VipIMResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> implements Consumer<VipIMResult> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((VipIMResult) ZeusTransformUtils.preCheckCast(obj, VipIMResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(VipIMResult vipIMResult) {
            VipIMViewModel a = VipIMWidget.this.getA();
            if (a != null) {
                a.a(vipIMResult.getB());
            }
            VipIMManager.a.a().a(vipIMResult.getC());
            VipIMWidget.this.a(false);
            VipIMWidget.this.b(vipIMResult.getA());
        }
    }

    /* compiled from: VipIMWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            VipIMWidget.this.b(false);
            VipIMViewModel a = VipIMWidget.this.getA();
            if (a != null) {
                a.a((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            VipIMWidget.this.a(false);
        }
    }

    /* renamed from: a, reason: from getter */
    public final VipIMViewModel getA() {
        return this.a;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        Room room;
        super.onCreate();
        VipIMViewModel vipIMViewModel = (VipIMViewModel) ZeusTransformUtils.preCheckCast(getViewModel(VipIMViewModel.class, (ViewModelProvider.Factory) ZeusTransformUtils.preCheckCast(this, ViewModelProvider.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), VipIMViewModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = vipIMViewModel;
        Disposable disposable = null;
        if (vipIMViewModel != null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            Single<VipIMResult> a2 = vipIMViewModel.a((aVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? 0L : room.getId());
            if (a2 != null) {
                disposable = a2.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        this.b = disposable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        if (z) {
            al.e().a(ToolbarButton.VIP_IM, (n.b) ZeusTransformUtils.preCheckCast(new a(), n.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public final String b() {
        VipIMViewModel vipIMViewModel = this.a;
        if (vipIMViewModel != null) {
            return vipIMViewModel.getD();
        }
        return null;
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        r a2 = r.a.a();
        VipIMViewModel vipIMViewModel = this.a;
        a2.c(vipIMViewModel != null ? vipIMViewModel.b(b()) : null);
    }

    public <T extends ViewModel> T create(Class<T> cls) {
        l.d(cls, "modelClass");
        return (T) ZeusTransformUtils.preCheckCast(new VipIMViewModel(this.dataCenter), ViewModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: VipIMWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/vipim/VipIMWidget$ToolbarVipIMBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "(Lcom/bytedance/android/livesdk/vipim/VipIMWidget;)V", "onClick", "", "v", "Landroid/view/View;", "onCommand", "command", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AbsToolbarCommand;", "onLoad", "view", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class a implements n.b {
        public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            l.d(view, "view");
            l.d(aVar, "dataCenter");
        }

        public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
            l.d(aVar, "command");
        }

        public /* synthetic */ void a(d dVar) {
            n.b.-CC.$default$a(this, dVar);
        }

        public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            l.d(view, "view");
            l.d(aVar, "dataCenter");
        }

        public /* synthetic */ void b(boolean z) {
            n.b.-CC.$default$b(this, z);
        }

        public a() {
        }

        public void onClick(View v) {
            l.d(v, "v");
            VipIMViewModel a = VipIMWidget.this.getA();
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a != null ? a.getD() : null, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                com.bytedance.android.livesdk.schema.interfaces.b i = h.k().i();
                Context context = VipIMWidget.this.context;
                VipIMViewModel a2 = VipIMWidget.this.getA();
                i.handleWithoutHost(context, a2 != null ? a2.getD() : null);
            }
            VipIMManager.a.a().a(false);
            com.bytedance.android.livesdk.log.h.a().a("livesdk_VIPinquiry_click", ak.a(t.a("inquiry_form", "share")), s.class, Room.class);
        }
    }
}
