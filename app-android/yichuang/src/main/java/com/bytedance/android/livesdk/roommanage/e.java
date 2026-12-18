package com.bytedance.android.livesdk.roommanage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.uikit.recyclerview.a;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.ui.LoadingPlaceHolderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

/* compiled from: LiveRoomManageListDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends Dialog {
    private int a;
    private long b;
    private String c;
    private int d;
    private String e;
    private boolean f;
    private TextView g;
    private TextView h;
    private RecyclerView i;
    private LoadingStatusView j;
    private boolean k;
    private CompositeDisposable l;
    private com.bytedance.android.livesdk.admin.c.a m;
    private com.bytedance.android.livesdk.admin.d.a n;
    private int o;
    private com.bytedance.android.livesdk.admin.e.a p;
    private String q;
    private int r;
    private boolean s;
    private long t;
    private com.bytedance.android.livesdk.kickout.a u;
    private com.bytedance.android.livesdk.kickout.c.a v;
    private com.bytedance.android.livesdk.kickout.b w;
    private a.a x;

    static /* synthetic */ int l(e eVar) {
        int i = eVar.r;
        eVar.r = i + 1;
        return i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(android.content.Context r4, int r5, long r6, java.lang.String r8, boolean r9) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "style"
            if (r9 == 0) goto L13
            int r1 = com.byted.broadcast.lite.R.style.ttlive_LiveProfileDialog
            java.lang.String r2 = "ttlive_LiveProfileDialog"
            goto L17
        L13:
            int r1 = com.byted.broadcast.lite.R.style.ttlive_CommonRightDialog
            java.lang.String r2 = "ttlive_CommonRightDialog"
        L17:
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r0, r2)
            r3.<init>(r4, r0)
            io.reactivex.disposables.CompositeDisposable r4 = new io.reactivex.disposables.CompositeDisposable
            r4.<init>()
            r3.l = r4
            r4 = 10
            r3.o = r4
            com.bytedance.android.livesdk.roommanage.e$3 r4 = new com.bytedance.android.livesdk.roommanage.e$3
            r4.<init>()
            r3.p = r4
            com.bytedance.android.livesdk.roommanage.e$4 r4 = new com.bytedance.android.livesdk.roommanage.e$4
            r4.<init>()
            r3.w = r4
            com.bytedance.android.livesdk.roommanage.e$5 r4 = new com.bytedance.android.livesdk.roommanage.e$5
            r4.<init>()
            r3.x = r4
            r3.k = r9
            r3.a = r5
            r3.b = r6
            r3.c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.roommanage.e.<init>(android.content.Context, int, long, java.lang.String, boolean):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_room_manage_list_layout, "layout", "ttlive_dialog_room_manage_list_layout"));
        a();
        if (this.k) {
            window.setLayout(-1, -2);
            window.setGravity(80);
        } else {
            window.setGravity(5);
            window.setLayout(-2, -1);
        }
        window.setBackgroundDrawableResource(android.R.color.transparent);
        window.setDimAmount(0.0f);
    }

    private void a() {
        this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.room_manage_list_title, "id", "room_manage_list_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.room_manage_sub_title, "id", "room_manage_sub_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.room_manage_list_content, "id", "room_manage_list_content")), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = (LoadingStatusView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.room_manage_list_status_view, "id", "room_manage_list_status_view")), LoadingStatusView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i.setLayoutManager(new SSLinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1, false));
        int i = this.a;
        if (1 == i) {
            this.d = ZeusTransformUtils.mapRes(R.string.ttlive_live_empty_manager_list_hint, "string", "ttlive_live_empty_manager_list_hint");
            this.e = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_admin_list, "string", "ttlive_admin_list"));
            this.m = new com.bytedance.android.livesdk.admin.c.a(this.p);
            com.bytedance.android.livesdk.admin.d.a aVar = new com.bytedance.android.livesdk.admin.d.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.c, this.b);
            this.n = aVar;
            this.i.setAdapter(aVar);
            c();
        } else {
            if (2 == i) {
                this.q = "activity_banned_talk";
                this.d = ZeusTransformUtils.mapRes(R.string.ttlive_live_empty_silence_list_hint, "string", "ttlive_live_empty_silence_list_hint");
                this.e = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_banedspeak_list, "string", "ttlive_banedspeak_list"));
            } else if (3 == i) {
                this.q = "activity_kick_out";
                this.d = ZeusTransformUtils.mapRes(R.string.ttlive_live_empty_kick_list_hint, "string", "ttlive_live_empty_kick_list_hint");
                this.e = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_setting_block_list, "string", "ttlive_setting_block_list"));
            }
            com.bytedance.android.livesdk.kickout.a aVar2 = new com.bytedance.android.livesdk.kickout.a();
            this.u = aVar2;
            aVar2.a(this.w);
            com.bytedance.android.livesdk.kickout.c.a aVar3 = new com.bytedance.android.livesdk.kickout.c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.q, this.b, this.c);
            this.v = aVar3;
            this.i.setAdapter(aVar3);
            this.v.a(this.x);
            this.r = 0;
            this.t = this.b;
            d();
        }
        this.g.setText(this.e);
        b();
        a(com.bytedance.android.livesdk.admin.a.a.class);
        a(com.bytedance.android.livesdk.kickout.a_.a.class);
        a(com.bytedance.android.livesdk.kickout.a_.b.class);
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
    }

    private <T> void a(Class<T> cls) {
        this.l.add(com.bytedance.android.livesdk.ak.a.a().a(cls).subscribe(new Consumer<T>() { // from class: com.bytedance.android.livesdk.roommanage.e.1
            public void accept(T t) throws Exception {
                if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.livesdk.admin.a.a.class)) {
                    e.this.a((com.bytedance.android.livesdk.admin.a.a) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.admin.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.livesdk.kickout.a_.a.class)) {
                    e.this.a((com.bytedance.android.livesdk.kickout.a_.a) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.kickout.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } else if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.livesdk.kickout.a_.b.class)) {
                    e.this.a((com.bytedance.android.livesdk.kickout.a_.b) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.kickout.a_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }));
    }

    private void b() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_loading_error, "layout", "ttlive_layout_loading_error"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.roommanage.e.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (1 == e.this.a) {
                    e.this.c();
                } else {
                    e.this.d();
                }
            }
        });
        ae b = new ae((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_admin_place_holder_empty, "drawable", "ttlive_ic_admin_place_holder_empty")).a("你暂未设置管理员").b("点击用户资料卡的\"管理\"项即可进行设置");
        b.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.j.setBuilder(LoadingStatusView.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(b).c(inflate).b(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_default_list_progressbar_size, "dimen", "ttlive_default_list_progressbar_size"))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
        } else {
            this.j.c();
            this.m.a(this.c, this.b);
        }
    }

    public void a(com.bytedance.android.livesdk.admin.a.a aVar) {
        com.bytedance.android.livesdk.admin.d.a aVar2;
        if (!this.f || aVar == null || aVar.a() || (aVar2 = this.n) == null) {
            return;
        }
        aVar2.a(aVar.b());
        this.h.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_admin_my_list, "string", "ttlive_admin_my_list"), Integer.valueOf(this.n.getItemCount()), Integer.valueOf(this.o)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            this.j.e();
        } else {
            com.bytedance.android.livesdk.kickout.a aVar = this.u;
            if (aVar != null) {
                aVar.a(this.t, this.q, this.r, 20);
            }
        }
    }

    public void a(com.bytedance.android.livesdk.kickout.a_.b bVar) {
        com.bytedance.android.livesdk.kickout.c.a aVar;
        if (!this.f || bVar == null || bVar.a() || (aVar = this.v) == null) {
            return;
        }
        aVar.a(bVar.b());
    }

    public void a(com.bytedance.android.livesdk.kickout.a_.a aVar) {
        com.bytedance.android.livesdk.kickout.c.a aVar2;
        if (!this.f || aVar == null || aVar.a() || (aVar2 = this.v) == null) {
            return;
        }
        aVar2.a(aVar.b());
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = false;
        this.l.dispose();
    }
}
