package com.luxin.yichuang.pop;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.JbAdapter;
import com.luxin.yichuang.bean.PtVipBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.i_.a.a.a.g.d;
import glide.w_.a.f.f_;
import glide.w_.a.m.c;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class JbPop extends Dialog implements View.OnClickListener {
    public RecyclerView a;
    public TextView b;
    public ImageView c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public final /* synthetic */ JbAdapter a;

        public a(JbAdapter jbAdapter) {
            this.a = jbAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            this.a.c((String) this.a.getItem(i));
            this.a.notifyDataSetChanged();
            if (this.a.b().size() > 0) {
                JbPop.this.b.setEnabled(true);
            } else {
                JbPop.this.b.setEnabled(false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public b(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (JbPop.this.a == null) {
                return;
            }
            glide.w_.a.m.b.f("提交成功");
            JbPop.this.dismiss();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public JbPop(@NonNull Context context) {
        this(context, R.style.Dialog);
    }

    public JbPop(@NonNull Context context, int i) {
        super(context, i);
    }

    public final void a() {
        this.a.setLayoutManager(new GridLayoutManager(getContext(), 3));
        ArrayList arrayList = new ArrayList();
        arrayList.add("违法违禁");
        arrayList.add("色情低俗");
        arrayList.add("涉嫌诈骗");
        arrayList.add("危险行为");
        arrayList.add("未成年人不良内容");
        arrayList.add("错误价值观");
        arrayList.add("恶俗惩罚/游戏");
        arrayList.add("言语侮辱/引战");
        arrayList.add("剧本演绎/炒作");
        arrayList.add("侮辱谩骂");
        arrayList.add("对立/不良导向");
        arrayList.add("其他");
        JbAdapter jbAdapter = new JbAdapter(arrayList);
        this.a.setAdapter(jbAdapter);
        jbAdapter.setOnItemClickListener(new a(jbAdapter));
    }

    @Override // android.view.View.OnClickListener
    @OnClick({2131362404, R.id.tv_btn_jb})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362404) {
            dismiss();
        } else {
            if (id != 2131364469) {
                return;
            }
            PtVipBean ptVipBean = new PtVipBean();
            ptVipBean.setKey123("shouye_jiaocheng");
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new b(false));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = View.inflate(getContext(), R.layout.pop_jb, null);
        this.a = inflate.findViewById(R.id.rv_jb_tab);
        this.b = (TextView) inflate.findViewById(R.id.tv_btn_jb);
        this.c = (ImageView) inflate.findViewById(2131362404);
        setContentView(inflate);
        Window window = getWindow();
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = c.y();
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(false);
        a();
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
    }
}
