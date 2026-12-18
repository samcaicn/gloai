package glide.r_.a.p;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.faceunity.fulivedemo.utils.OnMultiClickListener;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.CustomizeFunAdapter;
import com.luxin.yichuang.adapter.FloatTaibenAdapter;
import com.luxin.yichuang.adapter.FloatTitleTabAdapter;
import com.luxin.yichuang.adapter.LsShowBgAdapter;
import com.luxin.yichuang.adapter.LsShowThemeAdapter;
import com.luxin.yichuang.adapter.MyViewPagerAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.ControlCustomizeBean;
import com.luxin.yichuang.bean.FloatTitleTabBean;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.LiveTaibenListBean;
import com.luxin.yichuang.bean.LiveUseVipBean;
import com.luxin.yichuang.event.ControlThemeInfoEvent;
import com.luxin.yichuang.net.requestBean.LiveTaibenRequest;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.CameraActivity;
import com.luxin.yichuang.ui.act.MainActivity;
import com.luxin.yichuang.view.AutoHeightViewPager;
import com.luxin.yichuang.view.FloatControlDialogView;
import com.luxin.yichuang.view.FloatControlForegroundView;
import com.luxin.yichuang.view.FloatControlPendantLayersView;
import com.luxin.yichuang.view.FloatCustomizeKeyBoardView;
import com.luxin.yichuang.view.FloatMarqueeView;
import com.luxin.yichuang.view.FloatSoundEffectView;
import com.luxin.yichuang.view.XLinearLayoutManager;
import com.luxin.yichuang.view.controller.ControllerAnimVoiceView;
import com.luxin.yichuang.view.controller.ControllerCjJpView;
import com.luxin.yichuang.view.controller.ControllerClockView;
import com.luxin.yichuang.view.controller.ControllerFenShenView;
import com.luxin.yichuang.view.controller.ControllerGameView;
import com.luxin.yichuang.view.controller.ControllerLocusAnimView;
import com.luxin.yichuang.view.controller.ControllerRecordView;
import com.luxin.yichuang.view.controller.ControllerRxTzView;
import com.luxin.yichuang.view.controller.ControllerSetView;
import com.luxin.yichuang.view.controller.ControllerTieZhiView;
import com.luxin.yichuang.view.controller.ControllerTxView;
import com.luxin.yichuang.view.controller.ControllerYunJinView2;
import com.luxin.yichuang.view.controller.DjwControllerView;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.o_.b.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: FloatControllerManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class n implements View.OnClickListener, View.OnTouchListener {
    public static n o0;
    public ControllerRecordView A;
    public ControllerAnimVoiceView B;
    public ControllerTieZhiView C;
    public ControllerLocusAnimView D;
    public ControllerYunJinView2 E;
    public ControllerTxView F;
    public ControllerFenShenView G;
    public ControllerCjJpView H;
    public ControllerClockView I;
    public ControllerSetView J;
    public ControllerGameView K;
    public ControllerRxTzView L;
    public RecyclerView M;
    public long N;
    public AutoHeightViewPager O;
    public RecyclerView P;
    public CustomizeFunAdapter Q;
    public glide.r_.a.p.i R;
    public LinearLayout S;
    public TextView T;
    public c1 U;
    public LinearLayout W;
    public TextView X;
    public ControllerService a;
    public glide.o_.b.d b;
    public FloatTaibenAdapter b0;
    public glide.o_.b.d c;
    public View d;
    public Timer e;

    /* renamed from: f, reason: collision with root package name */
    public Timer f378f;
    public int f0;
    public FloatControlDialogView g;
    public int g0;
    public FloatTitleTabAdapter h;
    public List<TemplateEntity> j;
    public LsShowThemeAdapter k;
    public Timer k0;
    public RecyclerView l;
    public Timer l0;
    public List<BgBean> m;
    public Timer m0;
    public RecyclerView n;
    public LsShowBgAdapter o;
    public int p;
    public FloatControlForegroundView q;
    public FloatControlPendantLayersView r;
    public RecyclerView s;
    public FrameLayout v;
    public FrameLayout w;
    public int x;
    public boolean y;
    public DjwControllerView z;
    public List<FloatTitleTabBean> i = new ArrayList();
    public boolean t = false;
    public long u = -1;
    public int V = 0;
    public boolean Y = true;
    public boolean Z = false;
    public boolean a0 = true;
    public final List<LiveTaibenBean> c0 = new ArrayList();
    public boolean d0 = false;
    public boolean e0 = false;
    public FloatCustomizeKeyBoardView.d h0 = new i();
    public View.OnClickListener i0 = new j();
    public View.OnClickListener j0 = new l();
    public int n0 = 0;

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            glide.r_.a.p.e0.a(view.getContext(), 90);
            n nVar = n.this;
            nVar.V0(((FloatTitleTabBean) nVar.h.getItem(i)).getTitleName());
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a0 extends TypeToken<List<BgBean>> {
        public a0(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a1 extends RecyclerView.OnScrollListener {
        public final /* synthetic */ XLinearLayoutManager a;

        public a1(XLinearLayoutManager xLinearLayoutManager) {
            this.a = xLinearLayoutManager;
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (this.a.findFirstVisibleItemPosition() < 0) {
                return;
            }
            boolean unused = n.this.d0;
            n.this.d0 = true;
            if (i == 0) {
                n nVar = n.this;
                int i2 = nVar.g0;
                nVar.d0 = false;
            }
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            n.this.K(recyclerView);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends RecyclerView.OnScrollListener {
        public final /* synthetic */ XLinearLayoutManager a;

        public b(XLinearLayoutManager xLinearLayoutManager) {
            this.a = xLinearLayoutManager;
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (this.a.findFirstVisibleItemPosition() < 0) {
                return;
            }
            boolean unused = n.this.e0;
            n.this.e0 = true;
            if (i == 0) {
                n nVar = n.this;
                int i2 = nVar.f0;
                nVar.e0 = false;
            }
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            n.this.K(recyclerView);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b0 extends TypeToken<List<BgBean>> {
        public b0(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b1 implements glide.i_.a.a.a.g.b {
        public b1() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            glide.r_.a.p.e0.a(view.getContext(), 90);
            int id = view.getId();
            if (id == 2131362237) {
                n.this.B0(216);
            } else {
                if (id != 2131363184) {
                    return;
                }
                n.this.P(i);
            }
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            glide.r_.a.p.e0.a(view.getContext(), 90);
            int id = view.getId();
            if (id == 2131363184) {
                n.this.Q(i, true);
            } else {
                if (id != 2131363414) {
                    return;
                }
                n.this.Q(i, false);
            }
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c0 extends TypeToken<List<BgBean>> {
        public c0(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c1 extends BroadcastReceiver {
        public c1() {
        }

        public /* synthetic */ c1(n nVar, k kVar) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null || intent.getAction().equals("android.net.wifi.RSSI_CHANGED") || !intent.getAction().equals("android.net.wifi.STATE_CHANGE")) {
                return;
            }
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            if (networkInfo.getState().equals(NetworkInfo.State.DISCONNECTED)) {
                if (n.this.T() != null) {
                    Toast.makeText((Context) n.this.T(), (CharSequence) "Wifi已断开连接,请开启Wifi", 0).show();
                    return;
                }
                return;
            }
            if (networkInfo.getState().equals(NetworkInfo.State.CONNECTED)) {
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                wifiManager.getConnectionInfo();
                if (n.this.V == 0) {
                    n.this.n0 = 0;
                    while (n.this.n0 < 50) {
                        if (wifiManager.isWifiEnabled() && n.this.p0()) {
                            n.this.w0();
                            return;
                        }
                        n.this.n0++;
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements ViewPager.OnPageChangeListener {
        public d() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f2, int i2) {
        }

        public void onPageSelected(int i) {
            boolean z = i == 0;
            n.this.Y(R.id.tv_up_keyboard1).setBackgroundResource(z ? 2131232579 : 2131232688);
            n.this.Y(R.id.tv_down_keyboard1).setBackgroundResource(z ? 2131232579 : 2131232688);
            n.this.Y(R.id.tv_up_keyboard2).setBackgroundResource(!z ? 2131232579 : 2131232688);
            n.this.Y(R.id.tv_down_keyboard2).setBackgroundResource(z ? 2131232688 : 2131232579);
            n.this.Y(R.id.tv_up_keyboard1).setTextColor(z ? MyApp.q().getResources().getColor(2131099969) : MyApp.q().getResources().getColor(2131099818));
            n.this.Y(R.id.tv_down_keyboard1).setTextColor(z ? MyApp.q().getResources().getColor(2131099969) : MyApp.q().getResources().getColor(2131099818));
            n.this.Y(R.id.tv_up_keyboard2).setTextColor(!z ? MyApp.q().getResources().getColor(2131099969) : MyApp.q().getResources().getColor(2131099818));
            n.this.Y(R.id.tv_down_keyboard2).setTextColor(!z ? MyApp.q().getResources().getColor(2131099969) : MyApp.q().getResources().getColor(2131099818));
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d0 extends TypeToken<List<BgBean>> {
        public d0(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements CustomizeFunAdapter.b {
        public e() {
        }

        @Override // com.luxin.yichuang.adapter.CustomizeFunAdapter.b
        public void a(int i) {
            if (n.this.Q.i()) {
                n.this.d.findViewById(R.id.ll_customize_finish).setVisibility(0);
                n.this.d.findViewById(R.id.ll_customize_add_back).setVisibility(8);
                q.a.a.c.c().l(new glide.r_.a.d.q(4, (ControlCustomizeBean) n.this.Q.getData().get(i)));
                n.this.O.setVisibility(0);
                n.this.P.setVisibility(8);
            }
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e0 extends TypeToken<List<BgBean>> {
        public e0(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n.this.d.findViewById(R.id.rl_customize_edit).setVisibility(8);
            n.this.d.findViewById(R.id.ll_customize_finish).setVisibility(0);
            n.this.d.findViewById(R.id.ll_customize_open_or_shrink).setVisibility(8);
            q.a.a.c.c().l(new glide.r_.a.d.q(2));
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f0 implements glide.i_.a.a.a.g.b {
        public f0() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131365424) {
                return;
            }
            n.this.C0("Z16" + ((LiveTaibenBean) n.this.b0.getItem(i)).getId());
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n.this.d.findViewById(R.id.rl_customize_edit).setVisibility(0);
            n.this.d.findViewById(R.id.ll_customize_finish).setVisibility(8);
            n.this.d.findViewById(R.id.ll_customize_open_or_shrink).setVisibility(0);
            q.a.a.c.c().l(new glide.r_.a.d.q(3));
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g0 implements Runnable {
        public g0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.n.smoothScrollToPosition(n.this.g0);
            n nVar = n.this;
            nVar.K(nVar.n);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n.this.d.findViewById(R.id.ll_customize_finish).setVisibility(0);
            n.this.d.findViewById(R.id.ll_customize_add_back).setVisibility(8);
            n.this.O.setVisibility(0);
            n.this.P.setVisibility(8);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h0 implements Runnable {
        public h0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.l.smoothScrollToPosition(n.this.f0);
            n nVar = n.this;
            nVar.K(nVar.l);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements FloatCustomizeKeyBoardView.d {
        public i() {
        }

        @Override // com.luxin.yichuang.view.FloatCustomizeKeyBoardView.d
        public void a() {
            n.this.d.findViewById(R.id.ll_customize_finish).setVisibility(8);
            n.this.d.findViewById(R.id.ll_customize_open_or_shrink).setVisibility(8);
            n.this.d.findViewById(R.id.ll_customize_add_back).setVisibility(0);
            n.this.O.setVisibility(8);
            n.this.P.setVisibility(0);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i0 extends TypeToken<List<BgBean>> {
        public i0(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        @SuppressLint({"ResourceAsColor"})
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.tv_down_keyboard1 /* 2131364738 */:
                case R.id.tv_up_keyboard1 /* 2131365563 */:
                    n.this.O.setCurrentItem(0);
                    return;
                case R.id.tv_down_keyboard2 /* 2131364739 */:
                case R.id.tv_up_keyboard2 /* 2131365564 */:
                    n.this.O.setCurrentItem(1);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j0 extends TypeToken<List<BgBean>> {
        public j0(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements DjwControllerView.b {
        public k(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k0 extends TypeToken<List<BgBean>> {
        public k0(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String charSequence = n.this.Y(R.id.tv_customize_state).getText().toString();
            n.this.Y(R.id.tv_customize_state).setText(charSequence.equals("展开") ? "收起" : "展开");
            n.this.d.findViewById(R.id.iv_customize_state).setBackgroundResource(charSequence.equals("展开") ? R.drawable.icon_customize_shrink : R.drawable.icon_customize_open);
            q.a.a.c.c().l(new glide.r_.a.d.q(!charSequence.equals("展开") ? 1 : 0));
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l0 extends TypeToken<List<BgBean>> {
        public l0(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends TimerTask {

        /* compiled from: FloatControllerManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                n.this.X.setVisibility(8);
            }
        }

        public m() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            n.this.X.post(new a());
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m0 extends TypeToken<List<BgBean>> {
        public m0(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* renamed from: glide.r_.a.p.n$n, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class C0200n implements d.a<View> {

        /* compiled from: FloatControllerManager.java */
        /* renamed from: glide.r_.a.p.n$n$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public final /* synthetic */ LinearLayout a;

            /* compiled from: FloatControllerManager.java */
            /* renamed from: glide.r_.a.p.n$n$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0201a implements Runnable {
                public RunnableC0201a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (n.this.b == null || n.this.b.c() == null) {
                        return;
                    }
                    a.this.a.setVisibility(8);
                    n.this.b.c().findViewById(R.id.view_icon_2).setVisibility(0);
                }
            }

            public a(LinearLayout linearLayout) {
                this.a = linearLayout;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                n.this.b.c().post(new RunnableC0201a());
            }
        }

        public C0200n() {
        }

        @Override // glide.o_.b.d.a
        public void a(glide.o_.b.d dVar, View view) {
            if (((TextView) n.this.b.c().findViewById(R.id.view_icon_2)).getVisibility() == 0) {
                if (n.this.l0 != null) {
                    n.this.l0.cancel();
                    n.this.l0 = null;
                }
                LinearLayout linearLayout = (LinearLayout) n.this.b.c().findViewById(R.id.ll_tool);
                if (linearLayout.getVisibility() == 0) {
                    linearLayout.setVisibility(8);
                    return;
                }
                if (linearLayout.getVisibility() == 8) {
                    n.this.c0();
                    linearLayout.setVisibility(0);
                    n.this.l0 = new Timer();
                    n.this.l0.schedule(new a(linearLayout), 8000L);
                }
            }
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n0 implements Runnable {
        public n0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.n.smoothScrollToPosition(n.this.g0);
            n nVar = n.this;
            nVar.K(nVar.n);
            n.this.L.setBgName(((BgBean) n.this.m.get(n.this.g0)).getBgName());
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends OnMultiClickListener {
        public o(n nVar) {
        }

        public void onMultiClick(View view) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o0 implements Runnable {
        public o0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView = (ImageView) n.this.o.getViewByPosition(n.this.g0, R.id.iv_play);
            if (imageView != null) {
                imageView.setImageResource(R.drawable.ic_float_bg_pause);
            }
            n.this.r.setPlayOrStop(true);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends OnMultiClickListener {
        public p() {
        }

        public void onMultiClick(View view) {
            if (glide.w_.a.b.c.i().h(MainActivity.class) != null) {
                MainActivity.C1(n.this.T());
            }
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p0 implements Runnable {
        public p0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView = (ImageView) n.this.o.getViewByPosition(n.this.g0, R.id.iv_play);
            if (imageView != null) {
                imageView.setImageResource(R.drawable.ic_float_bg_play);
            }
            n.this.r.setPlayOrStop(false);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends OnMultiClickListener {
        public q() {
        }

        public void onMultiClick(View view) {
            n.this.O0();
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q0 implements Runnable {
        public final /* synthetic */ FrameLayout a;
        public final /* synthetic */ LinearLayout b;

        public q0(n nVar, FrameLayout frameLayout, LinearLayout linearLayout) {
            this.a = frameLayout;
            this.b = linearLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.getLayoutParams().height = this.b.getHeight();
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends OnMultiClickListener {
        public r() {
        }

        public void onMultiClick(View view) {
            n.this.B0(938);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r0 extends glide.r_.a.p.i {
        public final /* synthetic */ long h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r0(long j, long j2, long j3) {
            super(j, j2);
            this.h = j3;
        }

        @Override // glide.r_.a.p.i
        public void g() {
            n.this.H0(this.h);
        }

        @Override // glide.r_.a.p.i
        public void h(long j) {
            long round = Math.round(((float) j) / 1000.0f);
            TextView textView = (TextView) n.this.o.getViewByPosition(n.this.g0, 2131365518);
            if (textView != null) {
                String str = round + "秒";
                textView.setText(str);
                n.this.r.setTime(str);
            }
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends OnMultiClickListener {
        public s() {
        }

        public void onMultiClick(View view) {
            if (n.this.l0 != null) {
                n.this.l0.cancel();
                n.this.l0 = null;
            }
            n.this.b.c().findViewById(R.id.ll_tool).setVisibility(8);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s0 extends BaseObserver<BaseObjectResponse<LiveUseVipBean>> {
        public s0() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            n.this.W0("请求会员信息失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveUseVipBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            baseObjectResponse.getData().getVipType2();
            n.this.y = baseObjectResponse.getData().getVip() == 1;
            boolean z = baseObjectResponse.getData().getVipType2() == 5;
            if (!glide.w_.a.b.b.m() && !n.this.y && !z && !glide.w_.a.b.b.f416f) {
                n.this.W0("场景提词功能限时体验已到期！需在直播端账号开通SVIP才可以使用！");
            } else {
                n.this.g.v(n.this.y || z);
                n.this.g.E(11);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t extends OnMultiClickListener {
        public t() {
        }

        public void onMultiClick(View view) {
            if (!n.this.O(MyApp.q(), "com.ss.android.ugc.aweme")) {
                glide.w_.a.m.b.f("请先安装抖音");
                return;
            }
            Intent intent = new Intent();
            intent.setData(Uri.parse("snssdk1128://"));
            intent.setFlags(268435456);
            if (n.this.T() != null) {
                n.this.T().startActivity(intent);
            }
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t0 implements glide.w_.a.i.b.a {
        public t0() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ControllerService s = MyApp.q().s();
            if (s != null) {
                s.J(false);
                s.a();
            }
            glide.r_.a.m.d.e().c();
            n.this.z0();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u implements ControllerLocusAnimView.k {
        public u() {
        }

        @Override // com.luxin.yichuang.view.controller.ControllerLocusAnimView.k
        public void a(int i) {
        }

        @Override // com.luxin.yichuang.view.controller.ControllerLocusAnimView.k
        public void b(String str) {
            n.this.W0(str);
        }

        @Override // com.luxin.yichuang.view.controller.ControllerLocusAnimView.k
        public void c(String str) {
            n.this.V0(str);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u0 extends TimerTask {
        public final /* synthetic */ View a;

        /* compiled from: FloatControllerManager.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                u0 u0Var = u0.this;
                n.this.D0(u0Var.a);
                glide.w_.a.m.a.c("ACTION_DOWN_timer.run");
            }
        }

        public u0(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (n.this.e != null) {
                n.this.e.cancel();
                n.this.e = null;
            }
            n.this.e = new Timer();
            n.this.e.schedule(new a(), 0L, 50L);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v extends OnMultiClickListener {
        public v() {
        }

        public void onMultiClick(View view) {
            if (!n.this.O(MyApp.q(), "com.smile.gifmaker")) {
                glide.w_.a.m.b.f("请先安装快手");
                return;
            }
            Intent intent = new Intent();
            intent.setData(Uri.parse("kwai://home/"));
            intent.setFlags(268435456);
            if (n.this.T() != null) {
                n.this.T().startActivity(intent);
            }
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v0 extends BaseObserver<BaseObjectResponse<LiveTaibenListBean>> {
        public final /* synthetic */ String d;

        public v0(String str) {
            this.d = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveTaibenListBean> baseObjectResponse) {
            n.this.c0.clear();
            n.this.c0.addAll(baseObjectResponse.getData().getList());
            n.this.b0.notifyDataSetChanged();
            n.this.S(this.d);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w extends TypeToken<List<BgBean>> {
        public w(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w0 extends BaseObserver<BaseObjectResponse<LiveUseVipBean>> {
        public final /* synthetic */ String d;

        public w0(String str) {
            this.d = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            n.this.W0("请求会员信息失败");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x00f8, code lost:
        
            if (r10.equals("飞行\n轨迹") == false) goto L38;
         */
        @Override // com.six.common.net.base.BaseObserver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void d(java.lang.String r9, com.six.common.net.base.BaseObjectResponse<com.luxin.yichuang.bean.LiveUseVipBean> r10) {
            /*
                Method dump skipped, instructions count: 398
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.p.n.w0.d(java.lang.String, com.six.common.net.base.BaseObjectResponse):void");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x extends TypeToken<List<BgBean>> {
        public x(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x0 implements Runnable {
        public final /* synthetic */ FrameLayout a;
        public final /* synthetic */ LinearLayout b;

        public x0(n nVar, FrameLayout frameLayout, LinearLayout linearLayout) {
            this.a = frameLayout;
            this.b = linearLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.getLayoutParams().height = this.b.getHeight();
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y extends TypeToken<List<TemplateEntity>> {
        public y(n nVar) {
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y0 implements View.OnLongClickListener {
        public y0() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            n.this.g.E(13);
            return true;
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z implements Runnable {
        public z() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.l.smoothScrollToPosition(n.this.f0);
            n nVar = n.this;
            nVar.K(nVar.l);
        }
    }

    /* compiled from: FloatControllerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z0 implements View.OnLongClickListener {
        public z0() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            n.this.g.E(13);
            return true;
        }
    }

    public n() {
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    public static n W() {
        if (o0 == null) {
            o0 = new n();
        }
        return o0;
    }

    public static /* synthetic */ void q0(View view) {
    }

    public static /* synthetic */ void r0(View view) {
    }

    public void A0(PendantCustomEntity pendantCustomEntity) {
        if (System.currentTimeMillis() - this.N < 300) {
            return;
        }
        this.N = System.currentTimeMillis();
        C0(5 + glide.w_.a.m.f.a(pendantCustomEntity));
    }

    public final void B0(int i2) {
        ControllerService controllerService = this.a;
        if (controllerService != null) {
            controllerService.E(i2);
        }
    }

    public final void C0(String str) {
        ControllerService controllerService = this.a;
        if (controllerService != null) {
            controllerService.F(str);
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void ControlThemeInfoEvent(ControlThemeInfoEvent controlThemeInfoEvent) {
        this.p = controlThemeInfoEvent.getBgSaveLocationType();
        if (this.d == null) {
            return;
        }
        this.L.a(controlThemeInfoEvent);
        this.B.setBgSaveLocationType(this.p);
        this.D.setBgSaveLocationType(this.p);
        if (y0(controlThemeInfoEvent)) {
            return;
        }
        glide.w_.a.m.a.c("event.getVideoTime():" + controlThemeInfoEvent.getVideoTime());
        if (controlThemeInfoEvent.getVideoTime() <= 0) {
            glide.r_.a.p.i iVar = this.R;
            if (iVar != null) {
                iVar.d();
                this.R = null;
            }
        } else if (this.a0) {
            H0(controlThemeInfoEvent.getVideoTime());
        } else {
            TextView textView = (TextView) this.o.getViewByPosition(this.g0, 2131365518);
            if (textView != null) {
                String str = Math.round(((float) controlThemeInfoEvent.getVideoTime()) / 1000.0f) + "秒";
                textView.setText(str);
                this.r.setTime(str);
            }
        }
        String str2 = "当前场景组\n共" + controlThemeInfoEvent.getBgNames().size() + "张场景,第" + (this.g0 + 1) + "张";
        Y(R.id.tv_current_bg_desc).setText(str2);
        this.r.setBgCurStr(str2);
    }

    public final void D0(View view) {
        view.getId();
    }

    public final void E0() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.supplicant.STATE_CHANGE");
        this.U = new c1(this, null);
        MyApp.q().registerReceiver(this.U, intentFilter);
    }

    public void F0() {
        if (this.t) {
            this.w.setVisibility(8);
            this.s.setVisibility(0);
        } else {
            this.w.setVisibility(8);
        }
        this.q.q(false);
        this.t = false;
    }

    public final void G0(ControllerService controllerService) {
        this.a = controllerService;
        if (controllerService != null) {
            x0(controllerService.x());
            this.z.setService(controllerService);
            this.D.setService(controllerService);
        }
    }

    public final void H0(long j2) {
        glide.r_.a.p.i iVar = this.R;
        if (iVar != null) {
            iVar.d();
            this.R = null;
        }
        r0 r0Var = new r0(j2, 1000L, j2);
        this.R = r0Var;
        r0Var.j();
    }

    public void I0() {
        this.r.setCurrentChangeDialogLayersIsTieZhi();
    }

    public final void J0() {
        this.d.findViewById(R.id.ll_connect_state).setOnClickListener(new View.OnClickListener() { // from class: glide.r_.a.p.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.r0(view);
            }
        });
        this.d.findViewById(2131362404).setOnClickListener(this);
        this.d.findViewById(2131362404).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_close).setOnClickListener(this);
        this.d.findViewById(R.id.tv_close).setOnTouchListener(this);
        this.d.findViewById(R.id.iv_close_controller).setOnClickListener(this);
        this.d.findViewById(R.id.iv_close_controller).setOnTouchListener(this);
        this.T.setOnClickListener(this);
        this.d.findViewById(2131364299).setOnClickListener(this);
        this.d.findViewById(2131364579).setOnClickListener(this);
    }

    public final void K(@NonNull RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            float min = 1.0f - (Math.min(1.0f, (Math.abs(childAt.getLeft() - recyclerView.getPaddingStart()) * 1.0f) / childAt.getWidth()) * 0.13999999f);
            childAt.setScaleY(min);
            childAt.setScaleX(min);
        }
    }

    public void K0(List<String> list, String str, boolean z2) {
        int i2;
        if (TextUtils.equals(str, "背景")) {
            q.a.a.c.c().l(new glide.r_.a.d.j("背景层不能移动"));
            return;
        }
        int indexOf = list.indexOf(str);
        boolean z3 = false;
        if (z2) {
            i2 = indexOf - 1;
            if (!glide.r_.a.n.d.v && list.indexOf("D") == i2) {
                i2--;
            }
            if (i2 < 0) {
                q.a.a.c.c().l(new glide.r_.a.d.j("已经是最顶层了"));
            }
            z3 = true;
        } else {
            i2 = indexOf + 1;
            if (!glide.r_.a.n.d.v && list.indexOf("D") == i2) {
                i2++;
            }
            if (i2 >= list.size()) {
                q.a.a.c.c().l(new glide.r_.a.d.j("已经是最底层了"));
            }
            z3 = true;
        }
        if (z3) {
            list.remove(str);
            list.add(i2, str);
            Collections.reverse(list);
            Iterator<String> it = list.iterator();
            String str2 = "";
            while (it.hasNext()) {
                str2 = str2 + it.next();
            }
            C0('p' + str2);
        }
    }

    public void L() {
        View view = this.d;
        if (view != null) {
            view.findViewById(R.id.tv_btn_bg_prompt).performClick();
        }
    }

    public final void L0(int i2, int i3) {
        this.d.findViewById(i2).setVisibility(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0746 A[LOOP:6: B:169:0x0740->B:171:0x0746, LOOP_END] */
    @q.a.a.l(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LiveCmdEvent(glide.r_.a.d.w r18) {
        /*
            Method dump skipped, instructions count: 2902
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.p.n.LiveCmdEvent(glide.r_.a.d.w):void");
    }

    public final void M() {
        Timer timer = this.m0;
        if (timer != null) {
            timer.cancel();
            this.m0 = null;
        }
        Timer timer2 = this.f378f;
        if (timer2 != null) {
            timer2.cancel();
            this.f378f = null;
        }
        Timer timer3 = this.e;
        if (timer3 != null) {
            timer3.cancel();
            this.e = null;
        }
    }

    public final void M0(View view, MotionEvent motionEvent) {
        view.getId();
    }

    public void N() {
        View view = this.d;
        if (view != null) {
            view.findViewById(R.id.tv_btn_change_foreground).performClick();
        }
    }

    public void N0() {
        if (this.F.getVisibility() == 8) {
            this.H.setVisibility(0);
        }
    }

    public final boolean O(Context context, String str) {
        if (str != null && !str.isEmpty()) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
                if (packageInfo == null) {
                    glide.w_.a.m.a.b("aatt", "info == null");
                    return false;
                }
                glide.w_.a.m.a.b("aatt", "info.get(i).packageName:" + packageInfo.packageName);
                return true;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    public void O0() {
        glide.w_.a.m.a.b("aatt", "showControllerFloatManager");
        b0();
        glide.o_.b.d dVar = this.c;
        if (dVar != null && dVar.g()) {
            this.d.setVisibility(0);
            return;
        }
        this.a = MyApp.q().s();
        glide.o_.b.d dVar2 = new glide.o_.b.d((Application) MyApp.q());
        dVar2.r(R.layout.float_livebox_manager);
        dVar2.m(48);
        dVar2.l(new glide.r_.a.p.w(false));
        this.c = dVar2;
        dVar2.b(8);
        this.c.y();
        this.d = this.c.c();
        this.X = Y(R.id.tv_djw_connect_tip);
        this.z = (DjwControllerView) this.d.findViewById(R.id.djwControllerView);
        this.A = (ControllerRecordView) this.d.findViewById(R.id.controllerRecordView);
        this.z.setShowTipCallback(new k(this));
        this.B = (ControllerAnimVoiceView) this.d.findViewById(R.id.controllerAnimVoiceView);
        this.C = (ControllerTieZhiView) this.d.findViewById(R.id.controllerTieZhiView);
        ControllerLocusAnimView controllerLocusAnimView = (ControllerLocusAnimView) this.d.findViewById(R.id.controllerLocusAnimView);
        this.D = controllerLocusAnimView;
        controllerLocusAnimView.setOnNoticeCallback(new u());
        this.G = (ControllerFenShenView) this.d.findViewById(R.id.controllerFenShenView);
        this.H = (ControllerCjJpView) this.d.findViewById(R.id.controllerCjJpView);
        this.E = (ControllerYunJinView2) this.d.findViewById(R.id.controllerYunJinView);
        this.F = (ControllerTxView) this.d.findViewById(R.id.controllerTxView);
        this.I = (ControllerClockView) this.d.findViewById(R.id.controllerClockView);
        this.J = (ControllerSetView) this.d.findViewById(R.id.controllerSetView);
        this.K = (ControllerGameView) this.d.findViewById(R.id.controllerGameView);
        this.L = (ControllerRxTzView) this.d.findViewById(R.id.controllerRxTzView);
        this.M = this.d.findViewById(R.id.rv_tcq);
        this.S = (LinearLayout) this.d.findViewById(R.id.ll_connect_state_desc);
        this.T = (TextView) this.d.findViewById(R.id.tv_btn_reconnect);
        this.W = (LinearLayout) this.d.findViewById(R.id.ll_exit_container);
        m0();
        i0();
        j0();
        k0();
        d0();
        G0(this.a);
        l0();
        f0();
        e0();
        g0();
        h0();
        J0();
        E0();
        B0(999);
        this.M.setLayoutManager(new LinearLayoutManager(T()));
        FloatTaibenAdapter floatTaibenAdapter = new FloatTaibenAdapter(this.c0);
        this.b0 = floatTaibenAdapter;
        floatTaibenAdapter.d(true);
        this.M.setAdapter(this.b0);
        this.b0.addChildClickViewIds(new int[]{R.id.tv_switch});
        this.b0.setOnItemChildClickListener(new f0());
    }

    public void P(int i2) {
        if (this.g0 == i2) {
            return;
        }
        if (System.currentTimeMillis() - this.N < 300) {
            W0("请慢一点");
            return;
        }
        this.N = System.currentTimeMillis();
        int d2 = glide.w_.a.m.i.d("ykq_sel_cj_cunt", 0);
        if (d2 <= 5) {
            glide.w_.a.m.i.k("ykq_sel_cj_cunt", d2 + 1);
        }
        this.d0 = false;
        C0('i' + glide.w_.a.m.f.a(this.m.get(i2)));
        this.q.setSelectBgBean(this.m.get(i2));
        this.r.setBgBeanData(this.m.get(i2));
    }

    public void P0() {
        this.t = true;
        this.s.setVisibility(8);
        this.w.setVisibility(0);
        this.q.q(true);
    }

    public void Q(int i2, boolean z2) {
        if (System.currentTimeMillis() - this.N < 300) {
            W0("请慢一点");
            return;
        }
        this.N = System.currentTimeMillis();
        this.e0 = false;
        if (!z2) {
            this.g.setTemplateEntity(this.j.get(i2), this.f0 == i2, this.g0);
            this.g.E(17);
            return;
        }
        int d2 = glide.w_.a.m.i.d("ykq_sel_cj_cunt", 0);
        if (d2 <= 5) {
            glide.w_.a.m.i.k("ykq_sel_cj_cunt", d2 + 1);
        }
        TemplateEntity templateEntity = new TemplateEntity();
        templateEntity.setId(this.j.get(i2).getId());
        templateEntity.setTemplateName(this.j.get(i2).getTemplateName());
        C0('h' + glide.w_.a.m.f.a(templateEntity));
    }

    public void Q0() {
        a0();
        glide.o_.b.d dVar = this.b;
        if (dVar != null && dVar.g()) {
            this.b.c().setVisibility(0);
            b1();
            return;
        }
        glide.o_.b.d dVar2 = new glide.o_.b.d((Application) MyApp.q());
        dVar2.r(R.layout.float_livebox_main);
        dVar2.m(8388613);
        dVar2.l(new glide.o_.b.e.b());
        dVar2.p(new C0200n());
        dVar2.y();
        this.b = dVar2;
        dVar2.c().findViewById(R.id.ll_tool).setOnClickListener(new o(this));
        this.b.c().findViewById(R.id.tv_back_home).setOnClickListener(new p());
        this.b.c().findViewById(R.id.tv_back_ykq).setOnClickListener(new q());
        this.b.c().findViewById(R.id.tv_back_djw).setOnClickListener(new r());
        this.b.c().findViewById(R.id.iv_sq_tool).setOnClickListener(new s());
        this.b.c().findViewById(R.id.tv_back_dy).setOnClickListener(new t());
        this.b.c().findViewById(R.id.tv_back_ks).setOnClickListener(new v());
        b1();
    }

    public final void R() {
        Q0();
        TipPop tipPop = new TipPop(CommonApp.e());
        tipPop.q0("温馨提示");
        tipPop.l0("确定要关闭遥控器吗？");
        tipPop.i0("确定");
        tipPop.j0("取消");
        tipPop.p0(new t0());
        tipPop.a0();
    }

    public void R0() {
        if (this.K.getVisibility() == 0) {
            return;
        }
        S("易创\n玩法");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013d, code lost:
    
        if (r11.equals("音乐") == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void S(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.p.n.S(java.lang.String):void");
    }

    public void S0(boolean z2) {
    }

    public final BaseActivity T() {
        BaseActivity baseActivity = (BaseActivity) glide.w_.a.b.c.i().j();
        return baseActivity == null ? (BaseActivity) glide.w_.a.b.c.i().h(MainActivity.class) : baseActivity;
    }

    public void T0() {
        this.g.E(12);
    }

    public View U() {
        return this.d;
    }

    public void U0() {
        FloatTitleTabAdapter floatTitleTabAdapter = this.h;
        if (floatTitleTabAdapter == null || floatTitleTabAdapter.getViewByPosition(2, R.id.ll_container) == null) {
            return;
        }
        this.h.getViewByPosition(2, R.id.ll_container).performClick();
    }

    public FloatControlDialogView V() {
        return this.g;
    }

    public void V0(String str) {
        if (TextUtils.equals(str, "提词器")) {
            if (this.c0.size() == 0) {
                Z(str);
                return;
            } else {
                S(str);
                return;
            }
        }
        if (!TextUtils.equals(str, "飞行\n轨迹") && !TextUtils.equals(str, "固定\n贴纸") && !TextUtils.equals(str, "滚动票屏") && !TextUtils.equals(str, "多机位")) {
            S(str);
            return;
        }
        try {
            glide.w_.a.m.a.b("aaae", "AppConfigManager.getLiveUserId():" + glide.w_.a.b.b.e());
            this.x = Integer.parseInt(glide.w_.a.b.b.e());
        } catch (Exception unused) {
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).B2(this.x), new w0(str));
    }

    public void W0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.contains("投稿&&保护")) {
            String[] split = str.split("-");
            if (split.length > 1) {
                str = "此场景的设计者\n“" + split[1] + "”\n已启用原创保护\n不允许调整";
            } else {
                str = "此场景的设计者\n已启用原创保护\n不允许调整";
            }
        }
        FloatControlDialogView floatControlDialogView = this.g;
        if (floatControlDialogView != null) {
            floatControlDialogView.D(str);
        }
        Timer timer = this.k0;
        if (timer != null) {
            timer.cancel();
            this.k0 = null;
        }
        this.X.setText(str);
        this.X.setVisibility(0);
        Timer timer2 = new Timer();
        this.k0 = timer2;
        timer2.schedule(new m(), 2800L);
    }

    public final int X(String str) {
        List<FloatTitleTabBean> list = this.i;
        if (list != null && list.size() > 0) {
            for (int i2 = 0; i2 < this.i.size(); i2++) {
                if (TextUtils.equals(str, this.i.get(i2).getTitleName())) {
                    return i2;
                }
            }
        }
        return 0;
    }

    public void X0() {
        V0("飞行\n轨迹");
    }

    public final TextView Y(int i2) {
        return (TextView) this.d.findViewById(i2);
    }

    public void Y0() {
        FloatControlDialogView floatControlDialogView = this.g;
        if (floatControlDialogView != null) {
            floatControlDialogView.E(13);
        }
    }

    public final void Z(String str) {
        try {
            this.x = Integer.parseInt(glide.w_.a.b.b.e());
        } catch (Exception unused) {
        }
        LiveTaibenRequest liveTaibenRequest = new LiveTaibenRequest();
        liveTaibenRequest.setUserId(this.x);
        liveTaibenRequest.setPageNum(1);
        liveTaibenRequest.setPageSize(1000);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w(liveTaibenRequest), new v0(str));
    }

    public void Z0() {
        Q0();
    }

    public void a0() {
        if (this.c != null) {
            this.d.setVisibility(8);
        }
    }

    public final void a1() {
        if (this.U != null) {
            MyApp.q().unregisterReceiver(this.U);
            this.U = null;
        }
    }

    public void b0() {
        glide.o_.b.d dVar = this.b;
        if (dVar != null) {
            dVar.c().setVisibility(8);
        }
    }

    public final void b1() {
        glide.o_.b.d dVar = this.b;
        if (dVar == null) {
            return;
        }
        dVar.c().findViewById(R.id.view_icon_2).setVisibility(0);
        this.b.c().findViewById(R.id.ll_tool).setVisibility(8);
    }

    public void c0() {
        if (this.b == null) {
            return;
        }
        if (glide.w_.a.b.c.i().b(CameraActivity.class)) {
            this.b.c().findViewById(R.id.tv_back_djw).setVisibility(0);
            this.b.c().findViewById(R.id.view_back_djw).setVisibility(0);
        } else {
            this.b.c().findViewById(R.id.tv_back_djw).setVisibility(8);
            this.b.c().findViewById(R.id.view_back_djw).setVisibility(8);
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void controlToastEvent(glide.r_.a.d.j jVar) {
        glide.w_.a.m.a.c("toast:" + jVar.a());
        String a2 = jVar.a();
        if (a2.contains("/")) {
            a2 = a2.substring(0, a2.indexOf("/")) + "\n" + a2.substring(a2.indexOf("/") + 1);
        }
        W0(a2);
    }

    public final void d0() {
        this.m = new ArrayList();
        this.n = this.d.findViewById(R.id.rv_bg);
        XLinearLayoutManager xLinearLayoutManager = new XLinearLayoutManager(CommonApp.e(), 0, false);
        this.n.setLayoutManager(xLinearLayoutManager);
        new PagerSnapHelper().attachToRecyclerView(this.n);
        this.n.addOnScrollListener(new a1(xLinearLayoutManager));
        LsShowBgAdapter lsShowBgAdapter = new LsShowBgAdapter(this.m, MyApp.q());
        this.o = lsShowBgAdapter;
        this.n.setAdapter(lsShowBgAdapter);
        this.o.addChildClickViewIds(new int[]{R.id.ll_item_container, R.id.fl_play});
        this.o.setOnItemChildClickListener(new b1());
        this.d.findViewById(R.id.ll_btn_last_bg).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_next_bg).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_last_bg).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_next_bg).setOnTouchListener(this);
    }

    public final void e0() {
        RelativeLayout relativeLayout = (RelativeLayout) this.d.findViewById(R.id.rl_float_controller_container);
        FloatControlDialogView floatControlDialogView = new FloatControlDialogView(CommonApp.e());
        this.g = floatControlDialogView;
        relativeLayout.addView(floatControlDialogView);
        this.g.setRl_float_controller_container(relativeLayout);
        this.g.setVisibility(8);
    }

    public final void f0() {
        glide.r_.a.p.q.h().i();
        this.O = (AutoHeightViewPager) this.d.findViewById(R.id.view_customize_pager);
        this.P = this.d.findViewById(R.id.rv_keyboard_function_selection);
        ArrayList arrayList = new ArrayList();
        FloatCustomizeKeyBoardView floatCustomizeKeyBoardView = new FloatCustomizeKeyBoardView(0);
        FloatCustomizeKeyBoardView floatCustomizeKeyBoardView2 = new FloatCustomizeKeyBoardView(1);
        floatCustomizeKeyBoardView.setListener(this.h0);
        floatCustomizeKeyBoardView2.setListener(this.h0);
        arrayList.add(floatCustomizeKeyBoardView);
        arrayList.add(floatCustomizeKeyBoardView2);
        MyViewPagerAdapter myViewPagerAdapter = new MyViewPagerAdapter(arrayList);
        this.O.setOffscreenPageLimit(2);
        this.O.setAdapter(myViewPagerAdapter);
        this.O.setOnPageChangeListener(new d());
        CustomizeFunAdapter customizeFunAdapter = new CustomizeFunAdapter(new ArrayList());
        this.Q = customizeFunAdapter;
        this.P.setAdapter(customizeFunAdapter);
        this.P.setLayoutManager(new GridLayoutManager(CommonApp.e(), 4));
        this.Q.m(true);
        this.Q.k(true);
        this.Q.setList(glide.r_.a.p.q.h().b());
        this.Q.l(new e());
        this.d.findViewById(R.id.tv_customize_edit).setOnClickListener(new f());
        this.d.findViewById(R.id.tv_customize_finish).setOnClickListener(new g());
        this.d.findViewById(R.id.tv_customize_back).setOnClickListener(new h());
        this.d.findViewById(R.id.tv_customize_state).setOnClickListener(this.j0);
        this.d.findViewById(R.id.iv_customize_state).setOnClickListener(this.j0);
        this.d.findViewById(R.id.tv_up_keyboard1).setOnClickListener(this.i0);
        this.d.findViewById(R.id.tv_up_keyboard2).setOnClickListener(this.i0);
        this.d.findViewById(R.id.tv_down_keyboard1).setOnClickListener(this.i0);
        this.d.findViewById(R.id.tv_down_keyboard2).setOnClickListener(this.i0);
    }

    public final void g0() {
        FrameLayout frameLayout = (FrameLayout) this.d.findViewById(R.id.fl_marquee_container);
        frameLayout.addView(new FloatMarqueeView(CommonApp.e()));
        frameLayout.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) this.d.findViewById(R.id.ll_change_bg_container);
        linearLayout.post(new q0(this, frameLayout, linearLayout));
    }

    public final void h0() {
        FrameLayout frameLayout = (FrameLayout) this.d.findViewById(R.id.fl_sound_effect_container);
        frameLayout.addView(new FloatSoundEffectView(CommonApp.e()));
        frameLayout.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) this.d.findViewById(R.id.ll_change_bg_container);
        linearLayout.post(new x0(this, frameLayout, linearLayout));
    }

    public final void i0() {
        this.s = this.d.findViewById(R.id.rv_titles);
        this.s.setLayoutManager(new LinearLayoutManager(CommonApp.e(), 0, false));
        FloatTitleTabAdapter floatTitleTabAdapter = new FloatTitleTabAdapter(this.i);
        this.h = floatTitleTabAdapter;
        this.s.setAdapter(floatTitleTabAdapter);
        this.h.addChildClickViewIds(new int[]{R.id.ll_container});
        this.h.setOnItemChildClickListener(new a());
    }

    public final void j0() {
        String[] strArr;
        this.i.clear();
        if (this.Z) {
            this.d.findViewById(R.id.fl_btn_bg_prompt).setVisibility(8);
            this.d.findViewById(R.id.ll_btn_koulan).setVisibility(8);
            strArr = new String[]{"换场景", "场景\n调整", "人像\n调整", "脸部\n特效", "设置", "固定\n贴纸", "动画\n效果", "飞行\n轨迹", "运镜\n特效", "分身\n特效", "时钟\n组件", "音乐", "易创\n玩法", "多机位", "提词器", "拍视频"};
        } else {
            strArr = new String[]{"换场景", "场景\n调整", "人像\n调整", "脸部\n特效", "设置", "固定\n贴纸", "动画\n效果", "飞行\n轨迹", "运镜\n特效", "分身\n特效", "时钟\n组件", "音乐", "易创\n玩法", "多机位", "提词器", "拍视频"};
            this.d.findViewById(R.id.ll_btn_bg_auto_play_float).setVisibility(0);
            this.d.findViewById(R.id.fl_btn_bg_prompt).setVisibility(0);
            this.d.findViewById(R.id.ll_btn_clean_container).setVisibility(0);
            this.d.findViewById(R.id.ll_hm_db).setVisibility(0);
            this.d.findViewById(R.id.ll_btn_koulan).setVisibility(0);
            this.d.findViewById(R.id.ll_btn_search_float).setVisibility(0);
        }
        FloatControlPendantLayersView floatControlPendantLayersView = this.r;
        if (floatControlPendantLayersView != null) {
            floatControlPendantLayersView.setIsIos(this.Z);
        }
        ControllerLocusAnimView controllerLocusAnimView = this.D;
        if (controllerLocusAnimView != null) {
            controllerLocusAnimView.setIsIos(this.Z);
        }
        ControllerLocusAnimView controllerLocusAnimView2 = this.D;
        if (controllerLocusAnimView2 != null) {
            controllerLocusAnimView2.setIsIos(this.Z);
        }
        ControllerSetView controllerSetView = this.J;
        if (controllerSetView != null) {
            controllerSetView.setIsIos(this.Z);
        }
        for (String str : strArr) {
            FloatTitleTabBean floatTitleTabBean = new FloatTitleTabBean();
            floatTitleTabBean.setTitleName(str);
            floatTitleTabBean.setSelect(false);
            str.hashCode();
            if (str.equals("换场景")) {
                floatTitleTabBean.setSelect(true);
            }
            this.i.add(floatTitleTabBean);
        }
        FloatTitleTabAdapter floatTitleTabAdapter = this.h;
        if (floatTitleTabAdapter != null) {
            floatTitleTabAdapter.notifyDataSetChanged();
        }
        if (this.v != null) {
            V0("换场景");
        }
    }

    public final void k0() {
        this.j = new ArrayList();
        this.l = this.d.findViewById(R.id.rv_theme);
        XLinearLayoutManager xLinearLayoutManager = new XLinearLayoutManager(CommonApp.e(), 0, false);
        this.l.setLayoutManager(xLinearLayoutManager);
        new PagerSnapHelper().attachToRecyclerView(this.l);
        this.l.addOnScrollListener(new b(xLinearLayoutManager));
        LsShowThemeAdapter lsShowThemeAdapter = new LsShowThemeAdapter(this.j, MyApp.q());
        this.k = lsShowThemeAdapter;
        lsShowThemeAdapter.b(this.Z);
        this.l.setAdapter(this.k);
        this.k.addChildClickViewIds(new int[]{R.id.ll_item_container, R.id.ll_sel_cj});
        this.k.setOnItemChildClickListener(new c());
        this.d.findViewById(R.id.ll_btn_last_theme).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_next_theme).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_last_theme).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_next_theme).setOnTouchListener(this);
    }

    public final void l0() {
        this.r = new FloatControlPendantLayersView(CommonApp.e());
        FrameLayout frameLayout = (FrameLayout) this.d.findViewById(R.id.fl_pendant_change_container);
        this.v = frameLayout;
        frameLayout.removeAllViews();
        this.v.addView(this.r);
        this.q = new FloatControlForegroundView(CommonApp.e());
        FrameLayout frameLayout2 = (FrameLayout) this.d.findViewById(R.id.fl_foreground_container);
        this.w = frameLayout2;
        frameLayout2.removeAllViews();
        this.w.addView(this.q);
    }

    public final void m0() {
        this.d.findViewById(R.id.tv_btn_sound_effect).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_rx_reset).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_rx_switch).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_goto_position1).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_goto_position2).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_bg_auto_play_float).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_bg_auto_play_float).setOnClickListener(this);
        this.d.findViewById(R.id.ll_show_locus_view2).setOnClickListener(this);
        this.d.findViewById(R.id.ll_pm_ql).setOnClickListener(this);
        this.d.findViewById(R.id.tv_foreground_switch).setOnClickListener(this);
        this.d.findViewById(R.id.ll_foreground_switch).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_bg_sound_change).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_bg_sound_change).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_use_record).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_use_record).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_search_float).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_search_float).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_green_live).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_blue_live).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_original_live).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_clean_screen).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_change_foreground).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_bg_prompt).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_show_yqm).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_pandent_layers).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_quick_actions3).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_no_green_live).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_clean_container).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_rx_reset).setOnClickListener(this);
        this.d.findViewById(R.id.ll_hm_db).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_rx_switch).setOnClickListener(this);
        this.d.findViewById(R.id.tv_btn_change_bg3).setOnClickListener(this);
        this.d.findViewById(R.id.tv_pendant_adjust3).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_koulan).setOnClickListener(this);
        this.d.findViewById(R.id.ll_btn_koulan).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_change_bg3).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_pendant_adjust3).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_sound_effect).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_rx_reset).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_rx_switch).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_goto_position1).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_goto_position2).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_bg_auto_play_float).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_bg_auto_play_float).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_show_locus_view2).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_pm_ql).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_foreground_switch).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_foreground_switch).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_bg_sound_change).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_bg_sound_change).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_use_record).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_use_record).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_search_float).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_search_float).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_green_live).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_blue_live).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_original_live).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_clean_screen).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_change_foreground).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_pandent_layers).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_no_green_live).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_quick_actions3).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_clean_container).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_rx_reset).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_hm_db).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_btn_rx_switch).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_bg_prompt).setOnTouchListener(this);
        this.d.findViewById(R.id.tv_btn_show_yqm).setOnTouchListener(this);
        this.d.findViewById(R.id.ll_container_outside_top).setOnClickListener(new View.OnClickListener() { // from class: glide.r_.a.p.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.q0(view);
            }
        });
        this.d.findViewById(R.id.tv_btn_bg_sound_change).setOnLongClickListener(new y0());
        this.d.findViewById(R.id.ll_btn_bg_sound_change).setOnLongClickListener(new z0());
    }

    public boolean n0() {
        return this.Z;
    }

    public boolean o0() {
        glide.o_.b.d dVar = this.c;
        if (dVar != null) {
            return dVar.g();
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
            case R.id.tv_close /* 2131364615 */:
                Q0();
                return;
            case R.id.iv_close_controller /* 2131362405 */:
                if (glide.w_.a.b.c.k(CommonApp.e())) {
                    this.W.setVisibility(0);
                    return;
                } else {
                    R();
                    return;
                }
            case R.id.ll_btn_bg_auto_play_float /* 2131362990 */:
            case R.id.tv_btn_bg_auto_play_float /* 2131364413 */:
                B0(320);
                return;
            case R.id.ll_btn_bg_sound_change /* 2131362992 */:
            case R.id.tv_btn_bg_sound_change /* 2131364417 */:
                B0(110);
                return;
            case R.id.ll_btn_clean_container /* 2131362998 */:
            case R.id.tv_btn_sound_effect /* 2131364539 */:
                this.g.E(3);
                return;
            case R.id.ll_btn_goto_position1 /* 2131363007 */:
                B0(214);
                return;
            case R.id.ll_btn_goto_position2 /* 2131363008 */:
                B0(314);
                return;
            case R.id.ll_btn_koulan /* 2131363014 */:
                this.g.E(12);
                return;
            case R.id.ll_btn_last_bg /* 2131363017 */:
                List<BgBean> list = this.m;
                if (list == null || list.size() == 0) {
                    return;
                }
                if (System.currentTimeMillis() - this.N < 300) {
                    W0("请慢一点");
                    return;
                }
                this.N = System.currentTimeMillis();
                if (this.g0 == 0) {
                    B0(108);
                    return;
                }
                C0('i' + glide.w_.a.m.f.a(this.m.get(this.g0 - 1)));
                return;
            case R.id.ll_btn_last_theme /* 2131363021 */:
                List<TemplateEntity> list2 = this.j;
                if (list2 == null || list2.size() == 0) {
                    return;
                }
                if (System.currentTimeMillis() - this.N < 300) {
                    W0("请慢一点");
                    return;
                } else {
                    this.N = System.currentTimeMillis();
                    B0(106);
                    return;
                }
            case R.id.ll_btn_next_bg /* 2131363027 */:
                List<BgBean> list3 = this.m;
                if (list3 == null || list3.size() == 0) {
                    return;
                }
                if (System.currentTimeMillis() - this.N < 300) {
                    W0("请慢一点");
                    return;
                }
                this.N = System.currentTimeMillis();
                if (this.g0 == this.m.size() - 1) {
                    B0(109);
                    return;
                }
                C0('i' + glide.w_.a.m.f.a(this.m.get(this.g0 + 1)));
                return;
            case R.id.ll_btn_next_theme /* 2131363031 */:
                List<TemplateEntity> list4 = this.j;
                if (list4 == null || list4.size() == 0) {
                    return;
                }
                if (System.currentTimeMillis() - this.N < 300) {
                    W0("请慢一点");
                    return;
                } else {
                    this.N = System.currentTimeMillis();
                    B0(107);
                    return;
                }
            case R.id.ll_btn_quick_actions3 /* 2131363037 */:
                boolean z2 = !this.Y;
                this.Y = z2;
                if (z2) {
                    this.d.findViewById(R.id.ll_bottom_btn_container).setVisibility(0);
                    ((ImageView) this.d.findViewById(R.id.iv_quick_actions3)).setImageResource(R.drawable.ic_float_layers_sq);
                    ((TextView) this.d.findViewById(R.id.tv_btn_quick_actions3)).setText("收起");
                    return;
                } else {
                    this.d.findViewById(R.id.ll_bottom_btn_container).setVisibility(8);
                    ((ImageView) this.d.findViewById(R.id.iv_quick_actions3)).setImageResource(R.drawable.ic_float_layers_zk);
                    ((TextView) this.d.findViewById(R.id.tv_btn_quick_actions3)).setText("展开");
                    return;
                }
            case R.id.ll_btn_rx_reset /* 2131363042 */:
            case R.id.tv_btn_rx_reset /* 2131364526 */:
                B0(209);
                return;
            case R.id.ll_btn_rx_switch /* 2131363044 */:
            case R.id.tv_btn_rx_switch /* 2131364528 */:
                B0(212);
                return;
            case R.id.ll_btn_search_float /* 2131363050 */:
            case R.id.tv_btn_search_float /* 2131364534 */:
                B0(911);
                this.g.E(0);
                return;
            case R.id.ll_btn_use_record /* 2131363054 */:
                B0(617);
                return;
            case R.id.ll_foreground_switch /* 2131363131 */:
            case R.id.tv_foreground_switch /* 2131364793 */:
                if (glide.w_.a.b.b.a || glide.w_.a.b.b.b || glide.w_.a.b.b.f416f) {
                    B0(111);
                    return;
                } else {
                    q.a.a.c.c().l(new glide.r_.a.d.j("多图层限时体验已到期！请先在直播端开通SVIP！"));
                    return;
                }
            case R.id.ll_hm_db /* 2131363168 */:
                B0(233);
                return;
            case R.id.ll_pm_ql /* 2131363316 */:
                B0(100);
                return;
            case R.id.ll_show_locus_view2 /* 2131363449 */:
                X0();
                return;
            case 2131364299:
                this.W.setVisibility(8);
                ControllerService s2 = MyApp.q().s();
                if (s2 != null) {
                    s2.J(false);
                    s2.a();
                }
                glide.r_.a.m.d.e().c();
                z0();
                return;
            case R.id.tv_btn_bg_prompt /* 2131364416 */:
                try {
                    this.x = Integer.parseInt(glide.w_.a.b.b.e());
                } catch (Exception unused) {
                }
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).B2(this.x), new s0());
                return;
            case R.id.tv_btn_blue_live /* 2131364423 */:
                B0(116);
                return;
            case R.id.tv_btn_change_bg3 /* 2131364426 */:
                V0("换场景");
                return;
            case R.id.tv_btn_change_foreground /* 2131364429 */:
                if (glide.w_.a.b.b.a || glide.w_.a.b.b.b || glide.w_.a.b.b.f416f) {
                    this.w.setVisibility(0);
                    return;
                } else {
                    W0("多图层限时体验已到期！请先在直播端开通SVIP！");
                    return;
                }
            case R.id.tv_btn_clean_screen /* 2131364439 */:
                B0(100);
                return;
            case R.id.tv_btn_green_live /* 2131364465 */:
                B0(113);
                return;
            case R.id.tv_btn_no_green_live /* 2131364485 */:
                B0(112);
                return;
            case R.id.tv_btn_original_live /* 2131364488 */:
                B0(114);
                return;
            case R.id.tv_btn_pandent_layers /* 2131364489 */:
                this.g.E(12);
                return;
            case R.id.tv_btn_reconnect /* 2131364515 */:
                if (p0()) {
                    w0();
                    return;
                } else {
                    glide.w_.a.m.b.g("请先开启WiFi");
                    return;
                }
            case R.id.tv_btn_show_yqm /* 2131364537 */:
                B0(348);
                return;
            case R.id.tv_btn_use_record /* 2131364554 */:
                B0(617);
                return;
            case 2131364579:
                this.W.setVisibility(8);
                return;
            case R.id.tv_pendant_adjust3 /* 2131365141 */:
                V0("场景\n调整");
                return;
            default:
                return;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            M0(view, motionEvent);
            M();
            return false;
        }
        glide.r_.a.p.e0.a(view.getContext(), 90);
        M0(view, motionEvent);
        glide.w_.a.m.a.c("ACTION_DOWN");
        M();
        Timer timer = new Timer();
        this.f378f = timer;
        timer.schedule(new u0(view), 200L);
        D0(view);
        return false;
    }

    public boolean p0() {
        NetworkInfo networkInfo;
        if (T() == null || (networkInfo = ((ConnectivityManager) T().getSystemService("connectivity")).getNetworkInfo(1)) == null) {
            return false;
        }
        return networkInfo.isConnected();
    }

    public void s0() {
        View view = this.d;
        if (view != null) {
            view.findViewById(R.id.ll_btn_last_bg).performClick();
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void soketConnectState(glide.r_.a.d.l lVar) {
        glide.w_.a.m.a.c("ControllerStateEvent:" + lVar.a());
        glide.w_.a.m.a.c("ControllerStateEvent:" + this.d);
        if (this.d != null) {
            x0(lVar.a());
        }
    }

    public void t0() {
        this.d.findViewById(R.id.ll_btn_last_theme).performClick();
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void themeViewClick(glide.r_.a.d.p pVar) {
        char c2;
        String a2 = pVar.a();
        int hashCode = a2.hashCode();
        if (hashCode == -799616773) {
            if (a2.equals("float_theme_track_click")) {
                c2 = 2;
            }
            c2 = 65535;
        } else if (hashCode != -401058493) {
            if (hashCode == -386596438 && a2.equals("float_theme_search_click")) {
                c2 = 0;
            }
            c2 = 65535;
        } else {
            if (a2.equals("float_theme_sound_effect_click")) {
                c2 = 1;
            }
            c2 = 65535;
        }
        if (c2 != 0) {
            return;
        }
        this.c.q(32);
    }

    public void u0() {
        View view = this.d;
        if (view != null) {
            view.findViewById(R.id.ll_btn_next_bg).performClick();
        }
    }

    public void v0() {
        this.d.findViewById(R.id.ll_btn_next_theme).performClick();
    }

    public void w0() {
        this.S.setVisibility(0);
        this.T.setVisibility(8);
        this.d.findViewById(R.id.iv_connect_state).setBackgroundResource(R.drawable.shape_float_reconnect_dot);
        ((TextView) this.d.findViewById(R.id.tv_connect_state)).setText("重新连接中");
        ((TextView) this.d.findViewById(R.id.tv_connect_state)).setTextColor(Color.parseColor("#ffFFAD00"));
        ControllerService controllerService = this.a;
        if (controllerService == null) {
            this.V = 0;
            this.S.setVisibility(8);
            this.T.setVisibility(0);
        } else {
            if (controllerService.z()) {
                return;
            }
            this.V = 0;
            this.S.setVisibility(8);
            this.T.setVisibility(0);
        }
    }

    public final void x0(int i2) {
        if (i2 == 0) {
            this.V = 0;
            this.S.setVisibility(8);
            this.T.setVisibility(0);
            glide.r_.a.p.i iVar = this.R;
            if (iVar != null) {
                iVar.d();
                this.R = null;
            }
            ((TextView) this.d.findViewById(R.id.tv_connect_toast)).setText("遥控器已断开连接,请点击顶部重连按钮连接");
            this.d.findViewById(R.id.tv_connect_toast).setVisibility(0);
            q.a.a.c.c().l(new glide.r_.a.d.w(506));
            return;
        }
        if (i2 == 2) {
            this.S.setVisibility(0);
            this.T.setVisibility(8);
            this.d.findViewById(R.id.iv_connect_state).setBackgroundResource(R.drawable.shape_float_reconnect_dot);
            ((TextView) this.d.findViewById(R.id.tv_connect_state)).setText("重新连接中");
            ((TextView) this.d.findViewById(R.id.tv_connect_state)).setTextColor(Color.parseColor("#ffFFAD00"));
            ((TextView) this.d.findViewById(R.id.tv_connect_toast)).setText("遥控器正在重新连接中,请稍后");
            this.d.findViewById(R.id.tv_connect_toast).setVisibility(0);
            this.V = 1;
            return;
        }
        if (i2 != 3) {
            return;
        }
        this.S.setVisibility(0);
        this.T.setVisibility(8);
        this.d.findViewById(R.id.iv_connect_state).setBackgroundResource(R.drawable.shape_float_connect_dot);
        ((TextView) this.d.findViewById(R.id.tv_connect_state)).setText("遥控器已连接");
        ((TextView) this.d.findViewById(R.id.tv_connect_state)).setTextColor(Color.parseColor("#ff34C057"));
        ((TextView) this.d.findViewById(R.id.tv_connect_toast)).setVisibility(8);
        this.V = 2;
    }

    public final boolean y0(ControlThemeInfoEvent controlThemeInfoEvent) {
        Y(R.id.tv_next_theme_name1).setVisibility(TextUtils.isEmpty(controlThemeInfoEvent.getCurrentThemeName()) ? 8 : 0);
        Y(R.id.tv_next_bg_name1).setVisibility(TextUtils.isEmpty(controlThemeInfoEvent.getCurrentThemeName()) ? 8 : 0);
        Y(R.id.tv_video_time1).setVisibility(TextUtils.isEmpty(controlThemeInfoEvent.getCurrentThemeName()) ? 8 : 0);
        Y(R.id.tv_bg_num1).setVisibility(TextUtils.isEmpty(controlThemeInfoEvent.getCurrentThemeName()) ? 8 : 0);
        return TextUtils.isEmpty(controlThemeInfoEvent.getCurrentThemeName());
    }

    public void z0() {
        glide.o_.b.d dVar = this.c;
        if (dVar != null) {
            dVar.a();
            this.c.j();
        }
        glide.o_.b.d dVar2 = this.b;
        if (dVar2 != null) {
            dVar2.a();
            this.b.j();
        }
        if (o0 != null) {
            o0 = null;
        }
        glide.r_.a.p.p.m().s();
        q.a.a.c.c().r(this);
        a1();
        if (!glide.w_.a.m.i.a("first_use_new_customize_keyboard")) {
            glide.w_.a.m.i.j("first_use_new_customize_keyboard", true);
        }
        M();
        Timer timer = this.k0;
        if (timer != null) {
            timer.cancel();
            this.k0 = null;
        }
        Timer timer2 = this.l0;
        if (timer2 != null) {
            timer2.cancel();
            this.l0 = null;
        }
    }
}
