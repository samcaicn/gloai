package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.InteractPkPrecisionMatchFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.InteractPkPrecisionMatchInviteFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.i;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.l;
import com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkAdminInviteFragment;
import com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkGuestInviteFragment;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.message.model.bt;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/* compiled from: LinkDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends h implements m.b {

    /* renamed from: b, reason: collision with root package name */
    private b.AbstractC0119b f4879b;

    /* renamed from: c, reason: collision with root package name */
    private ViewGroup f4880c;
    private ViewGroup d;
    private ViewGroup e;
    private View f;
    private TextView g;
    private m.a h;
    private com.bytedance.ies.sdk.widgets.a i;
    private LifecycleOwner j;
    private C0115a m;
    private ValueAnimator n;
    private View o;
    private View p;
    private View q;
    private b.AbstractC0119b s;
    private Animation t;
    private Animation u;

    /* renamed from: a, reason: collision with root package name */
    private int f4878a = 0;
    private List<Runnable> k = new ArrayList();
    private Stack<b.AbstractC0119b> l = new Stack<>();
    private boolean r = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(boolean z) {
        return !z;
    }

    private void j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean m() {
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m.b
    public View b() {
        return null;
    }

    static /* synthetic */ LifecycleOwner a(a aVar, LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        aVar.j = lifecycleOwner2;
        return lifecycleOwner2;
    }

    public static C0115a a(com.bytedance.ies.sdk.widgets.a aVar, LifecycleOwner lifecycleOwner) {
        return new C0115a(aVar, (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_link_dialog, "style", "ttlive_live_interact_link_dialog"));
        this.h = new l();
        this.t = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_anchor_link_bottom_dialog_bg_in, "anim", "ttlive_anchor_link_bottom_dialog_bg_in"));
        this.u = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_anchor_link_bottom_dialog_bg_out, "anim", "ttlive_anchor_link_bottom_dialog_bg_out"));
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setCanceledOnTouchOutside(true);
        return onCreateDialog;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_dialog, "layout", "ttlive_fragment_interact_dialog"), viewGroup, false, "com.byted.broadcast.lite");
        this.o = inflate;
        this.g = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, "com.byted.broadcast.lite");
        this.d = (ViewGroup) ZeusTransformUtils.preCheckCast(this.o.findViewById(ZeusTransformUtils.mapRes(R.id.layout_left_view, "id", "layout_left_view")), ViewGroup.class, "com.byted.broadcast.lite");
        this.e = (ViewGroup) ZeusTransformUtils.preCheckCast(this.o.findViewById(ZeusTransformUtils.mapRes(R.id.layout_right_view, "id", "layout_right_view")), ViewGroup.class, "com.byted.broadcast.lite");
        this.f4880c = (ViewGroup) ZeusTransformUtils.preCheckCast(this.o.findViewById(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.p = this.o.findViewById(ZeusTransformUtils.mapRes(R.id.view_shadow, "id", "view_shadow"));
        View findViewById = this.o.findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside"));
        this.q = findViewById;
        findViewById.setAlpha(0.0f);
        this.q.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$a$ul4M2oXIiby-eT-8JhndUv9aEkU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.b(view);
            }
        });
        return this.o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (this.r) {
            k();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getChildFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$a$Cp7M0x9n1CGmTo9EENahxeMF0WQ
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                a.this.n();
            }
        });
        if (this.l.empty()) {
            g();
            if (((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
                i();
                j();
            }
        }
        com.bytedance.android.livesdk.ao.b.bp.setValue(getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_title_pk, "string", "ttlive_live_interact_title_pk")));
        setBottomSheetSlideProcessor(new g.c() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$a$VallF23frPP10Rwb50CWyagfOd4
            public /* synthetic */ boolean a(int i) {
                return g.c.-CC.$default$a(this, i);
            }

            public final boolean disableDragDown() {
                boolean m;
                m = a.m();
                return m;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        c(f());
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m.b
    public void dismiss() {
        h();
        super.dismiss();
    }

    public void onResume() {
        super.onResume();
        if (!Lists.isEmpty(this.k)) {
            Iterator<Runnable> it = this.k.iterator();
            while (it.hasNext()) {
                ((Runnable) ZeusTransformUtils.preCheckCast(it.next(), Runnable.class, "com.byted.broadcast.lite")).run();
            }
        }
        this.k.clear();
    }

    public void onDestroyView() {
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        super.onDestroyView();
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.l.removeAllElements();
    }

    public void onDestroy() {
        super.onDestroy();
        this.h.a();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m.b
    public void a() {
        if (getDialog() == null || this.l.isEmpty()) {
            return;
        }
        this.r = true;
        a(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$a$LxdriKuxo_9I5t1ZsffNBgE0D7U
            @Override // java.lang.Runnable
            public final void run() {
                a.this.l();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        d(null);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m.b
    public void a(final b.AbstractC0119b abstractC0119b) {
        if (getDialog() == null || abstractC0119b == null) {
            return;
        }
        this.r = true;
        a(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$a$hMw7tA_K3EglZV9mrIQ7ct2rpMY
            @Override // java.lang.Runnable
            public final void run() {
                a.this.g(abstractC0119b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(b.AbstractC0119b abstractC0119b) {
        if (this.l.isEmpty() || !((b.AbstractC0119b) ZeusTransformUtils.preCheckCast(this.l.peek(), b.AbstractC0119b.class, "com.byted.broadcast.lite")).getFragmentTag().equals(abstractC0119b.getFragmentTag())) {
            d(abstractC0119b);
        }
    }

    private b.AbstractC0119b f() {
        if (this.l.empty()) {
            return null;
        }
        return (b.AbstractC0119b) ZeusTransformUtils.preCheckCast(this.l.peek(), b.AbstractC0119b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m.b
    public View c() {
        if (this.f == null) {
            AutoRTLImageView autoRTLImageView = new AutoRTLImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            autoRTLImageView.setLayoutParams(new ViewGroup.LayoutParams(an.a(32.0f), an.a(32.0f)));
            autoRTLImageView.setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_btn_back, "drawable", "ttlive_ic_btn_back")));
            autoRTLImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$a$xxYSA_nmQEju4r_TQbdJRbljReo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(view);
                }
            });
            this.f = autoRTLImageView;
            com.bytedance.android.livesdk.LiveAccessibilityHelper.a(autoRTLImageView, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_back, "string", "ttlive_label_back")), true);
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m.b
    public Room d() {
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        return currentRoom == null ? new Room() : currentRoom;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m.b
    public void a(final boolean z) {
        this.r = z;
        setCancelable(z);
        setBottomSheetSlideProcessor(new g.c() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$a$7BfQX_OLC5YIMN_h6vUxZcpXqrE
            public /* synthetic */ boolean a(int i) {
                return g.c.-CC.$default$a(this, i);
            }

            public final boolean disableDragDown() {
                boolean b2;
                b2 = a.b(z);
                return b2;
            }
        });
    }

    public boolean onBackPressed() {
        if (this.l.isEmpty()) {
            return false;
        }
        if (((b.AbstractC0119b) ZeusTransformUtils.preCheckCast(this.l.peek(), b.AbstractC0119b.class, "com.byted.broadcast.lite")).getLeftButtonView() != null) {
            ((b.AbstractC0119b) ZeusTransformUtils.preCheckCast(this.l.peek(), b.AbstractC0119b.class, "com.byted.broadcast.lite")).getLeftButtonView().performClick();
            return true;
        }
        if (this.l.size() != 1) {
            return false;
        }
        if (this.r) {
            i();
        }
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m.b
    public LifecycleOwner e() {
        return this.j;
    }

    public void a(String str) {
        UIUtils.setText(this.g, str);
    }

    private void g() {
        b.AbstractC0119b abstractC0119b = this.f4879b;
        if (abstractC0119b != null) {
            a(abstractC0119b);
            return;
        }
        int i = this.f4878a;
        if (i == 0) {
            a((b.AbstractC0119b) com.bytedance.android.live.liveinteract.plantform.e.a.a(this, this.i));
            return;
        }
        if (i == 1) {
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                if (!TextUtils.isEmpty(this.m.f)) {
                    this.m.f = getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_invite, "string", "ttlive_live_interact_pk_invite"));
                }
                com.bytedance.android.live.linkpk.c.h().ay = com.bytedance.android.live.linkpk.c.h().j != 0;
                if (this.m.h == null || this.m.h.a() == null || this.m.h.a().inviteRoom == null) {
                    return;
                }
                c.b a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.b.a(this, this.i, this.m.h);
                this.s = a2;
                a((b.AbstractC0119b) a2);
                return;
            }
            if (this.m.h != null) {
                if (this.m.h.a() != null) {
                    C0115a c0115a = this.m;
                    c0115a.f = c0115a.h.a().theme;
                }
                C0115a c0115a2 = this.m;
                c0115a2.e = c0115a2.h.b;
            }
            if (!TextUtils.isEmpty(this.m.f)) {
                this.m.f = getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_random, "string", "ttlive_live_interact_pk_random"));
            }
            if (this.m.f4884c != null) {
                a((b.AbstractC0119b) com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.d.a(this, 1, this.m.f, this.m.f4884c, this.m.e, 0L, this.i, (int) com.bytedance.android.live.linkpk.c.h().Q));
                return;
            }
            return;
        }
        if (i == 7) {
            a((b.AbstractC0119b) VideoTalkAdminInviteFragment.newInstance(this, this.i, this.m.i, this.m.m, this.m.j));
            return;
        }
        if (i == 17) {
            a((b.AbstractC0119b) VideoTalkGuestInviteFragment.newInstance(this, this.i, this.m.m));
            return;
        }
        if (i == 9) {
            a((b.AbstractC0119b) com.bytedance.android.live.liveinteract.plantform.e.a.a(this, this.i));
            return;
        }
        if (i == 10) {
            if (d().isLiveTypeAudio()) {
                a((b.AbstractC0119b) i.a(this, this.i));
                return;
            } else if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_PK_ANCHOR_PANEL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                a((b.AbstractC0119b) com.bytedance.android.live.liveinteract.multianchor.d.b.a(this, this.i));
                return;
            } else {
                a((b.AbstractC0119b) com.bytedance.android.live.liveinteract.multianchor.d.a.a(this, this.i));
                return;
            }
        }
        switch (i) {
            case 12:
                a((b.AbstractC0119b) InteractPkPrecisionMatchInviteFragment.f5000a.a(this, this.i, 1, this.m.k));
                return;
            case 13:
                a((b.AbstractC0119b) InteractPkPrecisionMatchInviteFragment.f5000a.a(this, this.i, 2, null));
                return;
            case 14:
                a((b.AbstractC0119b) InteractPkPrecisionMatchFragment.f4949a.a(this, this.i, this.m.l));
                return;
            case 15:
                a((b.AbstractC0119b) com.bytedance.android.live.liveinteract.interact.audience.c.v2.b.a(this, this.i));
                return;
            default:
                return;
        }
    }

    private void c(b.AbstractC0119b abstractC0119b) {
        if (getDialog() == null || abstractC0119b == null || !abstractC0119b.isViewValid()) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.o.findViewById(ZeusTransformUtils.mapRes(R.id.frame_center, "id", "frame_center")), FrameLayout.class, "com.byted.broadcast.lite");
        if (abstractC0119b.getTopView() != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(abstractC0119b.getTopView(), abstractC0119b.getTopLayoutParam());
            this.g.setVisibility(8);
        } else {
            this.g.setVisibility(0);
            frameLayout.removeAllViews();
            this.g.setText(abstractC0119b.getTitle());
        }
        this.d.removeAllViews();
        this.e.removeAllViews();
        if (abstractC0119b.getLeftButtonView() != null) {
            this.d.addView(abstractC0119b.getLeftButtonView());
        }
        if (abstractC0119b.getRightButtonView() != null) {
            this.e.addView(abstractC0119b.getRightButtonView());
        }
    }

    private void d(final b.AbstractC0119b abstractC0119b) {
        a(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$a$LmpNF3uHb2LPdna2QlOB1_f1zp0
            @Override // java.lang.Runnable
            public final void run() {
                a.this.f(abstractC0119b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(b.AbstractC0119b abstractC0119b) {
        h();
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
        if (!this.l.empty()) {
            beginTransaction.setCustomAnimations(ZeusTransformUtils.mapRes(R.anim.ttlive_fragment_slide_enter, "anim", "ttlive_fragment_slide_enter"), ZeusTransformUtils.mapRes(R.anim.ttlive_fragment_slide_exit, "anim", "ttlive_fragment_slide_exit"), ZeusTransformUtils.mapRes(R.anim.ttlive_fragment_slide_enter, "anim", "ttlive_fragment_slide_enter"), ZeusTransformUtils.mapRes(R.anim.ttlive_fragment_slide_exit, "anim", "ttlive_fragment_slide_exit"));
        }
        if (abstractC0119b != null) {
            a((Fragment) abstractC0119b);
            beginTransaction.add(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container"), abstractC0119b);
            beginTransaction.addToBackStack("link_dialog");
            this.l.add(abstractC0119b);
        } else {
            childFragmentManager.popBackStack();
            Fragment findFragmentById = childFragmentManager.findFragmentById(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container"));
            if (findFragmentById != null) {
                beginTransaction.remove(findFragmentById);
            }
            this.l.pop();
            a((Fragment) abstractC0119b);
        }
        beginTransaction.commitAllowingStateLoss();
        e(abstractC0119b);
    }

    private void a(Fragment fragment) {
        if (fragment != null) {
            if (this.l.empty() || ((b.AbstractC0119b) ZeusTransformUtils.preCheckCast(this.l.peek(), b.AbstractC0119b.class, "com.byted.broadcast.lite")).getView() == null) {
                return;
            }
            ((b.AbstractC0119b) ZeusTransformUtils.preCheckCast(this.l.peek(), b.AbstractC0119b.class, "com.byted.broadcast.lite")).getView().setVisibility(8);
            return;
        }
        if (this.l.empty() || ((b.AbstractC0119b) ZeusTransformUtils.preCheckCast(this.l.peek(), b.AbstractC0119b.class, "com.byted.broadcast.lite")).getView() == null) {
            return;
        }
        ((b.AbstractC0119b) ZeusTransformUtils.preCheckCast(this.l.peek(), b.AbstractC0119b.class, "com.byted.broadcast.lite")).getView().setVisibility(0);
    }

    private void e(b.AbstractC0119b abstractC0119b) {
        if (abstractC0119b == null && (this.l.isEmpty() || (abstractC0119b = (b.AbstractC0119b) ZeusTransformUtils.preCheckCast(this.l.peek(), b.AbstractC0119b.class, "com.byted.broadcast.lite")) == null)) {
            return;
        }
        int a2 = an.a(abstractC0119b.getHeight());
        final ViewGroup.LayoutParams layoutParams = this.f4880c.getLayoutParams();
        if (!this.l.empty()) {
            int i = layoutParams.height;
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.n.removeAllListeners();
                this.n.cancel();
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(i, a2);
            this.n = ofInt;
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$a$37J1aoXZhlJ4rnx6xkD1rMjMNlU
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    a.this.a(layoutParams, valueAnimator2);
                }
            });
            this.n.setDuration(300L).start();
        } else {
            layoutParams.height = a2;
            this.f4880c.setLayoutParams(layoutParams);
        }
        this.f4880c.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        layoutParams.height = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.f4880c.setLayoutParams(layoutParams);
    }

    private void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (isResumed()) {
            runnable2.run();
        } else {
            this.k.add(runnable2);
        }
    }

    private void h() {
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog = getDialog();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (dialog == null || context == null || (currentFocus = getDialog().getCurrentFocus()) == null || (inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(context.getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite")) == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    private void i() {
        b.AbstractC0119b abstractC0119b;
        if (this.f4878a == 1 && (abstractC0119b = this.s) != null) {
            if (ZeusTransformUtils.instanceOf(abstractC0119b, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.b.class)) {
                ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.b) ZeusTransformUtils.preCheckCast(this.s, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.b.class, "com.byted.broadcast.lite")).b();
            } else if (ZeusTransformUtils.instanceOf(this.s, com.bytedance.android.live.liveinteract.multianchor.d.c.class)) {
                ((com.bytedance.android.live.liveinteract.multianchor.d.c) ZeusTransformUtils.preCheckCast(this.s, com.bytedance.android.live.liveinteract.multianchor.d.c.class, "com.byted.broadcast.lite")).a();
            }
        }
        dismiss();
    }

    /* compiled from: LinkDialog.java */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class C0115a {

        /* renamed from: a, reason: collision with root package name */
        private com.bytedance.ies.sdk.widgets.a f4882a;

        /* renamed from: b, reason: collision with root package name */
        private LifecycleOwner f4883b;

        /* renamed from: c, reason: collision with root package name */
        private User f4884c;
        private Room d;
        private long e;
        private String f;
        private LinkAutoMatchModel g;
        private ch h;
        private int i;
        private int j;
        private bt k;
        private boolean l;
        private String m;

        private C0115a(com.bytedance.ies.sdk.widgets.a aVar, LifecycleOwner lifecycleOwner) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            this.f4882a = aVar;
            this.f4883b = lifecycleOwner2;
        }

        public a a(LinkAutoMatchModel linkAutoMatchModel) {
            this.g = linkAutoMatchModel;
            return a(2);
        }

        public a a() {
            return a(10);
        }

        public a a(int i, String str, int i2) {
            this.i = i;
            this.m = str;
            this.j = i2;
            return a(7);
        }

        public a a(String str) {
            this.m = str;
            return a(17);
        }

        public a a(int i, String str) {
            this.i = i;
            this.m = str;
            return a(11);
        }

        public a b() {
            return a(15);
        }

        public a c() {
            return a(9);
        }

        public a a(Room room, ch chVar) {
            a a2 = a(1);
            this.d = room;
            if (room != null) {
                this.f4884c = room.getOwner();
            }
            this.h = chVar;
            return a2;
        }

        public a a(bt btVar) {
            a a2 = a(12);
            this.k = btVar;
            return a2;
        }

        public a d() {
            return a(13);
        }

        public a a(boolean z) {
            a a2 = a(14);
            this.l = z;
            return a2;
        }

        public a e() {
            a aVar = new a();
            aVar.m = this;
            a.a(aVar, this.f4883b);
            aVar.i = this.f4882a;
            return aVar;
        }

        private a a(int i) {
            a aVar = new a();
            aVar.m = this;
            a.a(aVar, this.f4883b);
            aVar.i = this.f4882a;
            aVar.f4878a = i;
            return aVar;
        }
    }

    public void b(b.AbstractC0119b abstractC0119b) {
        this.f4879b = abstractC0119b;
    }

    private void k() {
        this.q.startAnimation(this.u);
        this.u.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                a.this.dismiss();
            }
        });
    }
}
