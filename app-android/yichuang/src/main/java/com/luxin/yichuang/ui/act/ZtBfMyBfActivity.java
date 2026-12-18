package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.os.Environment;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ZtMyBfAdapter;
import com.luxin.yichuang.bean.FilePathBean;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.r_.a.p.c0;
import glide.w_.a.m.e;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtBfMyBfActivity extends BaseActivity {
    public ZtMyBfAdapter g;
    public List<FilePathBean> h;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.act.ZtBfMyBfActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0097a implements glide.w_.a.i.b.a {
            public final /* synthetic */ FilePathBean a;

            public C0097a(FilePathBean filePathBean) {
                this.a = filePathBean;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                if (e.e(this.a.getFilePath())) {
                    ZtBfMyBfActivity.this.g.getData().remove(this.a);
                    ZtBfMyBfActivity.this.g.notifyDataSetChanged();
                    glide.w_.a.m.b.f("删除成功");
                    return;
                }
                glide.w_.a.m.b.f("删除失败，可以前往文件管理器手动删除");
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public a() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ZtBfMyBfActivity] */
        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ZtBfMyBfActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            FilePathBean filePathBean = (FilePathBean) ZtBfMyBfActivity.this.g.getItem(i);
            int id = view.getId();
            if (id != 2131364693) {
                if (id != 2131365359) {
                    return;
                }
                var r2 = ZtBfMyBfActivity.this;
                r2.l();
                c0.d(r2, filePathBean.getFilePath());
                return;
            }
            var r3 = ZtBfMyBfActivity.this;
            r3.l();
            TipPop tipPop = new TipPop(r3);
            tipPop.l0("备份压缩包删除后将不能恢复，是否需要删除？");
            tipPop.p0(new C0097a(filePathBean));
            tipPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Comparator<FilePathBean> {
        public b(ZtBfMyBfActivity ztBfMyBfActivity) {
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
        public c(ZtBfMyBfActivity ztBfMyBfActivity) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    public static void I(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) ZtBfMyBfActivity.class));
    }

    public String G() {
        return (Environment.getExternalStorageDirectory().getAbsolutePath() + "/Download") + "/直播魔盒/主题备份/";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H() {
        if (this.g == null) {
            return;
        }
        this.h.clear();
        b bVar = new b(this);
        File[] listFiles = new File(G()).listFiles(new c(this));
        if (listFiles != null) {
            for (File file : listFiles) {
                String absolutePath = file.getAbsolutePath();
                if (file.length() == 0) {
                    e.e(absolutePath);
                } else if (file.getAbsolutePath().endsWith("zip")) {
                    FilePathBean filePathBean = new FilePathBean();
                    filePathBean.setFile(file);
                    filePathBean.setFilePath(file.getAbsolutePath());
                    filePathBean.setFilePathName(file.getName());
                    filePathBean.setTime(file.lastModified());
                    this.h.add(filePathBean);
                }
            }
            Collections.sort(this.h, bVar);
            this.g.notifyDataSetChanged();
            l();
            NoDataView noDataView = new NoDataView(this);
            noDataView.setHint("还没有备份的主题压缩包~");
            this.g.setEmptyView(noDataView);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.zt_bf_my_bf_activity;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        H();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("我的备份");
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.h = new ArrayList();
        ZtMyBfAdapter ztMyBfAdapter = new ZtMyBfAdapter(this.h);
        this.g = ztMyBfAdapter;
        ztMyBfAdapter.addChildClickViewIds(new int[]{R.id.tv_delete, R.id.tv_share});
        this.g.setOnItemChildClickListener(new a());
        this.recyclerView.setAdapter(this.g);
    }
}
