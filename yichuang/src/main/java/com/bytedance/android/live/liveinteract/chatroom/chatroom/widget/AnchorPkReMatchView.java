package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.utils.m;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnchorPkReMatchView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0011\u001a\u00020\u0012H\u0002R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/AnchorPkReMatchView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "logger", "Lcom/bytedance/android/live/liveinteract/pk/logger/ReMatchLogger;", "getLogger", "()Lcom/bytedance/android/live/liveinteract/pk/logger/ReMatchLogger;", "setLogger", "(Lcom/bytedance/android/live/liveinteract/pk/logger/ReMatchLogger;)V", "mDataCenter", "mRoom", "initView", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnchorPkReMatchView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private Room f5334a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.ies.sdk.widgets.a f5335b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.android.live.liveinteract.pk.b.c f5336c;
    private HashMap d;

    public View a(int i) {
        if (this.d == null) {
            this.d = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: getLogger, reason: from getter */
    public final com.bytedance.android.live.liveinteract.pk.b.c getF5336c() {
        return this.f5336c;
    }

    public final void setLogger(com.bytedance.android.live.liveinteract.pk.b.c cVar) {
        l.d(cVar, "<set-?>");
        this.f5336c = cVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AnchorPkReMatchView(android.content.Context r3, com.bytedance.android.livesdkapi.depend.model.live.Room r4, com.bytedance.ies.sdk.widgets.a r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "room"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r3)
            r2.f5334a = r4
            r2.f5335b = r5
            com.bytedance.android.live.liveinteract.pk.b.c r3 = new com.bytedance.android.live.liveinteract.pk.b.c
            com.bytedance.android.live.linkpk.c r5 = com.bytedance.android.live.linkpk.c.h()
            r0 = 1
            r3.<init>(r0, r4, r5)
            r2.f5336c = r3
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.AnchorPkReMatchView.<init>(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.ies.sdk.widgets.a):void");
    }

    private final void a() {
        com.bytedance.android.live.linkpk.c.h().N = 1;
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_rematch_finisher, "layout", "ttlive_view_pk_rematch_finisher"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().a(this.f5334a.getId());
        com.bytedance.android.live.linkpk.c.h().ah = true;
        ((Button) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        m.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.anim, "id", "anim")), HSImageView.class, "com.byted.broadcast.lite"), "http://lf1-dycdn-tos.pstatp.com/obj/live-android/dy_pk_rematch_loading.webp");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("is_oncemore", "0");
        map.put("connection_type", "random_pk");
        h a2 = h.a();
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        l.b(h, "LinkCrossRoomDataHolder.inst()");
        a2.a("connection_invite", map, new Object[]{new i().a(300), h.l(), Room.class});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorPkReMatchView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().b();
            AnchorPkReMatchView.this.getF5336c().a("pk_room", "end", true);
            AnchorPkReMatchView.this.getF5336c().a("pk_room");
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a();
            u uVar = new u(1);
            uVar.b = false;
            AnchorPkReMatchView.this.f5335b.a("cmd_pk_state_change", uVar);
            com.bytedance.android.live.linkpk.c.h().ah = false;
            com.bytedance.android.live.linkpk.c.h().g();
        }
    }
}
