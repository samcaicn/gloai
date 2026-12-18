package com.luxin.yichuang.ui.fragment;

import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AddBgDownloadAdapter;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.DownloadForegroundEntity;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import com.six.common.base.BaseFragment;
import com.six.common.photos.PhotoBean;
import com.six.common.view.NoDataView;
import glide.r_.a.n.g.e;
import glide.r_.a.n.g.f;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddBgDownloadFragment extends BaseFragment {
    public int g;
    public final List<PhotoBean> h = new ArrayList();
    public final List<PhotoBean> i = new ArrayList();
    public final List<PhotoBean> j = new ArrayList();
    public final List<PhotoBean> k = new ArrayList();
    public AddBgDownloadAdapter l;
    public boolean m;

    @BindView(R.id.recycler_view)
    public RecyclerView rvPhotos;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0082, code lost:
        
            r1 = false;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(@androidx.annotation.NonNull com.chad.library.adapter.base.BaseQuickAdapter r5, @androidx.annotation.NonNull android.view.View r6, int r7) {
            /*
                Method dump skipped, instructions count: 274
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.fragment.AddBgDownloadFragment.a.a(com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AddBgDownloadFragment.this.j.clear();
                AddBgDownloadFragment.this.j.addAll(AddBgDownloadFragment.this.i);
                AddBgDownloadFragment.this.j.addAll(AddBgDownloadFragment.this.h);
                AddBgDownloadFragment.this.j.addAll(AddBgDownloadFragment.this.k);
                AddBgDownloadFragment.this.l.setList(AddBgDownloadFragment.this.j);
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaMetadataRetriever mediaMetadataRetriever;
            int i;
            String bgPath;
            AddBgDownloadFragment.this.m = false;
            if (AddBgDownloadFragment.this.g == 1) {
                List<DownloadedSceneEntity> e = glide.b().e();
                glide.w_.a.m.a.f("testhehe", "downloadedSceneEntities.size()=" + e.size());
                HashMap hashMap = new HashMap();
                for (DownloadedSceneEntity downloadedSceneEntity : e) {
                    hashMap.put(Integer.valueOf(downloadedSceneEntity.getId()), downloadedSceneEntity);
                }
                glide.w_.a.m.a.b("testhehe", "map.size()=" + hashMap.size());
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    DownloadedSceneEntity downloadedSceneEntity2 = (DownloadedSceneEntity) hashMap.get((Integer) it.next());
                    glide.t_.a.f.f("testhehe").d("entity=" + glide.w_.a.m.f.a(downloadedSceneEntity2), new Object[0]);
                    String[] split = downloadedSceneEntity2.getVideoUrl().split("\\.");
                    if (TextUtils.isEmpty(downloadedSceneEntity2.getBgBeanJson())) {
                        String str = downloadedSceneEntity2.getName() + "." + split[split.length - 1];
                        StringBuilder sb = new StringBuilder();
                        sb.append(glide.w_.a.b.a.f415f);
                        String str2 = File.separator;
                        sb.append(str2);
                        sb.append("template_material");
                        sb.append(str2);
                        sb.append(str);
                        bgPath = sb.toString();
                    } else {
                        bgPath = ((BgBean) glide.w_.a.m.f.b(downloadedSceneEntity2.getBgBeanJson(), BgBean.class)).getBgPath();
                    }
                    File file = new File(bgPath);
                    if (file.exists()) {
                        AddBgDownloadFragment.this.F(file, downloadedSceneEntity2);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(glide.w_.a.b.a.h);
            if (AddBgDownloadFragment.this.g == 2) {
                arrayList.add(glide.w_.a.b.a.f415f);
                List<DownloadForegroundEntity> d = e.b().d();
                if (d != null && d.size() > 0) {
                    for (DownloadForegroundEntity downloadForegroundEntity : d) {
                        String productPath = downloadForegroundEntity.getProductPath();
                        File file2 = new File(productPath);
                        if (file2.exists() && file2.length() > 0) {
                            if (glide.w_.a.m.e.v(productPath)) {
                                MediaMetadataRetriever mediaMetadataRetriever2 = null;
                                try {
                                    try {
                                        mediaMetadataRetriever = new MediaMetadataRetriever();
                                    } catch (Exception e2) {
                                        e = e2;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                }
                                try {
                                    mediaMetadataRetriever.setDataSource(file2.getAbsolutePath());
                                    mediaMetadataRetriever.extractMetadata(24);
                                    int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                                    int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                                    long parseLong = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                                    glide.w_.a.m.a.b("aaa", "fileName:" + file2.getName());
                                    glide.w_.a.m.a.b("aaa", "width:" + parseInt);
                                    glide.w_.a.m.a.b("aaa", "height:" + parseInt2);
                                    glide.w_.a.m.a.b("aaa", "duration:" + parseLong);
                                    PhotoBean photoBean = new PhotoBean(downloadForegroundEntity.getName(), file2.getAbsolutePath(), file2.lastModified(), parseInt, parseInt2, file2.length(), parseLong, "video");
                                    photoBean.n = downloadForegroundEntity.getForegroundJson();
                                    AddBgDownloadFragment.this.k.add(photoBean);
                                    mediaMetadataRetriever.release();
                                } catch (Exception e3) {
                                    e = e3;
                                    mediaMetadataRetriever2 = mediaMetadataRetriever;
                                    e.printStackTrace();
                                    if (mediaMetadataRetriever2 != null) {
                                        mediaMetadataRetriever2.release();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    mediaMetadataRetriever2 = mediaMetadataRetriever;
                                    if (mediaMetadataRetriever2 != null) {
                                        mediaMetadataRetriever2.release();
                                    }
                                    throw th;
                                }
                            } else {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(file2.getAbsolutePath(), options);
                                int i2 = options.outWidth;
                                int i3 = options.outHeight;
                                try {
                                    i = new ExifInterface(file2.getAbsolutePath()).getAttributeInt("Orientation", 1);
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    i = 1;
                                }
                                if (i == 6 || i == 8) {
                                    i2 = options.outHeight;
                                    i3 = options.outWidth;
                                }
                                PhotoBean photoBean2 = new PhotoBean(downloadForegroundEntity.getName(), file2.getAbsolutePath(), file2.lastModified(), i2, i3, file2.length(), 0L, "image");
                                photoBean2.n = downloadForegroundEntity.getForegroundJson();
                                AddBgDownloadFragment.this.k.add(photoBean2);
                            }
                        }
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                AddBgDownloadFragment.this.E(new File((String) it2.next()));
            }
            AddBgDownloadFragment.this.f();
            AddBgDownloadFragment.this.m = true;
            AddBgDownloadFragment.this.c().post(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements FileFilter {
        public c(AddBgDownloadFragment addBgDownloadFragment) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.isHidden();
        }
    }

    public static AddBgDownloadFragment C(int i) {
        AddBgDownloadFragment addBgDownloadFragment = new AddBgDownloadFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i);
        addBgDownloadFragment.setArguments(bundle);
        return addBgDownloadFragment;
    }

    public Pair<Integer, Integer> A(File file, DownloadedSceneEntity downloadedSceneEntity) {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2;
        int i;
        try {
            mediaMetadataRetriever2 = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever2.setDataSource(file.getAbsolutePath());
                mediaMetadataRetriever2.extractMetadata(24);
                int parseInt = Integer.parseInt(mediaMetadataRetriever2.extractMetadata(18));
                int parseInt2 = Integer.parseInt(mediaMetadataRetriever2.extractMetadata(19));
                long parseLong = Long.parseLong(mediaMetadataRetriever2.extractMetadata(9));
                glide.w_.a.m.a.b("aaa", "fileName:" + file.getName());
                glide.w_.a.m.a.b("aaa", "width:" + parseInt);
                glide.w_.a.m.a.b("aaa", "height:" + parseInt2);
                glide.w_.a.m.a.b("aaa", "duration:" + parseLong);
                float f2 = ((float) parseInt2) * 1.0f;
                if (this.g != 1) {
                    i = parseInt2;
                    if (parseInt / f2 > 1.0f && !file.getName().startsWith("背景") && !file.getName().startsWith("挂件") && !file.getName().startsWith("前景")) {
                        PhotoBean photoBean = new PhotoBean(file.getName(), file.getAbsolutePath(), file.lastModified(), parseInt, i, file.length(), parseLong, "video");
                        if (downloadedSceneEntity == null) {
                            this.h.add(photoBean);
                        } else {
                            photoBean.l = downloadedSceneEntity.getForePic();
                            this.i.add(photoBean);
                        }
                    }
                } else if (downloadedSceneEntity == null || TextUtils.isEmpty(downloadedSceneEntity.getBgBeanJson())) {
                    i = parseInt2;
                    if (parseInt / f2 < 1.0f && !file.getName().startsWith("背景") && !file.getName().startsWith("前景") && !file.getName().startsWith("挂件")) {
                        PhotoBean photoBean2 = new PhotoBean(file.getName(), file.getAbsolutePath(), file.lastModified(), parseInt, i, file.length(), parseLong, "video");
                        if (downloadedSceneEntity == null) {
                            this.h.add(photoBean2);
                        } else {
                            photoBean2.l = downloadedSceneEntity.getForePic();
                            photoBean2.o = downloadedSceneEntity.getVip();
                            this.i.add(photoBean2);
                        }
                    }
                } else {
                    i = parseInt2;
                    PhotoBean photoBean3 = new PhotoBean(((BgBean) glide.w_.a.m.f.b(downloadedSceneEntity.getBgBeanJson(), BgBean.class)).getBgName(), file.getAbsolutePath(), file.lastModified(), parseInt, parseInt2, file.length(), parseLong, "video");
                    photoBean3.m = downloadedSceneEntity.getBgBeanJson();
                    photoBean3.o = downloadedSceneEntity.getVip();
                    this.i.add(photoBean3);
                }
                Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(parseInt), Integer.valueOf(i));
                mediaMetadataRetriever2.release();
                return pair;
            } catch (Exception unused) {
                if (mediaMetadataRetriever2 == null) {
                    return null;
                }
                mediaMetadataRetriever2.release();
                return null;
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever = mediaMetadataRetriever2;
                if (mediaMetadataRetriever != null) {
                    mediaMetadataRetriever.release();
                }
                throw th;
            }
        } catch (Exception unused2) {
            mediaMetadataRetriever2 = null;
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever = null;
        }
    }

    public boolean B(String str) {
        Iterator<PhotoBean> it = this.h.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, it.next().b)) {
                return true;
            }
        }
        return false;
    }

    public void D() {
        AddBgDownloadAdapter addBgDownloadAdapter = this.l;
        if (addBgDownloadAdapter != null) {
            addBgDownloadAdapter.notifyDataSetChanged();
        }
    }

    public final void E(File file) {
        File[] listFiles;
        c cVar = new c(this);
        if (!file.exists() || (listFiles = file.listFiles(cVar)) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                E(file2);
            } else if (file2.isFile() && !B(file2.getAbsolutePath())) {
                F(file2, null);
            }
        }
    }

    public final void F(File file, DownloadedSceneEntity downloadedSceneEntity) {
        if (file.length() > 0) {
            if (glide.w_.a.m.e.v(file.getAbsolutePath())) {
                A(file, downloadedSceneEntity);
            } else {
                if (file.getAbsolutePath().contains(".temp")) {
                    return;
                }
                Pair<Integer, Integer> z = z(file, downloadedSceneEntity);
                ((Integer) z.first).intValue();
                ((Integer) z.second).intValue();
            }
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_add_bg_download;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        n("正在加载数据..");
        j();
        new Thread(new b()).start();
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.rvPhotos.getItemAnimator().setSupportsChangeAnimations(false);
        this.rvPhotos.setLayoutManager(new GridLayoutManager(e(), 3));
        AddBgDownloadAdapter addBgDownloadAdapter = new AddBgDownloadAdapter(new ArrayList(), e());
        this.l = addBgDownloadAdapter;
        addBgDownloadAdapter.b(true);
        this.l.addChildClickViewIds(new int[]{2131362642, R.id.iv_preview});
        this.l.setOnItemChildClickListener(new a());
        NoDataView noDataView = new NoDataView(e());
        noDataView.setMarginTop(100);
        this.l.setEmptyView(noDataView);
        this.rvPhotos.setAdapter(this.l);
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("showType");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.m) {
            return;
        }
        n("正在加载数据..");
    }

    public final Pair<Integer, Integer> z(File file, DownloadedSceneEntity downloadedSceneEntity) {
        int i;
        glide.w_.a.m.a.f("testhehe", "getImageWidthHeight中sceneFileList.size()=" + this.i.size());
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        try {
            i = new ExifInterface(file.getAbsolutePath()).getAttributeInt("Orientation", 1);
        } catch (IOException e) {
            e.printStackTrace();
            i = 1;
        }
        if (i == 6 || i == 8) {
            i2 = options.outHeight;
            i3 = options.outWidth;
        }
        float f2 = i3 * 1.0f;
        if (this.g == 1) {
            if (downloadedSceneEntity != null && !TextUtils.isEmpty(downloadedSceneEntity.getBgBeanJson())) {
                PhotoBean photoBean = new PhotoBean(((BgBean) glide.w_.a.m.f.b(downloadedSceneEntity.getBgBeanJson(), BgBean.class)).getBgName(), file.getAbsolutePath(), file.lastModified(), i2, i3, file.length(), 0L, "image");
                photoBean.m = downloadedSceneEntity.getBgBeanJson();
                photoBean.o = downloadedSceneEntity.getVip();
                this.i.add(photoBean);
            } else if (!file.getName().startsWith("背景") && !file.getName().startsWith("前景") && !file.getName().startsWith("挂件") && i2 / f2 < 1.0f) {
                PhotoBean photoBean2 = new PhotoBean(file.getName(), file.getAbsolutePath(), file.lastModified(), i2, i3, file.length(), 0L, "image");
                if (downloadedSceneEntity == null) {
                    this.h.add(photoBean2);
                } else {
                    photoBean2.l = downloadedSceneEntity.getForePic();
                    photoBean2.o = downloadedSceneEntity.getVip();
                    this.i.add(photoBean2);
                }
            }
        } else if (i2 / f2 > 1.0f && !file.getName().startsWith("背景") && !file.getName().startsWith("挂件") && !file.getName().startsWith("前景")) {
            PhotoBean photoBean3 = new PhotoBean(file.getName(), file.getAbsolutePath(), file.lastModified(), i2, i3, file.length(), 0L, "image");
            if (downloadedSceneEntity == null) {
                this.h.add(photoBean3);
            } else {
                photoBean3.l = downloadedSceneEntity.getForePic();
                this.i.add(photoBean3);
            }
        }
        glide.w_.a.m.a.f("testhehe", "getImageWidthHeight执行完sceneFileList.size()=" + this.i.size());
        return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
