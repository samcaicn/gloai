package com.six.meishelibrary.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.example.faceunitytest.R;
import com.faceunity.fulivedemo.BeautyConfig;
import com.faceunity.fulivedemo.entity.MzTxBean;
import com.faceunity.fulivedemo.entity.MzTxMode;
import com.faceunity.fulivedemo.event.OpenVipEvent;
import com.faceunity.fulivedemo.event.SelAvtEvent;
import com.faceunity.fulivedemo.ui.TouchStateTextView;
import com.faceunity.fulivedemo.ui.adapter.MzTxAdapter;
import com.faceunity.fulivedemo.ui.beautybox.BaseBeautyBox;
import com.faceunity.fulivedemo.ui.beautybox.BeautyBox;
import com.faceunity.fulivedemo.ui.beautybox.BeautyBoxGroup;
import com.faceunity.fulivedemo.ui.seekbar.DiscreteSeekBar;
import com.faceunity.fulivedemo.utils.OnMultiClickListener;
import com.google.android.material.tabs.TabLayout;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import com.six.meishelibrary.entity.MsFilterEnum;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MsBeautyControlView extends FrameLayout implements TouchStateTextView.OnTouchStateListener {
    public DiscreteSeekBar A;
    public TouchStateTextView B;
    public String[] C;
    public int D;
    public MzTxAdapter E;
    public String[] F;
    public t G;
    public final List<glide.w_.b.b.b> H;
    public glide.w_.b.b.b I;
    public int J;
    public BeautyConfig K;
    public final Context L;
    public u M;
    public String N;
    public ImageView a;
    public FrameLayout b;
    public LinearLayout c;
    public LinearLayout d;
    public BeautyBoxGroup e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f311f;
    public LinearLayout g;
    public BeautyBoxGroup h;
    public RecyclerView i;
    public LinearLayout j;
    public TabLayout k;
    public RecyclerView l;
    public RecyclerView m;
    public RecyclerView n;
    public RecyclerView o;
    public RecyclerView p;
    public RecyclerView q;
    public LinearLayout r;
    public TabLayout s;
    public RecyclerView t;
    public ImageView u;
    public LinearLayout v;
    public TextView w;
    public Switch x;
    public Switch y;
    public TextView z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TabLayout.OnTabSelectedListener {
        public a() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            MsBeautyControlView.this.o0();
            String str = MsBeautyControlView.this.F[tab.getPosition()];
            MsBeautyControlView.this.t.setVisibility(8);
            MsBeautyControlView.this.u.setVisibility(8);
            str.hashCode();
            if (str.equals("假脸有风险")) {
                MsBeautyControlView.this.v.setVisibility(8);
                MsBeautyControlView.this.u.setVisibility(0);
            } else if (str.equals("热门经典")) {
                MsBeautyControlView.this.t.setVisibility(0);
                MsBeautyControlView.this.v.setVisibility(0);
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements CompoundButton.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton == null || compoundButton.isPressed()) {
                if (MsBeautyControlView.this.M != null) {
                    MsBeautyControlView.this.M.isOpenMy(z);
                }
                MsBeautyControlView.this.K.setOpenBeauty(z);
                glide.w_.b.a.c().u(z);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements CompoundButton.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            MsBeautyControlView.this.K.setOpenTx(z);
            glide.w_.b.a.c().v(z);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ TabLayout a;

        public d(TabLayout tabLayout) {
            this.a = tabLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            String selBeautyViewName = MsBeautyControlView.this.K.getSelBeautyViewName();
            if (!glide.w_.a.b.b.x() && !glide.w_.a.b.b.f416f && TextUtils.equals(selBeautyViewName, "美型")) {
                MsBeautyControlView.this.K.setSelBeautyViewName("美肤");
                selBeautyViewName = "美肤";
            }
            selBeautyViewName.hashCode();
            char c = 65535;
            switch (selBeautyViewName.hashCode()) {
                case 918264:
                    if (selBeautyViewName.equals("滤镜")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1034685:
                    if (selBeautyViewName.equals("美型")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1035192:
                    if (selBeautyViewName.equals("美妆")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1045206:
                    if (selBeautyViewName.equals("美肤")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1022069919:
                    if (selBeautyViewName.equals("脸部特效")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.a.getTabAt(2).select();
                    return;
                case 1:
                    this.a.getTabAt(1).select();
                    return;
                case 2:
                    this.a.getTabAt(3).select();
                    return;
                case 3:
                    this.a.getTabAt(2).select();
                    this.a.getTabAt(0).select();
                    return;
                case 4:
                    this.a.getTabAt(4).select();
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends glide.w_.a.f.h_.l {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                int i = eVar.a;
                if (i != -1 && i != MsBeautyControlView.this.E.getDownloadPosition()) {
                    MsBeautyControlView.this.E.setDownloadPosition(e.this.a);
                    glide.w_.a.m.a.a("index:" + e.this.a);
                }
                MsBeautyControlView.this.E.setRingProgress(this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MsBeautyControlView.this.N = "";
                if (!new File(e.this.c).exists()) {
                    MsBeautyControlView.this.E.setDownloadPosition(-1);
                    return;
                }
                glide.w_.a.m.a.b("aaat", "下载成功:savePath" + e.this.c);
                MzTxBean mzTxBean = (MzTxBean) MsBeautyControlView.this.E.getItem(e.this.a);
                mzTxBean.setResourcesAss(e.this.c);
                MsBeautyControlView.this.E.setRingProgress(100);
                MsBeautyControlView.this.E.setDownloadPosition2(-1);
                MsBeautyControlView.this.E.setSelMzTxName(mzTxBean.getName());
                MsBeautyControlView.this.K.setSelTxName(mzTxBean.getName());
                glide.w_.b.a.c().m(mzTxBean);
                q.a.a.c.c().l(new SelAvtEvent(mzTxBean.getName()));
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MsBeautyControlView.this.E.setDownloadPosition(-1);
                glide.w_.a.m.b.f("下载失败！");
            }
        }

        public e(int i, String str, String str2) {
            this.a = i;
            this.b = str;
            this.c = str2;
        }

        public void onComplete() {
            if (MsBeautyControlView.this.t == null) {
                return;
            }
            glide.w_.a.m.e.A(this.b, this.c);
            ((BaseActivity) glide.w_.a.b.c.i().j()).m().post(new b());
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            MsBeautyControlView.this.N = "";
            if (MsBeautyControlView.this.t == null) {
                return;
            }
            ((BaseActivity) glide.w_.a.b.c.i().j()).m().post(new c());
            glide.t_.a.f.b("onFail:" + th);
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (MsBeautyControlView.this.t == null || eVar.c() <= 0) {
                return;
            }
            ((BaseActivity) glide.w_.a.b.c.i().j()).m().post(new a((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends OnMultiClickListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                glide.w_.b.b.a_.f();
                MsBeautyControlView.this.K.putFaceMsSkinParamAll(glide.w_.b.b.a_.c);
                MsBeautyControlView.this.q0();
                MsBeautyControlView.this.k0(MsBeautyControlView.this.e.getCheckedBeautyBoxId());
                MsBeautyControlView.this.setRecoverFaceSkinEnable(false);
                MsBeautyControlView.this.m0();
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public f() {
        }

        public void onMultiClick(View view) {
            TipPop tipPop = new TipPop(view.getContext());
            tipPop.l0(MsBeautyControlView.this.L.getString(R.string.dialog_reset_avatar_model));
            tipPop.p0(new a());
            tipPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements BeautyBoxGroup.OnCheckedChangeListener {
        public g() {
        }

        public void onCheckedChanged(BeautyBoxGroup beautyBoxGroup, int i) {
            MsBeautyControlView.this.A.setVisibility(4);
            if (i == R.id.beauty_box_blur_level1) {
                glide.w_.b.b.a_.V = 1;
                MsBeautyControlView.this.K.setSelMeiFuType(1);
            } else if (i == R.id.beauty_box_blur_level2) {
                glide.w_.b.b.a_.V = 2;
                MsBeautyControlView.this.K.setSelMeiFuType(2);
            } else if (i == R.id.beauty_box_blur_level3) {
                glide.w_.b.b.a_.V = 3;
                MsBeautyControlView.this.K.setSelMeiFuType(3);
            } else if (i == R.id.beauty_box_blur_level4) {
                glide.w_.b.b.a_.V = 4;
                MsBeautyControlView.this.K.setSelMeiFuType(4);
            } else if (i == R.id.beauty_box_color_level1) {
                glide.w_.b.b.a_.W = 1;
                MsBeautyControlView.this.K.setSelMeiBaiType(1);
            } else if (i == R.id.beauty_box_color_level2) {
                glide.w_.b.b.a_.W = 2;
                MsBeautyControlView.this.K.setSelMeiBaiType(2);
            } else if (i == R.id.beauty_box_color_level3) {
                glide.w_.b.b.a_.W = 3;
                MsBeautyControlView.this.K.setSelMeiBaiType(3);
            }
            MsBeautyControlView.this.m0();
            MsBeautyControlView.this.X();
            MsBeautyControlView.this.k0(i);
            MsBeautyControlView.this.K.setSelMsFaceSkinViewId(MsBeautyControlView.this.K.getViewName(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends OnMultiClickListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                glide.w_.b.b.a_.e();
                MsBeautyControlView.this.K.setSelMeiFuType(2);
                MsBeautyControlView.this.K.setSelMeiBaiType(2);
                MsBeautyControlView.this.K.putMsFaceShapeParamAll(glide.w_.b.b.a_.s);
                MsBeautyControlView msBeautyControlView = MsBeautyControlView.this;
                msBeautyControlView.k0(msBeautyControlView.h.getCheckedBeautyBoxId());
                MsBeautyControlView.this.setRecoverFaceShapeEnable(false);
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public h() {
        }

        public void onMultiClick(View view) {
            TipPop tipPop = new TipPop(view.getContext());
            tipPop.l0(MsBeautyControlView.this.L.getString(R.string.dialog_reset_avatar_model));
            tipPop.p0(new a());
            tipPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements BeautyBoxGroup.OnCheckedChangeListener {
        public i() {
        }

        public void onCheckedChanged(BeautyBoxGroup beautyBoxGroup, int i) {
            MsBeautyControlView.this.A.setVisibility(4);
            MsBeautyControlView.this.k0(i);
            MsBeautyControlView.this.K.setSelMsFaceShapeViewId(MsBeautyControlView.this.K.getViewName(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends DiscreteSeekBar.OnSimpleProgressChangeListener {
        public j() {
        }

        public void onProgressChanged(DiscreteSeekBar discreteSeekBar, int i, boolean z) {
            if (z) {
                float max = (i * 1.0f) / discreteSeekBar.getMax();
                glide.w_.a.m.a.b("aatt", "value:" + i);
                glide.w_.a.m.a.b("aatt", "seekBar.getMin():" + discreteSeekBar.getMin());
                glide.w_.a.m.a.b("aatt", "seekBar.getMax():" + discreteSeekBar.getMin());
                MsBeautyControlView.this.z.setText(String.valueOf(i));
                MsBeautyControlView.this.z.setVisibility(0);
                String selBeautyViewName = MsBeautyControlView.this.K.getSelBeautyViewName();
                if (TextUtils.equals("美肤", selBeautyViewName)) {
                    int checkedBeautyBoxId = MsBeautyControlView.this.e.getCheckedBeautyBoxId();
                    glide.w_.b.b.a_.h(MsBeautyControlView.this.K.getViewName(checkedBeautyBoxId), max);
                    MsBeautyControlView.this.K.putMsFaceSkinParam(MsBeautyControlView.this.K.getViewName(checkedBeautyBoxId), max);
                    MsBeautyControlView.this.X();
                    return;
                }
                if (TextUtils.equals("美型", selBeautyViewName)) {
                    int checkedBeautyBoxId2 = MsBeautyControlView.this.h.getCheckedBeautyBoxId();
                    glide.w_.b.b.a_.h(MsBeautyControlView.this.K.getViewName(checkedBeautyBoxId2), max);
                    MsBeautyControlView.this.K.putMsFaceShapeParam(MsBeautyControlView.this.K.getViewName(checkedBeautyBoxId2), max);
                    MsBeautyControlView.this.W();
                    return;
                }
                if (TextUtils.equals("滤镜", selBeautyViewName)) {
                    MsBeautyControlView.this.G.setFilterLevels(max);
                    return;
                }
                if (TextUtils.equals("美妆", selBeautyViewName)) {
                    String selMzTabName = MsBeautyControlView.this.K.getSelMzTabName();
                    selMzTabName.hashCode();
                    char c = 65535;
                    switch (selMzTabName.hashCode()) {
                        case 698143:
                            if (selMzTabName.equals("口红")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 970677:
                            if (selMzTabName.equals("眼影")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 972274:
                            if (selMzTabName.equals("眉毛")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 975312:
                            if (selMzTabName.equals("睫毛")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 978691:
                            if (selMzTabName.equals("眼线")) {
                                c = 4;
                                break;
                            }
                            break;
                        case 1059572:
                            if (selMzTabName.equals("腮红")) {
                                c = 5;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            MsBeautyControlView.this.q.setVisibility(0);
                            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelKouHongName())) {
                                return;
                            }
                            MsBeautyControlView.this.K.getMzStrengthMap().put(MsBeautyControlView.this.K.getSelKouHongName(), Float.valueOf(max));
                            glide.w_.b.a.c().r();
                            return;
                        case 1:
                            MsBeautyControlView.this.n.setVisibility(0);
                            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelYanYingName())) {
                                return;
                            }
                            MsBeautyControlView.this.K.getMzStrengthMap().put(MsBeautyControlView.this.K.getSelYanYingName(), Float.valueOf(max));
                            glide.w_.b.a.c().B();
                            return;
                        case 2:
                            MsBeautyControlView.this.l.setVisibility(0);
                            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelMeiMaoName())) {
                                return;
                            }
                            MsBeautyControlView.this.K.getMzStrengthMap().put(MsBeautyControlView.this.K.getSelMeiMaoName(), Float.valueOf(max));
                            glide.w_.b.a.c().t();
                            return;
                        case 3:
                            MsBeautyControlView.this.m.setVisibility(0);
                            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelJieMaoName())) {
                                return;
                            }
                            MsBeautyControlView.this.K.getMzStrengthMap().put(MsBeautyControlView.this.K.getSelJieMaoName(), Float.valueOf(max));
                            glide.w_.b.a.c().p();
                            return;
                        case 4:
                            MsBeautyControlView.this.o.setVisibility(0);
                            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelYanXianName())) {
                                return;
                            }
                            MsBeautyControlView.this.K.getMzStrengthMap().put(MsBeautyControlView.this.K.getSelYanXianName(), Float.valueOf(max));
                            glide.w_.b.a.c().z();
                            return;
                        case 5:
                            MsBeautyControlView.this.p.setVisibility(0);
                            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelSaiHongName())) {
                                return;
                            }
                            MsBeautyControlView.this.K.getMzStrengthMap().put(MsBeautyControlView.this.K.getSelSaiHongName(), Float.valueOf(max));
                            glide.w_.b.a.c().x();
                            return;
                        default:
                            return;
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ MzTxAdapter a;

        public k(MzTxAdapter mzTxAdapter) {
            this.a = mzTxAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MzTxBean mzTxBean = (MzTxBean) this.a.getItem(i);
            if (TextUtils.equals("无", mzTxBean.getName())) {
                this.a.setSelMzTxName("");
                MsBeautyControlView.this.K.setSelMeiMaoName("");
                glide.w_.b.a.c().s(null);
                return;
            }
            if (TextUtils.equals(this.a.getSelMzTxName(), mzTxBean.getName())) {
                this.a.setSelMzTxName("");
                MsBeautyControlView.this.K.setSelMeiMaoName("");
                glide.w_.b.a.c().s(null);
            } else if (!glide.w_.a.b.b.s() && !TextUtils.equals("暗黑眉毛", mzTxBean.getName())) {
                q.a.a.c.c().l(new OpenVipEvent());
                return;
            } else {
                this.a.setSelMzTxName(mzTxBean.getName());
                MsBeautyControlView.this.K.setSelMeiMaoName(mzTxBean.getName());
                glide.w_.b.a.c().s(mzTxBean);
            }
            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelMeiMaoName())) {
                MsBeautyControlView.this.A.setVisibility(4);
                MsBeautyControlView.this.z.setVisibility(4);
                return;
            }
            MsBeautyControlView.this.A.setVisibility(0);
            int mzStrength = (int) (MsBeautyControlView.this.K.getMzStrength(MsBeautyControlView.this.K.getSelMeiMaoName()) * 100.0f);
            MsBeautyControlView.this.z.setText(String.valueOf(mzStrength));
            MsBeautyControlView.this.z.setVisibility(0);
            MsBeautyControlView.this.A.setProgress(mzStrength);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ MzTxAdapter a;

        public l(MzTxAdapter mzTxAdapter) {
            this.a = mzTxAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MzTxBean mzTxBean = (MzTxBean) this.a.getItem(i);
            if (TextUtils.equals(this.a.getSelMzTxName(), mzTxBean.getName()) || TextUtils.equals("无", mzTxBean.getName())) {
                this.a.setSelMzTxName("");
                MsBeautyControlView.this.K.setSelJieMaoName("");
                glide.w_.b.a.c().o(null);
            } else if (!glide.w_.a.b.b.s() && !TextUtils.equals("暗黑睫毛", mzTxBean.getName())) {
                q.a.a.c.c().l(new OpenVipEvent());
                return;
            } else {
                this.a.setSelMzTxName(mzTxBean.getName());
                MsBeautyControlView.this.K.setSelJieMaoName(mzTxBean.getName());
                glide.w_.b.a.c().o(mzTxBean);
            }
            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelJieMaoName())) {
                MsBeautyControlView.this.A.setVisibility(4);
                MsBeautyControlView.this.z.setVisibility(4);
                return;
            }
            MsBeautyControlView.this.A.setVisibility(0);
            int mzStrength = (int) (MsBeautyControlView.this.K.getMzStrength(MsBeautyControlView.this.K.getSelJieMaoName()) * 100.0f);
            MsBeautyControlView.this.A.setProgress(mzStrength);
            MsBeautyControlView.this.z.setText(String.valueOf(mzStrength));
            MsBeautyControlView.this.z.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ MzTxAdapter a;

        public m(MzTxAdapter mzTxAdapter) {
            this.a = mzTxAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MzTxBean mzTxBean = (MzTxBean) this.a.getItem(i);
            if (TextUtils.equals(this.a.getSelMzTxName(), mzTxBean.getName()) || TextUtils.equals("无", mzTxBean.getName())) {
                this.a.setSelMzTxName("");
                MsBeautyControlView.this.K.setSelYanYingName("");
                glide.w_.b.a.c().A(null);
            } else if (!glide.w_.a.b.b.s() && !TextUtils.equals("暗黑眼影", mzTxBean.getName())) {
                q.a.a.c.c().l(new OpenVipEvent());
                return;
            } else {
                this.a.setSelMzTxName(mzTxBean.getName());
                MsBeautyControlView.this.K.setSelYanYingName(mzTxBean.getName());
                glide.w_.b.a.c().A(mzTxBean);
            }
            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelYanYingName())) {
                MsBeautyControlView.this.A.setVisibility(4);
                MsBeautyControlView.this.z.setVisibility(4);
                return;
            }
            MsBeautyControlView.this.A.setVisibility(0);
            int mzStrength = (int) (MsBeautyControlView.this.K.getMzStrength(MsBeautyControlView.this.K.getSelYanYingName()) * 100.0f);
            MsBeautyControlView.this.A.setProgress(mzStrength);
            MsBeautyControlView.this.z.setText(String.valueOf(mzStrength));
            MsBeautyControlView.this.z.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ MzTxAdapter a;

        public n(MzTxAdapter mzTxAdapter) {
            this.a = mzTxAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MzTxBean mzTxBean = (MzTxBean) this.a.getItem(i);
            if (TextUtils.equals(this.a.getSelMzTxName(), mzTxBean.getName()) || TextUtils.equals("无", mzTxBean.getName())) {
                this.a.setSelMzTxName("");
                MsBeautyControlView.this.K.setSelYanXianName("");
                glide.w_.b.a.c().y(null);
            } else if (!glide.w_.a.b.b.s() && !TextUtils.equals("暗黑眼线", mzTxBean.getName())) {
                q.a.a.c.c().l(new OpenVipEvent());
                return;
            } else {
                this.a.setSelMzTxName(mzTxBean.getName());
                MsBeautyControlView.this.K.setSelYanXianName(mzTxBean.getName());
                glide.w_.b.a.c().y(mzTxBean);
            }
            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelYanXianName())) {
                MsBeautyControlView.this.A.setVisibility(4);
                MsBeautyControlView.this.z.setVisibility(4);
                return;
            }
            MsBeautyControlView.this.A.setVisibility(0);
            int mzStrength = (int) (MsBeautyControlView.this.K.getMzStrength(MsBeautyControlView.this.K.getSelYanXianName()) * 100.0f);
            MsBeautyControlView.this.A.setProgress(mzStrength);
            MsBeautyControlView.this.z.setText(String.valueOf(mzStrength));
            MsBeautyControlView.this.z.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ MzTxAdapter a;

        public o(MzTxAdapter mzTxAdapter) {
            this.a = mzTxAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MzTxBean mzTxBean = (MzTxBean) this.a.getItem(i);
            if (TextUtils.equals(this.a.getSelMzTxName(), mzTxBean.getName()) || TextUtils.equals("无", mzTxBean.getName())) {
                this.a.setSelMzTxName("");
                MsBeautyControlView.this.K.setSelSaiHongName("");
                glide.w_.b.a.c().w(null);
            } else if (!glide.w_.a.b.b.s() && !TextUtils.equals("烟熏腮红", mzTxBean.getName())) {
                q.a.a.c.c().l(new OpenVipEvent());
                return;
            } else {
                this.a.setSelMzTxName(mzTxBean.getName());
                MsBeautyControlView.this.K.setSelSaiHongName(mzTxBean.getName());
                glide.w_.b.a.c().w(mzTxBean);
            }
            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelSaiHongName())) {
                MsBeautyControlView.this.A.setVisibility(4);
                MsBeautyControlView.this.z.setVisibility(4);
                return;
            }
            MsBeautyControlView.this.A.setVisibility(0);
            int mzStrength = (int) (MsBeautyControlView.this.K.getMzStrength(MsBeautyControlView.this.K.getSelSaiHongName()) * 100.0f);
            MsBeautyControlView.this.A.setProgress(mzStrength);
            MsBeautyControlView.this.z.setText(String.valueOf(mzStrength));
            MsBeautyControlView.this.z.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ MzTxAdapter a;
        public final /* synthetic */ MzTxAdapter b;

        public p(MzTxAdapter mzTxAdapter, MzTxAdapter mzTxAdapter2) {
            this.a = mzTxAdapter;
            this.b = mzTxAdapter2;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MzTxBean mzTxBean = (MzTxBean) this.a.getItem(i);
            if (TextUtils.equals(this.b.getSelMzTxName(), mzTxBean.getName()) || TextUtils.equals("无", mzTxBean.getName())) {
                this.a.setSelMzTxName("");
                MsBeautyControlView.this.K.setSelKouHongName("");
                glide.w_.b.a.c().q(null);
            } else if (!glide.w_.a.b.b.s() && !TextUtils.equals("暗黑口红", mzTxBean.getName())) {
                q.a.a.c.c().l(new OpenVipEvent());
                return;
            } else {
                this.a.setSelMzTxName(mzTxBean.getName());
                MsBeautyControlView.this.K.setSelKouHongName(mzTxBean.getName());
                glide.w_.b.a.c().q(mzTxBean);
            }
            if (TextUtils.isEmpty(MsBeautyControlView.this.K.getSelKouHongName())) {
                MsBeautyControlView.this.A.setVisibility(4);
                MsBeautyControlView.this.z.setVisibility(4);
                return;
            }
            MsBeautyControlView.this.A.setVisibility(0);
            int mzStrength = (int) (MsBeautyControlView.this.K.getMzStrength(MsBeautyControlView.this.K.getSelKouHongName()) * 100.0f);
            MsBeautyControlView.this.A.setProgress(mzStrength);
            MsBeautyControlView.this.z.setText(String.valueOf(mzStrength));
            MsBeautyControlView.this.z.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements glide.i_.a.a.a.g.d {
        public q() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MsBeautyControlView.this.l0(i, (MzTxBean) MsBeautyControlView.this.E.getItem(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements TabLayout.OnTabSelectedListener {
        public final /* synthetic */ String[] a;
        public final /* synthetic */ TabLayout b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TabLayout.Tab tabAt;
                TabLayout.Tab tabAt2;
                TabLayout.Tab tabAt3;
                TabLayout.Tab tabAt4;
                String selBeautyViewName = MsBeautyControlView.this.K.getSelBeautyViewName();
                if (TextUtils.equals(selBeautyViewName, "美肤") && (tabAt4 = r.this.b.getTabAt(0)) != null) {
                    tabAt4.select();
                }
                if (TextUtils.equals(selBeautyViewName, "滤镜") && (tabAt3 = r.this.b.getTabAt(2)) != null) {
                    tabAt3.select();
                }
                if (TextUtils.equals(selBeautyViewName, "美妆") && (tabAt2 = r.this.b.getTabAt(3)) != null) {
                    tabAt2.select();
                }
                if (!TextUtils.equals(selBeautyViewName, "脸部特效") || (tabAt = r.this.b.getTabAt(4)) == null) {
                    return;
                }
                tabAt.select();
            }
        }

        public r(String[] strArr, TabLayout tabLayout) {
            this.a = strArr;
            this.b = tabLayout;
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x02b0, code lost:
        
            if (r1.equals("睫毛") == false) goto L75;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onTabSelected(com.google.android.material.tabs.TabLayout.Tab r18) {
            /*
                Method dump skipped, instructions count: 1574
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.six.meishelibrary.ui.MsBeautyControlView.r.onTabSelected(com.google.android.material.tabs.TabLayout$Tab):void");
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(MsBeautyControlView.this.getContext(), R.style.TabSelUn3);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s implements TabLayout.OnTabSelectedListener {
        public s() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00c1, code lost:
        
            if (r5.equals("眼线") == false) goto L4;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onTabSelected(com.google.android.material.tabs.TabLayout.Tab r5) {
            /*
                Method dump skipped, instructions count: 830
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.six.meishelibrary.ui.MsBeautyControlView.s.onTabSelected(com.google.android.material.tabs.TabLayout$Tab):void");
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t extends RecyclerView.Adapter<b> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends OnMultiClickListener {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            public void onMultiClick(View view) {
                MsBeautyControlView.this.J = this.a;
                MsBeautyControlView.this.K.setMsSelFilterPosition(MsBeautyControlView.this.J);
                MsBeautyControlView msBeautyControlView = MsBeautyControlView.this;
                msBeautyControlView.I = (glide.w_.b.b.b) msBeautyControlView.H.get(MsBeautyControlView.this.J);
                glide.w_.b.b.a_.g(MsBeautyControlView.this.I);
                Float f2 = (Float) MsBeautyControlView.this.K.getMsFilterLevel().get(MsBeautyControlView.this.I.c());
                if (f2 == null) {
                    f2 = Float.valueOf(0.4f);
                }
                glide.w_.b.b.a_.h("滤镜", f2.floatValue());
                if (MsBeautyControlView.this.J >= 0) {
                    MsBeautyControlView.this.k0(R.id.filter_recycle_view);
                } else {
                    MsBeautyControlView.this.A.setVisibility(4);
                    MsBeautyControlView.this.z.setVisibility(4);
                }
                t.this.notifyDataSetChanged();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends RecyclerView.ViewHolder {
            public ImageView a;
            public TextView b;
            public View c;

            public b(t tVar, View view) {
                super(view);
                this.a = (ImageView) view.findViewById(R.id.control_recycler_img);
                this.b = (TextView) view.findViewById(R.id.control_recycler_text);
                this.c = view.findViewById(R.id.view_frame);
            }
        }

        public t() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(b bVar, @SuppressLint({"RecyclerView"}) int i) {
            List list = MsBeautyControlView.this.H;
            bVar.a.setImageResource(((glide.w_.b.b.b) list.get(i)).a());
            bVar.b.setText(((glide.w_.b.b.b) list.get(i)).c());
            if (MsBeautyControlView.this.J == i) {
                bVar.c.setVisibility(0);
                bVar.b.setSelected(true);
            } else {
                bVar.c.setVisibility(8);
                bVar.a.setBackgroundResource(0);
                bVar.b.setSelected(false);
            }
            ((RecyclerView.ViewHolder) bVar).itemView.setOnClickListener(new a(i));
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new b(this, LayoutInflater.from(MsBeautyControlView.this.L).inflate(R.layout.layout_beauty_control_recycler_ms, viewGroup, false));
        }

        public int getItemCount() {
            return MsBeautyControlView.this.H.size();
        }

        public void setFilterLevels(float f2) {
            if (MsBeautyControlView.this.J >= 0) {
                MsBeautyControlView.this.setFilterLevel(((glide.w_.b.b.b) MsBeautyControlView.this.H.get(MsBeautyControlView.this.J)).c(), f2);
            }
        }

        public void setFilterProgress() {
            if (MsBeautyControlView.this.J > 0) {
                MsBeautyControlView msBeautyControlView = MsBeautyControlView.this;
                msBeautyControlView.i0(msBeautyControlView.a0(((glide.w_.b.b.b) msBeautyControlView.H.get(MsBeautyControlView.this.J)).c()));
            } else {
                MsBeautyControlView.this.A.setVisibility(4);
                MsBeautyControlView.this.z.setVisibility(4);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface u {
        void isOpenMy(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface v {
    }

    public MsBeautyControlView(Context context) {
        this(context, null);
    }

    public MsBeautyControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MsBeautyControlView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.D = -1;
        this.L = context;
        this.H = MsFilterEnum.getFiltersByFilterType();
        LayoutInflater.from(context).inflate(R.layout.layout_beauty_control_ms, this);
        b0();
    }

    private void setIcon(int i2) {
        if (i2 == -1) {
            return;
        }
        BaseBeautyBox findViewById = findViewById(i2);
        if (findViewById instanceof BaseBeautyBox) {
            findViewById.setOpen(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecoverFaceShapeEnable(boolean z) {
        if (z) {
            this.g.setAlpha(1.0f);
        } else {
            this.g.setAlpha(0.6f);
        }
        this.g.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecoverFaceSkinEnable(boolean z) {
        if (z) {
            this.d.setAlpha(1.0f);
        } else {
            this.d.setAlpha(0.6f);
        }
        this.d.setEnabled(z);
    }

    public final void W() {
        if (glide.w_.b.b.a_.a()) {
            setRecoverFaceShapeEnable(true);
        } else {
            setRecoverFaceShapeEnable(false);
        }
    }

    public final void X() {
        if (glide.w_.b.b.a_.b()) {
            setRecoverFaceSkinEnable(true);
        } else {
            setRecoverFaceSkinEnable(false);
        }
    }

    public final void Y(String str) {
        this.f311f.setVisibility(8);
        this.c.setVisibility(8);
        this.i.setVisibility(8);
        this.A.setVisibility(8);
        if (TextUtils.equals(str, "美肤")) {
            this.c.setVisibility(0);
            this.c.requestLayout();
        } else if (TextUtils.equals(str, "美型")) {
            this.f311f.setVisibility(0);
            this.f311f.requestLayout();
        } else if (TextUtils.equals(str, "滤镜")) {
            this.i.setVisibility(0);
            this.G.setFilterProgress();
        }
    }

    public final void Z(String str, String str2, String str3, int i2) {
        this.N = str3;
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(str3, new e(i2, str, str2));
    }

    public float a0(String str) {
        String str2 = "FilterLevel_" + str;
        Float f2 = (Float) this.K.getMsFilterLevel().get(str2);
        if (f2 == null) {
            f2 = Float.valueOf(0.4f);
            this.K.getMsFilterLevel().put(str2, f2);
        }
        setFilterLevel(str, f2.floatValue());
        return f2.floatValue();
    }

    public final void b0() {
        boolean equals = TextUtils.equals(getContext().getClass().getName(), "com.luxin.yichuang.ui.act.CameraActivity");
        glide.w_.a.m.a.b("aaat", "BeautyControlView_initView");
        String h2 = glide.w_.a.m.i.h("beauty_config");
        if (!TextUtils.isEmpty(h2) && h2.contains("selFaceShapeViewId")) {
            h2 = "";
        }
        if (!TextUtils.isEmpty(h2)) {
            this.K = (BeautyConfig) glide.w_.a.m.f.b(h2, BeautyConfig.class);
        }
        if (this.K == null) {
            this.K = new BeautyConfig();
        }
        glide.w_.b.a.c().n(this.K, equals);
        m0();
        MzTxMode mzTxMode = new MzTxMode();
        this.a = (ImageView) findViewById(R.id.iv_vip_mark);
        this.b = (FrameLayout) findViewById(R.id.fl_my_top);
        this.c = (LinearLayout) findViewById(R.id.fl_face_skin_items);
        this.d = (LinearLayout) findViewById(R.id.ll_recover_face_skin);
        this.e = findViewById(R.id.beauty_group_skin_beauty);
        this.f311f = (LinearLayout) findViewById(R.id.fl_face_shape_items);
        this.g = (LinearLayout) findViewById(R.id.ll_recover_face_shape);
        this.h = findViewById(R.id.beauty_group_face_shape);
        this.i = findViewById(R.id.filter_recycle_view);
        this.j = (LinearLayout) findViewById(R.id.ll_dj);
        this.k = findViewById(R.id.tab_layout_dj);
        this.l = findViewById(R.id.rv_mei_mao);
        this.m = findViewById(R.id.rv_jie_mao);
        this.n = findViewById(R.id.rv_yan_ying);
        this.o = findViewById(R.id.rv_yan_xian);
        this.p = findViewById(R.id.rv_sai_hong);
        this.q = findViewById(R.id.rv_kou_hong);
        this.r = (LinearLayout) findViewById(R.id.ll_tx);
        this.s = findViewById(R.id.tab_layout_tx);
        this.t = findViewById(R.id.rv_tx);
        this.u = (ImageView) findViewById(R.id.iv_jy_jia_lian);
        this.v = (LinearLayout) findViewById(R.id.ll_my_bottom);
        this.w = (TextView) findViewById(R.id.tv_my_or_tx);
        this.x = (Switch) findViewById(R.id.switch_beauty);
        this.y = (Switch) findViewById(R.id.switch_beauty_tx);
        this.z = (TextView) findViewById(R.id.tv_seek_bar_num);
        this.A = findViewById(R.id.beauty_seek_bar);
        TouchStateTextView findViewById = findViewById(R.id.tv_compare);
        this.B = findViewById;
        findViewById.setOnTouchStateListener(this);
        this.l.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.m.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.n.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.o.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.p.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.q.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.t.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        MzTxAdapter mzTxAdapter = new MzTxAdapter(mzTxMode.getMeiMaoList());
        mzTxAdapter.setSelMzTxName(this.K.getSelMeiMaoName());
        mzTxAdapter.setOnItemClickListener(new k(mzTxAdapter));
        this.l.setAdapter(mzTxAdapter);
        MzTxAdapter mzTxAdapter2 = new MzTxAdapter(mzTxMode.getJieMaoList());
        mzTxAdapter2.setSelMzTxName(this.K.getSelJieMaoName());
        mzTxAdapter2.setOnItemClickListener(new l(mzTxAdapter2));
        this.m.setAdapter(mzTxAdapter2);
        MzTxAdapter mzTxAdapter3 = new MzTxAdapter(mzTxMode.getYanYingList());
        mzTxAdapter3.setSelMzTxName(this.K.getSelYanYingName());
        mzTxAdapter3.setOnItemClickListener(new m(mzTxAdapter3));
        this.n.setAdapter(mzTxAdapter3);
        MzTxAdapter mzTxAdapter4 = new MzTxAdapter(mzTxMode.getYanXianList());
        mzTxAdapter4.setSelMzTxName(this.K.getSelYanXianName());
        mzTxAdapter4.setOnItemClickListener(new n(mzTxAdapter4));
        this.o.setAdapter(mzTxAdapter4);
        MzTxAdapter mzTxAdapter5 = new MzTxAdapter(mzTxMode.getSaiHongList());
        mzTxAdapter5.setSelMzTxName(this.K.getSelSaiHongName());
        mzTxAdapter5.setOnItemClickListener(new o(mzTxAdapter5));
        this.p.setAdapter(mzTxAdapter5);
        MzTxAdapter mzTxAdapter6 = new MzTxAdapter(mzTxMode.getKouHongList());
        mzTxAdapter6.setSelMzTxName(this.K.getSelKouHongName());
        mzTxAdapter6.setOnItemClickListener(new p(mzTxAdapter6, mzTxAdapter5));
        this.q.setAdapter(mzTxAdapter6);
        MzTxAdapter mzTxAdapter7 = new MzTxAdapter(mzTxMode.getTxList());
        this.E = mzTxAdapter7;
        mzTxAdapter7.setTx(true);
        if (!TextUtils.isEmpty(this.K.getSelTxName())) {
            MzTxBean mzTxBean = mzTxMode.getMzTxBean(mzTxMode.getTxList(), this.K.getSelTxName());
            if (!TextUtils.isEmpty(mzTxBean.getLicAss())) {
                StringBuilder sb = new StringBuilder();
                sb.append(CommonApp.e().getExternalFilesDir("ms").getAbsolutePath());
                String str = File.separator;
                sb.append(str);
                sb.append("avt");
                String sb2 = sb.toString();
                String[] split = mzTxBean.getDownUrl().split("/");
                if (glide.w_.a.m.e.r(sb2 + str + split[split.length - 1])) {
                    this.E.setSelMzTxName(this.K.getSelTxName());
                } else {
                    this.K.setSelTxName("");
                }
            }
        }
        this.E.setOnItemClickListener(new q());
        this.t.setAdapter(this.E);
        TabLayout findViewById2 = findViewById(R.id.tab_layout);
        String[] strArr = {"美肤", "美型", "滤镜", "美妆", "脸部特效"};
        for (int i2 = 0; i2 < 5; i2++) {
            findViewById2.addTab(findViewById2.newTab());
            TabLayout.Tab tabAt = findViewById2.getTabAt(i2);
            if (tabAt != null) {
                tabAt.setText(strArr[i2]);
            }
        }
        findViewById2.addOnTabSelectedListener(new r(strArr, findViewById2));
        this.C = new String[]{"眉毛", "睫毛", "眼影", "眼线", "腮红", "口红"};
        for (int i3 = 0; i3 < this.C.length; i3++) {
            TabLayout tabLayout = this.k;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt2 = this.k.getTabAt(i3);
            if (tabAt2 != null) {
                tabAt2.setCustomView(R.layout.tab_mz_view);
            }
        }
        n0();
        this.k.addOnTabSelectedListener(new s());
        this.F = new String[]{"热门经典", "假脸有风险"};
        for (int i4 = 0; i4 < this.F.length; i4++) {
            TabLayout tabLayout2 = this.s;
            tabLayout2.addTab(tabLayout2.newTab());
            TabLayout.Tab tabAt3 = this.s.getTabAt(i4);
            if (tabAt3 != null) {
                tabAt3.setCustomView(R.layout.tab_mz_view);
            }
        }
        o0();
        this.s.addOnTabSelectedListener(new a());
        for (Map.Entry entry : this.K.getFaceMsSkinParams().entrySet()) {
            glide.w_.b.b.a_.h((String) entry.getKey(), ((Float) entry.getValue()).floatValue());
        }
        for (Map.Entry entry2 : this.K.getFaceMsShapeParams().entrySet()) {
            glide.w_.b.b.a_.h((String) entry2.getKey(), ((Float) entry2.getValue()).floatValue());
        }
        this.J = this.K.getSelMsFilterPosition();
        if (this.H.size() - 1 < this.J) {
            this.J = 0;
        }
        this.I = this.H.get(this.J);
        h0();
        u uVar = this.M;
        if (uVar != null) {
            uVar.isOpenMy(this.K.isOpenBeauty());
        }
        this.x.setOnCheckedChangeListener(new b());
        this.x.setChecked(this.K.isOpenBeauty());
        Switch r1 = (Switch) findViewById(R.id.switch_beauty_tx);
        this.y = r1;
        r1.setOnCheckedChangeListener(new c());
        this.y.setChecked(this.K.isOpenTx());
        e0();
        c0();
        d0();
        f0();
        post(new d(findViewById2));
    }

    public final void c0() {
        this.g.setOnClickListener(new h());
        this.h.setOnCheckedChangeListener(new i());
        W();
    }

    public final void d0() {
        this.i.setLayoutManager(new LinearLayoutManager(this.L, 0, false));
        t tVar = new t();
        this.G = tVar;
        this.i.setAdapter(tVar);
        this.i.getItemAnimator().setSupportsChangeAnimations(false);
    }

    public final void e0() {
        this.d.setOnClickListener(new f());
        this.e.setOnCheckedChangeListener(new g());
        X();
    }

    public final void f0() {
        this.A.setOnProgressChangeListener(new j());
    }

    public void g0() {
        q0();
        p0();
    }

    public void h0() {
        ImageView imageView = this.a;
        if (imageView == null) {
            return;
        }
        int i2 = R.drawable.icon_vip_mark_zb;
        imageView.setImageResource(i2);
        if (glide.w_.a.b.b.x()) {
            this.a.setVisibility(0);
            return;
        }
        this.a.setVisibility(0);
        if (glide.w_.a.b.b.f416f) {
            this.a.setImageResource(R.drawable.icon_mx_ty);
        } else {
            this.a.setImageResource(i2);
        }
    }

    public final void i0(float f2) {
        j0(f2, 0, 100);
    }

    public final void j0(float f2, int i2, int i3) {
        glide.t_.a.f.b("value:" + f2);
        this.A.setVisibility(0);
        this.z.setVisibility(0);
        this.A.setMin(i2);
        this.A.setMax(i3);
        int i4 = (int) (f2 * i3);
        this.A.setProgress(i4);
        this.z.setText(i4 + "");
    }

    public final void k0(int i2) {
        if (i2 == -1) {
            return;
        }
        int i3 = 0;
        float c2 = glide.w_.b.b.a_.c(glide.w_.b.b.a_.d(i2));
        glide.w_.a.m.a.b("aatt", "value:" + c2);
        if (i2 == R.id.beauty_box_cheek_thinning || i2 == R.id.beauty_box_cheek_v || i2 == R.id.beauty_box_cheek_narrow || i2 == R.id.beauty_box_cheek_small || i2 == R.id.beauty_box_intensity_chin || i2 == R.id.beauty_box_intensity_forehead || i2 == R.id.beauty_box_suo_tou || i2 == R.id.beauty_box_quan_gu || i2 == R.id.beauty_box_tai_yang_xue || i2 == R.id.beauty_box_long_nose || i2 == R.id.beauty_box_intensity_nose || i2 == R.id.beauty_box_kuan_bi_liang || i2 == R.id.beauty_box_bi_tou || i2 == R.id.beauty_box_eye_enlarge || i2 == R.id.beauty_box_canthus || i2 == R.id.beauty_box_eye_space || i2 == R.id.beauty_box_eye_rotate || i2 == R.id.beauty_box_yan_gao_du || i2 == R.id.beauty_box_yan_kuan_du || i2 == R.id.beauty_box_yan_hu_du || i2 == R.id.beauty_box_yan_shang_xia || i2 == R.id.beauty_box_intensity_mouth || i2 == R.id.beauty_box_philtrum || i2 == R.id.beauty_box_smile || i2 == R.id.beauty_box_mei_cu_xi || i2 == R.id.beauty_box_mei_jiao_du || i2 == R.id.beauty_box_mei_shang_xia || i2 == R.id.beauty_box_mei_jian_ju) {
            i3 = -100;
        } else if (i2 == R.id.filter_recycle_view) {
            Float f2 = (Float) this.K.getMsFilterLevel().get(this.I.c());
            if (f2 == null) {
                f2 = Float.valueOf(0.4f);
            }
            c2 = f2.floatValue();
        }
        j0(c2, i3, 100);
    }

    public final void l0(int i2, MzTxBean mzTxBean) {
        if (TextUtils.equals(this.E.getSelMzTxName(), mzTxBean.getName()) || TextUtils.equals("无", mzTxBean.getName())) {
            this.E.setSelMzTxName("");
            this.K.setSelTxName("");
            glide.w_.b.a.c().m(null);
            q.a.a.c.c().l(new SelAvtEvent("无"));
            return;
        }
        boolean z = false;
        if (glide.w_.a.b.b.s() || TextUtils.equals("花环", mzTxBean.getName()) || (glide.w_.a.b.b.o() && "眼镜1_鳌拜_大发辫".contains(mzTxBean.getName()))) {
            z = true;
        }
        if (!z) {
            q.a.a.c.c().l(new OpenVipEvent());
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getContext().getExternalFilesDir("ms").getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("avt");
        String sb2 = sb.toString();
        String[] split = mzTxBean.getDownUrl().split("/");
        String str2 = split[split.length - 1];
        String str3 = sb2 + str + str2 + ".temp";
        String str4 = sb2 + str + str2;
        if (!glide.w_.a.m.e.q(getContext().getFilesDir().getAbsolutePath() + str + ".effectsdk/assetpackage/arscene/" + mzTxBean.getLicAss().replace("assets:/meishe/avt/", "").replace(".lic", ""))) {
            glide.w_.a.m.e.e(str4);
        }
        if (glide.w_.a.m.e.s(str4)) {
            mzTxBean.setResourcesAss(str4);
            this.E.setSelMzTxName(mzTxBean.getName());
            this.K.setSelTxName(mzTxBean.getName());
            glide.w_.b.a.c().m(mzTxBean);
            q.a.a.c.c().l(new SelAvtEvent(mzTxBean.getName()));
            return;
        }
        if (!TextUtils.isEmpty(this.N)) {
            glide.w_.a.m.b.f("当前正在下载资源，请稍后在点");
            return;
        }
        glide.w_.a.f.h_.m.j().f();
        glide.w_.a.m.e.e(str3);
        Z(str3, str4, mzTxBean.getDownUrl(), i2);
    }

    public final void m0() {
        BeautyBox findViewById = findViewById(R.id.beauty_box_blur_level1);
        BeautyBox findViewById2 = findViewById(R.id.beauty_box_blur_level2);
        BeautyBox findViewById3 = findViewById(R.id.beauty_box_blur_level3);
        BeautyBox findViewById4 = findViewById(R.id.beauty_box_blur_level4);
        int i2 = glide.w_.b.b.a_.V;
        if (i2 == 1) {
            findViewById.showCir();
            findViewById2.hideCir();
            findViewById3.hideCir();
            findViewById4.hideCir();
        } else if (i2 == 2) {
            findViewById.hideCir();
            findViewById2.showCir();
            findViewById3.hideCir();
            findViewById4.hideCir();
        } else if (i2 == 3) {
            findViewById.hideCir();
            findViewById2.hideCir();
            findViewById3.showCir();
            findViewById4.hideCir();
        } else if (i2 == 4) {
            findViewById.hideCir();
            findViewById2.hideCir();
            findViewById3.hideCir();
            findViewById4.showCir();
        }
        BeautyBox findViewById5 = findViewById(R.id.beauty_box_color_level1);
        BeautyBox findViewById6 = findViewById(R.id.beauty_box_color_level2);
        BeautyBox findViewById7 = findViewById(R.id.beauty_box_color_level3);
        int i3 = glide.w_.b.b.a_.W;
        if (i3 == 1) {
            findViewById5.showCir();
            findViewById6.hideCir();
            findViewById7.hideCir();
        } else if (i3 == 2) {
            findViewById5.hideCir();
            findViewById6.showCir();
            findViewById7.hideCir();
        } else {
            if (i3 != 3) {
                return;
            }
            findViewById5.hideCir();
            findViewById6.hideCir();
            findViewById7.showCir();
        }
    }

    public final void n0() {
        for (int i2 = 0; i2 < this.C.length; i2++) {
            TabLayout.Tab tabAt = this.k.getTabAt(i2);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i2 == this.k.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_mz_tab_sel);
                    textView.setTextColor(glide.w_.a.m.c.p(R.color.white));
                } else {
                    textView.setBackgroundColor(0);
                    textView.setTextColor(glide.w_.a.m.c.p(R.color.white_60));
                }
                textView.setText(this.C[i2]);
            }
        }
    }

    public final void o0() {
        for (int i2 = 0; i2 < this.F.length; i2++) {
            TabLayout.Tab tabAt = this.s.getTabAt(i2);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i2 == this.s.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_mz_tab_sel);
                    textView.setTextColor(glide.w_.a.m.c.p(R.color.white));
                } else {
                    textView.setBackgroundColor(0);
                    textView.setTextColor(glide.w_.a.m.c.p(R.color.white_60));
                }
                textView.setText(this.F[i2]);
            }
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.K.isOpenBeauty()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0 || action == 2) {
            view.setAlpha(0.7f);
            glide.w_.b.a.c().v(false);
        } else if (action == 1) {
            view.setAlpha(1.0f);
            glide.w_.b.a.c().v(true);
        }
        return true;
    }

    public final void p0() {
        setIcon(R.id.beauty_box_cheek_thinning);
        setIcon(R.id.beauty_box_cheek_v);
        setIcon(R.id.beauty_box_cheek_narrow);
        setIcon(R.id.beauty_box_cheek_small);
        setIcon(R.id.beauty_box_intensity_chin);
        setIcon(R.id.beauty_box_intensity_forehead);
        setIcon(R.id.beauty_box_suo_tou);
        setIcon(R.id.beauty_box_quan_gu);
        setIcon(R.id.beauty_box_tai_yang_xue);
        setIcon(R.id.beauty_box_long_nose);
        setIcon(R.id.beauty_box_intensity_nose);
        setIcon(R.id.beauty_box_kuan_bi_liang);
        setIcon(R.id.beauty_box_bi_tou);
        setIcon(R.id.beauty_box_eye_enlarge);
        setIcon(R.id.beauty_box_canthus);
        setIcon(R.id.beauty_box_eye_space);
        setIcon(R.id.beauty_box_eye_rotate);
        setIcon(R.id.beauty_box_yan_gao_du);
        setIcon(R.id.beauty_box_yan_kuan_du);
        setIcon(R.id.beauty_box_yan_hu_du);
        setIcon(R.id.beauty_box_yan_shang_xia);
        setIcon(R.id.beauty_box_intensity_mouth);
        setIcon(R.id.beauty_box_philtrum);
        setIcon(R.id.beauty_box_smile);
        setIcon(R.id.beauty_box_mei_cu_xi);
        setIcon(R.id.beauty_box_mei_jiao_du);
        setIcon(R.id.beauty_box_mei_shang_xia);
        setIcon(R.id.beauty_box_mei_jian_ju);
    }

    public final void q0() {
        setIcon(R.id.beauty_box_blur_level1);
        setIcon(R.id.beauty_box_blur_level2);
        setIcon(R.id.beauty_box_blur_level3);
        setIcon(R.id.beauty_box_blur_level4);
        setIcon(R.id.beauty_box_color_level1);
        setIcon(R.id.beauty_box_color_level2);
        setIcon(R.id.beauty_box_color_level3);
        setIcon(R.id.beauty_box_red_level);
        setIcon(R.id.beauty_box_qu_you_guang);
        setIcon(R.id.beauty_box_nasolabial);
        setIcon(R.id.beauty_box_sharpen);
        setIcon(R.id.beauty_box_eye_bright);
        setIcon(R.id.beauty_box_pouch);
        setIcon(R.id.beauty_box_tooth_whiten);
        setIcon(R.id.beauty_box_qing_xi_du);
    }

    public void setAvtName(String str) {
        int i2 = 0;
        for (MzTxBean mzTxBean : this.E.getData()) {
            if (TextUtils.equals(mzTxBean.getName(), str)) {
                l0(i2, mzTxBean);
                return;
            }
            i2++;
        }
    }

    public void setFilterLevel(String str, float f2) {
        this.K.putMsFilterData(str, f2);
    }

    public void setOnIsOpenMy(u uVar) {
        this.M = uVar;
        BeautyConfig beautyConfig = this.K;
        if (beautyConfig != null) {
            uVar.isOpenMy(beautyConfig.isOpenBeauty());
        }
    }

    public void setOnUseCourseListener(v vVar) {
    }
}
