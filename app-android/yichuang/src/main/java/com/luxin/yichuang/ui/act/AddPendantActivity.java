package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AddPendantSelAdapter;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.bean.PendantBean;
import com.luxin.yichuang.pop.SelPendantKtTypePop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.ui.fragment.AddBgPhotoFragment;
import com.luxin.yichuang.ui.fragment.AddPendantMyFragment;
import com.luxin.yichuang.ui.fragment.AddPendantNetFragment;
import com.luxin.yichuang.ui.fragment.MaterialVipTgYetBuySonFragment;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.r_.a.d.p;
import glide.r_.a.d.v0;
import glide.r_.a.n.g.m;
import glide.r_.a.n.g.n;
import glide.r_.a.p.a0;
import glide.r_.a.p.z;
import glide.w_.a.f.h_.l;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantActivity extends BaseActivity {
    public AddPendantMyFragment g;
    public AddPendantNetFragment h;
    public AddPendantMyFragment i;

    @BindView(R.id.iv_no_sel_bg)
    public ImageView ivNoSelBg;
    public AddBgPhotoFragment j;
    public AddPendantSelAdapter k;
    public int n;
    public String[] p;
    public MaterialVipTgYetBuySonFragment q;
    public int r;

    @BindView(R.id.rv_sel_pendant)
    public RecyclerView rvSelPendant;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.tv_no_sel_bg)
    public TextView tvNoSelBg;

    @BindView(R.id.tv_sel_num)
    public TextView tvSelNum;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;
    public List<AddPendantBean> l = new ArrayList();
    public List<PendantCustomEntity> m = new ArrayList();
    public int o = 1;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<Long>> {
        public a(AddPendantActivity addPendantActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TabLayout.OnTabSelectedListener {
        public b() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
            int position = tab.getPosition();
            if (AddPendantActivity.this.j == null || position != 0) {
                return;
            }
            AddPendantActivity.this.j.p0();
        }

        public void onTabSelected(TabLayout.Tab tab) {
            if (AddPendantActivity.this.tabLayout.isEnabled()) {
                glide.w_.a.m.a.b("aaae", "selTabPosition:" + tab.getPosition());
                AddPendantActivity.this.d0();
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AddPendantActivity.this.d0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.i_.a.a.a.g.b {
        public d() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131362429) {
                return;
            }
            glide.r_.a.n.b.g((AddPendantBean) AddPendantActivity.this.k.getItem(i));
            q.a.a.c.c().l(new glide.r_.a.d.f());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.w_.a.i.b.a {
        public e() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            AddPendantActivity.this.finish();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements SelPendantKtTypePop.a {
        public f() {
        }

        @Override // com.luxin.yichuang.pop.SelPendantKtTypePop.a
        public void a(int i) {
            AddPendantActivity.this.o = i;
            AddPendantActivity.this.R();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends Thread {
        public g() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AddPendantActivity.this.T((AddPendantBean) AddPendantActivity.this.l.get(0));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements z.g {
        public final /* synthetic */ PendantCustomEntity a;
        public final /* synthetic */ AddPendantBean b;

        public h(PendantCustomEntity pendantCustomEntity, AddPendantBean addPendantBean) {
            this.a = pendantCustomEntity;
            this.b = addPendantBean;
        }

        @Override // glide.r_.a.p.z.g
        public void a(String str) {
            if (glide.r_.a.n.d.e) {
                AddPendantActivity.this.Z(this.a);
                AddPendantActivity.this.o();
                AddPendantActivity.this.finish();
                return;
            }
            int intValue = this.a.getId().intValue();
            this.a.setPendantId(intValue);
            glide.w_.a.m.a.a("pendantId:" + intValue);
            n.c().l(this.a);
            AddPendantActivity.this.m.add(0, this.a);
            AddPendantActivity.this.S(this.a);
            AddPendantActivity.this.l.remove(this.b);
            if (AddPendantActivity.this.l.size() != 0) {
                AddPendantActivity.this.T((AddPendantBean) AddPendantActivity.this.l.get(0));
            } else {
                AddPendantActivity.this.a0();
                AddPendantActivity.this.o();
                glide.w_.a.m.b.f("挂件添加成功");
            }
        }

        @Override // glide.r_.a.p.z.g
        public void onSuccess(String str) {
            this.a.setThumbnailUrl(str);
            if (glide.r_.a.n.d.e) {
                AddPendantActivity.this.Z(this.a);
                AddPendantActivity.this.o();
                AddPendantActivity.this.finish();
                return;
            }
            int intValue = this.a.getId().intValue();
            this.a.setPendantId(intValue);
            glide.w_.a.m.a.a("pendantId:" + intValue);
            n.c().l(this.a);
            AddPendantActivity.this.m.add(0, this.a);
            AddPendantActivity.this.S(this.a);
            AddPendantActivity.this.l.remove(this.b);
            if (AddPendantActivity.this.l.size() != 0) {
                AddPendantActivity.this.T((AddPendantBean) AddPendantActivity.this.l.get(0));
            } else {
                AddPendantActivity.this.a0();
                AddPendantActivity.this.o();
                glide.w_.a.m.b.f("挂件添加成功");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends l {
        public final /* synthetic */ PendantCustomEntity a;
        public final /* synthetic */ AddPendantBean b;

        public i(PendantCustomEntity pendantCustomEntity, AddPendantBean addPendantBean) {
            this.a = pendantCustomEntity;
            this.b = addPendantBean;
        }

        public void onComplete() {
            AddPendantActivity.this.C("正在下载\n100%");
            AddPendantActivity.this.o();
            n.c().d(this.a);
            AddPendantActivity.this.W(this.a, false, this.b);
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddPendantActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            AddPendantActivity.this.o();
            glide.t_.a.f.b("onFail:" + th);
            var r3 = AddPendantActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("下载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (eVar.c() <= 0) {
                return;
            }
            AddPendantActivity addPendantActivity = AddPendantActivity.this;
            addPendantActivity.C("正在下载\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends l {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ PendantBean.ListDTO c;
        public final /* synthetic */ AddPendantBean e;

        public j(String str, String str2, PendantBean.ListDTO listDTO, AddPendantBean addPendantBean) {
            this.a = str;
            this.b = str2;
            this.c = listDTO;
            this.e = addPendantBean;
        }

        public void onComplete() {
            if (AddPendantActivity.this.rvSelPendant == null) {
                return;
            }
            glide.w_.a.m.e.A(this.a, this.b);
            AddPendantActivity.this.b0(this.b, this.c, this.e);
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddPendantActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            if (AddPendantActivity.this.rvSelPendant == null) {
                return;
            }
            glide.t_.a.f.b("onFail:" + th);
            var r3 = AddPendantActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (AddPendantActivity.this.rvSelPendant == null || eVar.c() <= 0) {
                return;
            }
            eVar.b();
            eVar.c();
        }
    }

    public static boolean Y(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static void e0(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) AddPendantActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        V();
    }

    public final void R() {
        this.m.clear();
        this.m.addAll(n.c().f());
        if (this.l.size() == 0) {
            return;
        }
        y(200);
        this.n = this.l.size();
        new g().start();
    }

    public final void S(PendantCustomEntity pendantCustomEntity) {
        PendantClassifyEntity d2;
        if (pendantCustomEntity == null) {
            return;
        }
        if (glide.r_.a.n.b.b != 0 && (d2 = m.b().d(glide.r_.a.n.b.a, 0)) != null) {
            Gson c2 = glide.w_.a.m.f.c();
            List list = (List) c2.fromJson(d2.getPendantClassifyListIdsJson(), new a(this).getType());
            if (list == null) {
                list = new ArrayList();
            }
            list.add(0, pendantCustomEntity.getId());
            d2.setPendantClassifyListIdsJson(c2.toJson(list));
            m.b().i(d2);
        }
        c0('v' + glide.w_.a.m.f.a(m.b().g(0)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(AddPendantBean addPendantBean) {
        String str;
        int size = this.n - this.l.size();
        if (glide.r_.a.n.d.e) {
            C("正在添加贴纸" + size + "/" + this.n);
        } else {
            C("正在添加挂件" + size + "/" + this.n);
        }
        if (!TextUtils.isEmpty(addPendantBean.getLocalPath())) {
            String localPath = addPendantBean.getLocalPath();
            PendantCustomEntity pendantCustomEntity = new PendantCustomEntity();
            pendantCustomEntity.setPendantBgPath(localPath);
            if (glide.w_.a.m.e.v(localPath)) {
                MediaPlayer mediaPlayer = new MediaPlayer();
                try {
                    mediaPlayer.setDataSource(localPath);
                    mediaPlayer.prepare();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                long duration = mediaPlayer.getDuration();
                pendantCustomEntity.setIsVideo(true);
                pendantCustomEntity.setVideoTime(duration > 0 ? duration : 1L);
            } else {
                pendantCustomEntity.setVideoTime(1L);
                pendantCustomEntity.setIsVideo(false);
                pendantCustomEntity.setIsOpenVoice(false);
            }
            pendantCustomEntity.setPendantName("自定义1");
            U(pendantCustomEntity);
            pendantCustomEntity.setIsCustom(true);
            int i2 = this.o;
            if (i2 == 1) {
                pendantCustomEntity.setIsPickGreen(true);
            } else if (i2 == 2) {
                pendantCustomEntity.setIsPickGreen(false);
            } else if (i2 == 3) {
                pendantCustomEntity.setIsPickGreen(true);
                pendantCustomEntity.setKtColorType(1);
            }
            pendantCustomEntity.setIsFullScreen(false);
            pendantCustomEntity.setPlayType(1);
            pendantCustomEntity.setIsAutoPlay(true);
            pendantCustomEntity.setIsOpenVoice(true);
            pendantCustomEntity.setStrength(30);
            pendantCustomEntity.setChromaticAberration(70);
            pendantCustomEntity.setUserId(glide.w_.a.b.b.i());
            pendantCustomEntity.setCreateTime(System.currentTimeMillis());
            if (!glide.r_.a.n.d.e) {
                n.c().d(pendantCustomEntity);
            }
            l();
            z.b(this, pendantCustomEntity.getPendantBgPath(), new h(pendantCustomEntity, addPendantBean));
            return;
        }
        if (addPendantBean.getPendantCustomEntity() != null) {
            PendantCustomEntity pendantCustomEntity2 = addPendantBean.getPendantCustomEntity();
            pendantCustomEntity2.setId(null);
            pendantCustomEntity2.setCreateTime(System.currentTimeMillis());
            U(pendantCustomEntity2);
            n.c().d(pendantCustomEntity2);
            this.m.add(0, pendantCustomEntity2);
            S(pendantCustomEntity2);
            this.l.remove(addPendantBean);
            if (this.l.size() == 0) {
                a0();
                o();
                glide.w_.a.m.b.f("挂件添加成功");
            } else {
                T(this.l.get(0));
            }
        }
        if (addPendantBean.getListDTO() != null) {
            PendantBean.ListDTO listDTO = addPendantBean.getListDTO();
            l();
            String absolutePath = getExternalFilesDir("pendant").getAbsolutePath();
            String q = glide.w_.a.m.c.q(listDTO.getUrl());
            String str2 = absolutePath + "/" + q;
            String str3 = absolutePath + "/" + q.split("\\.")[0] + ".temp";
            File file = new File(str2);
            if ((!file.exists() || file.length() <= 0) && q.endsWith(".svga")) {
                String str4 = CommonApp.e().getFilesDir().getAbsolutePath() + File.separator + "pendant";
                String str5 = str4 + "/" + q.split("\\.")[0] + ".temp";
                file = new File(str4 + "/" + q);
                str = str5;
                str2 = str4 + "/" + q;
            } else {
                str = str3;
            }
            if (!file.exists() || file.length() <= 0) {
                glide.w_.a.f.h_.m.j().f();
                X(str, str2, listDTO.getUrl(), listDTO, addPendantBean);
            } else {
                b0(str2, listDTO, addPendantBean);
            }
        }
        if (TextUtils.isEmpty(addPendantBean.getBuyGjJson())) {
            return;
        }
        PendantCustomEntity pendantCustomEntity3 = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(addPendantBean.getBuyGjJson(), PendantCustomEntity.class);
        PendantCustomEntity h2 = n.c().h(pendantCustomEntity3.getCreateTime());
        if (h2 != null) {
            W(h2, true, addPendantBean);
            return;
        }
        StringBuilder sb = new StringBuilder();
        l();
        sb.append(getExternalFilesDir("pendant").getAbsolutePath());
        sb.append(File.separator);
        String str6 = sb.toString() + glide.w_.a.m.c.q(pendantCustomEntity3.getDownloadUrl());
        pendantCustomEntity3.setId(null);
        pendantCustomEntity3.setServiceId(addPendantBean.getTgGjDetailsBeanId());
        pendantCustomEntity3.setPendantId(addPendantBean.getTgGjDetailsBeanId());
        if (TextUtils.isEmpty(pendantCustomEntity3.getThumbnailUrl())) {
            pendantCustomEntity3.setThumbnailUrl(pendantCustomEntity3.getDownloadUrl());
        }
        if (pendantCustomEntity3.getCreateTime() == 0) {
            pendantCustomEntity3.setCreateTime(System.currentTimeMillis());
        }
        pendantCustomEntity3.setPendantBgPath(str6);
        if (glide.w_.a.m.e.r(str6)) {
            n.c().d(pendantCustomEntity3);
            W(pendantCustomEntity3, false, addPendantBean);
        } else {
            File file2 = new File(str6);
            glide.w_.a.m.c.e(str6);
            glide.w_.a.f.h_.m.j().s(file2);
            glide.w_.a.f.h_.m.j().r(pendantCustomEntity3.getDownloadUrl(), new i(pendantCustomEntity3, addPendantBean));
        }
    }

    public final void U(PendantCustomEntity pendantCustomEntity) {
        String pendantName = pendantCustomEntity.getPendantName();
        if (TextUtils.isEmpty(pendantName)) {
            pendantName = "自定义";
            pendantCustomEntity.setPendantName("自定义");
        }
        Iterator<PendantCustomEntity> it = this.m.iterator();
        while (it.hasNext()) {
            if (pendantName.equals(it.next().getPendantName())) {
                char[] charArray = pendantName.toCharArray();
                StringBuilder sb = new StringBuilder();
                for (int length = charArray.length - 1; length >= 0; length--) {
                    char c2 = charArray[length];
                    if (!Y(String.valueOf(c2))) {
                        break;
                    }
                    sb.append(c2);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    pendantCustomEntity.setPendantName(pendantName + "1");
                } else {
                    String sb2 = sb.reverse().toString();
                    pendantCustomEntity.setPendantName(pendantName.replace(sb2, "") + (Integer.parseInt(sb2) + 1));
                }
                U(pendantCustomEntity);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V() {
        if (glide.r_.a.n.b.c.size() <= 0) {
            finish();
            return;
        }
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0("您选择的挂件未添加，是否退出？");
        tipPop.i0("退出");
        tipPop.j0("继续添加");
        tipPop.p0(new e());
        tipPop.a0();
    }

    public void W(PendantCustomEntity pendantCustomEntity, boolean z, AddPendantBean addPendantBean) {
        if (glide.r_.a.n.d.e) {
            Z(pendantCustomEntity);
            o();
            finish();
            return;
        }
        if (z) {
            pendantCustomEntity.setId(null);
            pendantCustomEntity.setCreateTime(System.currentTimeMillis());
            U(pendantCustomEntity);
            n.c().d(pendantCustomEntity);
        }
        this.m.add(0, pendantCustomEntity);
        S(pendantCustomEntity);
        this.l.remove(addPendantBean);
        if (this.l.size() != 0) {
            T(this.l.get(0));
            return;
        }
        a0();
        o();
        glide.w_.a.m.b.f("挂件添加成功");
    }

    public final void X(String str, String str2, String str3, PendantBean.ListDTO listDTO, AddPendantBean addPendantBean) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(str3, new j(str, str2, listDTO, addPendantBean));
    }

    public final void Z(PendantCustomEntity pendantCustomEntity) {
        v0 v0Var = new v0();
        pendantCustomEntity.setTier(glide.r_.a.n.d.f375f);
        v0Var.e(2);
        if (glide.r_.a.n.d.e) {
            pendantCustomEntity.setTier("T1");
            v0Var.e(5);
        }
        v0Var.f(pendantCustomEntity);
        q.a.a.c.c().l(v0Var);
    }

    public final void a0() {
        int i2 = 1;
        for (PendantCustomEntity pendantCustomEntity : this.m) {
            if (pendantCustomEntity.getId() != null) {
                i2++;
                pendantCustomEntity.setPendantOrder(i2);
                n.c().l(pendantCustomEntity);
            }
        }
        q.a.a.c.c().l(new p("pendant_data_db_refresh"));
        glide.r_.a.d.f fVar = new glide.r_.a.d.f(1);
        if (glide.r_.a.n.d.d || glide.r_.a.n.d.e) {
            PendantCustomEntity pendantCustomEntity2 = this.m.get(0);
            Z(pendantCustomEntity2);
            fVar.d(pendantCustomEntity2);
        }
        q.a.a.c.c().l(fVar);
        finish();
    }

    public final synchronized void b0(String str, PendantBean.ListDTO listDTO, AddPendantBean addPendantBean) {
        PendantCustomEntity pendantCustomEntity;
        PendantCustomEntity j2 = n.c().j(listDTO.getId());
        if (TextUtils.isEmpty(listDTO.getPendantJson())) {
            pendantCustomEntity = new PendantCustomEntity();
            pendantCustomEntity.setUserId(glide.w_.a.b.b.i());
            pendantCustomEntity.setCreateTime(System.currentTimeMillis());
            pendantCustomEntity.setPendantName(listDTO.getPendantName());
            pendantCustomEntity.setPendantBgPath(str);
            long j3 = 1;
            if (glide.w_.a.m.e.v(str)) {
                MediaPlayer mediaPlayer = new MediaPlayer();
                try {
                    mediaPlayer.setDataSource(str);
                    mediaPlayer.prepare();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                long duration = mediaPlayer.getDuration();
                pendantCustomEntity.setIsVideo(true);
                if (duration > 0) {
                    j3 = duration;
                }
                pendantCustomEntity.setVideoTime(j3);
                pendantCustomEntity.setIsOpenVoice(true);
            } else {
                pendantCustomEntity.setVideoTime(1L);
                pendantCustomEntity.setIsVideo(false);
                pendantCustomEntity.setIsOpenVoice(false);
            }
            pendantCustomEntity.setIsAutoPlay(true);
            pendantCustomEntity.setPlayType(1);
            pendantCustomEntity.setIsCustom(false);
            if (listDTO.getQpType() == 1) {
                pendantCustomEntity.setIsFullScreen(false);
            } else if (listDTO.getQpType() == 2) {
                pendantCustomEntity.setIsFullScreen(true);
            }
            if (listDTO.getQlType() == 1) {
                pendantCustomEntity.setIsPickGreen(true);
                if (listDTO.getKlType() == 1) {
                    pendantCustomEntity.setKtColorType(1);
                }
            } else if (listDTO.getQlType() == 2) {
                pendantCustomEntity.setIsPickGreen(false);
            }
            pendantCustomEntity.setThumbnailUrl(listDTO.getCoverUrl());
            pendantCustomEntity.setCoverUrl(listDTO.getCoverUrl());
        } else {
            pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.b(listDTO.getPendantJson(), PendantCustomEntity.class);
            pendantCustomEntity.setUserId(glide.w_.a.b.b.i());
            pendantCustomEntity.setCreateTime(System.currentTimeMillis());
            pendantCustomEntity.setPendantId((int) pendantCustomEntity.getServiceId());
            pendantCustomEntity.setPendantBgPath(str);
        }
        if (glide.r_.a.n.d.e) {
            Z(pendantCustomEntity);
            o();
            finish();
            return;
        }
        if (j2 == null) {
            pendantCustomEntity.setServiceId(listDTO.getId());
            pendantCustomEntity.setPendantId(listDTO.getId());
            n.c().d(pendantCustomEntity);
        } else {
            n.c().d(pendantCustomEntity);
            pendantCustomEntity.setServiceId(0L);
            pendantCustomEntity.setPendantId(pendantCustomEntity.getId().intValue());
            U(pendantCustomEntity);
            n.c().l(pendantCustomEntity);
        }
        this.m.add(0, pendantCustomEntity);
        S(pendantCustomEntity);
        this.l.remove(addPendantBean);
        if (this.l.size() == 0) {
            a0();
            o();
            glide.w_.a.m.b.f("挂件添加成功");
        } else {
            T(this.l.get(0));
        }
    }

    public synchronized void c0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public final void d0() {
        for (int i2 = 0; i2 < this.p.length; i2++) {
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i2 == this.tabLayout.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_349efd_r16);
                    textView.setTextColor(Color.parseColor("#FFFFFF"));
                } else {
                    textView.setBackgroundResource(R.drawable.shape_e7e8fa_line_r16);
                    textView.setTextColor(Color.parseColor("#8E92AA"));
                }
                textView.setText(this.p[i2]);
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        glide.w_.a.h.c.a();
        glide.r_.a.n.b.b();
        super.finish();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_add_pendant_bg;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        AddBgPhotoFragment addBgPhotoFragment = this.j;
        if (addBgPhotoFragment != null) {
            addBgPhotoFragment.onActivityResult(i2, i3, intent);
        }
    }

    public void onBackPressed() {
        V();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.ll_complete})
    public void onClick(View view) {
        PendantCustomEntity pendantCustomEntity;
        if (view.getId() != 2131363072) {
            return;
        }
        this.l.clear();
        this.l.addAll(glide.r_.a.n.b.c);
        if ((glide.r_.a.n.d.d || glide.r_.a.n.d.e) && this.l.size() > 0 && (pendantCustomEntity = this.l.get(0).getPendantCustomEntity()) != null) {
            Z(pendantCustomEntity);
            finish();
        } else {
            if (this.r <= 0) {
                R();
                return;
            }
            l();
            SelPendantKtTypePop selPendantKtTypePop = new SelPendantKtTypePop(this);
            selPendantKtTypePop.e0(new f());
            selPendantKtTypePop.a0();
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.ivNoSelBg.setVisibility(0);
        this.tvNoSelBg.setVisibility(0);
        this.rvSelPendant.setVisibility(8);
        glide.w_.a.m.c.C(getWindow());
        this.e.setTitle("添加挂件");
        this.tvSelNum.setText("0个图层挂件");
        if (glide.r_.a.n.d.d) {
            this.e.setTitle("添加并关联挂件");
            this.tvSelNum.setText("0个图层挂件");
        }
        if (glide.r_.a.n.d.e) {
            this.e.setTitle("添加贴纸挂件");
            this.tvSelNum.setText("0个图层挂件");
        }
        this.e.a();
        this.e.setIvBg(2131099969);
        this.e.f(0);
        this.p = new String[]{"本地\n相册", "我的\n挂件", "挂件\n下载", "已下载\n挂件", "已购\n挂件"};
        ArrayList arrayList = new ArrayList();
        AddBgPhotoFragment m0 = AddBgPhotoFragment.m0(0);
        this.j = m0;
        m0.o0(true);
        this.g = AddPendantMyFragment.u(1);
        this.h = AddPendantNetFragment.w();
        this.i = AddPendantMyFragment.u(2);
        glide.w_.a.h.c.c(true, false, true);
        glide.w_.a.h.c.d = 100;
        arrayList.add(this.j);
        arrayList.add(this.g);
        arrayList.add(this.h);
        arrayList.add(this.i);
        MaterialVipTgYetBuySonFragment O = MaterialVipTgYetBuySonFragment.O(3);
        this.q = O;
        arrayList.add(O);
        this.viewPager.setAdapter(new TabFragmentAdapter(getSupportFragmentManager(), arrayList, this.p));
        this.viewPager.setOffscreenPageLimit(arrayList.size());
        this.tabLayout.setupWithViewPager(this.viewPager);
        this.tabLayout.removeAllTabs();
        for (int i2 = 0; i2 < this.p.length; i2++) {
            TabLayout tabLayout = this.tabLayout;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null) {
                tabAt.setCustomView(R.layout.tab_sel_cjz_view);
            }
        }
        this.tabLayout.addOnTabSelectedListener(new b());
        m().post(new c());
        RecyclerView recyclerView = this.rvSelPendant;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        AddPendantSelAdapter addPendantSelAdapter = new AddPendantSelAdapter(glide.r_.a.n.b.c);
        this.k = addPendantSelAdapter;
        addPendantSelAdapter.addChildClickViewIds(new int[]{R.id.iv_delete});
        this.k.setOnItemChildClickListener(new d());
        this.rvSelPendant.setAdapter(this.k);
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void refreshSelPendantEvent(glide.r_.a.d.f fVar) {
        int size = glide.r_.a.n.b.c.size();
        if (size > 0) {
            this.ivNoSelBg.setVisibility(8);
            this.tvNoSelBg.setVisibility(8);
            this.rvSelPendant.setVisibility(0);
        } else {
            this.ivNoSelBg.setVisibility(0);
            this.tvNoSelBg.setVisibility(0);
            this.rvSelPendant.setVisibility(8);
        }
        this.r += fVar.c();
        if (glide.r_.a.n.d.d && fVar.c() == 0) {
            this.r = 0;
        }
        this.tvSelNum.setText(size + "个图层挂件");
        glide.w_.a.m.a.b("aaat", "selPhoto:" + this.r);
        this.k.notifyDataSetChanged();
        AddPendantMyFragment addPendantMyFragment = this.g;
        if (addPendantMyFragment != null) {
            addPendantMyFragment.w();
        }
        AddPendantNetFragment addPendantNetFragment = this.h;
        if (addPendantNetFragment != null) {
            addPendantNetFragment.x();
        }
        AddPendantMyFragment addPendantMyFragment2 = this.i;
        if (addPendantMyFragment2 != null) {
            addPendantMyFragment2.w();
        }
        AddBgPhotoFragment addBgPhotoFragment = this.j;
        if (addBgPhotoFragment != null) {
            addBgPhotoFragment.n0();
        }
        MaterialVipTgYetBuySonFragment materialVipTgYetBuySonFragment = this.q;
        if (materialVipTgYetBuySonFragment != null) {
            materialVipTgYetBuySonFragment.Q();
        }
    }
}
