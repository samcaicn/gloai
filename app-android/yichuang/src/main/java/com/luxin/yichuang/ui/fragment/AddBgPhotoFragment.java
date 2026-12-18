package com.luxin.yichuang.ui.fragment;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AddBgDownloadAdapter;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.bean.PhotoNetBean;
import com.luxin.yichuang.bean.TgGjSelBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.AddPendantActivity;
import com.luxin.yichuang.ui.act.AddThemeBgActivity;
import com.luxin.yichuang.ui.act.ForegroundPreviewActivity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.PhotosActivity;
import com.luxin.yichuang.ui.act.PreviewSceneActivity;
import com.luxin.yichuang.ui.act.ScTgActivity;
import com.luxin.yichuang.ui.act.ShootSelSceneActivity;
import com.luxin.yichuang.view.NoMoreDataView;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.photos.AlbumItemsAdapter;
import com.six.common.photos.PhotoBean;
import com.six.common.pop.PermissionsTipPop;
import com.six.common.view.NoDataView;
import glide.r_.a.d.k0;
import glide.r_.a.n.g.s;
import glide.r_.a.p.a0;
import glide.w_.a.h.b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddBgPhotoFragment extends BaseFragment {
    public Intent A;
    public boolean B;

    @BindView(R.id.fl_local_photo)
    public FrameLayout flLocalPhoto;

    @BindView(R.id.fl_net_photo)
    public FrameLayout flNetPhoto;
    public AddBgDownloadAdapter g;
    public AddBgDownloadAdapter h;
    public AddBgDownloadAdapter i;

    @BindView(R.id.iv_fold)
    public ImageView ivFold;

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;

    @BindView(R.id.iv_zk_sq)
    public ImageView ivZkSq;
    public AlbumItemsAdapter j;
    public AddBgDownloadAdapter k;
    public glide.w_.a.h.b l;

    @BindView(R.id.ll_loading_local)
    public LinearLayout llLoadingLocal;

    @BindView(R.id.ll_local_photo)
    public LinearLayout llLocalPhoto;

    @BindView(R.id.ll_local_photo_wj)
    public LinearLayout llLocalPhotoWj;

    @BindView(R.id.ll_xc_sel)
    public LinearLayout llXcSel;
    public int m;
    public boolean n;
    public int o = 1;
    public int p = 20;
    public boolean q = true;
    public boolean r;

    @BindView(R.id.rl_root_layout_album_items)
    public RelativeLayout rlRootLayoutAlbumItems;

    @BindView(R.id.rv_album_items)
    public RecyclerView rvAlbumItems;

    @BindView(R.id.rv_local_photo)
    public RecyclerView rvLocalPhoto;

    @BindView(R.id.rv_local_photo_img)
    public RecyclerView rvLocalPhotoImg;

    @BindView(R.id.rv_local_photo_video)
    public RecyclerView rvLocalPhotoVideo;

    @BindView(R.id.rv_net_photo)
    public RecyclerView rvNetPhoto;
    public int s;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;
    public boolean t;

    @BindView(R.id.tv_local_photo)
    public TextView tvLocalPhoto;

    @BindView(R.id.tv_net_material_help)
    public TextView tvNetMaterialHelp;

    @BindView(R.id.tv_net_photo)
    public TextView tvNetPhoto;

    @BindView(R.id.tv_photo_all_img)
    public TextView tvPhotoAllImg;

    @BindView(R.id.tv_photo_all_video)
    public TextView tvPhotoAllVideo;
    public String u;
    public PermissionsTipPop v;

    @BindView(R.id.view_xc_line)
    public View viewXcLine;
    public boolean w;
    public NoDataView x;
    public NoDataView y;
    public NoDataView z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements b.InterfaceC0237b {

        /* renamed from: com.luxin.yichuang.ui.fragment.AddBgPhotoFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0098a implements Runnable {
            public RunnableC0098a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AddBgPhotoFragment addBgPhotoFragment = AddBgPhotoFragment.this;
                if (addBgPhotoFragment.rvLocalPhoto == null) {
                    return;
                }
                LinkedHashMap<String, List<PhotoBean>> f2 = addBgPhotoFragment.l.f();
                if (f2 != null && f2.size() > 0) {
                    List<PhotoBean> list = f2.get(AddBgPhotoFragment.this.l.g());
                    if (list == null || list.size() <= 0) {
                        glide.w_.a.m.b.f(AddBgPhotoFragment.this.u);
                        AddBgPhotoFragment.this.f();
                        return;
                    } else {
                        AddBgPhotoFragment.this.g.replaceData(list);
                        AddBgPhotoFragment.this.h.setList(AddBgPhotoFragment.this.l.h());
                        AddBgPhotoFragment.this.i.setList(AddBgPhotoFragment.this.l.i());
                        AddBgPhotoFragment.this.llXcSel.setVisibility(0);
                        AddBgPhotoFragment.this.viewXcLine.setVisibility(0);
                    }
                }
                glide.w_.a.h.d.f();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<PhotoBean>> entry : AddBgPhotoFragment.this.l.f().entrySet()) {
                    arrayList.add(new glide.w_.a.h.a(entry.getKey(), (ArrayList) entry.getValue()));
                }
                ((glide.w_.a.h.a) arrayList.get(0)).e(true);
                AddBgPhotoFragment.this.j.setList(arrayList);
                AddBgPhotoFragment.this.f();
                AddBgPhotoFragment.this.llLoadingLocal.setVisibility(8);
                if (AddBgPhotoFragment.this.x == null) {
                    AddBgPhotoFragment.this.x = new NoDataView(AddBgPhotoFragment.this.e());
                    AddBgPhotoFragment.this.x.setMarginTop(100);
                    AddBgPhotoFragment.this.g.setEmptyView(AddBgPhotoFragment.this.x);
                }
                if (AddBgPhotoFragment.this.y == null) {
                    AddBgPhotoFragment.this.y = new NoDataView(AddBgPhotoFragment.this.e());
                    AddBgPhotoFragment.this.y.setMarginTop(100);
                    AddBgPhotoFragment.this.h.setEmptyView(AddBgPhotoFragment.this.y);
                }
                if (AddBgPhotoFragment.this.z == null) {
                    AddBgPhotoFragment.this.z = new NoDataView(AddBgPhotoFragment.this.e());
                    AddBgPhotoFragment.this.z.setMarginTop(100);
                    AddBgPhotoFragment.this.i.setEmptyView(AddBgPhotoFragment.this.z);
                }
            }
        }

        public a() {
        }

        @Override // glide.w_.a.h.b.InterfaceC0237b
        public void a() {
            AddBgPhotoFragment.this.c().post(new RunnableC0098a());
        }

        @Override // glide.w_.a.h.b.InterfaceC0237b
        public void b() {
            if (AddBgPhotoFragment.this.t) {
                AddBgPhotoFragment.this.llLoadingLocal.setVisibility(0);
            } else {
                AddBgPhotoFragment.this.f();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(AddBgPhotoFragment addBgPhotoFragment) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends glide.w_.a.g.e {
        public c() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            LmZbActivity.o6(AddBgPhotoFragment.this.e());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AddBgPhotoFragment.this.rlRootLayoutAlbumItems.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            AddBgPhotoFragment.this.rlRootLayoutAlbumItems.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            AddBgPhotoFragment.this.rlRootLayoutAlbumItems.getLayoutParams().height = intValue;
            AddBgPhotoFragment.this.rlRootLayoutAlbumItems.requestLayout();
            if (intValue == 0) {
                AddBgPhotoFragment.this.rlRootLayoutAlbumItems.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements View.OnClickListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.w_.a.g.e {
            public a() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                AddBgPhotoFragment.this.j0();
            }
        }

        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            new glide.w_.a.g.c(AddBgPhotoFragment.this.e()).c(new a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<PhotoNetBean>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ImageView imageView = AddBgPhotoFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddBgPhotoFragment.this.smartRefreshLayout.o();
            AddBgPhotoFragment.this.smartRefreshLayout.j();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PhotoNetBean> baseObjectResponse) {
            ImageView imageView = AddBgPhotoFragment.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            AddBgPhotoFragment.this.n = true;
            AddBgPhotoFragment.this.smartRefreshLayout.o();
            AddBgPhotoFragment.this.smartRefreshLayout.j();
            PhotoNetBean data = baseObjectResponse.getData();
            ArrayList arrayList = new ArrayList();
            for (PhotoNetBean.ListDTO listDTO : data.getList()) {
                String[] split = listDTO.getUrl().split("\\.");
                String str2 = listDTO.getId() + "_" + listDTO.getFileName().split("\\.")[0] + "." + split[split.length - 1];
                String str3 = AddBgPhotoFragment.this.e().getExternalFilesDir("netmaterial").getAbsolutePath() + File.separator + str2;
                glide.w_.a.m.a.a("savePath:" + str3);
                PhotoBean photoBean = new PhotoBean(listDTO.getFileName(), str3, listDTO.getUpdateDate(), 0, 0, 0L, 0L, AddBgPhotoFragment.this.m == 1 ? "image" : "video");
                photoBean.b(listDTO.getUrl());
                arrayList.add(photoBean);
            }
            if (data.isIsFirstPage()) {
                AddBgPhotoFragment.this.k.setList(arrayList);
            } else {
                AddBgPhotoFragment.this.k.addData(arrayList);
            }
            AddBgPhotoFragment.this.q = data.isHasNextPage();
            if (AddBgPhotoFragment.this.q) {
                AddBgPhotoFragment.this.o = data.getNextPage();
            } else {
                AddBgPhotoFragment.this.smartRefreshLayout.z(false);
                AddBgPhotoFragment.this.e0();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends Thread {
        public final /* synthetic */ Intent a;

        public h(Intent intent) {
            this.a = intent;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Uri data = this.a.getData();
            if (data != null) {
                String i0 = AddBgPhotoFragment.this.i0(data);
                if (TextUtils.isEmpty(i0)) {
                    glide.w_.a.m.b.f("获取文件出错");
                    return;
                }
                if (!i0.toLowerCase().endsWith(".svga")) {
                    glide.w_.a.m.b.f("请选择svga文件");
                    return;
                }
                String str = "xc_cp_" + System.currentTimeMillis() + glide.w_.a.m.e.k(i0);
                String str2 = CommonApp.e().getExternalFilesDir("pendant").getAbsolutePath() + "/" + str;
                File file = new File(str2);
                try {
                    InputStream openInputStream = AddBgPhotoFragment.this.e().getContentResolver().openInputStream(data);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[7168];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, read);
                        }
                    }
                    fileOutputStream.close();
                    openInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                if (glide.w_.a.b.c.i().h(ScTgActivity.class) == null) {
                    if (glide.w_.a.b.c.i().h(AddPendantActivity.class) != null && glide.w_.a.b.c.i().h(AddThemeBgActivity.class) == null) {
                        AddPendantBean c = glide.r_.a.n.b.c(str2);
                        glide.r_.a.d.f fVar = new glide.r_.a.d.f();
                        if (c != null) {
                            glide.r_.a.n.b.g(c);
                        } else {
                            AddPendantBean addPendantBean = new AddPendantBean();
                            addPendantBean.setPendantBeanName(str);
                            addPendantBean.setLocalPath(str2);
                            glide.r_.a.n.b.a(addPendantBean);
                        }
                        q.a.a.c.c().l(fVar);
                        return;
                    }
                    glide.w_.a.m.a.b("aaxx", "filePath:" + str2);
                    return;
                }
                if ((((float) new File(str2).length()) / 1024.0f) / 1024.0f > 50.0d) {
                    glide.w_.a.m.b.f("上传的挂件 不能超过50MB");
                    return;
                }
                AddBgBean g = glide.r_.a.n.c.g(str2);
                glide.r_.a.n.c.l.clear();
                if (g != null) {
                    return;
                }
                AddBgBean addBgBean = new AddBgBean();
                addBgBean.setAddBgOrQgLocalPath(str2);
                if (glide.r_.a.n.c.a(addBgBean)) {
                    TgGjSelBean tgGjSelBean = new TgGjSelBean();
                    tgGjSelBean.setAddBgBean(addBgBean);
                    Intent intent = new Intent();
                    intent.putExtra("tgGjSelBeanJson", glide.w_.a.m.f.a(tgGjSelBean));
                    AddBgPhotoFragment.this.e().setResult(200, intent);
                    AddBgPhotoFragment.this.e().finish();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements ViewTreeObserver.OnGlobalLayoutListener {
        public i() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            AddBgPhotoFragment addBgPhotoFragment = AddBgPhotoFragment.this;
            addBgPhotoFragment.s = addBgPhotoFragment.rlRootLayoutAlbumItems.getHeight();
            glide.w_.a.m.a.b("aaat", "height：" + AddBgPhotoFragment.this.s);
            AddBgPhotoFragment.this.rlRootLayoutAlbumItems.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            AddBgPhotoFragment.this.rlRootLayoutAlbumItems.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.u_.a.a.b.c.e {
        public j() {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(glide.u_.a.a.b.a.f fVar) {
            if (AddBgPhotoFragment.this.q) {
                AddBgPhotoFragment.this.k0(false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.u_.a.a.b.c.g {
        public k() {
        }

        @Override // glide.u_.a.a.b.c.g
        public void a(@NonNull glide.u_.a.a.b.a.f fVar) {
            glide.w_.a.m.a.a("onRefresh");
            AddBgPhotoFragment.this.o = 1;
            AddBgPhotoFragment.this.k.removeAllFooterView();
            AddBgPhotoFragment.this.smartRefreshLayout.z(true);
            AddBgPhotoFragment.this.k0(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements glide.i_.a.a.a.g.b {
        public l() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PhotoBean photoBean = (PhotoBean) AddBgPhotoFragment.this.k.getItem(i);
            int id = view.getId();
            if (id == 2131362642) {
                int i2 = glide.r_.a.n.c.a;
                if (i2 == 3 || i2 == 4) {
                    glide.r_.a.n.c.l.clear();
                }
                AddBgBean g = glide.r_.a.n.c.g(photoBean.k);
                if (g == null) {
                    g = glide.r_.a.n.c.g(photoBean.b);
                }
                if (g != null) {
                    glide.r_.a.n.c.l.remove(g);
                } else {
                    AddBgBean addBgBean = new AddBgBean();
                    addBgBean.setAddBgOrQgLocalPath(photoBean.b);
                    addBgBean.setAddBgOrQgDownloadPath(photoBean.k);
                    if (!glide.r_.a.n.c.a(addBgBean)) {
                        return;
                    }
                }
                q.a.a.c.c().l(new glide.r_.a.d.b());
                return;
            }
            if (id != 2131362668) {
                return;
            }
            if (TextUtils.isEmpty(photoBean.b)) {
                String str = AddBgPhotoFragment.this.e().getExternalFilesDir("netmaterial").getAbsolutePath() + File.separator + photoBean.a;
                AddBgPhotoFragment.this.l(200);
                AddBgPhotoFragment.this.h0(photoBean, str, photoBean.k);
                return;
            }
            int i3 = glide.r_.a.n.c.a;
            if (i3 == 1 || i3 == 3) {
                PreviewSceneActivity.L(AddBgPhotoFragment.this.e(), photoBean.b, "");
                return;
            }
            AppCompatActivity e = AddBgPhotoFragment.this.e();
            String str2 = photoBean.b;
            ForegroundPreviewActivity.F(e, str2, str2, photoBean.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends glide.w_.a.f.h_.l {
        public final /* synthetic */ PhotoBean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public m(PhotoBean photoBean, String str, String str2) {
            this.a = photoBean;
            this.b = str;
            this.c = str2;
        }

        public void onComplete() {
            if (AddBgPhotoFragment.this.tvNetPhoto == null) {
                return;
            }
            this.a.b = this.b;
            if (glide.r_.a.n.c.g(this.c) != null) {
                glide.r_.a.d.b bVar = new glide.r_.a.d.b();
                bVar.b(1);
                q.a.a.c.c().l(bVar);
            }
            PreviewSceneActivity.L(AddBgPhotoFragment.this.e(), this.b, "");
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.e.e(this.b);
            AddBgPhotoFragment addBgPhotoFragment = AddBgPhotoFragment.this;
            if (addBgPhotoFragment.tvNetPhoto == null) {
                return;
            }
            addBgPhotoFragment.f();
            glide.t_.a.f.b("onFail:" + th);
            if (a0.a(AddBgPhotoFragment.this.e())) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (AddBgPhotoFragment.this.tvNetPhoto == null || eVar.c() <= 0) {
                return;
            }
            AddBgPhotoFragment addBgPhotoFragment = AddBgPhotoFragment.this;
            addBgPhotoFragment.n("正在从云端下载素材\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements glide.i_.a.a.a.g.d {
        public n() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (((glide.w_.a.h.a) AddBgPhotoFragment.this.j.getItem(i)).d()) {
                AddBgPhotoFragment.this.l0();
                return;
            }
            int i2 = 0;
            while (i2 < AddBgPhotoFragment.this.j.getData().size()) {
                ((glide.w_.a.h.a) AddBgPhotoFragment.this.j.getData().get(i2)).e(i == i2);
                i2++;
            }
            AddBgPhotoFragment.this.j.notifyDataSetChanged();
            AddBgPhotoFragment.this.g.setList(((glide.w_.a.h.a) AddBgPhotoFragment.this.j.getData().get(i)).c());
            AddBgPhotoFragment.this.l0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements glide.i_.a.a.a.g.b {
        public o() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PhotoBean photoBean = (PhotoBean) AddBgPhotoFragment.this.g.getItem(i);
            int id = view.getId();
            if (id == 2131362642) {
                AddBgPhotoFragment.this.f0(photoBean);
            } else {
                if (id != 2131362668) {
                    return;
                }
                AddBgPhotoFragment.this.g0(photoBean);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements glide.i_.a.a.a.g.b {
        public p() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PhotoBean photoBean = (PhotoBean) AddBgPhotoFragment.this.h.getItem(i);
            int id = view.getId();
            if (id == 2131362642) {
                AddBgPhotoFragment.this.f0(photoBean);
            } else {
                if (id != 2131362668) {
                    return;
                }
                AddBgPhotoFragment.this.g0(photoBean);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements glide.i_.a.a.a.g.b {
        public q() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PhotoBean photoBean = (PhotoBean) AddBgPhotoFragment.this.i.getItem(i);
            int id = view.getId();
            if (id == 2131362642) {
                AddBgPhotoFragment.this.f0(photoBean);
            } else {
                if (id != 2131362668) {
                    return;
                }
                AddBgPhotoFragment.this.g0(photoBean);
            }
        }
    }

    public static AddBgPhotoFragment m0(int i2) {
        AddBgPhotoFragment addBgPhotoFragment = new AddBgPhotoFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i2);
        addBgPhotoFragment.setArguments(bundle);
        return addBgPhotoFragment;
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_add_bg_photo;
    }

    public final void e0() {
        if (this.k.getData().size() <= 0 || this.k.getItemCount() > this.k.getData().size()) {
            return;
        }
        NoMoreDataView noMoreDataView = new NoMoreDataView(e());
        noMoreDataView.setNoMoreTip("未发现更多数据~");
        this.k.addFooterView(noMoreDataView);
        this.smartRefreshLayout.z(false);
    }

    public final void f0(PhotoBean photoBean) {
        if (glide.w_.a.b.c.i().h(PhotosActivity.class) != null) {
            if (glide.w_.a.h.c.d == 1) {
                glide.r_.a.n.c.l.clear();
            }
            AddBgBean g2 = glide.r_.a.n.c.g(photoBean.b);
            if (g2 != null) {
                glide.r_.a.n.c.l.remove(g2);
            } else {
                AddBgBean addBgBean = new AddBgBean();
                addBgBean.setAddBgOrQgLocalPath(photoBean.b);
                if (!glide.r_.a.n.c.a(addBgBean)) {
                    return;
                }
            }
            glide.r_.a.d.b bVar = new glide.r_.a.d.b();
            bVar.b(2);
            q.a.a.c.c().l(bVar);
            n0();
            return;
        }
        if (glide.w_.a.b.c.i().h(ScTgActivity.class) != null) {
            File file = new File(photoBean.b);
            if (glide.w_.a.b.c.i().h(PhotosActivity.class) != null) {
                if ((((float) file.length()) / 1024.0f) / 1024.0f > 100.0d) {
                    if (glide.w_.a.h.c.i) {
                        glide.w_.a.m.b.f("上传的预览 不能超过100MB");
                        return;
                    } else {
                        glide.w_.a.m.b.f("上传的场景 不能超过100MB");
                        return;
                    }
                }
            } else if ((((float) file.length()) / 1024.0f) / 1024.0f > 50.0d) {
                glide.w_.a.m.b.f("上传的挂件 不能超过50MB");
                return;
            }
            AddBgBean g3 = glide.r_.a.n.c.g(photoBean.b);
            glide.r_.a.n.c.l.clear();
            if (g3 == null) {
                AddBgBean addBgBean2 = new AddBgBean();
                addBgBean2.setAddBgOrQgLocalPath(photoBean.b);
                if (!glide.r_.a.n.c.a(addBgBean2)) {
                    return;
                }
            }
            glide.r_.a.d.b bVar2 = new glide.r_.a.d.b();
            bVar2.b(3);
            q.a.a.c.c().l(bVar2);
            n0();
            return;
        }
        if (glide.w_.a.b.c.i().h(AddPendantActivity.class) != null && glide.w_.a.b.c.i().h(AddThemeBgActivity.class) == null) {
            AddPendantBean c2 = glide.r_.a.n.b.c(photoBean.b);
            glide.r_.a.d.f fVar = new glide.r_.a.d.f();
            if (c2 != null) {
                fVar.e(-1);
                glide.r_.a.n.b.g(c2);
            } else {
                AddPendantBean addPendantBean = new AddPendantBean();
                addPendantBean.setPendantBeanName(photoBean.a);
                addPendantBean.setLocalPath(photoBean.b);
                fVar.e(1);
                glide.r_.a.n.b.a(addPendantBean);
            }
            q.a.a.c.c().l(fVar);
            return;
        }
        if (glide.w_.a.b.c.i().h(ShootSelSceneActivity.class) == null || glide.w_.a.b.c.i().h(AddThemeBgActivity.class) != null) {
            int i2 = glide.r_.a.n.c.a;
            if (i2 == 3 || i2 == 4) {
                glide.r_.a.n.c.l.clear();
            }
            AddBgBean g4 = glide.r_.a.n.c.g(photoBean.b);
            if (g4 != null) {
                glide.r_.a.n.c.l.remove(g4);
            } else {
                AddBgBean addBgBean3 = new AddBgBean();
                addBgBean3.setAddBgOrQgLocalPath(photoBean.b);
                if (!glide.r_.a.n.c.a(addBgBean3)) {
                    return;
                }
            }
            q.a.a.c.c().l(new glide.r_.a.d.b());
            return;
        }
        String str = photoBean.b;
        TemplateEntity y = s.i().y();
        s.i().E();
        for (TemplateEntity templateEntity : s.i().x()) {
            templateEntity.setTemplateIsSel(false);
            s.i().H(templateEntity);
        }
        List list = (List) new Gson().fromJson(y.getBgBeanJson(), new b(this).getType());
        if (list == null) {
            list = new ArrayList();
        }
        File externalFilesDir = CommonApp.e().getExternalFilesDir("bg_file");
        long currentTimeMillis = System.currentTimeMillis();
        if (!glide.w_.a.m.e.v(str) && !str.contains(CommonApp.e().getPackageName())) {
            String[] split = str.split("\\.");
            String str2 = externalFilesDir + File.separator + currentTimeMillis + "." + split[split.length - 1];
            glide.w_.a.m.e.x(new File(str), new File(str2));
            str = str2;
        }
        BgBean bgBean = new BgBean();
        bgBean.setUpdGjAutoShow(2);
        bgBean.setBgOrder(1);
        bgBean.setBgName("背景1");
        bgBean.setBgPath(str);
        bgBean.setCreteTime(currentTimeMillis);
        bgBean.setThemeId(y.getId().longValue());
        bgBean.setThemeName(y.getTemplateName());
        bgBean.setPromptContent(glide.w_.a.b.a.u);
        BgBean bgBean2 = null;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean bgBean3 = (BgBean) it.next();
            if (TextUtils.equals(bgBean3.getBgPath(), bgBean.getBgPath())) {
                bgBean2 = bgBean3;
                break;
            }
        }
        if (bgBean2 != null) {
            list.remove(bgBean2);
            list.add(0, bgBean2);
        } else {
            list.add(0, bgBean);
        }
        String a2 = glide.w_.a.m.f.a(list);
        y.setTemplateCoverPath(bgBean.getBgPath());
        y.setBgBeanJson(a2);
        y.setTemplateIsSel(true);
        s.i().H(y);
        glide.w_.a.m.i.k("template_quit_sel_bg_index", 0);
        glide.w_.a.m.i.l("template_quit_sel_id", y.getId().longValue());
        if (!glide.r_.a.g.f.a()) {
            new glide.w_.a.g.c(e()).b(new c(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
        } else {
            q.a.a.c.c().l(new k0(y, 0));
            glide.w_.a.b.c.i().g(ShootSelSceneActivity.class);
        }
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        l(200);
        j();
        this.u = "";
        if (glide.w_.a.h.c.c || glide.w_.a.h.c.b) {
            this.u = "未发现图片";
        }
        if (glide.w_.a.h.c.a) {
            this.u = "未发现视频";
        }
        if (glide.w_.a.h.c.c && glide.w_.a.h.c.b && glide.w_.a.h.c.a) {
            this.u = "未发现照片或者视频";
        }
        this.j = new AlbumItemsAdapter(new ArrayList(), e());
        this.rvAlbumItems.setLayoutManager(new LinearLayoutManager(e()));
        this.j.setOnItemClickListener(new n());
        this.rvAlbumItems.setAdapter(this.j);
        this.rvLocalPhoto.getItemAnimator().setSupportsChangeAnimations(false);
        this.rvLocalPhotoImg.getItemAnimator().setSupportsChangeAnimations(false);
        this.rvLocalPhotoVideo.getItemAnimator().setSupportsChangeAnimations(false);
        this.rvLocalPhoto.setLayoutManager(new GridLayoutManager(e(), 3));
        this.rvLocalPhotoImg.setLayoutManager(new GridLayoutManager(e(), 3));
        this.rvLocalPhotoVideo.setLayoutManager(new GridLayoutManager(e(), 3));
        this.g = new AddBgDownloadAdapter(new ArrayList(), e());
        this.h = new AddBgDownloadAdapter(new ArrayList(), e());
        this.i = new AddBgDownloadAdapter(new ArrayList(), e());
        this.g.addChildClickViewIds(new int[]{2131362642, R.id.iv_preview});
        this.h.addChildClickViewIds(new int[]{2131362642, R.id.iv_preview});
        this.i.addChildClickViewIds(new int[]{2131362642, R.id.iv_preview});
        this.g.setOnItemChildClickListener(new o());
        this.h.setOnItemChildClickListener(new p());
        this.i.setOnItemChildClickListener(new q());
        this.rvLocalPhoto.setAdapter(this.g);
        this.rvLocalPhotoImg.setAdapter(this.h);
        this.rvLocalPhotoVideo.setAdapter(this.i);
        this.l = new glide.w_.a.h.b();
    }

    public final void g0(PhotoBean photoBean) {
        int i2 = glide.r_.a.n.c.a;
        if (i2 != 2 && i2 != 4) {
            PreviewSceneActivity.L(e(), photoBean.b, "");
            return;
        }
        AppCompatActivity e2 = e();
        String str = photoBean.b;
        ForegroundPreviewActivity.F(e2, str, str, photoBean.a);
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        glide.r_.a.n.c.d();
        if (this.B) {
            this.llLocalPhotoWj.setVisibility(0);
        } else {
            this.llLocalPhotoWj.setVisibility(8);
        }
        this.llXcSel.setVisibility(8);
        this.viewXcLine.setVisibility(8);
        this.flLocalPhoto.setVisibility(0);
        this.flNetPhoto.setVisibility(8);
        if (this.r) {
            return;
        }
        this.rlRootLayoutAlbumItems.getViewTreeObserver().addOnGlobalLayoutListener(new i());
        BallPulseFooter ballPulseFooter = new BallPulseFooter(e());
        ballPulseFooter.t(glide.u_.a.a.b.b.b.e);
        ballPulseFooter.s(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.r(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.setBackgroundResource(R.color.bg_F8FCFF);
        this.smartRefreshLayout.E(ballPulseFooter);
        this.smartRefreshLayout.C(new j());
        this.smartRefreshLayout.G(new MaterialHeader(e()));
        this.smartRefreshLayout.D(new k());
        this.rvNetPhoto.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.rvNetPhoto.setLayoutManager(new GridLayoutManager(e(), 3));
        AddBgDownloadAdapter addBgDownloadAdapter = new AddBgDownloadAdapter(new ArrayList(), e());
        this.k = addBgDownloadAdapter;
        addBgDownloadAdapter.addChildClickViewIds(new int[]{2131362642, R.id.iv_preview});
        this.k.setOnItemChildClickListener(new l());
        this.rvNetPhoto.setAdapter(this.k);
    }

    public final synchronized void h0(PhotoBean photoBean, String str, String str2) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(str2, new m(photoBean, str, str2));
    }

    public final String i0(Uri uri) {
        Cursor query = e().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
        String str = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndexOrThrow("_display_name"));
                    glide.w_.a.m.a.b("aaxx", "cursor_fileName:" + string);
                    str = string;
                }
            } finally {
                query.close();
            }
        }
        if (str != null) {
            return str;
        }
        String lastPathSegment = uri.getLastPathSegment();
        glide.w_.a.m.a.b("aaxx", "getLastPathSegment_fileName:" + lastPathSegment);
        return lastPathSegment;
    }

    public void j0() {
        if (this.w) {
            return;
        }
        this.w = true;
        this.l.l(e(), new a());
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.m = bundle.getInt("type");
    }

    public final void k0(boolean z) {
        glide.w_.a.m.a.a("getMaterialList");
        if (z) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setType(this.m);
        commonRequest.setPageNum(this.o);
        commonRequest.setPageSize(this.p);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).n1(commonRequest).f(b()), new g());
    }

    public final void l0() {
        this.ivFold.setRotation(360.0f);
        this.ivZkSq.setRotation(360.0f);
        ValueAnimator ofInt = ValueAnimator.ofInt(this.s, 0);
        ofInt.setDuration(100L);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new e());
        ofInt.start();
    }

    public void n0() {
        AddBgDownloadAdapter addBgDownloadAdapter = this.g;
        if (addBgDownloadAdapter != null) {
            addBgDownloadAdapter.notifyDataSetChanged();
        }
        AddBgDownloadAdapter addBgDownloadAdapter2 = this.h;
        if (addBgDownloadAdapter2 != null) {
            addBgDownloadAdapter2.notifyDataSetChanged();
        }
        AddBgDownloadAdapter addBgDownloadAdapter3 = this.i;
        if (addBgDownloadAdapter3 != null) {
            addBgDownloadAdapter3.notifyDataSetChanged();
        }
        AddBgDownloadAdapter addBgDownloadAdapter4 = this.k;
        if (addBgDownloadAdapter4 != null) {
            addBgDownloadAdapter4.notifyDataSetChanged();
        }
    }

    public void o0(boolean z) {
        this.B = z;
    }

    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 != 1 || intent == null) {
            return;
        }
        new h(intent).start();
    }

    @OnClick({R.id.ll_local_photo, R.id.ll_local_photo_xc, R.id.ll_local_photo_wj, R.id.tv_photo_all_img, R.id.tv_photo_all_video, R.id.tv_net_photo, R.id.tv_net_material_help})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_local_photo /* 2131363214 */:
            case R.id.ll_local_photo_xc /* 2131363216 */:
                p0();
                return;
            case R.id.ll_local_photo_wj /* 2131363215 */:
                try {
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.setType("*/*");
                    intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*", "application/zip", "application/octet-stream"});
                    Intent createChooser = Intent.createChooser(intent, null);
                    this.A = createChooser;
                    startActivityForResult(createChooser, 1);
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case R.id.tv_net_photo /* 2131365059 */:
                if (this.flLocalPhoto.getVisibility() == 0) {
                    this.flLocalPhoto.setVisibility(8);
                    this.flNetPhoto.setVisibility(0);
                    this.llLocalPhoto.setBackgroundResource(R.drawable.sel_click_bg8);
                    this.tvNetPhoto.setBackgroundResource(R.drawable.sel_click_bg7);
                    return;
                }
                return;
            case R.id.tv_photo_all_img /* 2131365177 */:
                this.flLocalPhoto.setVisibility(8);
                this.rvLocalPhotoImg.setVisibility(0);
                this.rvLocalPhotoVideo.setVisibility(8);
                this.llLocalPhoto.setBackgroundResource(R.drawable.sel_click_bg8);
                this.tvPhotoAllImg.setBackgroundResource(R.drawable.sel_click_bg7);
                this.tvPhotoAllVideo.setBackgroundResource(R.drawable.sel_click_bg8);
                return;
            case R.id.tv_photo_all_video /* 2131365178 */:
                this.flLocalPhoto.setVisibility(8);
                this.rvLocalPhotoImg.setVisibility(8);
                this.rvLocalPhotoVideo.setVisibility(0);
                this.llLocalPhoto.setBackgroundResource(R.drawable.sel_click_bg8);
                this.tvPhotoAllImg.setBackgroundResource(R.drawable.sel_click_bg8);
                this.tvPhotoAllVideo.setBackgroundResource(R.drawable.sel_click_bg7);
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        glide.w_.a.h.b bVar = this.l;
        if (bVar != null) {
            bVar.m();
        }
        super.onDestroy();
        glide.w_.a.m.a.a("onDestroy");
        this.n = false;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
        glide.w_.a.m.a.a("onDestroyView");
        this.r = true;
        View view = this.f307f;
        if (view == null || view.getParent() == null) {
            return;
        }
        ((ViewGroup) this.f307f.getParent()).removeView(this.f307f);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (!this.n) {
            this.o = 1;
            k0(true);
        }
        if (!this.w) {
            if (glide.w_.a.g.b.c("android.permission.WRITE_EXTERNAL_STORAGE")) {
                j0();
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                if (this.v == null) {
                    PermissionsTipPop permissionsTipPop = new PermissionsTipPop(e());
                    this.v = permissionsTipPop;
                    permissionsTipPop.f0(arrayList);
                    this.v.g0(new f());
                }
                PermissionsTipPop permissionsTipPop2 = this.v;
                if (permissionsTipPop2 != null && !permissionsTipPop2.o()) {
                    this.v.a0();
                }
            }
        }
        glide.w_.a.m.a.a("onResume");
        this.t = true;
    }

    public void p0() {
        FrameLayout frameLayout = this.flLocalPhoto;
        if (frameLayout == null) {
            return;
        }
        if (frameLayout.getVisibility() == 0) {
            if (this.rlRootLayoutAlbumItems.getVisibility() == 0) {
                l0();
                return;
            } else {
                q0();
                return;
            }
        }
        this.flLocalPhoto.setVisibility(0);
        this.rvLocalPhotoImg.setVisibility(8);
        this.rvLocalPhotoVideo.setVisibility(8);
        this.flNetPhoto.setVisibility(8);
        this.llLocalPhoto.setBackgroundResource(R.drawable.sel_click_bg7);
        this.tvPhotoAllImg.setBackgroundResource(R.drawable.sel_click_bg8);
        this.tvPhotoAllVideo.setBackgroundResource(R.drawable.sel_click_bg8);
        this.tvNetPhoto.setBackgroundResource(R.drawable.sel_click_bg8);
    }

    public final void q0() {
        this.ivFold.setRotation(180.0f);
        this.ivZkSq.setRotation(180.0f);
        this.rlRootLayoutAlbumItems.getLayoutParams().height = 0;
        this.rlRootLayoutAlbumItems.requestLayout();
        this.rlRootLayoutAlbumItems.setVisibility(0);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, this.s);
        ofInt.setDuration(100L);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new d());
        ofInt.start();
    }
}
