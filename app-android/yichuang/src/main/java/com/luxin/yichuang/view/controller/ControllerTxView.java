package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.faceunity.fulivedemo.entity.MzTxBean;
import com.faceunity.fulivedemo.entity.MzTxMode;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TxControllerAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import glide.i_.a.a.a.g.d;
import glide.r_.a.d.j;
import glide.r_.a.d.w;
import q.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerTxView extends LinearLayout {
    public TxControllerAdapter a;

    @BindView(R.id.rv_tx)
    public RecyclerView rvTx;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MzTxBean mzTxBean = (MzTxBean) ControllerTxView.this.a.getItem(i);
            if (TextUtils.equals(ControllerTxView.this.a.getSelMzTxName(), mzTxBean.getName()) || TextUtils.equals("无", mzTxBean.getName())) {
                ControllerTxView.this.c("Z06无");
                return;
            }
            boolean z = false;
            if (glide.w_.a.b.b.a || TextUtils.equals("花环", mzTxBean.getName()) || (glide.w_.a.b.b.d && "眼镜1_鳌拜_大发辫".contains(mzTxBean.getName()))) {
                z = true;
            }
            if (!z) {
                c.c().l(new j("该特效需要直播端账号开通超级会员才可使用"));
                return;
            }
            ControllerTxView.this.c("Z06" + mzTxBean.getName());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
    }

    public ControllerTxView(@NonNull Context context) {
        this(context, null);
    }

    public final void c(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public void setLiveCmdEvent(w wVar) {
        String c = wVar.c();
        if (wVar.d() != 35 || TextUtils.isEmpty(c)) {
            return;
        }
        this.a.setSelMzTxName(c);
    }

    public void setOnCloseCallback(b bVar) {
    }

    public ControllerTxView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerTxView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_tx, (ViewGroup) this, true));
        this.rvTx.setLayoutManager(new GridLayoutManager(getContext(), 4));
        TxControllerAdapter txControllerAdapter = new TxControllerAdapter(new MzTxMode().getTxList());
        this.a = txControllerAdapter;
        this.rvTx.setAdapter(txControllerAdapter);
        this.a.setOnItemClickListener(new a());
    }
}
