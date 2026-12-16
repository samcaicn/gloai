package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.NoticeAdapter;
import com.luxin.yichuang.bean.NoticeBean;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.TitleBar;
import f.w.a.f.f;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoticeActivity extends BaseActivity {
    public List<NoticeBean> g;
    public NoticeAdapter h;

    @BindView(R.id.rv_notice)
    public RecyclerView rvNotice;

    @BindView(2131364269)
    public TitleBar titleBar;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements f.i.a.a.a.g.b {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.luxin.yichuang.ui.act.NoticeActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            ?? r2 = NoticeActivity.this;
            WebViewActivity.d0(r2, ((NoticeBean) r2.g.get(i)).getTitle(), ((NoticeBean) NoticeActivity.this.g.get(i)).getContentUrl(), false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<NoticeBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<NoticeBean>> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            NoticeActivity.this.g.clear();
            NoticeActivity.this.g.addAll(baseObjectResponse.getData());
            NoticeActivity.this.h.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public final void H() {
        f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).E1(), new b());
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_notice;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        H();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.titleBar.setTitle("全部通知");
        this.rvNotice.setLayoutManager(new LinearLayoutManager(this));
        this.g = new ArrayList();
        NoticeAdapter noticeAdapter = new NoticeAdapter(this.g);
        this.h = noticeAdapter;
        noticeAdapter.addChildClickViewIds(new int[]{R.id.ll_item_container});
        this.h.setOnItemChildClickListener(new a());
        this.rvNotice.setAdapter(this.h);
    }
}
