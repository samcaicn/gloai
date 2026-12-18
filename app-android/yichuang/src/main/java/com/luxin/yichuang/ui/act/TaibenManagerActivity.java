package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TaibenAdapter;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.LiveTaibenListBean;
import com.luxin.yichuang.net.requestBean.LiveTaibenRequest;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.r_.a.d.p0;
import glide.w_.a.f.f_;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenManagerActivity extends MyActivity {

    @BindView(R.id.iv_all_select)
    public ImageView ivAllSelect;
    public TaibenAdapter k;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(2131365531)
    public TextView tvTitle;
    public int i = 1;
    public List<LiveTaibenBean> j = new ArrayList();
    public LinkedList<Integer> l = new LinkedList<>();
    public boolean m = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r3v27, types: [android.content.Context, com.luxin.yichuang.ui.act.TaibenManagerActivity, com.luxin.yichuang.app.MyActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            if (id != 2131362771) {
                if (id == 2131364599 || id == 2131364633) {
                    var r3 = TaibenManagerActivity.this;
                    r3.M();
                    TaibenDetailsActivity.a0(r3, 1, (LiveTaibenBean) TaibenManagerActivity.this.j.get(i));
                    return;
                }
                return;
            }
            ((LiveTaibenBean) TaibenManagerActivity.this.j.get(i)).setSelect(!r3.isSelect());
            TaibenManagerActivity.this.k.notifyDataSetChanged();
            TaibenManagerActivity.this.m = true;
            Iterator it = TaibenManagerActivity.this.j.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (((LiveTaibenBean) it.next()).isSelect()) {
                    i2++;
                } else {
                    TaibenManagerActivity.this.m = false;
                }
            }
            TaibenManagerActivity.this.j0(i2);
            TaibenManagerActivity taibenManagerActivity = TaibenManagerActivity.this;
            taibenManagerActivity.ivAllSelect.setBackgroundResource(taibenManagerActivity.m ? R.drawable.icon_taiben_select : R.drawable.icon_taiben_unselect);
            if (((LiveTaibenBean) TaibenManagerActivity.this.j.get(i)).isSelect()) {
                TaibenManagerActivity.this.l.add(Integer.valueOf(((LiveTaibenBean) TaibenManagerActivity.this.j.get(i)).getId()));
                return;
            }
            for (Integer num : new ArrayList(TaibenManagerActivity.this.l)) {
                if (num.intValue() == ((LiveTaibenBean) TaibenManagerActivity.this.j.get(i)).getId()) {
                    TaibenManagerActivity.this.l.remove(num);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<LiveTaibenListBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveTaibenListBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (LiveTaibenBean liveTaibenBean : baseObjectResponse.getData().getList()) {
                glide.w_.a.m.a.c(liveTaibenBean.toString());
                if (liveTaibenBean.getStatus() != 3) {
                    arrayList.add(liveTaibenBean);
                }
            }
            TaibenManagerActivity.this.j.clear();
            TaibenManagerActivity.this.j.addAll(arrayList);
            TaibenManagerActivity.this.k.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.w_.a.i.b.a {
        public c() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TaibenManagerActivity.this.h0();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<Object>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("删除失败！");
            glide.w_.a.m.a.c("onError:" + str);
            if (TaibenManagerActivity.this.l.size() > 0) {
                TaibenManagerActivity.this.h0();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            glide.w_.a.m.a.c("onSuccessHaveData:" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.c("onSuccessNoData:" + str);
            TaibenManagerActivity.this.h0();
        }
    }

    public static void k0(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) TaibenManagerActivity.class);
        intent.putExtra("selectId", i);
        context.startActivity(intent);
    }

    public final void h0() {
        if (this.l.size() <= 0) {
            glide.w_.a.m.b.f("删除成功！");
            finish();
            q.a.a.c.c().l(new p0());
        } else {
            Iterator<Integer> it = this.l.iterator();
            while (it.hasNext()) {
                if (it.next().intValue() == i.d("taiben_recently_edit_id", 1)) {
                    i.k("taiben_recently_edit_id", 1);
                }
            }
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).Y0(this.l.pop().intValue()), new d());
        }
    }

    public final void i0() {
        LiveTaibenRequest liveTaibenRequest = new LiveTaibenRequest();
        liveTaibenRequest.setUserId(Integer.parseInt(glide.w_.a.b.b.i()));
        liveTaibenRequest.setPageNum(this.i);
        liveTaibenRequest.setPageSize(20);
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w(liveTaibenRequest), new b());
    }

    public final void j0(int i) {
        this.tvTitle.setText("已选择" + i + "项");
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_taiben_manager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_delect, 2131364579, R.id.ll_all_select})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362958) {
            boolean z = !this.m;
            this.m = z;
            j0(z ? this.j.size() : 0);
            this.l.clear();
            for (LiveTaibenBean liveTaibenBean : this.j) {
                liveTaibenBean.setSelect(this.m);
                if (this.m) {
                    this.l.add(Integer.valueOf(liveTaibenBean.getId()));
                }
            }
            this.k.notifyDataSetChanged();
            this.ivAllSelect.setBackgroundResource(this.m ? R.drawable.icon_taiben_select : R.drawable.icon_taiben_unselect);
            return;
        }
        if (id == 2131364579) {
            E();
            return;
        }
        if (id != 2131364692) {
            return;
        }
        if (this.l.size() == 0) {
            glide.w_.a.m.b.f("您没有选择要删除的台词。");
            return;
        }
        TipPop tipPop = new TipPop(this);
        tipPop.q0("温馨提示");
        tipPop.l0("台词删除后将不能恢复，是否需要删除？");
        tipPop.i0("确认");
        tipPop.j0("取消");
        tipPop.p0(new c());
        tipPop.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
        this.k = new TaibenAdapter(1, this.j);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setAdapter(this.k);
        this.k.b(false);
        this.k.addChildClickViewIds(new int[]{R.id.iv_taiben_unselect, R.id.tv_content, R.id.tv_check});
        this.k.setOnItemChildClickListener(new a());
        i0();
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        this.e.d(8);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        intent.getIntExtra("selectId", -1);
    }
}
