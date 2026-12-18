package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.RecordWorksAdapter;
import com.luxin.yichuang.bean.FilePathBean;
import com.luxin.yichuang.pop.RecordWorksMorePop;
import com.luxin.yichuang.pop.SaveTemplatePop;
import com.luxin.yichuang.ui.act.RecordSavePhotoActivity;
import com.luxin.yichuang.ui.act.RecordSaveVideoActivity;
import com.six.common.base.BaseFragment;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.r_.a.d.z0;
import glide.r_.a.p.c0;
import glide.w_.a.m.e;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordWorksFragment extends BaseFragment {
    public static String l;
    public int g;
    public List<FilePathBean> h;
    public List<FilePathBean> i;
    public RecordWorksAdapter j;
    public String k;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.fragment.RecordWorksFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0112a implements RecordWorksMorePop.a {
            public final /* synthetic */ FilePathBean a;

            /* renamed from: com.luxin.yichuang.ui.fragment.RecordWorksFragment$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0113a implements glide.w_.a.i.b.a {
                public final /* synthetic */ SaveTemplatePop a;
                public final /* synthetic */ String b;

                /* renamed from: com.luxin.yichuang.ui.fragment.RecordWorksFragment$a$a$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0114a extends Thread {
                    public final /* synthetic */ String a;

                    /* renamed from: com.luxin.yichuang.ui.fragment.RecordWorksFragment$a$a$a$a$a, reason: collision with other inner class name */
                    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                    public class RunnableC0115a implements Runnable {
                        public RunnableC0115a() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            RecordWorksFragment.this.A();
                            glide.w_.a.m.b.f("修改成功");
                            RecordWorksFragment.this.f();
                            C0113a.this.a.f();
                        }
                    }

                    public C0114a(String str) {
                        this.a = str;
                    }

                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        if (e.A(new File(C0112a.this.a.getFilePath()).getAbsolutePath(), this.a)) {
                            RecordWorksFragment.this.c().post(new RunnableC0115a());
                            return;
                        }
                        RecordWorksFragment.this.f();
                        glide.w_.a.m.b.e("修改失败,可到DCIM/" + glide.w_.a.m.c.m() + "/易创作品文件夹下手动修改");
                    }
                }

                public C0113a(SaveTemplatePop saveTemplatePop, String str) {
                    this.a = saveTemplatePop;
                    this.b = str;
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    String f0 = this.a.f0();
                    if (TextUtils.isEmpty(f0)) {
                        glide.w_.a.m.b.f("作品名不能为空");
                        return;
                    }
                    String str = e.p() + File.separator + f0 + (e.v(this.b) ? ".mp4" : ".jpg");
                    if (RecordWorksFragment.this.y(new File(str).getName())) {
                        RecordWorksFragment.this.m();
                        new C0114a(str).start();
                    }
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            /* renamed from: com.luxin.yichuang.ui.fragment.RecordWorksFragment$a$a$b */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b implements glide.w_.a.i.b.a {
                public b() {
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    if (!e.e(C0112a.this.a.getFilePath())) {
                        glide.w_.a.m.b.f("删除失败，可以前往文件管理器手动删除");
                        return;
                    }
                    RecordWorksFragment.this.j.getData().remove(C0112a.this.a);
                    RecordWorksFragment.this.j.notifyDataSetChanged();
                    glide.w_.a.m.b.f("删除成功");
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public C0112a(FilePathBean filePathBean) {
                this.a = filePathBean;
            }

            @Override // com.luxin.yichuang.pop.RecordWorksMorePop.a
            public void a(String str) {
                str.hashCode();
                char c = 65535;
                switch (str.hashCode()) {
                    case 671077:
                        if (str.equals("分享")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 690244:
                        if (str.equals("删除")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 824820:
                        if (str.equals("改名")) {
                            c = 2;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        c0.d(RecordWorksFragment.this.e(), this.a.getFilePath());
                        return;
                    case 1:
                        TipPop tipPop = new TipPop(RecordWorksFragment.this.e());
                        tipPop.l0("作品删除后将不能恢复，是否需要删除？");
                        tipPop.p0(new b());
                        tipPop.a0();
                        return;
                    case 2:
                        SaveTemplatePop saveTemplatePop = new SaveTemplatePop(RecordWorksFragment.this.e());
                        String filePathName = this.a.getFilePathName();
                        String str2 = filePathName.split("\\.")[0];
                        saveTemplatePop.g0(25);
                        saveTemplatePop.j0("保存作品");
                        saveTemplatePop.i0(str2);
                        saveTemplatePop.h0(new C0113a(saveTemplatePop, filePathName));
                        saveTemplatePop.a0();
                        return;
                    default:
                        return;
                }
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            FilePathBean filePathBean = (FilePathBean) RecordWorksFragment.this.j.getItem(i);
            int id = view.getId();
            if (id == 2131362244) {
                if (e.v(filePathBean.getFilePath())) {
                    RecordSaveVideoActivity.g0(RecordWorksFragment.this.e(), filePathBean.getFilePath(), false);
                    return;
                } else {
                    RecordSavePhotoActivity.K(RecordWorksFragment.this.e(), filePathBean.getFilePath(), false);
                    return;
                }
            }
            if (id != 2131362599) {
                if (id != 2131363440) {
                    return;
                }
                c0.d(RecordWorksFragment.this.e(), filePathBean.getFilePath());
            } else {
                RecordWorksMorePop recordWorksMorePop = new RecordWorksMorePop(RecordWorksFragment.this.e());
                recordWorksMorePop.e0(new C0112a(filePathBean));
                recordWorksMorePop.a0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Comparator<FilePathBean> {
        public b(RecordWorksFragment recordWorksFragment) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(FilePathBean filePathBean, FilePathBean filePathBean2) {
            long time = filePathBean.getTime();
            long time2 = filePathBean2.getTime();
            if (time > time2) {
                return -1;
            }
            return time == time2 ? 0 : 1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements FileFilter {
        public c(RecordWorksFragment recordWorksFragment) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    public static RecordWorksFragment z(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        RecordWorksFragment recordWorksFragment = new RecordWorksFragment();
        recordWorksFragment.setArguments(bundle);
        return recordWorksFragment;
    }

    public final void A() {
        RecordWorksAdapter recordWorksAdapter = this.j;
        if (recordWorksAdapter == null) {
            return;
        }
        recordWorksAdapter.b(this.k);
        this.h.clear();
        this.i.clear();
        b bVar = new b(this);
        c cVar = new c(this);
        e.w();
        File[] listFiles = new File(e.p()).listFiles(cVar);
        if (listFiles != null) {
            for (File file : listFiles) {
                String absolutePath = file.getAbsolutePath();
                if (file.length() == 0) {
                    e.e(absolutePath);
                } else if (file.getAbsolutePath().contains("lz_no_save")) {
                    e.e(absolutePath);
                } else {
                    e.B(e(), absolutePath);
                    FilePathBean filePathBean = new FilePathBean();
                    filePathBean.setFile(file);
                    filePathBean.setFilePath(file.getAbsolutePath());
                    filePathBean.setFilePathName(file.getName());
                    filePathBean.setTime(file.lastModified());
                    if (TextUtils.isEmpty(this.k)) {
                        this.h.add(filePathBean);
                        int i = this.g;
                        if (i != 1) {
                            if (i == 2 && !e.v(file.getAbsolutePath())) {
                                this.i.add(filePathBean);
                            }
                        } else if (e.v(file.getAbsolutePath())) {
                            this.i.add(filePathBean);
                        }
                    } else if (filePathBean.getFilePathName().contains(this.k)) {
                        this.h.add(filePathBean);
                        this.i.add(filePathBean);
                    }
                }
            }
        }
        Collections.sort(this.h, bVar);
        Collections.sort(this.i, bVar);
        this.j.notifyDataSetChanged();
        NoDataView noDataView = new NoDataView(e());
        noDataView.setHint("还没有录制作品哦，快去录制属于你的作品吧~");
        this.j.setEmptyView(noDataView);
    }

    public void B(String str) {
        this.k = str;
        A();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_record_works;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(e()));
        this.h = new ArrayList();
        this.i = new ArrayList();
        int i = this.g;
        if (i == 0) {
            this.j = new RecordWorksAdapter(this.h);
        } else if (i == 1 || i == 2) {
            this.j = new RecordWorksAdapter(this.i);
        }
        this.j.addChildClickViewIds(new int[]{R.id.fl_root_view, R.id.iv_more, R.id.ll_share});
        this.j.setOnItemChildClickListener(new a());
        this.recyclerView.setAdapter(this.j);
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("type");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        glide.w_.a.m.a.a("onResume");
        A();
        if (TextUtils.isEmpty(l)) {
            return;
        }
        c0.d(e(), l);
        l = "";
    }

    @l(threadMode = ThreadMode.MAIN)
    public void workRefreshEvent(z0 z0Var) {
        A();
    }

    public final boolean y(String str) {
        Iterator it = this.j.getData().iterator();
        while (it.hasNext()) {
            if (((FilePathBean) it.next()).getFilePathName().equals(str)) {
                glide.w_.a.m.b.f("该作品名已存在");
                return false;
            }
        }
        return true;
    }
}
