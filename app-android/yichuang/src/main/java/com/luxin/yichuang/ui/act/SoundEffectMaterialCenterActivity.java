package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.google.gson.Gson;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.SoundEffectMaterialCenterAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.SoundEffectBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.TitleBar;
import glide.r_.a.d.e0;
import glide.r_.a.d.m0;
import glide.r_.a.d.p;
import glide.r_.a.d.x0;
import glide.r_.a.n.g.q;
import glide.w_.a.f.f_;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import glide.w_.a.m.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectMaterialCenterActivity extends BaseActivity {

    @BindView(R.id.et_search)
    public EditText etSearch;
    public SoundEffectMaterialCenterAdapter g;
    public String j;
    public String k;

    @BindView(R.id.mRecycler_sound_effect_material)
    public RecyclerView mRecyclerView;

    @BindView(2131364269)
    public TitleBar titleBar;
    public final List<SoundEffectBean> h = new ArrayList();
    public final List<SoundEffectBean> i = new ArrayList();
    public final List<SoundEffectEntity> l = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements SoundEffectMaterialCenterAdapter.c {

        /* renamed from: com.luxin.yichuang.ui.act.SoundEffectMaterialCenterActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0077a implements Runnable {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ SoundEffectBean b;

            public RunnableC0077a(boolean z, SoundEffectBean soundEffectBean) {
                this.a = z;
                this.b = soundEffectBean;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SoundEffectMaterialCenterActivity.this.g == null || this.a) {
                    return;
                }
                q.a.a.c.c().l(new e0(this.b.getAddPath()));
                this.b.setPlay(true);
                SoundEffectMaterialCenterActivity.this.g.notifyDataSetChanged();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends l {
            public final /* synthetic */ int a;

            /* renamed from: com.luxin.yichuang.ui.act.SoundEffectMaterialCenterActivity$a$b$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0078a implements Runnable {
                public final /* synthetic */ boolean a;
                public final /* synthetic */ SoundEffectBean b;

                public RunnableC0078a(boolean z, SoundEffectBean soundEffectBean) {
                    this.a = z;
                    this.b = soundEffectBean;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (SoundEffectMaterialCenterActivity.this.g == null || this.a) {
                        return;
                    }
                    q.a.a.c.c().l(new e0(this.b.getAddPath()));
                    this.b.setPlay(true);
                    SoundEffectMaterialCenterActivity.this.g.notifyDataSetChanged();
                }
            }

            public b(int i) {
                this.a = i;
            }

            public void onComplete() {
                e.A(SoundEffectMaterialCenterActivity.this.k, SoundEffectMaterialCenterActivity.this.j);
                if (!e.r(SoundEffectMaterialCenterActivity.this.j)) {
                    glide.w_.a.m.b.f("下载失败");
                    return;
                }
                SoundEffectMaterialCenterActivity.this.o();
                glide.w_.a.m.b.f("下载成功");
                SoundEffectBean soundEffectBean = (SoundEffectBean) SoundEffectMaterialCenterActivity.this.h.get(this.a);
                boolean isPlay = soundEffectBean.isPlay();
                soundEffectBean.setDownLoad(true);
                soundEffectBean.setAddPath(SoundEffectMaterialCenterActivity.this.j);
                q.a.a.c.c().l(new m0());
                SoundEffectMaterialCenterActivity.this.m().postDelayed(new RunnableC0078a(isPlay, soundEffectBean), 100L);
            }

            @Override // glide.w_.a.f.h_.l
            public void onError(Throwable th) {
                super.onError(th);
                SoundEffectMaterialCenterActivity.this.o();
                glide.w_.a.m.b.f("下载失败");
            }

            @Override // glide.w_.a.f.h_.l
            public void onNext(glide.w_.a.f.h_.e eVar) {
                super.onNext(eVar);
                if (eVar.c() <= 0) {
                    return;
                }
                SoundEffectMaterialCenterActivity.this.C("正在下载音效..." + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%");
            }
        }

        public a() {
        }

        @Override // com.luxin.yichuang.adapter.SoundEffectMaterialCenterAdapter.c
        public void a(int i) {
            SoundEffectBean soundEffectBean = (SoundEffectBean) SoundEffectMaterialCenterActivity.this.h.get(i);
            boolean isPlay = soundEffectBean.isPlay();
            q.a.a.c.c().l(new m0());
            SoundEffectMaterialCenterActivity.this.m().postDelayed(new RunnableC0077a(isPlay, soundEffectBean), 100L);
        }

        @Override // com.luxin.yichuang.adapter.SoundEffectMaterialCenterAdapter.c
        public void b(int i) {
            SoundEffectMaterialCenterActivity soundEffectMaterialCenterActivity = SoundEffectMaterialCenterActivity.this;
            StringBuilder sb = new StringBuilder();
            String str = glide.w_.a.b.a.g;
            sb.append(str);
            String str2 = File.separator;
            sb.append(str2);
            sb.append("template_material");
            sb.append(str2);
            sb.append(((SoundEffectBean) SoundEffectMaterialCenterActivity.this.h.get(i)).getName());
            sb.append(".mp3");
            soundEffectMaterialCenterActivity.j = sb.toString();
            SoundEffectMaterialCenterActivity.this.k = str + str2 + "template_material" + str2 + ((SoundEffectBean) SoundEffectMaterialCenterActivity.this.h.get(i)).getName() + ".temp";
            File file = new File(SoundEffectMaterialCenterActivity.this.k);
            if (file.exists()) {
                glide.w_.a.m.c.g(SoundEffectMaterialCenterActivity.this.k);
            }
            glide.w_.a.m.c.e(SoundEffectMaterialCenterActivity.this.k);
            m.j().s(file);
            m.j().r(((SoundEffectBean) SoundEffectMaterialCenterActivity.this.h.get(i)).getUrl(), new b(i));
        }

        @Override // com.luxin.yichuang.adapter.SoundEffectMaterialCenterAdapter.c
        public void c(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(glide.w_.a.b.a.g);
            String str = File.separator;
            sb.append(str);
            sb.append("template_material");
            sb.append(str);
            sb.append(((SoundEffectBean) SoundEffectMaterialCenterActivity.this.h.get(i)).getName());
            sb.append(".mp3");
            File file = new File(sb.toString());
            if (file.exists()) {
                SoundEffectEntity soundEffectEntity = new SoundEffectEntity();
                soundEffectEntity.setSoundEffectName(((SoundEffectBean) SoundEffectMaterialCenterActivity.this.h.get(i)).getName());
                soundEffectEntity.setSoundEffectPath(file.getPath());
                soundEffectEntity.setOrderTime(System.currentTimeMillis());
                soundEffectEntity.setCreateTime(System.currentTimeMillis());
                q.b().c(soundEffectEntity);
                glide.w_.a.m.b.f("添加成功!");
                q.a.a.c.c().l(new p("sound_effect_refresh"));
                List<SoundEffectEntity> e = q.b().e();
                SoundEffectMaterialCenterActivity.this.O('s' + new Gson().toJson(e));
                SoundEffectMaterialCenterActivity.this.finish();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SoundEffectMaterialCenterActivity.this.N();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<List<SoundEffectBean>>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<SoundEffectBean>> baseObjectResponse) {
            List<SoundEffectBean> data = baseObjectResponse.getData();
            for (SoundEffectBean soundEffectBean : data) {
                StringBuilder sb = new StringBuilder();
                sb.append(glide.w_.a.b.a.g);
                String str2 = File.separator;
                sb.append(str2);
                sb.append("template_material");
                sb.append(str2);
                sb.append(soundEffectBean.getName());
                sb.append(".mp3");
                File file = new File(sb.toString());
                if (file.exists()) {
                    data.get(data.indexOf(soundEffectBean)).setDownLoad(true);
                    data.get(data.indexOf(soundEffectBean)).setAddPath(file.getPath());
                }
            }
            for (int i = 0; i < SoundEffectMaterialCenterActivity.this.l.size(); i++) {
                int i2 = 0;
                while (true) {
                    if (i2 >= data.size()) {
                        break;
                    }
                    if (data.get(i2).getName().equals(((SoundEffectEntity) SoundEffectMaterialCenterActivity.this.l.get(i)).getSoundEffectName())) {
                        data.get(i2).setAdded(true);
                        data.get(i2).setAddPath(((SoundEffectEntity) SoundEffectMaterialCenterActivity.this.l.get(i)).getSoundEffectPath());
                        break;
                    }
                    i2++;
                }
            }
            SoundEffectMaterialCenterActivity.this.i.clear();
            SoundEffectMaterialCenterActivity.this.i.addAll(data);
            SoundEffectMaterialCenterActivity.this.N();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void P(Context context) {
        context.startActivity(new Intent(context, (Class<?>) SoundEffectMaterialCenterActivity.class));
    }

    public void N() {
        this.h.clear();
        if (TextUtils.isEmpty(this.etSearch.getText())) {
            this.h.addAll(this.i);
        } else {
            String obj = this.etSearch.getText().toString();
            for (SoundEffectBean soundEffectBean : this.i) {
                if (soundEffectBean.getName().contains(obj)) {
                    this.h.add(soundEffectBean);
                }
            }
        }
        this.g.notifyDataSetChanged();
    }

    public synchronized void O(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void VoicePlayFinsh(x0 x0Var) {
        Iterator<SoundEffectBean> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().setPlay(false);
        }
        this.g.notifyDataSetChanged();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.layout_activity_sound_effect_material_center;
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        q.a.a.c.c().l(new m0());
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.l.addAll(q.b().e());
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).T2(), new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.titleBar.setTitle("音效素材中心");
        this.titleBar.setIvBg(2131099961);
        this.titleBar.f(0);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        SoundEffectMaterialCenterAdapter soundEffectMaterialCenterAdapter = new SoundEffectMaterialCenterAdapter(this.h);
        this.g = soundEffectMaterialCenterAdapter;
        soundEffectMaterialCenterAdapter.c(new a());
        this.mRecyclerView.setAdapter(this.g);
        this.etSearch.addTextChangedListener(new b());
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }
}
