package com.bytedance.android.livesdk.popup;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.popup.ILiveRepelView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveRepelPopup.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0002*+B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u001e\u001a\u00020\u00002\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u0018J\b\u0010 \u001a\u00020\u0019H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0019H\u0014J\u0018\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0000H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0016J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010)\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdk/popup/LiveRepelPopup;", "Lcom/bytedance/android/livesdk/popup/LiveBasePopup;", "Lcom/bytedance/android/livesdk/popup/ILiveRepelView;", "()V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isCoexist", "", "isRepelViewShowing", "()Z", "setRepelViewShowing", "(Z)V", "listener", "Lcom/bytedance/android/livesdk/popup/ILiveRepelView$OnDismissListener;", "getListener", "()Lcom/bytedance/android/livesdk/popup/ILiveRepelView$OnDismissListener;", "setListener", "(Lcom/bytedance/android/livesdk/popup/ILiveRepelView$OnDismissListener;)V", "mOnViewListener", "Lcom/bytedance/android/livesdk/popup/LiveRepelPopup$OnViewListener;", "region", "Lcom/bytedance/android/livesdk/popup/LiveRepelPopupRegion;", "showPopup", "Lkotlin/Function1;", "", "getShowPopup", "()Lkotlin/jvm/functions/Function1;", "setShowPopup", "(Lkotlin/jvm/functions/Function1;)V", "apply", "show", "dismiss", "getRegion", "", "initAttributes", "initViews", "view", "Landroid/view/View;", "popup", "setCoexist", "setOnViewListener", "Companion", "OnViewListener", "liveui_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.popup.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveRepelPopup extends com.bytedance.android.livesdk.popup.b<LiveRepelPopup> implements ILiveRepelView<LiveRepelPopup> {
    public static final a a = new a(null);
    private b b;
    private boolean c;
    private ILiveRepelView.b d;
    private LiveRepelPopupRegion e;
    private boolean f;

    /* compiled from: LiveRepelPopup.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/popup/LiveRepelPopup$OnViewListener;", "", "initViews", "", "view", "Landroid/view/View;", "popup", "Lcom/bytedance/android/livesdk/popup/LiveRepelPopup;", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.popup.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(View view, LiveRepelPopup liveRepelPopup);
    }

    @Override // com.bytedance.android.livesdk.popup.b
    public void f() {
    }

    @Override // com.bytedance.android.livesdk.popup.b
    public /* synthetic */ void a(View view, LiveRepelPopup liveRepelPopup) {
        a2(view, (LiveRepelPopup) ZeusTransformUtils.preCheckCast(liveRepelPopup, LiveRepelPopup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public LiveRepelPopup() {
        this.e = LiveRepelPopupRegion.NONE;
        this.f = true;
    }

    public LiveRepelPopup(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        this.e = LiveRepelPopupRegion.NONE;
        this.f = true;
        a(context2);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(View view, LiveRepelPopup liveRepelPopup) {
        l.d(view, "view");
        l.d(liveRepelPopup, "popup");
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(view, liveRepelPopup);
        }
    }

    /* compiled from: LiveRepelPopup.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/popup/LiveRepelPopup$Companion;", "", "()V", "create", "Lcom/bytedance/android/livesdk/popup/LiveRepelPopup;", "context", "Landroid/content/Context;", "region", "Lcom/bytedance/android/livesdk/popup/LiveRepelPopupRegion;", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.popup.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final LiveRepelPopup a(Context context, LiveRepelPopupRegion liveRepelPopupRegion) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(context2, "context");
            l.d(liveRepelPopupRegion, "region");
            LiveRepelPopup liveRepelPopup = new LiveRepelPopup(context2);
            liveRepelPopup.e = liveRepelPopupRegion;
            return liveRepelPopup;
        }
    }

    @Override // com.bytedance.android.livesdk.popup.ILiveRepelView
    public void a(boolean z) {
        this.c = z;
    }

    @Override // com.bytedance.android.livesdk.popup.ILiveRepelView
    /* renamed from: a, reason: from getter */
    public ILiveRepelView.b getD() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.popup.b
    public void j() {
        super.j();
        ILiveRepelView.a.a(this);
    }
}
