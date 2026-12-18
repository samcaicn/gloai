package com.bytedance.android.live.liveinteract.interact.audience;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWindow;
import com.bytedance.android.live.liveinteract.interact.audience.ui.InteractAudienceAlertWindow;
import com.bytedance.android.live.liveinteract.plantform.a.e;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: InteractAudienceVideoWindowManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends h.d implements Observer<com.bytedance.ies.sdk.widgets.d>, a.InterfaceC0110a, glide.a, InteractAudienceGuestWindow.a {
    private int A;
    private View B;
    private TextView C;
    private LottieAnimationView D;
    private LifecycleOwner E;
    private List<String> F;
    private com.bytedance.android.livesdkapi.base.Observer<Integer> G;
    private Observer<com.bytedance.ies.sdk.widgets.d> H;
    private View.OnLayoutChangeListener I;

    /* renamed from: a, reason: collision with root package name */
    public int f5485a;

    /* renamed from: b, reason: collision with root package name */
    public int f5486b;

    /* renamed from: c, reason: collision with root package name */
    private FragmentActivity f5487c;
    private FrameLayout d;
    private View e;
    private TextView f;
    private List<InteractAudienceGuestWindow> g;
    private List<InteractAudienceAlertWindow> h;
    private SurfaceView i;
    private InteractAudienceGuestWindow j;
    private h<com.bytedance.android.live.liveinteract.plantform.model.d> k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private f r;
    private com.bytedance.android.live.liveinteract.api.c_.f s;
    private Room t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private SeiAppData y;
    private com.bytedance.ies.sdk.widgets.a z;

    public void onTicketUpdated(String str, long j) {
    }

    public void onUserStateChanged(String str, String str2, boolean z) {
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar != null && "data_intimate_chat_support_send_gift_to_linker".equals(dVar.a())) {
            boolean booleanValue = dVar.b() != null ? ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false;
            Iterator<InteractAudienceGuestWindow> it = this.g.iterator();
            while (it.hasNext()) {
                ((InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(it.next(), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite")).setIsOpenSendGift(booleanValue);
            }
        }
    }

    public d(Room room, boolean z, FrameLayout frameLayout, h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar, FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner) {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.w = false;
        this.x = true;
        this.A = 0;
        this.F = new ArrayList();
        this.G = new com.bytedance.android.livesdkapi.base.Observer<Integer>() { // from class: com.bytedance.android.live.liveinteract.interact.audience.d.1
            public /* synthetic */ void onChanged(Object obj) {
                a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
            }

            public void a(Integer num) {
                if (d.this.D == null || d.this.C == null) {
                    return;
                }
                if (num.intValue() != 1) {
                    d.this.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest_no_bg, "drawable", "ttlive_ic_audience_guest_no_bg"), 1.0f);
                    d.this.C.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_apply, "string", "ttlive_live_interact_apply")));
                } else {
                    com.bytedance.android.live.liveinteract.plantform.g.h.a(((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(LiveSettingKeys.ASSET_ANIM_ID_MAP.getValue(), com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).e, d.this.D, d.this.E);
                    d.this.C.setText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_window_applying_2, "string", "ttlive_anchor_link_window_applying_2")));
                }
            }
        };
        this.H = new Observer() { // from class: com.bytedance.android.live.liveinteract.interact.audience.-$$Lambda$d$uTYugm9LjLsS_hLQspsTpxsSuoo
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                d.this.b((com.bytedance.ies.sdk.widgets.d) obj);
            }
        };
        this.I = new View.OnLayoutChangeListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.d.2
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i4 == i8 || d.this.y == null) {
                    return;
                }
                d dVar = d.this;
                dVar.onSeiUpdated(dVar.y);
            }
        };
        this.f5487c = fragmentActivity2;
        this.t = room;
        this.v = z;
        this.d = frameLayout;
        this.k = hVar2;
        hVar2.a(this);
        this.s = new com.bytedance.android.live.liveinteract.api.c_.f(this);
        this.E = lifecycleOwner2;
        this.r = new f(room, hVar2, this);
        Resources resources = ZeusTransformUtils.getResources(this.f5487c, "com.byted.broadcast.lite");
        this.l = resources.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_interact_window_width, "dimen", "ttlive_interact_window_width"));
        this.m = resources.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_interact_window_height, "dimen", "ttlive_interact_window_height"));
        this.n = (int) UIUtils.dip2Px(this.f5487c, 4.0f);
    }

    public void a(boolean z) {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.liveinteract.api.b.b.a(true, h()));
        this.x = z;
        this.u = true;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_interact_wait_apply, "layout", "ttlive_view_interact_wait_apply"), this.d, false, "com.byted.broadcast.lite"), TextView.class, "com.byted.broadcast.lite");
        this.f = textView;
        textView.setVisibility(4);
        this.d.addView(this.f);
        this.r.a();
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b(this.G);
        k();
        this.d.addOnLayoutChangeListener(this.I);
        this.A = 0;
        e();
        this.z.b("data_link_state", this);
    }

    private void e() {
        this.q = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1.0f);
        this.o = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f);
        this.p = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 32.0f);
        View inflate = ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_window_apply, "layout", "ttlive_view_window_apply"), (ViewGroup) null, "com.byted.broadcast.lite");
        this.B = inflate;
        this.D = (LottieAnimationView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.apply_iv, "id", "apply_iv")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.C = (TextView) ZeusTransformUtils.preCheckCast(this.B.findViewById(ZeusTransformUtils.mapRes(R.id.apply_title, "id", "apply_title")), TextView.class, "com.byted.broadcast.lite");
        this.B.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.android.live.linkpk.d.h().r = "live_on_show";
                if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.e()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_function_not_supported, "string", "ttlive_function_not_supported"));
                } else if (e.b.a() != null) {
                    e.b.a().a(2, com.bytedance.android.live.liveinteract.plantform.c.a.b, "video_apply_container_click");
                }
            }
        });
    }

    public void a() {
        View view = this.e;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public void b() {
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public void c() {
        this.u = false;
        this.d.removeOnLayoutChangeListener(this.I);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(this.G);
        this.r.b();
        this.d.removeAllViews();
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.liveinteract.api.b.b.a(false, 0));
        this.z.a("cmd_interact_player_view_change", new com.bytedance.android.live.liveinteract.api.b.b.a(false, 0));
        this.z.c("data_audio_chat_support_send_gift_to_linker", this.H);
        this.A = 0;
        this.z.a(this);
    }

    public void b(boolean z) {
        if (z == this.x) {
            return;
        }
        this.x = z;
        j();
        this.d.removeView(this.i);
        this.d.removeView(this.B);
        this.f5485a = 0;
        this.f5486b = 0;
    }

    public void a(String str) {
        if (this.x && this.u) {
            this.s.a(str);
        }
    }

    public void onOnlineListChanged(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.x) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            Iterator<InteractAudienceGuestWindow> it2 = this.g.iterator();
            while (true) {
                if (it2.hasNext()) {
                    InteractAudienceGuestWindow interactAudienceGuestWindow = (InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(it2.next(), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite");
                    if (TextUtils.equals(dVar.d(), interactAudienceGuestWindow.getO().c())) {
                        interactAudienceGuestWindow.getO().a(dVar);
                        arrayList.add(interactAudienceGuestWindow);
                        this.g.remove(interactAudienceGuestWindow);
                        break;
                    }
                }
            }
        }
        arrayList.addAll(this.g);
        this.g = arrayList;
        i();
        k();
    }

    public void onWaitingListChanged(List<com.bytedance.android.live.liveinteract.plantform.model.d> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.v || ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            if (Lists.isEmpty(list2)) {
                this.z.a("data_interact_number_dot_show", "");
                return;
            }
            int i2 = 0;
            if (this.v) {
                if (com.bytedance.android.live.liveinteract.plantform.a.d.a_.a() != null) {
                    i2 = com.bytedance.android.live.liveinteract.plantform.a.d.a_.a().getLinkUserCenter().e().size();
                }
            } else if (com.bytedance.android.live.liveinteract.plantform.a.c.a.a() != null) {
                i2 = com.bytedance.android.live.liveinteract.plantform.a.c.a.a().getLinkUserCenter().e().size();
            }
            String valueOf = String.valueOf(i2);
            if (i2 > 99) {
                valueOf = "99+";
            }
            this.z.a("data_interact_number_dot_show", i2 > 0 ? valueOf : "");
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [android.content.Context, androidx.fragment.app.FragmentActivity] */
    public void onUserLeaved(String str, String str2) {
        InteractAudienceGuestWindow a2;
        com.bytedance.android.live.liveinteract.plantform.model.d e;
        if (this.x || !this.u || (a2 = a(str, str2)) == null) {
            return;
        }
        String id = this.t.getOwner().getId();
        if (a2.getO() != null && a2.getO().b() != id && (e = a2.getO().e()) != null && e.a() != null) {
            if (this.F.contains(e.a().getId())) {
                this.F.clear();
            } else {
                var r0 = this.f5487c;
                com.bytedance.android.live.uikit.c.a.a((Context) r0, r0.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_leave_interact, "string", "ttlive_live_interact_leave_interact"), new Object[]{e.a().getNickName()}));
            }
        }
        a(a2);
    }

    @Override // com.bytedance.android.live.liveinteract.api.data.a_.a_.a.InterfaceC0110a
    public boolean isVersionSupported(int i) {
        return this.x && i == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b6 A[RETURN] */
    @Override // com.bytedance.android.live.liveinteract.api.data.a_.a_.a.InterfaceC0110a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData r21) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.d.onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData):void");
    }

    private void a(LiveMode liveMode, FrameLayout.LayoutParams layoutParams) {
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(0, 0);
        layoutParams2.height = this.p;
        layoutParams2.width = layoutParams.width - this.q;
        if (liveMode == LiveMode.THIRD_PARTY) {
            layoutParams2.rightMargin = layoutParams.rightMargin;
            layoutParams2.bottomMargin = layoutParams.bottomMargin + this.o + layoutParams.height;
            layoutParams2.gravity = 85;
        } else {
            layoutParams2.rightMargin = layoutParams.rightMargin;
            layoutParams2.bottomMargin = layoutParams.bottomMargin + this.o + layoutParams.height;
            layoutParams2.gravity = 85;
        }
        this.d.addView(this.B, layoutParams2);
    }

    public static FrameLayout.LayoutParams a(int i, int i2, int i3, int i4, SeiRegion seiRegion) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        float f = i3;
        float f2 = i / f;
        float f3 = i4;
        float f4 = i2 / f3;
        if (f2 <= f4) {
            f2 = f4;
        }
        float f5 = f3 * f2;
        double d = f * f2;
        int x = (int) (((1.0d - seiRegion.getX()) - seiRegion.getWidth()) * d);
        double d2 = f5;
        int y = (int) (((1.0d - seiRegion.getY()) - seiRegion.getHeight()) * d2);
        int width = (int) ((d * seiRegion.getWidth()) + 0.5d);
        int height = (int) ((d2 * seiRegion.getHeight()) + 0.5d);
        layoutParams.width = width;
        layoutParams.height = height;
        layoutParams.rightMargin = x;
        layoutParams.bottomMargin = y;
        layoutParams.gravity = 85;
        return layoutParams;
    }

    public FrameLayout.LayoutParams a(int i, int i2, int i3, int i4, SeiRegion seiRegion, int i5) {
        Rect rect;
        int i6;
        i iVar = (i) ZeusTransformUtils.preCheckCast(j.a(Integer.valueOf(this.z.hashCode()), i.class), i.class, "com.byted.broadcast.lite");
        Rect rect2 = new Rect();
        this.d.getGlobalVisibleRect(rect2);
        if (iVar != null) {
            i6 = ((com.bytedance.android.livesdk.chatroom.widget.f) ZeusTransformUtils.preCheckCast(iVar.o().c(), com.bytedance.android.livesdk.chatroom.widget.f.class, "com.byted.broadcast.lite")).b();
            rect = ((com.bytedance.android.livesdk.chatroom.widget.f) ZeusTransformUtils.preCheckCast(iVar.o().c(), com.bytedance.android.livesdk.chatroom.widget.f.class, "com.byted.broadcast.lite")).a();
        } else {
            com.bytedance.android.live.core.b_.a.e("InteractAudienceVideoWindowManager", "getOBSSeiLayoutParams roomContext is null");
            rect = null;
            i6 = 0;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        if (i6 > 0 && this.w) {
            if (TextUtils.equals(this.t.getAudienceLinkOpt(), "1")) {
                int a2 = an.a(106.0f);
                layoutParams.gravity = 8388693;
                layoutParams.bottomMargin = ((this.n + an.a(112.0f)) * i5) + a2;
                layoutParams.rightMargin = an.a(12.0f);
                layoutParams.width = an.a(112.0f);
                layoutParams.height = an.a(112.0f);
                return layoutParams;
            }
            float f = i3;
            int i7 = (int) ((i * i4) / f);
            float f2 = i / f;
            float f3 = i4;
            float f4 = i7 / f3;
            if (f2 <= f4) {
                f2 = f4;
            }
            float f5 = f3 * f2;
            double d = f * f2;
            int x = (int) (d * ((1.0d - seiRegion.getX()) - seiRegion.getWidth()));
            double d2 = f5;
            int y = (int) (d2 * ((1.0d - seiRegion.getY()) - seiRegion.getHeight()));
            int width = (int) ((d * seiRegion.getWidth()) + 0.5d);
            int height = (int) ((d2 * seiRegion.getHeight()) + 0.5d);
            layoutParams.width = width;
            layoutParams.height = height;
            layoutParams.rightMargin = x;
            layoutParams.bottomMargin = y + ((i2 - i7) - i6);
            layoutParams.gravity = 85;
        } else if (this.w) {
            float f6 = i3;
            float f7 = i / f6;
            float f8 = i4;
            float f9 = i2 / f8;
            if (f7 <= f9) {
                f7 = f9;
            }
            float f10 = f8 * f7;
            double d3 = f6 * f7;
            int x2 = (int) (((1.0d - seiRegion.getX()) - seiRegion.getWidth()) * d3);
            double d4 = f10;
            int y2 = (int) (d4 * ((1.0d - seiRegion.getY()) - seiRegion.getHeight()));
            int width2 = (int) ((d3 * seiRegion.getWidth()) + 0.5d);
            int height2 = (int) ((d4 * seiRegion.getHeight()) + 0.5d);
            layoutParams.width = width2;
            layoutParams.height = height2;
            layoutParams.rightMargin = x2;
            layoutParams.bottomMargin = y2;
            layoutParams.gravity = 85;
        } else {
            if (TextUtils.equals(this.t.getAudienceLinkOpt(), "1")) {
                int a3 = an.a(62.0f);
                int a4 = an.a(85.0f);
                layoutParams.gravity = 8388691;
                layoutParams.bottomMargin = ((this.n + an.a(112.0f)) * i5) + a3;
                layoutParams.leftMargin = a4;
                layoutParams.width = an.a(112.0f);
                layoutParams.height = an.a(112.0f);
                return layoutParams;
            }
            int a5 = an.a();
            double d5 = (int) ((a5 * i3) / i4);
            int x3 = (int) (((1.0d - seiRegion.getX()) - seiRegion.getWidth()) * d5);
            double d6 = a5;
            int y3 = (int) (d6 * ((1.0d - seiRegion.getY()) - seiRegion.getHeight()));
            int width3 = (int) ((d5 * seiRegion.getWidth()) + 0.5d);
            int height3 = (int) ((d6 * seiRegion.getHeight()) + 0.5d);
            int i8 = rect != null ? rect2.right - rect.right : 0;
            layoutParams.width = width3;
            layoutParams.height = height3;
            layoutParams.rightMargin = x3 + i8;
            layoutParams.bottomMargin = y3;
            layoutParams.gravity = 85;
        }
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, float f) {
        this.D.clearAnimation();
        this.D.setBackgroundResource(0);
        this.D.setImageResource(i);
        this.D.setAlpha(f);
    }

    public void a(String str, View view, int i, int i2) {
        FrameLayout.LayoutParams a2;
        if (this.x || !this.u) {
            return;
        }
        if (TextUtils.equals(str, com.bytedance.android.live.linkpk.d.h().i())) {
            this.f5485a = i;
            this.f5486b = i2;
            if (this.w) {
                if ((i2 >= i && !this.t.isThirdParty) || (this.t.isThirdParty && this.t.getStreamUrlExtraSafely().getHeight() >= this.t.getStreamUrlExtraSafely().getWidth())) {
                    a2 = new FrameLayout.LayoutParams(-1, -1);
                } else {
                    int b2 = an.b();
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b2, (i2 * b2) / i);
                    i iVar = (i) ZeusTransformUtils.preCheckCast(j.a(Integer.valueOf(this.z.hashCode()), i.class), i.class, "com.byted.broadcast.lite");
                    layoutParams.topMargin = iVar != null ? ((com.bytedance.android.livesdk.chatroom.widget.f) ZeusTransformUtils.preCheckCast(iVar.o().c(), com.bytedance.android.livesdk.chatroom.widget.f.class, "com.byted.broadcast.lite")).b() : 0;
                    a2 = layoutParams;
                }
            } else {
                a2 = a(i, i2);
            }
            view.setLayoutParams(a2);
            this.d.removeView(this.i);
            if (ZeusTransformUtils.instanceOf(view, SurfaceView.class)) {
                this.i = (SurfaceView) ZeusTransformUtils.preCheckCast(view, SurfaceView.class, "com.byted.broadcast.lite");
                ((SurfaceView) ZeusTransformUtils.preCheckCast(view, SurfaceView.class, "com.byted.broadcast.lite")).setZOrderMediaOverlay(false);
            }
            this.i.setVisibility(0);
            this.d.addView(this.i, 0);
            f();
            return;
        }
        InteractAudienceGuestWindow a3 = a("", str);
        if (a3 != null) {
            a(a3);
        }
        InteractAudienceGuestWindow a4 = a("", str, true);
        if (a4 == null) {
            return;
        }
        if (!this.v && TextUtils.equals(str, com.bytedance.android.live.linkpk.d.h().d)) {
            this.j = a4;
        }
        if (view != null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(this.l, this.m));
            if (ZeusTransformUtils.instanceOf(view, SurfaceView.class)) {
                ((SurfaceView) ZeusTransformUtils.preCheckCast(view, SurfaceView.class, "com.byted.broadcast.lite")).setZOrderMediaOverlay(true);
            }
            a4.a(view);
        }
        User b3 = this.k.b(str);
        Iterator<InteractAudienceAlertWindow> it = this.h.iterator();
        while (it.hasNext()) {
            InteractAudienceAlertWindow interactAudienceAlertWindow = (InteractAudienceAlertWindow) ZeusTransformUtils.preCheckCast(it.next(), InteractAudienceAlertWindow.class, "com.byted.broadcast.lite");
            if (b3 != null && interactAudienceAlertWindow.getF5495a() != null && TextUtils.equals(b3.getId(), interactAudienceAlertWindow.getF5495a().getId())) {
                it.remove();
                interactAudienceAlertWindow.c();
            }
        }
        b(a4);
        if (this.v && InteractAudienceAbConfig.f5377a.b()) {
            a4.a();
        }
        onOnlineListChanged(this.k.c());
    }

    private void f() {
        this.e = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_anchor_pause_mask, "layout", "ttlive_anchor_pause_mask"), (ViewGroup) null, "com.byted.broadcast.lite");
        this.e.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.d.addView(this.e);
        this.e.setVisibility(8);
    }

    private FrameLayout.LayoutParams a(int i, int i2) {
        int measuredWidth = this.d.getMeasuredWidth();
        int measuredHeight = this.d.getMeasuredHeight();
        if (measuredHeight == 0 || measuredWidth == 0 || i == 0 || i2 == 0) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((measuredHeight * i) / i2, -1);
        layoutParams.gravity = 1;
        layoutParams.leftMargin = g() * (-1);
        return layoutParams;
    }

    private int g() {
        if (n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.w, false)) {
            return an.c() / 2;
        }
        return 0;
    }

    private InteractAudienceGuestWindow a(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return null;
        }
        InteractAudienceGuestWindow interactAudienceGuestWindow = new InteractAudienceGuestWindow(this.f5487c, this.r.a(str, str2), this, this.z);
        interactAudienceGuestWindow.b(!z);
        return interactAudienceGuestWindow;
    }

    public InteractAudienceGuestWindow a(String str, String str2) {
        Iterator<InteractAudienceGuestWindow> it = this.g.iterator();
        while (it.hasNext()) {
            InteractAudienceGuestWindow interactAudienceGuestWindow = (InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(it.next(), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(str) && TextUtils.equals(interactAudienceGuestWindow.getO().b(), str)) {
                return interactAudienceGuestWindow;
            }
            if (!TextUtils.isEmpty(str2) && TextUtils.equals(interactAudienceGuestWindow.getO().c(), str2)) {
                return interactAudienceGuestWindow;
            }
        }
        return null;
    }

    private void b(InteractAudienceGuestWindow interactAudienceGuestWindow) {
        com.bytedance.ies.sdk.widgets.a aVar = this.z;
        if (aVar != null && interactAudienceGuestWindow != null) {
            interactAudienceGuestWindow.setIsOpenSendGift(((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_intimate_chat_support_send_gift_to_linker", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
        this.d.addView(interactAudienceGuestWindow);
        this.g.add(interactAudienceGuestWindow);
    }

    public void a(InteractAudienceGuestWindow interactAudienceGuestWindow) {
        if (interactAudienceGuestWindow == this.j) {
            this.j = null;
        }
        this.d.removeView(interactAudienceGuestWindow);
        this.g.remove(interactAudienceGuestWindow);
        i();
        k();
    }

    private int h() {
        Iterator<InteractAudienceGuestWindow> it = this.g.iterator();
        int i = 0;
        while (it.hasNext()) {
            InteractAudienceGuestWindow interactAudienceGuestWindow = (InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(it.next(), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite");
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(interactAudienceGuestWindow.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams != null) {
                if (layoutParams.rightMargin == 0 && layoutParams.leftMargin != 0) {
                    i = Math.max(i, UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(interactAudienceGuestWindow.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) - layoutParams.leftMargin);
                } else {
                    i = Math.max(i, layoutParams.width + layoutParams.rightMargin);
                }
            }
        }
        return i;
    }

    private void i() {
        com.bytedance.android.live.liveinteract.plantform.model.d e;
        int size = this.g.size();
        if (this.v || this.w) {
            int dip2Px = (int) UIUtils.dip2Px(this.f5487c, 84.0f);
            int dip2Px2 = (int) UIUtils.dip2Px(this.f5487c, 12.0f);
            if (this.g.size() == 2 && (e = ((InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(this.g.get(1), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite")).getO().e()) != null && e.i) {
                this.g.add(0, (InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(this.g.remove(1), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite"));
            }
            for (int i = 0; i < size; i++) {
                InteractAudienceGuestWindow interactAudienceGuestWindow = (InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(this.g.get(i), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite");
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(interactAudienceGuestWindow.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = ((this.n + this.m) * i) + dip2Px;
                layoutParams.rightMargin = dip2Px2;
                layoutParams.width = this.l;
                layoutParams.height = this.m;
                interactAudienceGuestWindow.setLayoutParams(layoutParams);
            }
            int min = Math.min(2 - this.g.size(), this.h.size());
            if (this.v && InteractAudienceAbConfig.f5377a.b()) {
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    InteractAudienceAlertWindow interactAudienceAlertWindow = (InteractAudienceAlertWindow) ZeusTransformUtils.preCheckCast(this.h.get(i2), InteractAudienceAlertWindow.class, "com.byted.broadcast.lite");
                    if (i2 < min) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(interactAudienceAlertWindow.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                        if (layoutParams2 == null) {
                            layoutParams2 = new FrameLayout.LayoutParams(this.l, this.m);
                        }
                        layoutParams2.gravity = 8388693;
                        layoutParams2.bottomMargin = ((i2 + size) * (this.n + this.m)) + dip2Px;
                        layoutParams2.rightMargin = dip2Px2;
                        layoutParams2.width = this.l;
                        layoutParams2.height = this.m;
                        interactAudienceAlertWindow.setLayoutParams(layoutParams2);
                        interactAudienceAlertWindow.a(-this.l, dip2Px2);
                    } else {
                        ViewParent parent = interactAudienceAlertWindow.getParent();
                        FrameLayout frameLayout = this.d;
                        if (parent == frameLayout) {
                            frameLayout.removeView(interactAudienceAlertWindow);
                        }
                    }
                }
                if (min >= 0 && min < this.h.size()) {
                    while (min < this.h.size()) {
                        this.h.remove(min);
                        min++;
                    }
                }
            }
            if (size >= 1) {
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(((InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(this.g.get(size - 1), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite")).getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite"), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.B.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams4 != null) {
                    layoutParams4.gravity = 85;
                    layoutParams4.bottomMargin = layoutParams3.bottomMargin + this.p + layoutParams3.height;
                    layoutParams4.rightMargin = layoutParams3.rightMargin;
                    layoutParams4.width = this.m - this.q;
                    this.B.setLayoutParams(layoutParams4);
                }
            }
        } else {
            int dip2Px3 = (int) UIUtils.dip2Px(this.f5487c, 60.0f);
            int dip2Px4 = ((int) UIUtils.dip2Px(this.f5487c, 14.0f)) + c(true);
            for (int i3 = 0; i3 < size; i3++) {
                InteractAudienceGuestWindow interactAudienceGuestWindow2 = (InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(this.g.get(i3), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite");
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(interactAudienceGuestWindow2.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams5.gravity = 83;
                layoutParams5.bottomMargin = ((this.n + this.m) * i3) + dip2Px3;
                layoutParams5.leftMargin = dip2Px4;
                layoutParams5.width = this.l;
                layoutParams5.height = this.m;
                interactAudienceGuestWindow2.setLayoutParams(layoutParams5);
            }
            if (size >= 1) {
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(((InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(this.g.get(size - 1), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite")).getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite"), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.B.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams7 != null) {
                    layoutParams7.gravity = 83;
                    layoutParams7.bottomMargin = layoutParams6.bottomMargin + this.p + layoutParams6.height;
                    layoutParams7.leftMargin = layoutParams6.leftMargin;
                    layoutParams7.width = this.m - this.q;
                    this.B.setLayoutParams(layoutParams7);
                }
            }
        }
        if (Lists.isEmpty(this.g) && Lists.isEmpty(this.h)) {
            this.z.a("cmd_interact_player_view_change", new com.bytedance.android.live.liveinteract.api.b.b.a(false, 0));
        } else {
            this.z.a("cmd_interact_player_view_change", new com.bytedance.android.live.liveinteract.api.b.b.a(true, h()));
        }
    }

    private int c(boolean z) {
        if (this.f5485a == 0 || this.f5486b == 0) {
            return 0;
        }
        return ((this.d.getWidth() - ((an.a() * this.f5485a) / this.f5486b)) / 2) + (g() * (z ? -1 : 1));
    }

    private void j() {
        Iterator<InteractAudienceGuestWindow> it = this.g.iterator();
        while (it.hasNext()) {
            this.d.removeView((InteractAudienceGuestWindow) ZeusTransformUtils.preCheckCast(it.next(), InteractAudienceGuestWindow.class, "com.byted.broadcast.lite"));
        }
        this.g.clear();
    }

    private void k() {
        if (Lists.isEmpty(this.g) && Lists.isEmpty(this.h)) {
            com.bytedance.android.live.liveinteract.plantform.g.d.a("window view change:false , width0");
            this.z.a("cmd_interact_player_view_change", new com.bytedance.android.live.liveinteract.api.b.b.a(false, 0));
            return;
        }
        int h = h();
        com.bytedance.android.live.liveinteract.plantform.g.d.a("window view change:true , width" + h);
        this.z.a("cmd_interact_player_view_change", new com.bytedance.android.live.liveinteract.api.b.b.a(true, h));
    }

    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.z = aVar;
        if (aVar != null) {
            aVar.a("data_intimate_chat_support_send_gift_to_linker", this.H);
            this.w = ((Boolean) ZeusTransformUtils.preCheckCast(this.z.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
    }

    public void b(String str) {
        this.F.add(str);
    }

    public void a(ch chVar) {
        if (chVar == null || chVar.r == null || chVar.r.b == null) {
            return;
        }
        int i = chVar.r.a;
        User user = chVar.r.b;
        if (i == 0) {
            return;
        }
        Iterator<InteractAudienceAlertWindow> it = this.h.iterator();
        while (it.hasNext()) {
            InteractAudienceAlertWindow interactAudienceAlertWindow = (InteractAudienceAlertWindow) ZeusTransformUtils.preCheckCast(it.next(), InteractAudienceAlertWindow.class, "com.byted.broadcast.lite");
            if (interactAudienceAlertWindow.getF5495a() != null && TextUtils.equals(interactAudienceAlertWindow.getF5495a().getId(), user.getId())) {
                if (i == 2) {
                    it.remove();
                    this.d.removeView(interactAudienceAlertWindow);
                    i();
                    return;
                }
                return;
            }
        }
        if (i != 2 && this.g.size() < 2 && InteractAudienceAbConfig.f5377a.b()) {
            final User user2 = chVar.r.b;
            final InteractAudienceAlertWindow interactAudienceAlertWindow2 = new InteractAudienceAlertWindow((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            if (this.h.size() > 0 && this.h.size() == 2 - this.g.size()) {
                InteractAudienceAlertWindow interactAudienceAlertWindow3 = (InteractAudienceAlertWindow) ZeusTransformUtils.preCheckCast(this.h.remove(0), InteractAudienceAlertWindow.class, "com.byted.broadcast.lite");
                ViewParent parent = interactAudienceAlertWindow3.getParent();
                FrameLayout frameLayout = this.d;
                if (parent == frameLayout) {
                    frameLayout.removeView(interactAudienceAlertWindow3);
                }
            }
            interactAudienceAlertWindow2.setAcceptClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.-$$Lambda$d$wkZswwYvK4MrzEnazN6StM5_sO0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.this.a(interactAudienceAlertWindow2, view);
                }
            });
            interactAudienceAlertWindow2.a(user2);
            interactAudienceAlertWindow2.setCloseListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.-$$Lambda$d$hFoQSqCyLphfnmC1bEihRhJ2gN8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.this.a(interactAudienceAlertWindow2, user2, view);
                }
            });
            this.d.addView(interactAudienceAlertWindow2);
            this.h.add(interactAudienceAlertWindow2);
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InteractAudienceAlertWindow interactAudienceAlertWindow, View view) {
        if (this.h.indexOf(interactAudienceAlertWindow) == 1 && this.h.size() == 2 && !((InteractAudienceAlertWindow) ZeusTransformUtils.preCheckCast(this.h.get(0), InteractAudienceAlertWindow.class, "com.byted.broadcast.lite")).getF5497c()) {
            ((InteractAudienceAlertWindow) ZeusTransformUtils.preCheckCast(this.h.get(0), InteractAudienceAlertWindow.class, "com.byted.broadcast.lite")).a(this.m + this.n);
            ((InteractAudienceAlertWindow) ZeusTransformUtils.preCheckCast(this.h.get(1), InteractAudienceAlertWindow.class, "com.byted.broadcast.lite")).a(-(this.m + this.n));
            Collections.swap(this.h, 0, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InteractAudienceAlertWindow interactAudienceAlertWindow, User user, View view) {
        this.h.remove(interactAudienceAlertWindow);
        interactAudienceAlertWindow.b();
        InteractAudienceAnchorLog.f5395a.a(user.getId(), "click");
    }

    public SurfaceView d() {
        return this.i;
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.a() == null || dVar.b() == null || !TextUtils.equals(dVar.a(), "data_link_state")) {
            return;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(dVar.a(0), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (l.b(intValue, 4) || l.b(intValue, 64)) {
            Iterator<InteractAudienceAlertWindow> it = this.h.iterator();
            while (it.hasNext()) {
                InteractAudienceAlertWindow interactAudienceAlertWindow = (InteractAudienceAlertWindow) ZeusTransformUtils.preCheckCast(it.next(), InteractAudienceAlertWindow.class, "com.byted.broadcast.lite");
                ViewParent parent = interactAudienceAlertWindow.getParent();
                FrameLayout frameLayout = this.d;
                if (parent == frameLayout) {
                    frameLayout.removeView(interactAudienceAlertWindow);
                    if (interactAudienceAlertWindow.getF5495a() != null) {
                        InteractAudienceAnchorLog.f5395a.a(interactAudienceAlertWindow.getF5495a().getId(), PkFeedbackDialog.f4617b);
                    }
                }
            }
            this.h.clear();
        }
    }
}
