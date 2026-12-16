package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: PkPreviewWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0019B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\"\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u0018\u001a\u00020\u000eR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkPreviewWindow;", "Lcom/bytedance/android/livesdk/widget/roundcorner/RoundCornerFrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mPreviewShowCallback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkPreviewWindow$PreviewShowCallback;", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;", "observePlayerEvent", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "onDetachedFromWindow", "startShowPreView", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "layoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "previewShowCallback", "stopShowPreView", "PreviewShowCallback", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkPreviewWindow extends RoundCornerFrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private a f4850a;

    /* renamed from: b, reason: collision with root package name */
    private LivePlayerView f4851b;

    /* renamed from: c, reason: collision with root package name */
    private HashMap f4852c;

    /* compiled from: PkPreviewWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkPreviewWindow$PreviewShowCallback;", "", "onShow", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void onShow();
    }

    public PkPreviewWindow(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View a(int i) {
        if (this.f4852c == null) {
            this.f4852c = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f4852c.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f4852c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkPreviewWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(Boolean bool) {
            a((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            a aVar = PkPreviewWindow.this.f4850a;
            if (aVar != null) {
                aVar.onShow();
            }
        }
    }

    /* compiled from: PkPreviewWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "invoke", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkPreviewWindow$startShowPreView$2$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends m implements Function1<LifecycleOwner, ab> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f4855b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FrameLayout.LayoutParams layoutParams) {
            super(1);
            this.f4855b = layoutParams;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LifecycleOwner) ZeusTransformUtils.preCheckCast(obj, LifecycleOwner.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            l.d(lifecycleOwner2, "lifecycleOwner");
            PkPreviewWindow.a(PkPreviewWindow.this, lifecycleOwner2);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkPreviewWindow(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_pk_preview_window_
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_pk_preview_window_"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkPreviewWindow.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ PkPreviewWindow(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    public static final /* synthetic */ void a(PkPreviewWindow pkPreviewWindow, LifecycleOwner lifecycleOwner) {
        pkPreviewWindow.a((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.bytedance.android.livesdkapi.depend.model.live.Room r13, android.widget.FrameLayout.LayoutParams r14, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkPreviewWindow.a r15) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkPreviewWindow.a(com.bytedance.android.livesdkapi.depend.model.live.Room, android.widget.FrameLayout$LayoutParams, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkPreviewWindow$a):void");
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    public final void a() {
        LivePlayerView livePlayerView = this.f4851b;
        if (livePlayerView != null) {
            ILivePlayerClient client = livePlayerView.getClient();
            if (client != null) {
                client.stopAndRelease((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
            livePlayerView.setVisibility(8);
            ViewParent parent = livePlayerView.getParent();
            if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup != null) {
                viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(this.f4851b, View.class, "com.byted.broadcast.lite"));
            }
            this.f4851b = (LivePlayerView) ZeusTransformUtils.preCheckCast((Object) null, LivePlayerView.class, "com.byted.broadcast.lite");
        }
    }

    private final void a(LifecycleOwner lifecycleOwner) {
        MutableLiveData firstFrame;
        ILivePlayerClient client;
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        LivePlayerView livePlayerView = this.f4851b;
        IRoomEventHub eventHub = (livePlayerView == null || (client = livePlayerView.getClient()) == null) ? null : client.getEventHub();
        if (eventHub == null || (firstFrame = eventHub.getFirstFrame()) == null) {
            return;
        }
        firstFrame.observe(lifecycleOwner2, (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"));
    }
}
