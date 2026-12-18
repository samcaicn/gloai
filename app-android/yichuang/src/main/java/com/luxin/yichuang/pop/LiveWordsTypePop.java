package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LiveWordsTypePopAdapter;
import com.luxin.yichuang.bean.LiveWordsTypeBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.i_.a.a.a.g.d;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveWordsTypePop extends BasePopupWindow {
    public c k;
    public final LiveWordsTypeBean l;
    public final LiveWordsTypePopAdapter m;
    public List<LiveWordsTypeBean> n;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            LiveWordsTypePop.this.m.b(i);
            LiveWordsTypePop.this.m.notifyDataSetChanged();
            if (LiveWordsTypePop.this.k != null) {
                LiveWordsTypeBean liveWordsTypeBean = new LiveWordsTypeBean();
                if (i == LiveWordsTypePop.this.n.size() - 1) {
                    liveWordsTypeBean.setId(0);
                    liveWordsTypeBean.setWordsTypeName("");
                } else {
                    liveWordsTypeBean.setId(i + 1);
                    liveWordsTypeBean.setWordsTypeName(((LiveWordsTypeBean) LiveWordsTypePop.this.n.get(i)).getWordsTypeName());
                }
                LiveWordsTypePop.this.k.a(liveWordsTypeBean);
            }
            LiveWordsTypePop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<LiveWordsTypeBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            LiveWordsTypePop.this.k0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveWordsTypeBean>> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                LiveWordsTypePop.this.n.add(LiveWordsTypePop.this.l);
                return;
            }
            LiveWordsTypePop.this.n.clear();
            LiveWordsTypePop.this.n.addAll(baseObjectResponse.getData());
            LiveWordsTypePop.this.n.add(LiveWordsTypePop.this.l);
            LiveWordsTypePop.this.m.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(LiveWordsTypeBean liveWordsTypeBean);
    }

    public LiveWordsTypePop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099930));
        LiveWordsTypeBean liveWordsTypeBean = new LiveWordsTypeBean();
        this.l = liveWordsTypeBean;
        liveWordsTypeBean.setWordsTypeName("自定义");
        this.recyclerView.setLayoutManager(new LinearLayoutManager(i()));
        this.n = new ArrayList();
        LiveWordsTypePopAdapter liveWordsTypePopAdapter = new LiveWordsTypePopAdapter(this.n);
        this.m = liveWordsTypePopAdapter;
        this.recyclerView.setAdapter(liveWordsTypePopAdapter);
        i0();
        liveWordsTypePopAdapter.setOnItemClickListener(new a());
    }

    public View b() {
        View e = e(R.layout.pop_live_words_type);
        ButterKnife.bind(this, e);
        return e;
    }

    public void i0() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).S0(), new b());
    }

    public void j0(c cVar) {
        this.k = cVar;
    }

    public void k0() {
        this.n.add(this.l);
        this.m.notifyDataSetChanged();
    }

    @OnClick({2131364579})
    public void onClick() {
        f();
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
