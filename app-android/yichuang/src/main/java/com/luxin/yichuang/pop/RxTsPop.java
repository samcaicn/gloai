package com.luxin.yichuang.pop;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.RxTsAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.RxTsEntity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.PhotosActivity;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import glide.r_.a.g.d;
import glide.r_.a.g.e;
import glide.r_.a.n.g.p;
import glide.r_.a.p.z;
import glide.w_.a.h.c;
import glide.w_.a.m.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RxTsPop extends BasePopupWindow {
    public final List<RxTsEntity> k;
    public final RxTsEntity l;
    public final RxTsAdapter m;
    public d n;
    public String o;

    @BindView(R.id.rv_ts)
    public RecyclerView rvTs;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.pop.RxTsPop$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class ViewOnClickListenerC0009a implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ RxTsEntity b;
            public final /* synthetic */ int c;

            public ViewOnClickListenerC0009a(InputMarqueeDialog inputMarqueeDialog, RxTsEntity rxTsEntity, int i) {
                this.a = inputMarqueeDialog;
                this.b = rxTsEntity;
                this.c = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String a = this.a.a();
                if (TextUtils.isEmpty(a)) {
                    glide.w_.a.m.b.f("替身名称不能为空");
                    return;
                }
                boolean z = !a.equals(this.b.getRxTsName());
                Iterator it = RxTsPop.this.k.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(((RxTsEntity) it.next()).getRxTsName(), a)) {
                        glide.w_.a.m.b.f("替身名称已经存在");
                        return;
                    }
                }
                if (!z) {
                    this.a.dismiss();
                    return;
                }
                this.b.setRxTsName(a);
                RxTsPop.this.m.notifyItemChanged(this.c);
                RxTsPop.this.n0();
                this.a.dismiss();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements glide.w_.a.i.b.a {
            public final /* synthetic */ RxTsEntity a;

            public b(RxTsEntity rxTsEntity) {
                this.a = rxTsEntity;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                boolean z;
                if (RxTsPop.this.m.c() == this.a.getCreateTime()) {
                    z = true;
                    if (RxTsPop.this.n != null) {
                        RxTsPop.this.n.X();
                    }
                } else {
                    z = false;
                }
                p.b().a(this.a);
                RxTsPop.this.k.remove(this.a);
                if (z) {
                    RxTsPop.this.m.d(null);
                } else {
                    RxTsPop.this.m.notifyDataSetChanged();
                }
                RxTsPop.this.n0();
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            RxTsEntity rxTsEntity = (RxTsEntity) RxTsPop.this.m.getItem(i);
            int id = view.getId();
            if (id != 2131362285) {
                if (id != 2131362454) {
                    if (id != 2131362456) {
                        return;
                    }
                    TipPop tipPop = new TipPop(RxTsPop.this.i());
                    tipPop.l0("是否删除这个替身？");
                    tipPop.p0(new b(rxTsEntity));
                    tipPop.a0();
                    return;
                }
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(RxTsPop.this.i());
                inputMarqueeDialog.h(new ViewOnClickListenerC0009a(inputMarqueeDialog, rxTsEntity, i));
                inputMarqueeDialog.show();
                inputMarqueeDialog.s("改名字");
                inputMarqueeDialog.m(rxTsEntity.getRxTsName());
                inputMarqueeDialog.k("请输入替身名称");
                inputMarqueeDialog.j();
                return;
            }
            if (!glide.w_.a.b.b.s()) {
                e.f(e.P);
                return;
            }
            if (rxTsEntity.getId() == null) {
                c.c(false, false, true);
                c.b(1, 0);
                c.h = true;
                PhotosActivity.I(RxTsPop.this.i(), LmZbActivity.class.getName());
                return;
            }
            if (RxTsPop.this.m.c() != rxTsEntity.getCreateTime()) {
                RxTsPop.this.m.d(rxTsEntity);
                if (RxTsPop.this.n != null) {
                    RxTsPop.this.n.Q(rxTsEntity.getRxTsPath());
                }
                RxTsPop.this.o0();
                return;
            }
            RxTsPop.this.m.d(null);
            if (RxTsPop.this.n != null) {
                RxTsPop.this.n.X();
            }
            RxTsPop.this.o0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends Thread {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements z.g {
            public final /* synthetic */ int[] a;
            public final /* synthetic */ RxTsEntity b;

            public a(int[] iArr, RxTsEntity rxTsEntity) {
                this.a = iArr;
                this.b = rxTsEntity;
            }

            @Override // glide.r_.a.p.z.g
            public void a(String str) {
                int[] iArr = this.a;
                iArr[0] = iArr[0] - 1;
                if (iArr[0] == 0) {
                    glide.w_.a.m.a.f("aaat", "替身缩略图全部处理完成");
                    RxTsPop.this.n0();
                }
            }

            @Override // glide.r_.a.p.z.g
            public void onSuccess(String str) {
                this.a[0] = r0[0] - 1;
                this.b.setRxTsUrl(str);
                p.b().e(this.b);
                if (this.a[0] == 0) {
                    glide.w_.a.m.a.f("aaat", "替身缩略图全部处理完成");
                    RxTsPop.this.n0();
                }
            }
        }

        public b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            int[] iArr = {0};
            iArr[0] = RxTsPop.this.k.size();
            for (RxTsEntity rxTsEntity : RxTsPop.this.k) {
                if (rxTsEntity.getId() == null) {
                    iArr[0] = iArr[0] - 1;
                } else if (TextUtils.isEmpty(rxTsEntity.getRxTsUrl())) {
                    z.b(MyApp.q(), rxTsEntity.getRxTsPath(), new a(iArr, rxTsEntity));
                } else {
                    iArr[0] = iArr[0] - 1;
                    if (iArr[0] == 0) {
                        glide.w_.a.m.a.f("aaat", "替身缩略图全部处理完成");
                        RxTsPop.this.n0();
                    }
                }
            }
        }
    }

    public RxTsPop(Context context) {
        super(context);
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.rvTs.setLayoutManager(new GridLayoutManager(i(), 4));
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        RxTsEntity rxTsEntity = new RxTsEntity();
        this.l = rxTsEntity;
        rxTsEntity.setRxTsName("添加");
        arrayList.add(rxTsEntity);
        arrayList.addAll(p.b().d());
        if (arrayList.size() == 1) {
            String absolutePath = i().getExternalFilesDir("rxTs").getAbsolutePath();
            StringBuilder sb = new StringBuilder();
            sb.append(absolutePath);
            String str = File.separator;
            sb.append(str);
            sb.append("ts1.png");
            String sb2 = sb.toString();
            String str2 = absolutePath + str + "ts2.png";
            String str3 = absolutePath + str + "ts3.png";
            ArrayList<String> arrayList2 = new ArrayList();
            arrayList2.add(sb2);
            arrayList2.add(str2);
            arrayList2.add(str3);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add("模特站姿");
            arrayList3.add("模特坐姿");
            arrayList3.add("模特盘腿坐姿");
            ArrayList arrayList4 = new ArrayList();
            int i = 0;
            for (String str4 : arrayList2) {
                RxTsEntity rxTsEntity2 = new RxTsEntity();
                rxTsEntity2.setRxTsName((String) arrayList3.get(i));
                rxTsEntity2.setCreateTime(System.currentTimeMillis() + i);
                rxTsEntity2.setIsUserAdd(false);
                rxTsEntity2.setRxTsPath(str4);
                arrayList4.add(rxTsEntity2);
                i++;
                rxTsEntity2.setRxTsUrl("ts" + i);
            }
            Iterator it = arrayList4.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                ((RxTsEntity) it.next()).setPx(i2);
                i2++;
            }
            p.b().c(arrayList4);
            this.k.addAll(arrayList4);
        }
        RxTsAdapter rxTsAdapter = new RxTsAdapter(this.k);
        this.m = rxTsAdapter;
        rxTsAdapter.addChildClickViewIds(new int[]{R.id.fl_ts_root, R.id.iv_edit_change, R.id.iv_edit_delete});
        rxTsAdapter.setOnItemChildClickListener(new a());
        this.rvTs.setAdapter(rxTsAdapter);
    }

    public View b() {
        View e = e(R.layout.pop_rx_ts);
        ButterKnife.bind(this, e);
        return e;
    }

    public void h0(String str, boolean z) {
        if (glide.w_.a.m.e.r(str)) {
            RxTsEntity rxTsEntity = new RxTsEntity();
            i0("", this.k);
            rxTsEntity.setRxTsName(this.o);
            rxTsEntity.setCreateTime(System.currentTimeMillis());
            rxTsEntity.setIsUserAdd(true);
            rxTsEntity.setRxTsPath(str);
            this.k.add(rxTsEntity);
            this.k.remove(this.l);
            Iterator<RxTsEntity> it = this.k.iterator();
            int i = 1;
            while (it.hasNext()) {
                it.next().setPx(i);
                i++;
            }
            p.b().c(this.k);
            this.k.add(0, this.l);
            if (z) {
                this.m.d(rxTsEntity);
                d dVar = this.n;
                if (dVar != null) {
                    dVar.Q(str);
                }
            }
            this.m.notifyDataSetChanged();
            new b().start();
        }
    }

    public final void i0(String str, List<RxTsEntity> list) {
        this.o = str;
        if (TextUtils.isEmpty(str)) {
            this.o = "自定义替身";
        }
        Iterator<RxTsEntity> it = list.iterator();
        while (it.hasNext()) {
            if (this.o.equals(it.next().getRxTsName())) {
                char[] charArray = this.o.toCharArray();
                StringBuilder sb = new StringBuilder();
                for (int length = charArray.length - 1; length >= 0; length--) {
                    char c = charArray[length];
                    if (!j0(String.valueOf(c))) {
                        break;
                    }
                    sb.append(c);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    this.o += "1";
                } else {
                    String sb2 = sb.reverse().toString();
                    this.o = this.o.replace(sb2, "") + (Integer.parseInt(sb2) + 1);
                }
                i0(this.o, list);
                return;
            }
        }
    }

    public boolean j0(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public boolean k0() {
        return this.m.b() != null;
    }

    public void l0(int i, int i2, @Nullable Intent intent) {
        if (i != 2 || intent == null) {
            return;
        }
        Iterator<AddBgBean> it = glide.r_.a.n.c.l.iterator();
        while (it.hasNext()) {
            h0(it.next().getAddBgOrQgLocalPath(), false);
        }
    }

    public synchronized void m0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void n0() {
        ArrayList arrayList = new ArrayList(this.k);
        arrayList.remove(this.l);
        m0("Z01" + glide.a(arrayList));
        o0();
    }

    public void o0() {
        RxTsAdapter rxTsAdapter = this.m;
        if (rxTsAdapter != null) {
            RxTsEntity b2 = rxTsAdapter.b();
            if (b2 == null) {
                m0("Z02");
                return;
            }
            m0("Z02" + glide.a(b2));
        }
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
            glide.r_.a.h.c.a(glide.r_.a.h.c.m);
        }
    }

    public void p0(d dVar) {
        this.n = dVar;
    }

    public void q0(String str) {
        if (this.m == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.m.d(null);
            m0("Z02");
            d dVar = this.n;
            if (dVar != null) {
                dVar.X();
                return;
            }
            return;
        }
        RxTsEntity rxTsEntity = (RxTsEntity) glide.c().fromJson(str, RxTsEntity.class);
        if (this.m.c() == rxTsEntity.getCreateTime()) {
            this.m.d(null);
            d dVar2 = this.n;
            if (dVar2 != null) {
                dVar2.X();
                return;
            }
            return;
        }
        this.m.d(rxTsEntity);
        d dVar3 = this.n;
        if (dVar3 != null) {
            dVar3.Q(rxTsEntity.getRxTsPath());
        }
        m0("Z02" + glide.a(rxTsEntity));
    }
}
