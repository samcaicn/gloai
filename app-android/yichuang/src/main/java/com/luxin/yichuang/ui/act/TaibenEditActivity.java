package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TaibenEditAdapter;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.LiveWordsTypeBean;
import com.luxin.yichuang.pop.LiveWordsTypePop;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.r_.a.d.o0;
import glide.r_.a.d.p0;
import glide.r_.a.p.a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenEditActivity extends BaseActivity {

    @BindView(R.id.et_taiben_content)
    public EditText etTaibenContent;

    @BindView(R.id.et_taiben_title)
    public EditText etTaibenTitle;
    public LiveTaibenBean g = new LiveTaibenBean();
    public List<LiveTaibenBean.WordsBean> h = new ArrayList();
    public TaibenEditAdapter i;
    public LiveWordsTypePop j;
    public boolean k;
    public int l;

    @BindView(R.id.ll_pure_taiben)
    public LinearLayout llPureTaiben;
    public int m;
    public int n;
    public glide.n_.a.g o;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.rl_add_script)
    public RelativeLayout rlAddScript;

    @BindView(R.id.tv_clean)
    public TextView tvClean;

    @BindView(R.id.tv_content_lenght)
    public TextView tvContentLenght;

    @BindView(R.id.tv_save_taiben)
    public TextView tvSaveTaiben;

    @BindView(R.id.tv_zt)
    public TextView tvZt;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a(TaibenEditActivity taibenEditActivity) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TaibenEditActivity.this.tvContentLenght.setText(editable.toString().length() + "/50000字数");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            switch (view.getId()) {
                case R.id.et_content /* 2131362098 */:
                    glide.w_.a.m.a.c("内容");
                    return;
                case 2131362404:
                    TaibenEditActivity.this.Q(i);
                    return;
                case R.id.iv_edit_cur_words /* 2131362455 */:
                case 2131365531:
                    TaibenEditActivity.this.k = false;
                    TaibenEditActivity.this.l = i;
                    TaibenEditActivity.this.O();
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements TaibenEditAdapter.b {
        public d() {
        }

        @Override // com.luxin.yichuang.adapter.TaibenEditAdapter.b
        public void a(int i, String str, View view) {
            if (TaibenEditActivity.this.i.i() == i) {
                TaibenEditActivity.this.i.k(-1);
                TaibenEditActivity.this.i.notifyItemChanged(i);
            }
            switch (view.getId()) {
                case R.id.et_content /* 2131362098 */:
                    ((LiveTaibenBean.WordsBean) TaibenEditActivity.this.h.get(i)).setContent(str);
                    return;
                case R.id.et_custom_words /* 2131362099 */:
                    ((LiveTaibenBean.WordsBean) TaibenEditActivity.this.h.get(i)).setWordsName(str);
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.w_.a.i.b.a {
        public e() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TaibenEditActivity.this.etTaibenContent.setText("");
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<Integer>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Integer> baseObjectResponse) {
            glide.w_.a.m.a.c("TAIBEN_RECENTLY_EDIT_ID:" + baseObjectResponse.getData());
            glide.w_.a.m.b.f("保存成功！");
            glide.w_.a.m.i.k("taiben_recently_edit_id", baseObjectResponse.getData().intValue());
            TaibenEditActivity.this.finish();
            q.a.a.c.c().l(new p0());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.w_.a.i.b.a {
        public g() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TaibenEditActivity.this.finish();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements LiveWordsTypePop.c {
        public h() {
        }

        @Override // com.luxin.yichuang.pop.LiveWordsTypePop.c
        public void a(LiveWordsTypeBean liveWordsTypeBean) {
            if (TaibenEditActivity.this.k) {
                LiveTaibenBean.WordsBean wordsBean = new LiveTaibenBean.WordsBean();
                wordsBean.setWordsTypeId(liveWordsTypeBean.getId());
                if (liveWordsTypeBean.getId() == 0) {
                    wordsBean.setWordsName("");
                } else {
                    wordsBean.setWordsName(liveWordsTypeBean.getWordsTypeName());
                }
                wordsBean.setContent("");
                TaibenEditActivity.this.h.add(TaibenEditActivity.this.h.size(), wordsBean);
                TaibenEditActivity.this.i.notifyDataSetChanged();
            } else {
                ((LiveTaibenBean.WordsBean) TaibenEditActivity.this.h.get(TaibenEditActivity.this.l)).setWordsTypeId(liveWordsTypeBean.getId());
                ((LiveTaibenBean.WordsBean) TaibenEditActivity.this.h.get(TaibenEditActivity.this.l)).setWordsName(liveWordsTypeBean.getWordsTypeName());
                TaibenEditActivity.this.i.notifyItemChanged(TaibenEditActivity.this.l);
            }
            if (TaibenEditActivity.this.h.size() >= 8) {
                TaibenEditActivity.this.rlAddScript.setVisibility(8);
            } else {
                TaibenEditActivity.this.rlAddScript.setVisibility(0);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements glide.w_.a.i.b.a {
        public final /* synthetic */ int a;

        public i(int i) {
            this.a = i;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TaibenEditActivity.this.h.remove(this.a);
            TaibenEditActivity.this.i.notifyDataSetChanged();
            if (TaibenEditActivity.this.h.size() >= 8 || TaibenEditActivity.this.rlAddScript.getVisibility() != 8) {
                return;
            }
            TaibenEditActivity.this.rlAddScript.setVisibility(0);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends InputFilter.LengthFilter {
        public int a;

        public j(TaibenEditActivity taibenEditActivity, int i) {
            super(i);
            this.a = i;
        }

        @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            boolean z;
            if (this.a - (spanned.length() - (i4 - i3)) <= 0) {
                z = true;
                glide.w_.a.m.b.f("超出字数限制");
            } else {
                z = false;
            }
            CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
            if (filter != null) {
                String charSequence2 = filter.toString();
                if (charSequence2.length() < i2 - i && !charSequence2.contains("'") && !z) {
                    glide.w_.a.m.b.f("超出字数限制");
                }
            }
            return filter;
        }
    }

    public static void P(Context context, int i2, int i3, LiveTaibenBean liveTaibenBean) {
        Intent intent = new Intent(context, (Class<?>) TaibenEditActivity.class);
        intent.putExtra("taibenType", i2);
        intent.putExtra("taibenKind", i3);
        Bundle bundle = new Bundle();
        bundle.putParcelable("taibenTitle", liveTaibenBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void E() {
        if (TextUtils.isEmpty(this.etTaibenTitle.getText().toString()) && TextUtils.isEmpty(this.etTaibenContent.getText().toString())) {
            finish();
            return;
        }
        TipPop tipPop = new TipPop(this);
        tipPop.q0("温馨提示");
        tipPop.l0("台词还没有保存，确定退出吗？");
        tipPop.i0("退出");
        tipPop.j0("取消");
        tipPop.p0(new g());
        tipPop.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public glide.n_.a.g M() {
        glide.n_.a.g e0 = glide.n_.a.g.e0(this);
        this.o = e0;
        return e0;
    }

    public final void N() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).b1(this.g), new f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void O() {
        if (this.j == null) {
            l();
            LiveWordsTypePop liveWordsTypePop = new LiveWordsTypePop(this);
            this.j = liveWordsTypePop;
            liveWordsTypePop.j0(new h());
        }
        this.j.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q(int i2) {
        if (i2 == 0 && this.h.size() == 1) {
            glide.w_.a.m.b.f("请至少保留一个话术分组");
            return;
        }
        TipPop tipPop = new TipPop(this);
        tipPop.q0("温馨提示");
        tipPop.l0("确定要删除该话术分组吗？");
        tipPop.i0("删除");
        tipPop.j0("取消");
        tipPop.p0(new i(i2));
        tipPop.a0();
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        super.finish();
        q.a.a.c.c().l(new o0());
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_taiben_edit;
    }

    public void onBackPressed() {
        E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.rl_add_script, R.id.tv_save_taiben, R.id.tv_zt, R.id.tv_clean})
    public void onClick(View view) {
        boolean z;
        boolean z2 = true;
        switch (view.getId()) {
            case R.id.rl_add_script /* 2131363841 */:
                this.k = true;
                O();
                return;
            case R.id.tv_clean /* 2131364608 */:
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.l0("是否要清空台词内容?");
                tipPop.i0("清空");
                tipPop.p0(new e());
                tipPop.a0();
                return;
            case R.id.tv_save_taiben /* 2131365291 */:
                l();
                if (!a0.a(this)) {
                    glide.w_.a.m.b.f("请在网络畅通的情况下使用该功能。");
                    return;
                }
                if (TextUtils.isEmpty(this.etTaibenTitle.getText())) {
                    glide.w_.a.m.b.f("请输入提词标题");
                    z = true;
                } else {
                    z = false;
                }
                if (this.n == 1) {
                    if (this.i.i() != -1) {
                        this.i.k(-1);
                        this.i.notifyDataSetChanged();
                    }
                    for (int i2 = 0; i2 < this.h.size(); i2++) {
                        if (TextUtils.isEmpty(this.h.get(i2).getContent()) || TextUtils.isEmpty(this.h.get(i2).getWordsName())) {
                            glide.w_.a.m.b.f("请输入类型名、正文内容");
                            this.i.k(i2);
                            this.i.notifyItemChanged(i2);
                            z = true;
                        }
                    }
                    this.g.setScriptList(this.h);
                } else {
                    if (TextUtils.isEmpty(this.etTaibenContent.getText().toString())) {
                        glide.w_.a.m.b.f("请输入正文内容");
                    } else {
                        z2 = z;
                    }
                    LiveTaibenBean.WordsBean wordsBean = new LiveTaibenBean.WordsBean();
                    wordsBean.setContent(this.etTaibenContent.getText().toString());
                    this.h.clear();
                    this.h.add(0, wordsBean);
                    this.g.setScriptList(this.h);
                    z = z2;
                }
                if (z) {
                    return;
                }
                if (this.m == 0) {
                    this.g.setId(0);
                }
                this.g.setTitle(this.etTaibenTitle.getText().toString());
                this.g.setUserId(Integer.parseInt(glide.w_.a.b.b.i()));
                N();
                return;
            case R.id.tv_zt /* 2131365718 */:
                l();
                String o = glide.w_.a.m.c.o(this);
                if (TextUtils.isEmpty(o)) {
                    glide.w_.a.m.b.f("未获取到粘贴板内容");
                    return;
                } else {
                    this.etTaibenContent.setText(o);
                    return;
                }
            default:
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        if (this.n == 0) {
            this.etTaibenTitle.setText(this.g.getTitle());
            if (this.g.getScriptList() != null) {
                this.etTaibenContent.setText(this.g.getScriptList().get(0).getContent());
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(this.g.getTitle())) {
            LiveTaibenBean.WordsBean wordsBean = new LiveTaibenBean.WordsBean();
            wordsBean.setWordsTypeId(2);
            wordsBean.setWordsName("自我介绍");
            wordsBean.setContent("");
            this.h.add(wordsBean);
        } else {
            this.etTaibenTitle.setText(this.g.getTitle());
            Iterator<LiveTaibenBean.WordsBean> it = this.g.getScriptList().iterator();
            while (it.hasNext()) {
                this.h.add(it.next());
            }
            if (this.h.size() >= 8) {
                this.rlAddScript.setVisibility(8);
            } else {
                this.rlAddScript.setVisibility(0);
            }
        }
        this.i = new TaibenEditAdapter(this.h);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setAdapter(this.i);
        this.i.addChildClickViewIds(new int[]{2131362404, R.id.iv_edit_cur_words, 2131365531, R.id.et_content});
        this.i.setOnItemChildClickListener(new c());
        this.i.j(new d());
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        glide.n_.a.g M = M();
        M.J(true);
        M.B();
        z();
        this.e.setTitle("新增台词");
        this.tvZt.setVisibility(0);
        this.tvClean.setVisibility(8);
        LiveTaibenBean liveTaibenBean = this.g;
        if (liveTaibenBean != null && !TextUtils.isEmpty(liveTaibenBean.getTitle())) {
            this.e.setTitle("编辑台词");
            this.tvZt.setVisibility(8);
            this.tvClean.setVisibility(0);
        }
        if (this.m == 0) {
            this.tvSaveTaiben.setText("保存为自定义提词");
        }
        if (this.n == 1) {
            this.llPureTaiben.setVisibility(8);
            this.recyclerView.setVisibility(0);
            this.rlAddScript.setVisibility(0);
        }
        this.g.setType(this.n);
        this.etTaibenTitle.addTextChangedListener(new a(this));
        this.etTaibenContent.addTextChangedListener(new b());
        this.etTaibenContent.setFilters(new InputFilter[]{new j(this, 50000)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        LiveTaibenBean liveTaibenBean = (LiveTaibenBean) intent.getParcelableExtra("taibenTitle");
        if (liveTaibenBean != null) {
            this.g = liveTaibenBean;
        }
        this.m = intent.getIntExtra("taibenType", 0);
        this.n = intent.getIntExtra("taibenKind", 0);
        getWindow().setSoftInputMode(32);
    }
}
