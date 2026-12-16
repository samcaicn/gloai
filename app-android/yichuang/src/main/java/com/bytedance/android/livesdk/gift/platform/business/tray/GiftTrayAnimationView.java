package com.bytedance.android.livesdk.gift.platform.business.tray;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.platform.business.normal.listener.OnGiftTrayIdleStateListener;
import com.bytedance.android.livesdk.gift.platform.business.normal.utils.GiftDanmakuUtils;
import com.bytedance.android.livesdk.message.e;
import com.bytedance.android.livesdk.message.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.QueueFinishMessage;
import com.bytedance.android.livesdk.message.model.bb;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: GiftTrayAnimationView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0002\u0015\u001d\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001<B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020*J\u0006\u0010,\u001a\u00020\rJ\u0012\u0010-\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020*H\u0014J\u001e\u00101\u001a\u00020*2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0013J\u0006\u00107\u001a\u00020*J \u00108\u001a\u00020*2\u0006\u0010\f\u001a\u00020\r2\b\u00106\u001a\u0004\u0018\u00010\u00132\u0006\u00109\u001a\u00020\rJ\u0016\u0010:\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010;\u001a\u00020*H\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010&\u001a\n (*\u0004\u0018\u00010'0'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayAnimationView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/livesdk/message/IPriorityMessageListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bigEventListener", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/NormalGiftEventListener;", "isAnchor", "", "isPortrait", "()Z", "setPortrait", "(Z)V", "mAnchor", "Lcom/bytedance/android/live/base/model/user/User;", "mCallback", "com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayAnimationView$mCallback$1", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayAnimationView$mCallback$1;", "mContext", "mControllerList", "", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/controller/GiftController;", "mTopController", "mTopControllerCallback", "com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayAnimationView$mTopControllerCallback$1", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayAnimationView$mTopControllerCallback$1;", "normalEventListener", "onGiftTrayIdleStateListener", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/OnGiftTrayIdleStateListener;", "getOnGiftTrayIdleStateListener", "()Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/OnGiftTrayIdleStateListener;", "setOnGiftTrayIdleStateListener", "(Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/OnGiftTrayIdleStateListener;)V", "strategy", "Lcom/bytedance/android/livesdk/gift/platform/core/strategy/IGiftUIStrategy;", "kotlin.jvm.PlatformType", "checkRTL", "", "clearGiftMessage", "isAllControllerIdle", "onConsumeMessage", "message", "Lcom/bytedance/android/livesdk/message/IPriorityMessage;", "onDetachedFromWindow", "receiveNormalMessage", "msg", "Lcom/bytedance/android/livesdk/message/model/GiftMessage;", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "anchor", "resumeGiftMessage", "setData", "isMediaRoom", "setNormalGiftEventListener", "tryConsumeOne", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftTrayAnimationView extends FrameLayout implements e {
    public static final a a = new a(null);
    private final com.bytedance.android.livesdk.gift.platform.business.normal.c.a b;
    private final List<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> c;
    private final Context d;
    private User e;
    private boolean f;
    private final com.bytedance.android.livesdk.gift.platform.core.strategy.c g;
    private boolean h;
    private OnGiftTrayIdleStateListener i;
    private final b j;
    private com.bytedance.android.livesdk.gift.platform.business.normal.listener.d k;
    private com.bytedance.android.livesdk.gift.platform.business.normal.listener.d l;
    private final c m;

    public GiftTrayAnimationView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public /* synthetic */ GiftTrayAnimationView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftTrayAnimationView(android.content.Context r5, android.util.AttributeSet r6, int r7) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r4.<init>(r5, r6, r7)
            com.bytedance.android.livesdk.gift.platform.business.normal.c.a r6 = new com.bytedance.android.livesdk.gift.platform.business.normal.c.a
            java.lang.Class<android.widget.FrameLayout> r7 = android.widget.FrameLayout.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r7, r1)
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            r0 = 2
            r6.<init>(r5, r7, r0)
            r4.b = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Class<java.util.List> r7 = java.util.List.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)
            java.util.List r6 = (java.util.List) r6
            r4.c = r6
            android.content.Context r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            r4.d = r5
            com.bytedance.android.livesdk.gift.platform.core.e.c r5 = com.bytedance.android.livesdk.gift.platform.core.strategy.c.CC.a()
            r4.g = r5
            r5 = 1
            r4.h = r5
            com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayAnimationView$b r6 = new com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayAnimationView$b
            r6.<init>()
            r4.j = r6
            com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayAnimationView$c r6 = new com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayAnimationView$c
            r6.<init>()
            r4.m = r6
            r6 = 0
            r7 = 0
        L58:
            if (r7 >= r5) goto L7e
            com.bytedance.android.livesdk.gift.platform.business.normal.c.a r0 = new com.bytedance.android.livesdk.gift.platform.business.normal.c.a
            android.content.Context r2 = r4.d
            java.lang.Class<android.widget.FrameLayout> r3 = android.widget.FrameLayout.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r1)
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            int r7 = r7 + 1
            r0.<init>(r2, r3, r7)
            com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayAnimationView$b r2 = r4.j
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.normal.d.b> r3 = com.bytedance.android.livesdk.gift.platform.business.normal.listener.b.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            com.bytedance.android.livesdk.gift.platform.business.normal.d.b r2 = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.b) r2
            r0.a(r2)
            java.util.List<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> r2 = r4.c
            r2.add(r0)
            goto L58
        L7e:
            com.bytedance.android.livesdk.gift.platform.business.normal.c.a r5 = r4.b
            com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayAnimationView$c r7 = r4.m
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.normal.d.b> r0 = com.bytedance.android.livesdk.gift.platform.business.normal.listener.b.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
            com.bytedance.android.livesdk.gift.platform.business.normal.d.b r7 = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.b) r7
            r5.a(r7)
            com.bytedance.android.livesdk.message.i r5 = com.bytedance.android.livesdk.message.i.a()
            java.lang.Class<com.bytedance.android.livesdk.message.e> r7 = com.bytedance.android.livesdk.message.e.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r7, r1)
            com.bytedance.android.livesdk.message.e r7 = (com.bytedance.android.livesdk.message.e) r7
            r5.a(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayAnimationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: GiftTrayAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayAnimationView$Companion;", "", "()V", "MAX_VIEW_COUNT", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void setPortrait(boolean z) {
        this.h = z;
    }

    /* renamed from: getOnGiftTrayIdleStateListener, reason: from getter */
    public final OnGiftTrayIdleStateListener getI() {
        return this.i;
    }

    public final void setOnGiftTrayIdleStateListener(OnGiftTrayIdleStateListener onGiftTrayIdleStateListener) {
        this.i = (OnGiftTrayIdleStateListener) ZeusTransformUtils.wrapperContextForParams(onGiftTrayIdleStateListener, OnGiftTrayIdleStateListener.class, "com.byted.broadcast.lite");
    }

    /* compiled from: GiftTrayAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayAnimationView$mCallback$1", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/GiftControllerCallback;", "onFinish", "", "onPlay", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements com.bytedance.android.livesdk.gift.platform.business.normal.listener.b {
        b() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.b
        public void a() {
            OnGiftTrayIdleStateListener i = GiftTrayAnimationView.this.getI();
            if (i != null) {
                i.b();
            }
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.b
        public void b() {
            OnGiftTrayIdleStateListener i;
            com.bytedance.android.livesdk.gift.platform.business.normal.e.b a = GiftTrayMessagePoll.a.a();
            if (a == null) {
                if (!GiftTrayAnimationView.this.d() || (i = GiftTrayAnimationView.this.getI()) == null) {
                    return;
                }
                i.a();
                return;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(GiftTrayAnimationView.this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.gift.platform.business.normal.c.a aVar = (com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite");
                if (aVar.c()) {
                    GiftTrayMessagePoll.a.b(a);
                    aVar.b(a);
                }
            }
        }
    }

    /* compiled from: GiftTrayAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayAnimationView$mTopControllerCallback$1", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/GiftControllerCallback;", "onFinish", "", "onPlay", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements com.bytedance.android.livesdk.gift.platform.business.normal.listener.b {
        c() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.b
        public void a() {
            OnGiftTrayIdleStateListener i = GiftTrayAnimationView.this.getI();
            if (i != null) {
                i.b();
            }
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.b
        public void b() {
            OnGiftTrayIdleStateListener i;
            i.a().a = false;
            if (i.a().b) {
                i.a().b();
            } else {
                if (!GiftTrayAnimationView.this.d() || (i = GiftTrayAnimationView.this.getI()) == null) {
                    return;
                }
                i.a();
            }
        }
    }

    public final void a() {
        boolean a2 = com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it = this.c.iterator();
        while (it.hasNext()) {
            ((com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite")).a(a2);
        }
    }

    public final void a(boolean z, User user, boolean z2) {
        Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it = this.c.iterator();
        while (it.hasNext()) {
            ((com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite")).a(z, z2);
        }
        this.b.a(z, z2);
        this.e = user;
    }

    public final void a(bb bbVar, com.bytedance.android.livesdk.gift.model.c cVar, User user) {
        l.d(bbVar, "msg");
        l.d(cVar, "gift");
        l.d(user, "anchor");
        com.bytedance.android.livesdk.gift.platform.business.normal.e.b a2 = GiftTrayMessagePoll.a.a(bbVar, cVar, user);
        GiftTrayMessagePoll.a.a(a2);
        if (bbVar.u()) {
            GiftTrayMessagePoll.a.b(a2);
        } else {
            e();
        }
    }

    private final void e() {
        com.bytedance.android.livesdk.gift.platform.business.normal.e.b a2 = GiftTrayMessagePoll.a.a();
        if (a2 != null) {
            if (com.bytedance.android.livesdk.utils.b.b.b(this.f) && !this.h) {
                com.bytedance.android.livesdk.gift.platform.core.strategy.c cVar = this.g;
                l.b(cVar, "strategy");
                GiftDanmakuUtils.b(a2, cVar);
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                if (((com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite")).a(a2)) {
                    GiftTrayMessagePoll.a.b(a2);
                    return;
                }
            }
            if (!i.a().b && this.b.a(a2)) {
                GiftTrayMessagePoll.a.b(a2);
                return;
            }
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                com.bytedance.android.livesdk.gift.platform.business.normal.c.a aVar = (com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite");
                if (aVar.c()) {
                    aVar.b(a2);
                    GiftTrayMessagePoll.a.b(a2);
                    return;
                }
            }
            if (i.a().b || !this.b.c()) {
                return;
            }
            this.b.b(a2);
            i.a().a = true;
            GiftTrayMessagePoll.a.b(a2);
        }
    }

    public final void b() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.normal.c.a aVar = (com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite");
            aVar.a((com.bytedance.android.livesdk.gift.platform.business.normal.listener.b) ZeusTransformUtils.preCheckCast(this.j, com.bytedance.android.livesdk.gift.platform.business.normal.listener.b.class, "com.byted.broadcast.lite"));
            aVar.a(this.k);
        }
        this.b.a((com.bytedance.android.livesdk.gift.platform.business.normal.listener.b) ZeusTransformUtils.preCheckCast(this.m, com.bytedance.android.livesdk.gift.platform.business.normal.listener.b.class, "com.byted.broadcast.lite"));
        this.b.a(this.l);
    }

    public final void c() {
        i.a().c();
        GiftTrayMessagePoll.a.b();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite")).e();
        }
        this.b.e();
    }

    public final void a(com.bytedance.android.livesdk.gift.platform.business.normal.listener.d dVar, com.bytedance.android.livesdk.gift.platform.business.normal.listener.d dVar2) {
        com.bytedance.android.livesdk.gift.platform.business.normal.listener.d dVar3 = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.livesdk.gift.platform.business.normal.listener.d.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.platform.business.normal.listener.d dVar4 = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.d) ZeusTransformUtils.wrapperContextForParams(dVar2, com.bytedance.android.livesdk.gift.platform.business.normal.listener.d.class, "com.byted.broadcast.lite");
        l.d(dVar3, "normalEventListener");
        l.d(dVar4, "bigEventListener");
        this.k = dVar3;
        this.l = dVar4;
        Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.c.a> it = this.c.iterator();
        while (it.hasNext()) {
            ((com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite")).a(dVar3);
        }
        this.b.a(dVar4);
        GiftTrayMessagePoll.a.a(dVar3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        i.a().c();
        i.a().b((e) ZeusTransformUtils.preCheckCast(this, e.class, "com.byted.broadcast.lite"));
        GiftTrayMessagePoll.a.b();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.gift.platform.business.normal.c.a aVar = (com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite");
            aVar.a();
            aVar.e();
        }
        this.b.e();
        this.b.a();
        super.onDetachedFromWindow();
    }

    @Override // com.bytedance.android.livesdk.message.e
    public boolean a(com.bytedance.android.livesdk.message.d dVar) {
        com.bytedance.android.livesdk.message.d dVar2 = (com.bytedance.android.livesdk.message.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.livesdk.message.d.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(dVar2, bb.class) && ((bb) ZeusTransformUtils.preCheckCast(dVar2, bb.class, "com.byted.broadcast.lite")).u()) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(dVar2, QueueFinishMessage.class)) {
            this.b.d();
            return true;
        }
        com.bytedance.android.livesdk.gift.platform.business.normal.e.b a2 = GiftTrayMessagePoll.a.a(dVar2, this.e);
        if (a2 != null) {
            this.b.d();
            this.b.b(a2);
            if (com.bytedance.android.livesdk.utils.b.b.b(this.f) && !this.h) {
                com.bytedance.android.livesdk.gift.platform.core.strategy.c cVar = this.g;
                l.b(cVar, "strategy");
                GiftDanmakuUtils.b(a2, cVar);
            }
        }
        return false;
    }

    public final boolean d() {
        boolean z;
        boolean c2 = this.b.c();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(iterable, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (!((com.bytedance.android.livesdk.gift.platform.business.normal.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.c.a.class, "com.byted.broadcast.lite")).c()) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        return c2 && z && getChildCount() == 0;
    }
}
