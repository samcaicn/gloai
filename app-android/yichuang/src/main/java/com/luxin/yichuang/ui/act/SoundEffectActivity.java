package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AllSoundEffectAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.SoundEffectSelEvent;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.luxin.yichuang.pop.SaveTemplatePop;
import com.luxin.yichuang.pop.SelSoundEffectLyricPop;
import com.luxin.yichuang.pop.SelSoundEffectResourcePop;
import com.luxin.yichuang.pop.SoundEffectSetPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.r_.a.d.c1;
import glide.r_.a.d.d1;
import glide.r_.a.d.e0;
import glide.r_.a.d.m0;
import glide.r_.a.d.p;
import glide.r_.a.d.r;
import glide.r_.a.d.x0;
import glide.r_.a.n.g.q;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectActivity extends BaseActivity {

    @BindView(R.id.et_search)
    public EditText etSearch;
    public AllSoundEffectAdapter g;
    public SoundEffectSetPop i;

    @BindView(R.id.iv_yx_line)
    public ImageView ivYxLine;

    @BindView(R.id.iv_yy_line)
    public ImageView ivYyLine;
    public int l;

    @BindView(R.id.mRecycler_my_sound_effect)
    public RecyclerView mRecycler_my_voice;

    @BindView(R.id.mTv_add_voice)
    public TextView mTvAddVoice;

    @BindView(R.id.tv_help_desc)
    public TextView mTv_help_desc;

    @BindView(R.id.mTv_tips)
    public TextView mTv_tips;

    @BindView(R.id.tv_yx)
    public TextView tvYx;

    @BindView(R.id.tv_yx_num)
    public TextView tvYxNum;

    @BindView(R.id.tv_yy)
    public TextView tvYy;

    @BindView(R.id.tv_yy_num)
    public TextView tvYyNum;
    public final List<SoundEffectEntity> h = new ArrayList();
    public final List<SoundEffectEntity> j = new ArrayList();
    public final List<SoundEffectEntity> k = new ArrayList();
    public int m = 1;
    public String n = "自定义音效" + this.m;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SoundEffectActivity.this.S();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ SoundEffectEntity a;

            public a(SoundEffectEntity soundEffectEntity) {
                this.a = soundEffectEntity;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (SoundEffectActivity.this.g == null) {
                    return;
                }
                e0 e0Var = new e0(this.a.getSoundEffectPath());
                e0Var.e(this.a.getSoundEffectLyricPath());
                e0Var.g(this.a.getSoundEffectType());
                e0Var.f(this.a.getId().longValue());
                q.a.a.c.c().l(e0Var);
                SoundEffectActivity.this.g.b(this.a);
            }
        }

        /* renamed from: com.luxin.yichuang.ui.act.SoundEffectActivity$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0076b implements SoundEffectSetPop.a {
            public final /* synthetic */ SoundEffectEntity a;
            public final /* synthetic */ int b;

            public C0076b(SoundEffectEntity soundEffectEntity, int i) {
                this.a = soundEffectEntity;
                this.b = i;
            }

            @Override // com.luxin.yichuang.pop.SoundEffectSetPop.a
            public void a() {
                SoundEffectActivity.this.X(this.b);
            }

            @Override // com.luxin.yichuang.pop.SoundEffectSetPop.a
            public void b() {
                SoundEffectActivity.this.V(this.b);
            }

            @Override // com.luxin.yichuang.pop.SoundEffectSetPop.a
            public void c() {
                SoundEffectActivity.this.U(this.a);
            }

            @Override // com.luxin.yichuang.pop.SoundEffectSetPop.a
            public void delete() {
                SoundEffectActivity.this.W(this.b);
            }
        }

        public b() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SoundEffectActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            SoundEffectEntity soundEffectEntity = (SoundEffectEntity) SoundEffectActivity.this.g.getItem(i);
            switch (view.getId()) {
                case R.id.iv_play_or_stop /* 2131362650 */:
                case R.id.rl_root /* 2131363884 */:
                case R.id.tv_play_or_stop /* 2131365184 */:
                    boolean z = false;
                    if (glide.r_.a.n.e.a().equals(soundEffectEntity.getId()) && glide.r_.a.n.e.a.isPlay()) {
                        q.a.a.c.c().l(new m0());
                    } else {
                        z = true;
                    }
                    if (z) {
                        q.a.a.c.c().l(new m0());
                        SoundEffectActivity.this.m().postDelayed(new a(soundEffectEntity), 100L);
                        return;
                    }
                    return;
                case R.id.iv_set /* 2131362734 */:
                case R.id.tv_set /* 2131365339 */:
                    if (SoundEffectActivity.this.i == null) {
                        SoundEffectActivity soundEffectActivity = SoundEffectActivity.this;
                        var r1 = SoundEffectActivity.this;
                        r1.l();
                        soundEffectActivity.i = new SoundEffectSetPop(r1, SoundEffectActivity.this.l);
                    }
                    SoundEffectActivity.this.i.e0(new C0076b(soundEffectEntity, i));
                    SoundEffectActivity.this.i.f0((SoundEffectEntity) SoundEffectActivity.this.h.get(i));
                    SoundEffectActivity.this.i.a0();
                    return;
                case R.id.iv_yy_gc_have2 /* 2131362900 */:
                    SoundEffectActivity.this.U(soundEffectEntity);
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.w_.a.i.b.a {
        public final /* synthetic */ SoundEffectEntity a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements SelSoundEffectLyricPop.a {
            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SoundEffectActivity] */
            @Override // com.luxin.yichuang.pop.SelSoundEffectLyricPop.a
            public void a(int i) {
                var r0 = SoundEffectActivity.this;
                r0.l();
                SetGcActivity.N(r0, i, c.this.a);
            }
        }

        public c(SoundEffectEntity soundEffectEntity) {
            this.a = soundEffectEntity;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SoundEffectActivity] */
        @Override // glide.w_.a.i.b.a
        public void affirm() {
            var r0 = SoundEffectActivity.this;
            r0.l();
            SetGcActivity.J(r0, 2, this.a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SoundEffectActivity] */
        @Override // glide.w_.a.i.b.a
        public void cancel() {
            var r1 = SoundEffectActivity.this;
            r1.l();
            SelSoundEffectLyricPop selSoundEffectLyricPop = new SelSoundEffectLyricPop(r1);
            selSoundEffectLyricPop.e0(new a());
            selSoundEffectLyricPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements SelSoundEffectLyricPop.a {
        public final /* synthetic */ SoundEffectEntity a;

        public d(SoundEffectEntity soundEffectEntity) {
            this.a = soundEffectEntity;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SoundEffectActivity] */
        @Override // com.luxin.yichuang.pop.SelSoundEffectLyricPop.a
        public void a(int i) {
            var r0 = SoundEffectActivity.this;
            r0.l();
            SetGcActivity.N(r0, i, this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;
        public final /* synthetic */ int b;

        public e(InputMarqueeDialog inputMarqueeDialog, int i) {
            this.a = inputMarqueeDialog;
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int c = this.a.c();
            if (this.b == c) {
                this.a.dismiss();
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < SoundEffectActivity.this.h.size(); i++) {
                arrayList.add(Long.valueOf(((SoundEffectEntity) SoundEffectActivity.this.h.get(i)).getOrderTime()));
            }
            SoundEffectActivity.this.h.add(c, SoundEffectActivity.this.h.remove(this.b));
            int i2 = this.b;
            if (i2 > c) {
                while (c <= this.b) {
                    ((SoundEffectEntity) SoundEffectActivity.this.h.get(c)).setOrderTime(((Long) arrayList.get(c)).longValue());
                    c++;
                }
            } else {
                while (i2 <= c) {
                    ((SoundEffectEntity) SoundEffectActivity.this.h.get(i2)).setOrderTime(((Long) arrayList.get(i2)).longValue());
                    i2++;
                }
            }
            SoundEffectActivity.this.g.notifyDataSetChanged();
            q.b().d(SoundEffectActivity.this.h);
            glide.w_.a.m.b.f("位置调整成功");
            this.a.dismiss();
            List<SoundEffectEntity> e = q.b().e();
            SoundEffectActivity.this.T('s' + new Gson().toJson(e));
            q.a.a.c.c().l(new c1());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.w_.a.i.b.a {
        public final /* synthetic */ int a;

        public f(int i) {
            this.a = i;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SoundEffectActivity, android.app.Activity] */
        @Override // glide.w_.a.i.b.a
        public void affirm() {
            SoundEffectEntity soundEffectEntity = (SoundEffectEntity) SoundEffectActivity.this.h.get(this.a);
            var r1 = SoundEffectActivity.this;
            r1.l();
            if (!TextUtils.equals(r1.getExternalFilesDir("gc").getAbsolutePath() + File.separator + "slgc.lrc", soundEffectEntity.getSoundEffectLyricPath())) {
                glide.w_.a.m.e.e(soundEffectEntity.getSoundEffectLyricPath());
            }
            if (glide.r_.a.n.e.a().equals(soundEffectEntity.getId())) {
                glide.r_.a.n.e.a = null;
                q.a.a.c.c().l(new m0());
                q.a.a.c.c().l(new r());
            }
            q.b().a(soundEffectEntity);
            SoundEffectActivity.this.S();
            List<SoundEffectEntity> e = q.b().e();
            SoundEffectActivity.this.T('s' + new Gson().toJson(e));
            q.a.a.c.c().l(new c1());
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.w_.a.i.b.a {
        public final /* synthetic */ SaveTemplatePop a;
        public final /* synthetic */ int b;

        public g(SaveTemplatePop saveTemplatePop, int i) {
            this.a = saveTemplatePop;
            this.b = i;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            String f0 = this.a.f0();
            if (TextUtils.isEmpty(f0)) {
                if (SoundEffectActivity.this.l == 0) {
                    glide.w_.a.m.b.f("音乐名不能为空");
                    return;
                } else {
                    glide.w_.a.m.b.f("音效名不能为空");
                    return;
                }
            }
            if (f0.equals(((SoundEffectEntity) SoundEffectActivity.this.h.get(this.b)).getSoundEffectName())) {
                return;
            }
            if (SoundEffectActivity.this.R(f0)) {
                if (SoundEffectActivity.this.l == 0) {
                    glide.w_.a.m.b.f("音乐名已存在");
                    return;
                } else {
                    glide.w_.a.m.b.f("音效名已存在");
                    return;
                }
            }
            if (SoundEffectActivity.this.l == 0) {
                glide.w_.a.m.b.f("音乐名修改成功");
            } else {
                glide.w_.a.m.b.f("音效名修改成功");
            }
            ((SoundEffectEntity) SoundEffectActivity.this.h.get(this.b)).setSoundEffectName(f0);
            SoundEffectActivity.this.g.notifyDataSetChanged();
            q.b().h((SoundEffectEntity) SoundEffectActivity.this.h.get(this.b));
            this.a.f();
            List<SoundEffectEntity> e = q.b().e();
            SoundEffectActivity.this.T('s' + new Gson().toJson(e));
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements SelSoundEffectResourcePop.a {
        public h() {
        }

        /* JADX WARN: Type inference failed for: r3v4, types: [android.content.Context, com.luxin.yichuang.ui.act.SoundEffectActivity] */
        @Override // com.luxin.yichuang.pop.SelSoundEffectResourcePop.a
        public void a(int i) {
            if (i == 1) {
                SoundEffectMaterialCenterActivity.P(SoundEffectActivity.this);
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                var r3 = SoundEffectActivity.this;
                LocationSoundEffectActivity.Q(r3, r3.l);
                return;
            }
            glide.w_.a.h.c.c(true, false, false);
            glide.w_.a.h.c.b(100, 0);
            glide.w_.a.h.c.g = true;
            glide.w_.a.h.c.h = true;
            SoundEffectActivity soundEffectActivity = SoundEffectActivity.this;
            soundEffectActivity.l();
            PhotosActivity.I(soundEffectActivity, SoundEffectActivity.class.getName());
        }
    }

    public static void Y(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) SoundEffectActivity.class);
        intent.putExtra("yyType", i);
        context.startActivity(intent);
    }

    public final void P() {
        this.n = "自定义音效" + this.m;
        if (this.l == 0) {
            this.n = "自定义音乐" + this.m;
        }
        if (R(this.n)) {
            this.m++;
            P();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q() {
        this.mRecycler_my_voice.setLayoutManager(new LinearLayoutManager(this));
        AllSoundEffectAdapter allSoundEffectAdapter = new AllSoundEffectAdapter(this.h);
        this.g = allSoundEffectAdapter;
        allSoundEffectAdapter.addChildClickViewIds(new int[]{R.id.tv_play_or_stop, R.id.iv_play_or_stop, R.id.rl_root, R.id.tv_set, R.id.iv_set, R.id.iv_yy_gc_have2});
        this.g.setOnItemChildClickListener(new b());
        this.mRecycler_my_voice.setAdapter(this.g);
    }

    public final boolean R(String str) {
        Iterator<SoundEffectEntity> it = this.j.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getSoundEffectName())) {
                return true;
            }
        }
        return false;
    }

    public void S() {
        int i = this.l;
        if (i == 0) {
            this.tvYy.setTextColor(glide.w_.a.m.c.p(2131099802));
            this.tvYx.setTextColor(glide.w_.a.m.c.p(2131099815));
            this.ivYyLine.setVisibility(0);
            this.ivYxLine.setVisibility(8);
            this.mTvAddVoice.setText("添加音乐");
            this.etSearch.setHint("请输入音乐名或歌手进行搜索");
        } else if (i == 1) {
            this.tvYy.setTextColor(glide.w_.a.m.c.p(2131099815));
            this.tvYx.setTextColor(glide.w_.a.m.c.p(2131099802));
            this.ivYyLine.setVisibility(8);
            this.ivYxLine.setVisibility(0);
            this.mTvAddVoice.setText("添加音效");
            this.etSearch.setHint("输入音效名进行搜索");
        }
        List<SoundEffectEntity> e2 = q.b().e();
        for (int size = e2.size() - 1; size >= 0; size--) {
            if (!new File(e2.get(size).getSoundEffectPath()).exists()) {
                q.b().a(e2.get(size));
                e2.remove(size);
            }
        }
        this.j.clear();
        this.j.addAll(e2);
        this.h.clear();
        this.k.clear();
        ArrayList arrayList = new ArrayList();
        for (SoundEffectEntity soundEffectEntity : this.j) {
            if (soundEffectEntity.getSoundEffectType() == 1) {
                this.k.add(soundEffectEntity);
            } else {
                arrayList.add(soundEffectEntity);
            }
        }
        this.tvYyNum.setText(this.k.size() + "");
        this.tvYxNum.setText(arrayList.size() + "");
        if (TextUtils.isEmpty(this.etSearch.getText())) {
            int i2 = this.l;
            if (i2 == 0) {
                this.h.addAll(this.k);
            } else if (i2 == 1) {
                this.h.addAll(arrayList);
            }
        } else {
            String obj = this.etSearch.getText().toString();
            ArrayList<SoundEffectEntity> arrayList2 = new ArrayList();
            int i3 = this.l;
            if (i3 == 0) {
                arrayList2.addAll(this.k);
            } else if (i3 == 1) {
                arrayList2.addAll(arrayList);
            }
            for (SoundEffectEntity soundEffectEntity2 : arrayList2) {
                if (soundEffectEntity2.getSoundEffectName().contains(obj)) {
                    this.h.add(soundEffectEntity2);
                }
            }
        }
        this.g.notifyDataSetChanged();
    }

    public synchronized void T(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U(SoundEffectEntity soundEffectEntity) {
        if (!new File(soundEffectEntity.getSoundEffectLyricPath()).exists()) {
            l();
            SelSoundEffectLyricPop selSoundEffectLyricPop = new SelSoundEffectLyricPop(this);
            selSoundEffectLyricPop.e0(new d(soundEffectEntity));
            selSoundEffectLyricPop.a0();
            return;
        }
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.s0();
        tipPop.l0("是否要调整音乐歌词？");
        tipPop.i0("编辑");
        tipPop.j0("更换");
        tipPop.p0(new c(soundEffectEntity));
        tipPop.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(int i) {
        InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(this);
        inputMarqueeDialog.h(new e(inputMarqueeDialog, i));
        inputMarqueeDialog.show();
        inputMarqueeDialog.j();
        inputMarqueeDialog.d();
        inputMarqueeDialog.i(i, this.h.size());
    }

    @l(threadMode = ThreadMode.MAIN)
    public void VoicePlayFinsh(x0 x0Var) {
        this.g.b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W(int i) {
        TipPop tipPop = new TipPop(this);
        String str = this.l == 0 ? "确定要删除这条音乐？" : "确定要删除这条音效？";
        tipPop.q0("温馨提示");
        tipPop.l0(str);
        tipPop.i0("删除");
        tipPop.j0("取消");
        tipPop.p0(new f(i));
        tipPop.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X(int i) {
        l();
        SaveTemplatePop saveTemplatePop = new SaveTemplatePop(this);
        saveTemplatePop.j0("请输入音效名称");
        if (this.l == 0) {
            saveTemplatePop.j0("请输入音乐名称");
        }
        saveTemplatePop.i0(this.h.get(i).getSoundEffectName());
        saveTemplatePop.h0(new g(saveTemplatePop, i));
        saveTemplatePop.a0();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_setting_voice;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 2 || intent == null) {
            return;
        }
        for (AddBgBean addBgBean : glide.r_.a.n.c.l) {
            SoundEffectEntity soundEffectEntity = new SoundEffectEntity();
            soundEffectEntity.setSoundEffectPath(addBgBean.getAddBgOrQgLocalPath());
            this.m = this.h.size() + 1;
            P();
            soundEffectEntity.setSoundEffectName(this.n);
            soundEffectEntity.setCreateTime(System.currentTimeMillis());
            soundEffectEntity.setOrderTime(System.currentTimeMillis());
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(soundEffectEntity.getSoundEffectPath());
                mediaPlayer.prepare();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            long duration = mediaPlayer.getDuration();
            mediaPlayer.release();
            soundEffectEntity.setSoundEffectDuration(duration);
            if (this.l == 0) {
                soundEffectEntity.setSoundEffectType(1);
            }
            this.h.add(0, soundEffectEntity);
            q.b().c(soundEffectEntity);
            this.j.add(0, soundEffectEntity);
        }
        this.g.b(null);
        this.g.notifyDataSetChanged();
        T('s' + new Gson().toJson(q.b().e()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.mTv_add_voice, R.id.tv_help_desc, R.id.rl_yy, R.id.rl_yx})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.mTv_add_voice /* 2131363585 */:
                if (this.l == 0 && !glide.w_.a.b.b.x() && this.k.size() >= 1) {
                    glide.r_.a.g.e.o();
                    return;
                }
                SelSoundEffectResourcePop selSoundEffectResourcePop = new SelSoundEffectResourcePop(this, this.l);
                selSoundEffectResourcePop.e0(new h());
                selSoundEffectResourcePop.a0();
                return;
            case R.id.rl_yx /* 2131363908 */:
                this.l = 1;
                S();
                return;
            case R.id.rl_yy /* 2131363909 */:
                this.l = 0;
                S();
                return;
            case R.id.tv_help_desc /* 2131364872 */:
                l();
                glide.r_.a.p.h0.a.b(this, "voice_use_course");
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        q.a.a.c.c().l(new m0());
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        S();
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099961);
        this.e.f(0);
        this.e.setTitle("音乐音效");
        this.mTv_help_desc.setText(glide.r_.a.b.a.a("voice_use_course"));
        Q();
        this.etSearch.addTextChangedListener(new a());
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    @l(threadMode = ThreadMode.MAIN)
    public void selSoundEffect(SoundEffectSelEvent soundEffectSelEvent) {
        for (int i = 0; i < this.j.size(); i++) {
            if (this.j.get(i).getId().equals(soundEffectSelEvent.getSelId())) {
                this.g.b(this.j.get(i));
                return;
            }
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void soundEffectDbRefresh(p pVar) {
        if (pVar.a().equals("sound_effect_refresh")) {
            p();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.l = intent.getIntExtra("yyType", 0);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void yyPlayOrStopRefresh(d1 d1Var) {
        AllSoundEffectAdapter allSoundEffectAdapter = this.g;
        if (allSoundEffectAdapter != null) {
            allSoundEffectAdapter.notifyDataSetChanged();
        }
    }
}
