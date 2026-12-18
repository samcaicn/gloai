package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TaibenDetailsAdapter;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.service.ControllerService;
import glide.w_.a.b.c;
import glide.w_.a.m.a;
import glide.w_.a.m.b;
import glide.w_.a.m.i;
import glide.w_.a.m.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenDetailsActivity extends MyActivity {
    public int i;
    public LiveTaibenBean j;
    public List<LiveTaibenBean.WordsBean> k;
    public TaibenDetailsAdapter l;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    public TaibenDetailsActivity() {
        new ArrayList();
        this.j = new LiveTaibenBean();
        this.k = new ArrayList();
    }

    public static void a0(Context context, int i, LiveTaibenBean liveTaibenBean) {
        Intent intent = new Intent(context, (Class<?>) TaibenDetailsActivity.class);
        intent.putExtra("taibenType", i);
        Bundle bundle = new Bundle();
        bundle.putParcelable("taibenTitle", liveTaibenBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_taiben_details;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_taiben_edit, R.id.tv_start_inscription})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131365412) {
            if (id != 2131365444) {
                return;
            }
            if (this.j.getStatus() == 3) {
                b.f("范例台词不能编辑！");
                return;
            } else {
                TaibenEditActivity.P(this, this.i, this.j.getType(), this.j);
                finish();
                return;
            }
        }
        ControllerService s = ((MyApp) getApplication()).s();
        if (s != null && s.v() == 2) {
            if (s.x() == 2) {
                s.s();
            }
            if (s.x() == 3) {
                b.f("您已连接直播端，请断开连接后再试");
                return;
            }
        }
        i.k("taiben_recently_edit_id", this.j.getId());
        finish();
        c.i().e(TaibenLibraryActivity.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
        if (this.j != null) {
            a.b("aaxx", "liveTaibenBean.getScriptList().size()" + this.j.getScriptList().size());
            this.e.setTitle(this.j.getTitle());
            Iterator<LiveTaibenBean.WordsBean> it = this.j.getScriptList().iterator();
            while (it.hasNext()) {
                this.k.add(it.next());
            }
        }
        this.l = new TaibenDetailsAdapter(this.k);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setAdapter(this.l);
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        l();
        new k(this);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.j = (LiveTaibenBean) intent.getParcelableExtra("taibenTitle");
        this.i = intent.getIntExtra("taibenType", 0);
    }
}
