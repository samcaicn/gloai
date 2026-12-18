package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKListItemShadowView;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PkRandomView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkRandomView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "itemView", "Landroid/view/View;", "listener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkRandomView$RandomListener;", "getListener", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkRandomView$RandomListener;", "setListener", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkRandomView$RandomListener;)V", "update", "", "isEmptyFollowList", "", "needExpand", "init", "Companion", "RandomListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkRandomView extends RelativeLayout {

    /* renamed from: b, reason: collision with root package name */
    public static final a f4856b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public b f4857a;

    /* renamed from: c, reason: collision with root package name */
    private final View f4858c;
    private final com.bytedance.android.live.linkpk.c d;

    /* compiled from: PkRandomView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkRandomView$RandomListener;", "", "onRandom", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a();
    }

    public PkRandomView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkRandomView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_item_pk_random_emoji
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_item_pk_random_emoji"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.view.View r3 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            java.lang.String r4 = "LayoutInflater.from(cont…em_pk_random_emoji, this)"
            kotlin.jvm.internal.l.b(r3, r4)
            r2.f4858c = r3
            com.bytedance.android.live.linkpk.c r3 = com.bytedance.android.live.linkpk.c.h()
            java.lang.String r4 = "LinkCrossRoomDataHolder.inst()"
            kotlin.jvm.internal.l.b(r3, r4)
            r2.d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkRandomView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ PkRandomView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    public final b getListener() {
        b bVar = this.f4857a;
        if (bVar == null) {
            l.c("listener");
        }
        return bVar;
    }

    public final void setListener(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "<set-?>");
        this.f4857a = bVar2;
    }

    /* compiled from: PkRandomView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkRandomView$Companion;", "", "()V", "EMOJI_ANIM_END_FRAME", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void update(boolean isEmptyFollowList, boolean needExpand, boolean init) {
        View view;
        HSImageView hSImageView;
        if (isEmptyFollowList && needExpand) {
            View view2 = this.f4858c;
            ConstraintLayout constraintLayout = view2 != null ? (ConstraintLayout) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.layout_no_followed, "id", "layout_no_followed")), ConstraintLayout.class, "com.byted.broadcast.lite") : null;
            l.b(constraintLayout, "itemView?.layout_no_followed");
            constraintLayout.setVisibility(0);
            View view3 = this.f4858c;
            PKListItemShadowView pKListItemShadowView = view3 != null ? (PKListItemShadowView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.sv_no_followed, "id", "sv_no_followed")), PKListItemShadowView.class, "com.byted.broadcast.lite") : null;
            l.b(pKListItemShadowView, "itemView?.sv_no_followed");
            pKListItemShadowView.setVisibility(0);
            View view4 = this.f4858c;
            ConstraintLayout constraintLayout2 = view4 != null ? (ConstraintLayout) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.layout_followed, "id", "layout_followed")), ConstraintLayout.class, "com.byted.broadcast.lite") : null;
            l.b(constraintLayout2, "itemView?.layout_followed");
            constraintLayout2.setVisibility(4);
        } else if (!isEmptyFollowList) {
            View view5 = this.f4858c;
            ConstraintLayout constraintLayout3 = view5 != null ? (ConstraintLayout) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.layout_no_followed, "id", "layout_no_followed")), ConstraintLayout.class, "com.byted.broadcast.lite") : null;
            l.b(constraintLayout3, "itemView?.layout_no_followed");
            constraintLayout3.setVisibility(8);
            View view6 = this.f4858c;
            PKListItemShadowView pKListItemShadowView2 = view6 != null ? (PKListItemShadowView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.sv_no_followed, "id", "sv_no_followed")), PKListItemShadowView.class, "com.byted.broadcast.lite") : null;
            l.b(pKListItemShadowView2, "itemView?.sv_no_followed");
            pKListItemShadowView2.setVisibility(8);
            View view7 = this.f4858c;
            ConstraintLayout constraintLayout4 = view7 != null ? (ConstraintLayout) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.layout_followed, "id", "layout_followed")), ConstraintLayout.class, "com.byted.broadcast.lite") : null;
            l.b(constraintLayout4, "itemView?.layout_followed");
            constraintLayout4.setVisibility(0);
        } else if (!needExpand) {
            View view8 = this.f4858c;
            ConstraintLayout constraintLayout5 = view8 != null ? (ConstraintLayout) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.layout_no_followed, "id", "layout_no_followed")), ConstraintLayout.class, "com.byted.broadcast.lite") : null;
            l.b(constraintLayout5, "itemView?.layout_no_followed");
            constraintLayout5.setVisibility(4);
            View view9 = this.f4858c;
            PKListItemShadowView pKListItemShadowView3 = view9 != null ? (PKListItemShadowView) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.sv_no_followed, "id", "sv_no_followed")), PKListItemShadowView.class, "com.byted.broadcast.lite") : null;
            l.b(pKListItemShadowView3, "itemView?.sv_no_followed");
            pKListItemShadowView3.setVisibility(4);
            View view10 = this.f4858c;
            ConstraintLayout constraintLayout6 = view10 != null ? (ConstraintLayout) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.layout_followed, "id", "layout_followed")), ConstraintLayout.class, "com.byted.broadcast.lite") : null;
            l.b(constraintLayout6, "itemView?.layout_followed");
            constraintLayout6.setVisibility(0);
        }
        if (init && (view = this.f4858c) != null && (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.anim_emoji, "id", "anim_emoji")), HSImageView.class, "com.byted.broadcast.lite")) != null) {
            hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse("http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_list_random_emoji_twice.webp")).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new c(), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j(), com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        }
        View view11 = this.f4858c;
        (view11 != null ? (ConstraintLayout) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.layout_no_followed, "id", "layout_no_followed")), ConstraintLayout.class, "com.byted.broadcast.lite") : null).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        View view12 = this.f4858c;
        (view12 != null ? (ConstraintLayout) ZeusTransformUtils.preCheckCast(view12.findViewById(ZeusTransformUtils.mapRes(R.id.layout_followed, "id", "layout_followed")), ConstraintLayout.class, "com.byted.broadcast.lite") : null).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PkRandomView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkRandomView$update$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFinalImageSet", "", "id", "", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        c() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                animatable2 = null;
            }
            com.facebook.fresco.animation.b.a aVar = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                aVar.c();
            }
            if (aVar != null) {
                aVar.a((com.facebook.fresco.animation.b.b) ZeusTransformUtils.preCheckCast(new a(aVar), com.facebook.fresco.animation.b.b.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: PkRandomView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/PkRandomView$update$1$onFinalImageSet$1", "Lcom/facebook/fresco/animation/drawable/BaseAnimationListener;", "lastFrame", "", "onAnimationFrame", "", "drawable", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "frameNumber", "onAnimationStart", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a extends com.facebook.fresco.animation.b.c {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.facebook.fresco.animation.b.a f4859a;

            /* renamed from: b, reason: collision with root package name */
            private int f4860b;

            a(com.facebook.fresco.animation.b.a aVar) {
                this.f4859a = aVar;
            }

            public void onAnimationStart(com.facebook.fresco.animation.b.a aVar) {
                this.f4860b = -1;
            }

            public void onAnimationFrame(com.facebook.fresco.animation.b.a aVar, int i) {
                if (i >= 59) {
                    this.f4859a.stop();
                }
                this.f4860b = i;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkRandomView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (com.bytedance.android.live.network.impl.c.f.a().c()) {
                return;
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put(NotificationCompat.CATEGORY_EVENT, "random click");
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a();
            l.b(a2, "AutoMatchManager.inst()");
            map.put("match_state", String.valueOf(a2.c()));
            Room room = PkRandomView.this.d.am;
            if (room != null) {
                map.put("targetRoom", room.getIdStr());
            }
            map.put("match_type", String.valueOf(PkRandomView.this.d.N));
            j.b().a("ttlive_pk", map);
            IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a3, "ServiceManager.getServic…eractService::class.java)");
            com.bytedance.android.live.liveinteract.api.e interactAudienceService = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService();
            l.b(interactAudienceService, "ServiceManager.getServic…).interactAudienceService");
            if (interactAudienceService.a()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_anchor_reject, "string", "ttlive_interact_audience_anchor_reject"));
            } else {
                PkRandomView.this.getListener().a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkRandomView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (com.bytedance.android.live.network.impl.c.f.a().c()) {
                return;
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put(NotificationCompat.CATEGORY_EVENT, "random click");
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a();
            l.b(a2, "AutoMatchManager.inst()");
            map.put("match_state", String.valueOf(a2.c()));
            Room room = PkRandomView.this.d.am;
            if (room != null) {
                map.put("targetRoom", room.getIdStr());
            }
            map.put("match_type", String.valueOf(PkRandomView.this.d.N));
            j.b().a("ttlive_pk", map);
            IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a3, "ServiceManager.getServic…eractService::class.java)");
            com.bytedance.android.live.liveinteract.api.e interactAudienceService = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService();
            l.b(interactAudienceService, "ServiceManager.getServic…).interactAudienceService");
            if (interactAudienceService.a()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_anchor_reject, "string", "ttlive_interact_audience_anchor_reject"));
            } else {
                PkRandomView.this.getListener().a();
            }
        }
    }
}
