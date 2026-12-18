package com.bytedance.android.live.liveinteract.multianchor.d_;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.InteractPkPrecisionMatchFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.i;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.liveinteract.plantform.ui.LinkNoScrollViewPager;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.JavaCalls;
import com.bytedance.common.utility.Lists;
import com.google.android.material.tabs.TabLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* compiled from: AnchorInteractContainerFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends b.AbstractC0119b<b.a> implements Observer<com.bytedance.ies.sdk.widgets.d>, LinkNoScrollViewPager.a {

    /* renamed from: a, reason: collision with root package name */
    private Room f5587a;

    /* renamed from: b, reason: collision with root package name */
    private LinkNoScrollViewPager f5588b;

    /* renamed from: c, reason: collision with root package name */
    private ViewGroup f5589c;
    private TextView d;
    private View e;
    private View f;
    private HSImageView g;
    private com.bytedance.ies.sdk.widgets.a h;
    private i i;
    private Fragment j;
    private TabLayout k;
    private final int l = 2;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 432.0f;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return "";
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public static a a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        a aVar2 = new a();
        aVar2.mDialog = bVar2;
        aVar2.h = aVar;
        aVar2.f5587a = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite");
        return aVar2;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_anchor_container, "layout", "ttlive_dialog_interact_anchor_container"), viewGroup, false, "com.byted.broadcast.lite");
        LinkNoScrollViewPager linkNoScrollViewPager = (LinkNoScrollViewPager) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), LinkNoScrollViewPager.class, "com.byted.broadcast.lite");
        this.f5588b = linkNoScrollViewPager;
        linkNoScrollViewPager.setScrollEnable(this);
        this.f5588b.setAdapter(new FragmentStatePagerAdapter(getFragmentManager()) { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.a.1
            @Override // androidx.viewpager.widget.PagerAdapter
            public int getCount() {
                return 2;
            }

            @Override // androidx.fragment.app.FragmentStatePagerAdapter
            public Fragment getItem(int i) {
                if (i == 0) {
                    if (a.this.i == null) {
                        a aVar = a.this;
                        aVar.i = i.a(aVar.mDialog, a.this.h);
                    }
                    return a.this.i;
                }
                if (a.this.j == null) {
                    a aVar2 = a.this;
                    aVar2.j = d.a(aVar2.mDialog, a.this.h);
                }
                return a.this.j;
            }
        });
        c();
        this.f5588b.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.a.2
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                super.onPageSelected(i);
                com.bytedance.android.live.linkpk.c.h().ay = i == 0;
                if (i == 0) {
                    a.this.e.setVisibility(8);
                    h.a().a("livesdk_pk_icon_click", new Object[]{a.this.f5587a});
                    if (a.this.i != null) {
                        a.this.i.f();
                        return;
                    }
                    return;
                }
                a.this.b();
                a.this.e.setVisibility(8);
                if (a.this.i != null) {
                    a.this.i.g();
                }
                a.this.d.setVisibility(8);
            }
        });
        if (d()) {
            b();
            this.f5588b.setCurrentItem(1);
            this.d.setVisibility(8);
        } else {
            h.a().a("livesdk_pk_icon_click", new Object[]{this.f5587a});
            this.f5588b.setCurrentItem(0);
        }
        for (int i = 0; i < 2; i++) {
            if (i == this.f5588b.getCurrentItem()) {
                a(this.k.getTabAt(i), true);
            } else {
                a(this.k.getTabAt(i), false);
            }
        }
        this.h.b("cmd_pk_precision_match_switch_change", this);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        String str;
        HashMap hashMap = new HashMap();
        g s = g.s();
        if (s == null) {
            str = null;
        } else if (s.f(16) || s.f(4)) {
            str = "PK";
        } else {
            str = s.k() == 0 ? ILivePushWrapper.ClickTypeWrapper.LIVE : "connection";
        }
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("room_status", str);
        }
        h.a().a("livesdk_connection_icon_click", hashMap, new Object[]{this.f5587a});
    }

    private void c() {
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_anchor_container_top, "layout", "ttlive_dialog_interact_anchor_container_top"), (ViewGroup) null, "com.byted.broadcast.lite"), ViewGroup.class, "com.byted.broadcast.lite");
        this.f5589c = viewGroup;
        this.k = (TabLayout) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.tab, "id", "tab")), TabLayout.class, "com.byted.broadcast.lite");
        this.e = this.f5589c.findViewById(ZeusTransformUtils.mapRes(R.id.feedback, "id", "feedback"));
        this.f = this.f5589c.findViewById(ZeusTransformUtils.mapRes(R.id.precision_match_setting, "id", "precision_match_setting"));
        this.g = (HSImageView) ZeusTransformUtils.preCheckCast(this.f5589c.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bells, "id", "iv_bells")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.f5589c.findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_tip, "id", "tv_link_tip")), TextView.class, "com.byted.broadcast.lite");
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_MULTI_LINKER_AUTO_MATCH_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.d.setVisibility(0);
            com.bytedance.android.livesdk.ao.b.bE.setValue(true);
        } else {
            this.d.setVisibility(8);
        }
        e();
        TabLayout tabLayout = this.k;
        tabLayout.addTab(tabLayout.newTab());
        TabLayout tabLayout2 = this.k;
        tabLayout2.addTab(tabLayout2.newTab());
        this.k.setupWithViewPager(this.f5588b);
        this.k.getTabAt(0).setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_container_pk, "string", "ttlive_interact_anchor_container_pk")));
        this.k.getTabAt(1).setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_container_anchor, "string", "ttlive_interact_anchor_container_anchor")));
        glide.a(this.f5589c.findViewById(ZeusTransformUtils.mapRes(R.id.set, "id", "set")), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_setting, "string", "ttlive_setting")));
        this.f5589c.findViewById(ZeusTransformUtils.mapRes(R.id.set, "id", "set")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.a.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.mDialog.a(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.a.a(a.this.mDialog));
            }
        });
        this.k.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.a.4
            public void onTabReselected(TabLayout.Tab tab) {
            }

            public void onTabSelected(TabLayout.Tab tab) {
                if (tab == null || tab.getText() == null) {
                    return;
                }
                a.this.a(tab, true);
            }

            public void onTabUnselected(TabLayout.Tab tab) {
                if (tab == null || tab.getText() == null) {
                    return;
                }
                a.this.a(tab, false);
            }
        });
        Object field = JavaCalls.getField(this.k.getTabAt(0), "view");
        if (ZeusTransformUtils.instanceOf(field, View.class)) {
            ((View) ZeusTransformUtils.preCheckCast(field, View.class, "com.byted.broadcast.lite")).setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.a.5
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        return a();
                    }
                    return true;
                }

                private boolean a() {
                    if (a.this.a()) {
                        a.this.k.getTabAt(0).select();
                        a.this.f5588b.setCurrentItem(0);
                        return false;
                    }
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_reject_pk_when_anchor, "string", "ttlive_interact_reject_pk_when_anchor"));
                    a.this.k.getTabAt(1).select();
                    a.this.f5588b.setCurrentItem(1);
                    return true;
                }
            });
        }
        this.f5589c.findViewById(ZeusTransformUtils.mapRes(R.id.feedback, "id", "feedback")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.a.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PkFeedbackDialog.a(false, ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom(), PkFeedbackDialog.f4617b, a.this.h, null).show(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), PkFeedbackDialog.f4616a);
                a.this.mDialog.dismiss();
            }
        });
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.-$$Lambda$a$ZAuBj7myakJ3fQybR7YgndlByzA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        h.a().a("livesdk_pk_match_bell_click", new Object[]{Room.class, s.class});
        if (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eP.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.ao.b.eP.setValue(true);
            f();
            HashMap hashMap = new HashMap();
            hashMap.put("accept_precision_match", true);
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.h.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(room.getId(), room.getOwner().getSecUid(), 6, hashMap).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.-$$Lambda$a$yym4-NXqSgEj6e8FlRXI80DOjxY
                    public final void accept(Object obj) {
                        a.this.a((com.bytedance.android.live.network.response.d) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.-$$Lambda$a$VPjwE5xlPApTYmfdZc7Xip6bGPk
                    public final void accept(Object obj) {
                        a.this.a((Throwable) obj);
                    }
                });
                return;
            }
            return;
        }
        this.mDialog.a(InteractPkPrecisionMatchFragment.f4949a.a(this.mDialog, this.h, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.eP.setValue(true);
        f();
        this.mDialog.a(InteractPkPrecisionMatchFragment.f4949a.a(this.mDialog, this.h, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        com.bytedance.android.livesdk.ao.b.eP.setValue(false);
        f();
        th.printStackTrace();
        this.mDialog.a(InteractPkPrecisionMatchFragment.f4949a.a(this.mDialog, this.h, true));
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_open_bells_failure, "string", "ttlive_interact_pk_precision_match_open_bells_failure"));
    }

    public boolean a() {
        if (this.f5588b.getCurrentItem() == 0) {
            return true;
        }
        return !d();
    }

    private boolean d() {
        if (g.s() != null && g.s().f(64)) {
            return true;
        }
        if (com.bytedance.android.live.liveinteract.plantform.a.i.f.a() == null) {
            return false;
        }
        com.bytedance.android.live.liveinteract.plantform.a.i a2 = com.bytedance.android.live.liveinteract.plantform.a.i.f.a();
        return (a2.f() == null || Lists.isEmpty(a2.f().j())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TabLayout.Tab tab, boolean z) {
        String trim = tab.getText().toString().trim();
        SpannableString spannableString = new SpannableString(trim);
        spannableString.setSpan(new StyleSpan(z ? 1 : 0), 0, trim.length(), 17);
        tab.setText(spannableString);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public ViewGroup getTopView() {
        return this.f5589c;
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        if (a2.equals("cmd_pk_precision_match_switch_change")) {
            f();
        }
    }

    private void e() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_ENABLE_PRECISION_MATCH.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.f.setVisibility(0);
            if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eP.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.g.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_precision_match_bells_on, "drawable", "ttlive_ic_pk_precision_match_bells_on"));
                return;
            } else {
                this.g.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_precision_match_bells_off, "drawable", "ttlive_ic_pk_precision_match_bells_off"));
                return;
            }
        }
        this.f.setVisibility(8);
    }

    private void f() {
        String b2 = br.b(System.currentTimeMillis());
        if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eT.getValue(), CharSequence.class, "com.byted.broadcast.lite"), b2)) {
            com.bytedance.android.livesdk.ao.b.eS.setValue(1);
            com.bytedance.android.livesdk.ao.b.eT.setValue(b2);
        } else {
            com.bytedance.android.livesdk.ao.b.eS.setValue(Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eS.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() + 1));
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eP.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.g.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_precision_match_bells_on, "drawable", "ttlive_ic_pk_precision_match_bells_on"));
            return;
        }
        this.g.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_precision_match_bells_off, "drawable", "ttlive_ic_pk_precision_match_bells_off"));
        if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eS.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
            this.g.postDelayed(new Runnable() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.-$$Lambda$a$Uw96bEzvVEpbLIF5t8pZRuNBVoI
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.g();
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        com.bytedance.android.live.liveinteract.plantform.utils.m.a(this.g, "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_precision_match_bells_off_swing.webp");
    }
}
