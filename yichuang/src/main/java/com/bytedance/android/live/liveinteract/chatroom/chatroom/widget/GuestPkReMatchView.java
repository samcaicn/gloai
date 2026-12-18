package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatRadioButton;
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

/* compiled from: GuestPkReMatchView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/GuestPkReMatchView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mDataCenter", "mRoom", "initView", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GuestPkReMatchView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.ies.sdk.widgets.a f5338a;

    /* renamed from: b, reason: collision with root package name */
    private Room f5339b;

    /* renamed from: c, reason: collision with root package name */
    private HashMap f5340c;

    public View a(int i) {
        if (this.f5340c == null) {
            this.f5340c = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f5340c.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f5340c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GuestPkReMatchView(android.content.Context r3, com.bytedance.android.livesdkapi.depend.model.live.Room r4, com.bytedance.ies.sdk.widgets.a r5) {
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
            r2.f5339b = r4
            r2.f5338a = r5
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.GuestPkReMatchView.<init>(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.ies.sdk.widgets.a):void");
    }

    private final void a() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_rematch_finished, "layout", "ttlive_view_pk_rematch_finished"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        ((Button) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.finish_idl, "id", "finish_idl")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.ei;
        l.b(cVar, "LivePluginProperties.PK_REMATCH_SELECTED");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 0) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.idl, "id", "idl")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "idl");
            linearLayout.setVisibility(0);
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.matching, "id", "matching")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "matching");
            frameLayout.setVisibility(8);
        } else {
            com.bytedance.android.live.linkpk.c.h().N = 1;
            com.bytedance.android.live.linkpk.c.h().ah = true;
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().a(this.f5339b.getId());
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.idl, "id", "idl")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout2, "idl");
            linearLayout2.setVisibility(8);
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.matching, "id", "matching")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout2, "matching");
            frameLayout2.setVisibility(0);
            m.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.anim, "id", "anim")), HSImageView.class, "com.byted.broadcast.lite"), "http://lf1-dycdn-tos.pstatp.com/obj/live-android/dy_pk_rematch_loading.webp");
            new com.bytedance.android.live.liveinteract.pk.b.c(true, this.f5339b, com.bytedance.android.live.linkpk.c.h()).a("pk_room", "reinvite", true);
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("is_oncemore", "0");
            map.put("connection_type", "random_pk");
            h a2 = h.a();
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            l.b(h, "LinkCrossRoomDataHolder.inst()");
            a2.a("connection_invite", map, new Object[]{new i().a(300), h.l(), Room.class});
        }
        ((Button) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rematch, "id", "rematch")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((Button) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.finish_match, "id", "finish_match")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rb_layout, "id", "rb_layout")), LinearLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GuestPkReMatchView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.linkpk.c.h().ag = false;
            u uVar = new u(1);
            uVar.b = false;
            GuestPkReMatchView.this.f5338a.a("cmd_pk_state_change", uVar);
            com.bytedance.android.live.liveinteract.pk.b.c cVar = new com.bytedance.android.live.liveinteract.pk.b.c(true, GuestPkReMatchView.this.f5339b, com.bytedance.android.live.linkpk.c.h());
            cVar.a("pk_room", "end", true);
            cVar.a("pk_room");
            AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(GuestPkReMatchView.this.a(ZeusTransformUtils.mapRes(R.id.rb, "id", "rb")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            l.b(appCompatRadioButton, "rb");
            if (appCompatRadioButton.isChecked()) {
                com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.ei;
                l.b(cVar2, "LivePluginProperties.PK_REMATCH_SELECTED");
                cVar2.setValue(1);
            }
            com.bytedance.android.live.linkpk.c.h().ah = false;
            com.bytedance.android.live.linkpk.c.h().g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GuestPkReMatchView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.linkpk.c.h().ah = true;
            com.bytedance.android.live.linkpk.c.h().N = 1;
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().a(GuestPkReMatchView.this.f5339b.getId());
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(GuestPkReMatchView.this.a(ZeusTransformUtils.mapRes(R.id.idl, "id", "idl")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "idl");
            linearLayout.setVisibility(8);
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(GuestPkReMatchView.this.a(ZeusTransformUtils.mapRes(R.id.matching, "id", "matching")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "matching");
            frameLayout.setVisibility(0);
            m.a((HSImageView) ZeusTransformUtils.preCheckCast(GuestPkReMatchView.this.a(ZeusTransformUtils.mapRes(R.id.anim, "id", "anim")), HSImageView.class, "com.byted.broadcast.lite"), "http://lf1-dycdn-tos.pstatp.com/obj/live-android/dy_pk_rematch_loading.webp");
            new com.bytedance.android.live.liveinteract.pk.b.c(true, GuestPkReMatchView.this.f5339b, com.bytedance.android.live.linkpk.c.h()).a("pk_room", "reinvite", true);
            AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(GuestPkReMatchView.this.a(ZeusTransformUtils.mapRes(R.id.rb, "id", "rb")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            l.b(appCompatRadioButton, "rb");
            if (appCompatRadioButton.isChecked()) {
                com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.ei;
                l.b(cVar, "LivePluginProperties.PK_REMATCH_SELECTED");
                cVar.setValue(2);
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("is_oncemore", "0");
            map.put("connection_type", "random_pk");
            h a2 = h.a();
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            l.b(h, "LinkCrossRoomDataHolder.inst()");
            a2.a("connection_invite", map, new Object[]{new i().a(300), h.l(), Room.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GuestPkReMatchView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a.a().b();
            com.bytedance.android.live.linkpk.c.h().ah = false;
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a();
            u uVar = new u(1);
            uVar.b = false;
            GuestPkReMatchView.this.f5338a.a("cmd_pk_state_change", uVar);
            com.bytedance.android.live.liveinteract.pk.b.c cVar = new com.bytedance.android.live.liveinteract.pk.b.c(true, GuestPkReMatchView.this.f5339b, com.bytedance.android.live.linkpk.c.h());
            cVar.a("pk_room", "end", true);
            cVar.a("pk_room");
            com.bytedance.android.live.linkpk.c.h().g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GuestPkReMatchView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(GuestPkReMatchView.this.a(ZeusTransformUtils.mapRes(R.id.rb, "id", "rb")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            l.b(appCompatRadioButton, "rb");
            l.b((AppCompatRadioButton) ZeusTransformUtils.preCheckCast(GuestPkReMatchView.this.a(ZeusTransformUtils.mapRes(R.id.rb, "id", "rb")), AppCompatRadioButton.class, "com.byted.broadcast.lite"), "rb");
            appCompatRadioButton.setChecked(!r0.isChecked());
        }
    }
}
