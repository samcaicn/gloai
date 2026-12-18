package com.luxin.yichuang.ui.fragment;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AddPendantNetTypeAdapter;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.bean.PendantBeanTitle;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantNetFragment extends BaseFragment {

    @BindView(R.id.edit_search_gj)
    public EditText editSearchGj;

    @BindView(2131362137)
    public FrameLayout flAddFragment;
    public boolean g;
    public AddPendantNetTypeAdapter h;
    public final List<Fragment> i = new ArrayList();
    public PendantDownLoadSonFragment j;

    @BindView(R.id.rv_type)
    public RecyclerView rvType;

    @BindView(R.id.view_pager_son)
    public ViewPager viewPagerSon;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (PendantNetFragment.this.h.b() != i) {
                PendantNetFragment.this.h.c(i);
                PendantNetFragment.this.h.notifyDataSetChanged();
                PendantNetFragment.this.viewPagerSon.setCurrentItem(i, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable.toString())) {
                PendantNetFragment.this.w();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements TextView.OnEditorActionListener {
        public c() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            PendantNetFragment.this.w();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PendantNetFragment.this.j != null) {
                PendantNetFragment.this.j.F(this.a);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<List<PendantBeanTitle>>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PendantBeanTitle>> baseObjectResponse) {
            PendantNetFragment.this.g = true;
            PendantNetFragment.this.u(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static PendantNetFragment v() {
        return new PendantNetFragment();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_pendant_net;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        this.rvType.setLayoutManager(new LinearLayoutManager(getContext()));
        AddPendantNetTypeAdapter addPendantNetTypeAdapter = new AddPendantNetTypeAdapter(new ArrayList());
        this.h = addPendantNetTypeAdapter;
        addPendantNetTypeAdapter.setOnItemClickListener(new a());
        this.rvType.setAdapter(this.h);
        this.editSearchGj.addTextChangedListener(new b());
        this.flAddFragment.setVisibility(8);
        this.editSearchGj.setOnEditorActionListener(new c());
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
    }

    @OnClick({R.id.tv_search})
    public void onClick(View view) {
        if (view.getId() != 2131365308) {
            return;
        }
        w();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.g) {
            return;
        }
        t();
    }

    public final void t() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).C2().f(b()), new e());
    }

    public final void u(List<PendantBeanTitle> list) {
        ArrayList arrayList = new ArrayList();
        PendantBeanTitle pendantBeanTitle = new PendantBeanTitle();
        pendantBeanTitle.setName("金牌挂件");
        pendantBeanTitle.setId(0);
        list.add(0, pendantBeanTitle);
        PendantBeanTitle pendantBeanTitle2 = new PendantBeanTitle();
        pendantBeanTitle2.setName("免费挂件");
        pendantBeanTitle2.setId(-1);
        list.add(0, pendantBeanTitle2);
        PendantBeanTitle pendantBeanTitle3 = new PendantBeanTitle();
        pendantBeanTitle3.setName("全部挂件\n(最近更新)");
        pendantBeanTitle3.setId(-3);
        list.add(0, pendantBeanTitle3);
        for (PendantBeanTitle pendantBeanTitle4 : list) {
            arrayList.add(pendantBeanTitle4.getName());
            this.i.add(PendantDownLoadSonFragment.E(pendantBeanTitle4.getId(), false));
        }
        this.h.setList(arrayList);
        this.viewPagerSon.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), this.i, (String[]) arrayList.toArray(new String[0])));
    }

    public final void w() {
        String obj = this.editSearchGj.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            this.flAddFragment.setVisibility(8);
            return;
        }
        boolean z = false;
        this.flAddFragment.setVisibility(0);
        if (this.j == null) {
            this.j = PendantDownLoadSonFragment.E(-2, false);
            getChildFragmentManager().beginTransaction().add(2131362137, this.j).commit();
            this.j.F("");
            z = true;
        }
        if (z) {
            c().postDelayed(new d(obj), 260L);
            return;
        }
        PendantDownLoadSonFragment pendantDownLoadSonFragment = this.j;
        if (pendantDownLoadSonFragment != null) {
            pendantDownLoadSonFragment.F(obj);
        }
    }
}
