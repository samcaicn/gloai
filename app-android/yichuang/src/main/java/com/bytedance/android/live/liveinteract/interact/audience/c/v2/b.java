package com.bytedance.android.live.liveinteract.interact.audience.c.v2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.plantform.a.c;
import com.bytedance.android.live.liveinteract.plantform.a.d;
import com.bytedance.android.live.liveinteract.plantform.a.e;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.f;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

/* compiled from: InteractAudienceContainerFragmentV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends b.AbstractC0119b<b.a> {

    /* renamed from: a, reason: collision with root package name */
    private a f5457a;

    /* renamed from: b, reason: collision with root package name */
    private g f5458b;
    private boolean d;
    private View e;
    private TextView f;
    private View g;
    private InteractAudienceOpenFragment h;
    private InteractAudienceListFragmentV2 i;

    /* renamed from: c, reason: collision with root package name */
    private final CompositeDisposable f5459c = new CompositeDisposable();
    private Observer<Integer> j = new Observer<Integer>() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.b.1
        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public void a(Integer num) {
            b.this.a(num.intValue());
        }
    };

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 432.0f;
    }

    public static b a(m.b bVar, a aVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        b bVar3 = new b();
        bVar3.mDialog = bVar2;
        bVar3.f5457a = aVar;
        bVar3.f5458b = g.-CC.s();
        bVar3.d = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        return bVar3;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_audience_panel, "layout", "ttlive_fragment_interact_audience_panel"), viewGroup, false, "com.byted.broadcast.lite");
        this.h = new InteractAudienceOpenFragment();
        this.i = InteractAudienceListFragmentV2.a(this.mDialog, this.f5457a);
        FragmentTransaction add = getChildFragmentManager().beginTransaction().add(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container"), this.h).add(ZeusTransformUtils.mapRes(R.id.fragment_container, "id", "fragment_container"), (Fragment) this.i);
        if (d()) {
            add.hide(this.h);
        } else {
            add.hide(this.i);
        }
        add.commitAllowingStateLoss();
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_interact_audience_panel_new_right_layout, "layout", "ttlive_view_interact_audience_panel_new_right_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
        this.e = inflate2;
        inflate2.setVisibility(4);
        this.f = (TextView) ZeusTransformUtils.preCheckCast(this.e.findViewById(ZeusTransformUtils.mapRes(R.id.admin_operation, "id", "admin_operation")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = this.e.findViewById(ZeusTransformUtils.mapRes(R.id.interact_setting_icon, "id", "interact_setting_icon"));
        this.g = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$b$clb0_bkeidViICPOdir0lHH1mQY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.this.c(view);
            }
        });
        if (!this.d) {
            a();
        }
        this.f5459c.add(com.bytedance.android.livesdk.ak.a.a().a(v.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$b$M2rRpQjugC0q_pGX0UBobCGlRZw
            public final void accept(Object obj) {
                b.this.a((v) obj);
            }
        }));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        this.mDialog.a(g.a(this.mDialog, this.f5457a));
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (d.a.a() != null) {
            d.a.a().getLinkUserCenter().f();
        }
        if (c.a.a() != null) {
            c.a.a().getLinkUserCenter().f();
        }
        ((y) ZeusTransformUtils.preCheckCast(Observable.timer(300L, TimeUnit.MILLISECONDS).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$b$DoaOIlD4MRI3-g7579RWVQPM9ys
            public final void accept(Object obj) {
                b.this.a((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        this.f5457a.a("data_interact_number_dot_show", "");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (d()) {
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(4);
        }
    }

    private void a() {
        a(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.a.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue());
        this.g.setVisibility(4);
        this.f.setVisibility(0);
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$b$HaqQmvztIS4r3dz2H-5OdLTM-2Q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.this.b(view);
            }
        });
        com.bytedance.android.live.liveinteract.api.a.a.a.a().b(this.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (e.b.a() == null) {
            return;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.a.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 0) {
            this.mDialog.dismiss();
            e.b.a().a(g.-CC.s().p() ? 1 : 2, com.bytedance.android.live.liveinteract.plantform.c.a.a, "audience_admin_operate_click");
        } else if (intValue == 1) {
            e.b.a().d();
        } else {
            if (intValue != 2) {
                return;
            }
            com.bytedance.android.live.linkpk.d.h().t = "";
            e.b.a().e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (i == 0) {
            this.f.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_apply, "string", "ttlive_live_interact_apply"));
        } else if (i == 1) {
            this.f.setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_cancel_apply, "string", "ttlive_interact_audience_cancel_apply"));
        } else {
            if (i != 2) {
                return;
            }
            this.f.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_disconnect, "string", "ttlive_live_interact_disconnect"));
        }
    }

    private void b() {
        if (!this.d) {
            if (this.mDialog != null) {
                this.mDialog.dismiss();
            }
        } else {
            getChildFragmentManager().beginTransaction().show(this.h).hide(this.i).commitAllowingStateLoss();
            this.i.c();
            this.e.setVisibility(4);
        }
    }

    private void c() {
        getChildFragmentManager().beginTransaction().show(this.i).hide(this.h).commitAllowingStateLoss();
        this.i.b(true);
        this.e.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(v vVar) {
        if (vVar.a == 14) {
            c();
        } else if (vVar.a == 15) {
            b();
        }
    }

    private boolean d() {
        g gVar = this.f5458b;
        return gVar != null && gVar.f(2);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_title_audience, "string", "ttlive_live_interact_title_audience"));
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f5459c.dispose();
        com.bytedance.android.live.liveinteract.api.a.a.a.a().a(this.j);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getLeftButtonView() {
        if (!this.d || getFragmentManager().getBackStackEntryCount() == 1) {
            return null;
        }
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        autoRTLImageView.setLayoutParams(new RelativeLayout.LayoutParams(an.a(32.0f), an.a(32.0f)));
        autoRTLImageView.setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_back, "drawable", "ttlive_ic_pk_back")));
        autoRTLImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$b$KWTqDTlfCsgOmJ5Q-FuK8l8CHWs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.this.a(view);
            }
        });
        f.a(autoRTLImageView, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_back, "string", "ttlive_label_back")), true);
        return autoRTLImageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.mDialog.a();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getRightButtonView() {
        return this.e;
    }
}
