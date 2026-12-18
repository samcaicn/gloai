package com.bytedance.android.livesdk.feed.openui.view;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.api.IBaseHorizontalLiveListViewWrapper;
import com.bytedance.android.live.base.api.callback_.CallbackWrapper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveOuterFollowListView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001a\u001a\u00020\u0013H\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u00132\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001fH\u0016J\u0018\u0010 \u001a\u00020\u00132\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001fH\u0016J\u0018\u0010!\u001a\u00020\u00132\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001fH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR+\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/LiveOuterFollowListView;", "Lcom/bytedance/android/live/base/api/IBaseHorizontalLiveListViewWrapper;", "context", "Landroid/content/Context;", "args", "Landroid/os/Bundle;", "borderAnimController", "Lcom/bytedance/android/live/base/api/ILiveBorderAnimControllerWrapper;", "(Landroid/content/Context;Landroid/os/Bundle;Lcom/bytedance/android/live/base/api/ILiveBorderAnimControllerWrapper;)V", "getArgs", "()Landroid/os/Bundle;", "setArgs", "(Landroid/os/Bundle;)V", "emptyListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "empty", "", "errorListener", "horizontalLiveListView", "Lcom/bytedance/android/livesdk/feed/openui/view/HorizontalLiveListView;", "roomCountListener", "", "count", "refresh", "self", "Landroid/view/View;", "setEmptyListener", "listener", "Lcom/bytedance/android/live/base/api/callback/CallbackWrapper;", "setErrorListener", "setRoomCountListener", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.view.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveOuterFollowListView implements IBaseHorizontalLiveListViewWrapper {
    private Function1<? super Boolean, ab> a;
    private Function1<? super Boolean, ab> b;
    private Function1<? super Integer, ab> c;
    private HorizontalLiveListView d;
    private Bundle e;

    /* compiled from: LiveOuterFollowListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V", "com/bytedance/android/livesdk/feed/openui/view/LiveOuterFollowListView$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Observer<Boolean> {
        a() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            Function1 function1;
            if (bool == null || (function1 = LiveOuterFollowListView.this.b) == null) {
                return;
            }
            l.b(bool, "it");
        }
    }

    /* compiled from: LiveOuterFollowListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V", "com/bytedance/android/livesdk/feed/openui/view/LiveOuterFollowListView$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<Boolean> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            Function1 function1;
            if (bool == null || (function1 = LiveOuterFollowListView.this.a) == null) {
                return;
            }
            l.b(bool, "it");
        }
    }

    /* compiled from: LiveOuterFollowListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Integer;)V", "com/bytedance/android/livesdk/feed/openui/view/LiveOuterFollowListView$1$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<Integer> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            Function1 function1;
            if (num == null || (function1 = LiveOuterFollowListView.this.c) == null) {
                return;
            }
            l.b(num, "it");
        }
    }

    /* compiled from: LiveOuterFollowListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function1<Boolean, ab> {
        final /* synthetic */ CallbackWrapper a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(CallbackWrapper callbackWrapper) {
            super(1);
            this.a = (CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callbackWrapper, CallbackWrapper.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return ab.a;
        }

        public final void a(boolean z) {
            CallbackWrapper callbackWrapper = this.a;
            if (callbackWrapper != null) {
                callbackWrapper.invoke(Boolean.valueOf(z));
            }
        }
    }

    /* compiled from: LiveOuterFollowListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function1<Boolean, ab> {
        final /* synthetic */ CallbackWrapper a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(CallbackWrapper callbackWrapper) {
            super(1);
            this.a = (CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callbackWrapper, CallbackWrapper.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return ab.a;
        }

        public final void a(boolean z) {
            CallbackWrapper callbackWrapper = this.a;
            if (callbackWrapper != null) {
                callbackWrapper.invoke(Boolean.valueOf(z));
            }
        }
    }

    /* compiled from: LiveOuterFollowListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function1<Integer, ab> {
        final /* synthetic */ CallbackWrapper a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(CallbackWrapper callbackWrapper) {
            super(1);
            this.a = (CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callbackWrapper, CallbackWrapper.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }

        public final void a(int i) {
            CallbackWrapper callbackWrapper = this.a;
            if (callbackWrapper != null) {
                callbackWrapper.invoke(Integer.valueOf(i));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveOuterFollowListView(android.content.Context r7, android.os.Bundle r8, com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper r9) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.openui.view.LiveOuterFollowListView.<init>(android.content.Context, android.os.Bundle, com.bytedance.android.live.base.api.ILiveBorderAnimControllerWrapper):void");
    }

    public View self() {
        HorizontalLiveListView horizontalLiveListView = this.d;
        if (!ZeusTransformUtils.instanceOf(horizontalLiveListView, View.class)) {
            horizontalLiveListView = null;
        }
        View view = (View) ZeusTransformUtils.preCheckCast(horizontalLiveListView, View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        return null;
    }

    public void refresh() {
        HorizontalLiveListView horizontalLiveListView = this.d;
        if (horizontalLiveListView != null) {
            horizontalLiveListView.refresh();
        }
    }

    public void setEmptyListener(CallbackWrapper<Boolean> listener) {
        this.b = (Function1) ZeusTransformUtils.preCheckCast(new d((CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(listener, CallbackWrapper.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite");
    }

    public void setErrorListener(CallbackWrapper<Boolean> listener) {
        this.a = (Function1) ZeusTransformUtils.preCheckCast(new e((CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(listener, CallbackWrapper.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite");
    }

    public void setRoomCountListener(CallbackWrapper<Integer> listener) {
        this.c = (Function1) ZeusTransformUtils.preCheckCast(new f((CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(listener, CallbackWrapper.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite");
    }
}
