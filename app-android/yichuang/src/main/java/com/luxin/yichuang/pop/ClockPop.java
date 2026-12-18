package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ClockAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.ClockEntity;
import com.six.common.app.CommonApp;
import glide.i_.a.a.a.g.d;
import glide.r_.a.g.e;
import glide.r_.a.h.c;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ClockPop extends BasePopupWindow {
    public final ClockAdapter k;
    public b l;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            ClockEntity clockEntity = (ClockEntity) ClockPop.this.k.getItem(i);
            String clockName = clockEntity.getClockName();
            if (TextUtils.equals(clockName, "不使用时钟")) {
                if (ClockPop.this.l != null) {
                    ClockPop.this.l.a(null);
                }
                ClockPop.this.k.c(null);
                ClockPop.this.h0("T");
                return;
            }
            boolean z = true;
            if (!glide.w_.a.b.b.s() && !TextUtils.equals(clockName, "无边框白字") && !TextUtils.equals(clockName, "无边框黑字") && (!glide.w_.a.b.b.o() || (!TextUtils.equals(clockName, "常规-蓝色") && !TextUtils.equals(clockName, "常规-金属")))) {
                z = false;
            }
            if (!z) {
                e.d(e.n0);
                return;
            }
            ClockEntity b = ClockPop.this.k.b();
            if (b != null && TextUtils.equals(b.getClockName(), clockEntity.getClockName())) {
                if (ClockPop.this.l != null) {
                    ClockPop.this.l.a(null);
                }
                ClockPop.this.k.c(null);
                ClockPop.this.h0("T");
                return;
            }
            ClockPop.this.k.c(clockEntity);
            if (ClockPop.this.l != null) {
                ClockPop.this.l.a(clockEntity);
            }
            ClockPop.this.h0('T' + glide.a(clockEntity));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(ClockEntity clockEntity);
    }

    public ClockPop(Context context) {
        super(context);
        List<ClockEntity> list;
        String str;
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        if (glide.r_.a.n.g.b.d().h("共用位置缩放大小") == null) {
            ClockEntity clockEntity = new ClockEntity();
            clockEntity.setTranslationX(0.0f);
            clockEntity.setTranslationY(0.0f);
            clockEntity.setScaleRet(1.0f);
            clockEntity.setClockName("共用位置缩放大小");
            glide.r_.a.n.g.b.d().e(clockEntity);
            ClockEntity h = glide.r_.a.n.g.b.d().h("无边框白字");
            ClockEntity h2 = glide.r_.a.n.g.b.d().h("无边框黑字");
            if (h != null) {
                h.setProtoHeight(38);
                glide.r_.a.n.g.b.d().i(h);
            }
            if (h2 != null) {
                h2.setProtoHeight(38);
                glide.r_.a.n.g.b.d().i(h2);
            }
        }
        List<ClockEntity> g = glide.r_.a.n.g.b.d().g();
        if (g.size() == 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("无边框白字");
            arrayList.add("无边框黑字");
            arrayList.add("常规-白色");
            arrayList.add("常规-粉色");
            arrayList.add("常规-蓝色");
            arrayList.add("常规-金属");
            arrayList.add("常规-黄色");
            arrayList.add("橙色时钟");
            arrayList.add("企鹅时钟");
            String str2 = "灰色小时钟";
            arrayList.add("灰色小时钟");
            arrayList.add("粉色时钟");
            arrayList.add("音箱时钟");
            arrayList.add("屏显时钟");
            String str3 = "电视机时钟";
            arrayList.add("电视机时钟");
            List<ClockEntity> list2 = g;
            arrayList.add("灰黑小时钟");
            CharSequence charSequence = "灰黑小时钟";
            arrayList.add("时尚时钟");
            CharSequence charSequence2 = "时尚时钟";
            arrayList.add("橙色发光时钟");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str4 = (String) it.next();
                Iterator it2 = it;
                ClockEntity clockEntity2 = new ClockEntity();
                String str5 = str3;
                clockEntity2.setTranslationX(0.0f);
                clockEntity2.setTranslationY(0.0f);
                clockEntity2.setScaleRet(1.0f);
                clockEntity2.setClockName(str4);
                if (TextUtils.equals(str4, "无边框白字") || TextUtils.equals(str4, "无边框黑字")) {
                    clockEntity2.setProtoWidth(106);
                    clockEntity2.setProtoHeight(38);
                    clockEntity2.setScaleRet(2.0f);
                }
                if (TextUtils.equals(str4, "常规-白色") || TextUtils.equals(str4, "常规-粉色") || TextUtils.equals(str4, "常规-蓝色") || TextUtils.equals(str4, "常规-金属") || TextUtils.equals(str4, "常规-黄色") || TextUtils.equals(str4, "橙色时钟")) {
                    clockEntity2.setProtoWidth(153);
                    clockEntity2.setProtoHeight(84);
                    clockEntity2.setProtoTextMarginTop(27);
                }
                if (TextUtils.equals(str4, "企鹅时钟") || TextUtils.equals(str4, str2) || TextUtils.equals(str4, "粉色时钟")) {
                    clockEntity2.setProtoWidth(190);
                    clockEntity2.setProtoHeight(190);
                    clockEntity2.setProtoTextMarginTop(84);
                    if (TextUtils.equals(clockEntity2.getClockName(), "企鹅时钟")) {
                        clockEntity2.setProtoTextMarginTop(90);
                    }
                }
                String str6 = str2;
                if (TextUtils.equals(str4, "音箱时钟") || TextUtils.equals(str4, "屏显时钟")) {
                    clockEntity2.setProtoWidth(200);
                    clockEntity2.setProtoHeight(148);
                    clockEntity2.setProtoTextMarginTop(45);
                    if (TextUtils.equals(clockEntity2.getClockName(), "音箱时钟")) {
                        clockEntity2.setProtoTextMarginTop(72);
                    }
                }
                if (TextUtils.equals(str4, str5)) {
                    clockEntity2.setProtoWidth(196);
                    clockEntity2.setProtoHeight(143);
                    clockEntity2.setProtoTextMarginTop(45);
                    clockEntity2.setProtoTextMarginLeft(-21);
                }
                CharSequence charSequence3 = charSequence;
                if (TextUtils.equals(str4, charSequence3)) {
                    str = str5;
                    clockEntity2.setProtoWidth(200);
                    clockEntity2.setProtoHeight(116);
                    clockEntity2.setProtoTextMarginTop(42);
                    clockEntity2.setProtoTextMarginLeft(3);
                } else {
                    str = str5;
                }
                CharSequence charSequence4 = charSequence2;
                if (TextUtils.equals(str4, charSequence4)) {
                    charSequence2 = charSequence4;
                    clockEntity2.setProtoWidth(200);
                    clockEntity2.setProtoHeight(92);
                    clockEntity2.setProtoTextMarginTop(34);
                } else {
                    charSequence2 = charSequence4;
                }
                if (TextUtils.equals(str4, "橙色发光时钟")) {
                    clockEntity2.setProtoWidth(208);
                    clockEntity2.setProtoHeight(82);
                    clockEntity2.setProtoTextMarginTop(20);
                }
                List<ClockEntity> list3 = list2;
                list3.add(clockEntity2);
                list2 = list3;
                str3 = str;
                it = it2;
                charSequence = charSequence3;
                str2 = str6;
            }
            list = list2;
            glide.r_.a.n.g.b.d().f(list);
        } else {
            list = g;
        }
        ClockEntity clockEntity3 = new ClockEntity();
        clockEntity3.setClockName("不使用时钟");
        list.add(0, clockEntity3);
        ClockAdapter clockAdapter = new ClockAdapter(list);
        this.k = clockAdapter;
        clockAdapter.setOnItemClickListener(new a());
        this.recyclerView.setLayoutManager(new GridLayoutManager(i(), 4));
        this.recyclerView.setAdapter(clockAdapter);
    }

    public View b() {
        View e = e(R.layout.pop_clock);
        ButterKnife.bind(this, e);
        return e;
    }

    public void g0() {
        if (this.k != null) {
            h0('R' + glide.a(this.k.getData()));
            ClockEntity b2 = this.k.b();
            if (b2 == null) {
                h0("T");
                return;
            }
            h0('T' + glide.a(b2));
        }
    }

    public synchronized void h0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void i0(b bVar) {
        this.l = bVar;
    }

    public void j0(String str) {
        if (this.k == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            b bVar = this.l;
            if (bVar != null) {
                bVar.a(null);
            }
            this.k.c(null);
            h0("T");
            return;
        }
        ClockEntity clockEntity = (ClockEntity) glide.c().fromJson(str, ClockEntity.class);
        Iterator it = this.k.getData().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ClockEntity clockEntity2 = (ClockEntity) it.next();
            if (TextUtils.equals(clockEntity2.getClockName(), clockEntity.getClockName())) {
                clockEntity = clockEntity2;
                break;
            }
        }
        ClockEntity b2 = this.k.b();
        if (b2 != null && TextUtils.equals(b2.getClockName(), clockEntity.getClockName())) {
            b bVar2 = this.l;
            if (bVar2 != null) {
                bVar2.a(null);
            }
            this.k.c(null);
            h0("T");
            return;
        }
        this.k.c(clockEntity);
        b bVar3 = this.l;
        if (bVar3 != null) {
            bVar3.a(clockEntity);
        }
        h0('T' + glide.a(clockEntity));
    }

    @OnClick({R.id.tv_fold, R.id.tv_help})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364787) {
            f();
        } else {
            if (id != 2131364870) {
                return;
            }
            c.a(c.b);
        }
    }
}
