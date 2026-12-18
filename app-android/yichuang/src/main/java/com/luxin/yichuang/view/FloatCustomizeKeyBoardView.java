package com.luxin.yichuang.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.CustomizeFunAdapter;
import com.luxin.yichuang.bean.ControlCustomizeBean;
import com.luxin.yichuang.ui.act.MainActivity;
import com.luxin.yichuang.view.FloatCustomizeKeyBoardView;
import com.six.common.app.CommonApp;
import glide.r_.a.d.j;
import glide.r_.a.p.q;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatCustomizeKeyBoardView extends FrameLayout {
    public int a;
    public String b;
    public List<ControlCustomizeBean> c;
    public Gson d;
    public CustomizeFunAdapter e;

    /* renamed from: f, reason: collision with root package name */
    public int f177f;
    public boolean g;
    public long h;
    public d i;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.tv_djw_connect_tip)
    public TextView tvTip;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements CustomizeFunAdapter.b {
        public a() {
        }

        @Override // com.luxin.yichuang.adapter.CustomizeFunAdapter.b
        public void a(int i) {
            if (FloatCustomizeKeyBoardView.this.g || (!((ControlCustomizeBean) FloatCustomizeKeyBoardView.this.e.getData().get(i)).getName().equals("录屏投屏") && !((ControlCustomizeBean) FloatCustomizeKeyBoardView.this.e.getData().get(i)).getName().equals("隐藏机位") && !((ControlCustomizeBean) FloatCustomizeKeyBoardView.this.e.getData().get(i)).getName().equals("摄像投屏"))) {
                if (FloatCustomizeKeyBoardView.this.e.h()) {
                    return;
                }
                FloatCustomizeKeyBoardView floatCustomizeKeyBoardView = FloatCustomizeKeyBoardView.this;
                floatCustomizeKeyBoardView.j(((ControlCustomizeBean) floatCustomizeKeyBoardView.e.getData().get(i)).getFun());
                return;
            }
            q.a.a.c.c().l(new j("请先连接多机位"));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<ControlCustomizeBean>> {
        public b(FloatCustomizeKeyBoardView floatCustomizeKeyBoardView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<ControlCustomizeBean>> {
        public c(FloatCustomizeKeyBoardView floatCustomizeKeyBoardView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a();
    }

    public FloatCustomizeKeyBoardView(@NonNull Context context) {
        super(context);
        this.c = new ArrayList();
        this.d = new Gson();
        this.f177f = -1;
        this.g = false;
    }

    private void getPageData() {
        List list = (List) this.d.fromJson(i.h(this.b), new b(this).getType());
        if (list != null && list.size() != 0) {
            int i = -1;
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (TextUtils.equals(((ControlCustomizeBean) list.get(i2)).getName(), "无绿幕直播")) {
                    i = i2;
                }
            }
            if (i != -1) {
                list.remove(i);
                list.add(new ControlCustomizeBean());
            }
        }
        if (!i.a("first_use_new_customize_keyboard")) {
            list = null;
            i.m(this.b, this.d.toJson((Object) null));
        }
        if (list == null) {
            i.n("control_customize_bean_json");
            List list2 = (List) this.d.fromJson(i.h("control_customize_bean_json"), new c(this).getType());
            if (list2 != null) {
                this.c.clear();
                this.c.addAll(list2);
                i.m(this.b, this.d.toJson(list2));
                i.n("control_customize_bean_json");
            } else {
                List<ControlCustomizeBean> c2 = q.h().c(this.a);
                this.c = c2;
                i.m(this.b, this.d.toJson(c2));
            }
        } else {
            this.c.clear();
            this.c.addAll(list);
            q.h().a(this.c);
        }
        this.e.setList(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void i(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        switch (view.getId()) {
            case R.id.iv_customize_add /* 2131362423 */:
                if (!this.e.h()) {
                    q.a.a.c.c().l(new j("请编辑添加后再使用"));
                    return;
                }
                this.f177f = i;
                d dVar = this.i;
                if (dVar != null) {
                    dVar.a();
                    return;
                }
                return;
            case R.id.iv_customize_close /* 2131362424 */:
                this.c.remove(i);
                this.c.add(i, new ControlCustomizeBean());
                this.e.setList(this.c);
                i.m(this.b, this.d.toJson(this.c));
                return;
            default:
                return;
        }
    }

    public final void d(ControlCustomizeBean controlCustomizeBean, boolean z) {
        boolean z2 = false;
        for (int i = 0; i < this.c.size(); i++) {
            if (this.c.get(i).getName() != null && this.c.get(i).getName().equals(controlCustomizeBean.getName())) {
                this.c.remove(i);
                this.c.add(i, new ControlCustomizeBean());
                z2 = true;
            }
        }
        if (z && z2) {
            this.e.setList(this.c);
            i.m(this.b, this.d.toJson(this.c));
        }
    }

    public final void e(ControlCustomizeBean controlCustomizeBean) {
        d(controlCustomizeBean, false);
        this.c.remove(this.f177f);
        this.c.add(this.f177f, controlCustomizeBean);
        this.e.setList(this.c);
        i.m(this.b, this.d.toJson(this.c));
    }

    public final void f() {
        CustomizeFunAdapter customizeFunAdapter = new CustomizeFunAdapter(new ArrayList());
        this.e = customizeFunAdapter;
        this.recyclerView.setAdapter(customizeFunAdapter);
        this.recyclerView.setLayoutManager(new GridLayoutManager(CommonApp.e(), 4));
        this.e.l(new a());
        this.e.addChildClickViewIds(new int[]{R.id.iv_customize_close, R.id.iv_customize_add});
        this.e.setOnItemChildClickListener(new glide.i_.a.a.a.g.b() { // from class: glide.r_.a.q.j
            public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FloatCustomizeKeyBoardView.this.i(baseQuickAdapter, view, i);
            }
        });
        getPageData();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void floatCustomizeKeyboadEvent(glide.r_.a.d.q qVar) {
        int b2 = qVar.b();
        if (b2 == 0) {
            this.e.m(true);
            return;
        }
        if (b2 == 1) {
            this.e.m(false);
            return;
        }
        if (b2 == 2) {
            this.e.j(true);
            return;
        }
        if (b2 == 3) {
            this.e.j(false);
            return;
        }
        if (b2 != 4) {
            if (b2 == 6) {
                this.g = true;
                return;
            } else {
                if (b2 != 7) {
                    return;
                }
                this.g = false;
                return;
            }
        }
        if (qVar.a() != null) {
            ControlCustomizeBean a2 = qVar.a();
            if (this.f177f != -1) {
                e(a2);
                this.f177f = -1;
            } else {
                d(a2, true);
            }
        }
    }

    public final void g() {
        ButterKnife.bind(LayoutInflater.from(getContext()).inflate(R.layout.float_customize_keyboard, (ViewGroup) this, true));
    }

    public final void j(int i) {
        if ((i == 104 || i == 105 || i == 111 || i == 102 || i == 103) && !glide.w_.a.b.b.a && !glide.w_.a.b.b.b && !glide.w_.a.b.b.f416f) {
            q.a.a.c.c().l(new j("多图层限时体验已到期！请先在直播端开通SVIP！"));
            return;
        }
        if (i == 108 || i == 109 || i == 106 || i == 107) {
            if (System.currentTimeMillis() - this.h < 300) {
                q.a.a.c.c().l(new j("请慢一点"));
                return;
            }
            this.h = System.currentTimeMillis();
        }
        glide.r_.a.m.d.e().l(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q.a.a.c.c().r(this);
    }

    public void setListener(d dVar) {
        this.i = dVar;
    }

    public FloatCustomizeKeyBoardView(int i) {
        super(glide.w_.a.b.c.i().h(MainActivity.class));
        this.c = new ArrayList();
        this.d = new Gson();
        this.f177f = -1;
        this.g = false;
        this.a = i;
        if (i == 0) {
            this.b = "control_customize_keyboard_json_page_0";
        } else {
            this.b = "control_customize_keyboard_json_page_1";
        }
        g();
        f();
    }
}
