package glide.r_.a.p;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import o.d0;
import o.h0;
import t.a.a.c;

/* compiled from: MyUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class z {
    public static boolean a;
    public static Vector<String> b = new Vector<>();

    /* compiled from: MyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a extends glide.g_.a.n.h.h<Bitmap> {
        public final /* synthetic */ String d;
        public final /* synthetic */ Context e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f395f;
        public final /* synthetic */ String g;
        public final /* synthetic */ g h;

        /* compiled from: MyUtils.java */
        /* renamed from: glide.r_.a.p.z$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0205a implements t.a.a.d {
            public final /* synthetic */ String a;

            /* compiled from: MyUtils.java */
            /* renamed from: glide.r_.a.p.z$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0206a extends BaseObserver<BaseObjectResponse<String>> {
                public C0206a(boolean z) {
                    super(z);
                }

                @Override // com.six.common.net.base.BaseObserver
                public void a(int i, String str) {
                    glide.w_.a.m.a.b("aaat", "uploadImages_上传失败：" + str);
                    g gVar = a.this.h;
                    if (gVar != null) {
                        gVar.a(str);
                    }
                    z.b.remove(a.this.g);
                }

                @Override // com.six.common.net.base.BaseObserver
                public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                    String data = baseObjectResponse.getData();
                    glide.w_.a.m.a.b("aaat", "uploadImages_上传成功_url：" + data);
                    if (baseObjectResponse.getData() == null) {
                        return;
                    }
                    g gVar = a.this.h;
                    if (gVar != null) {
                        gVar.onSuccess(data);
                    }
                    z.b.remove(a.this.g);
                }

                @Override // com.six.common.net.base.BaseObserver
                public void e(String str) {
                    g gVar = a.this.h;
                    if (gVar != null) {
                        gVar.a(str);
                    }
                    z.b.remove(a.this.g);
                }
            }

            /* compiled from: MyUtils.java */
            /* renamed from: glide.r_.a.p.z$a$a$b */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class b extends glide.g_.a.n.h.h<Bitmap> {

                /* compiled from: MyUtils.java */
                /* renamed from: glide.r_.a.p.z$a$a$b$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0207a extends BaseObserver<BaseObjectResponse<String>> {
                    public C0207a(boolean z) {
                        super(z);
                    }

                    @Override // com.six.common.net.base.BaseObserver
                    public void a(int i, String str) {
                        glide.w_.a.m.a.c("onError：" + str);
                        g gVar = a.this.h;
                        if (gVar != null) {
                            gVar.a(str);
                        }
                        z.b.remove(a.this.g);
                    }

                    @Override // com.six.common.net.base.BaseObserver
                    public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                        String data = baseObjectResponse.getData();
                        if (baseObjectResponse.getData() == null) {
                            return;
                        }
                        g gVar = a.this.h;
                        if (gVar != null) {
                            gVar.onSuccess(data);
                        }
                        z.b.remove(a.this.g);
                    }

                    @Override // com.six.common.net.base.BaseObserver
                    public void e(String str) {
                        g gVar = a.this.h;
                        if (gVar != null) {
                            gVar.a(str);
                        }
                        z.b.remove(a.this.g);
                    }
                }

                public b() {
                }

                /* renamed from: h, reason: merged with bridge method [inline-methods] */
                public void b(@NonNull Bitmap bitmap, @Nullable glide.g_.a.n.i.b<? super Bitmap> bVar) {
                    File file = new File(a.this.f395f);
                    glide.w_.a.m.e.C(bitmap, file);
                    d0.b c = d0.b.c("file", file.getName(), h0.c(o.c0.d("multipart/form-data"), file));
                    glide.w_.a.m.a.b("aaat", "uploadImages_鲁班压缩失败，上传文件 picUrl：" + a.this.g);
                    glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).M0(c, glide.w_.a.b.b.i(), z.g(a.this.g)), new C0207a(false));
                }
            }

            /* compiled from: MyUtils.java */
            /* renamed from: glide.r_.a.p.z$a$a$c */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class c implements glide.g_.a.n.d<Bitmap> {
                public c() {
                }

                public boolean a(@Nullable GlideException glideException, Object obj, glide.g_.a.n.h.j<Bitmap> jVar, boolean z) {
                    g gVar = a.this.h;
                    if (gVar != null) {
                        gVar.a(glideException.getMessage());
                    }
                    z.b.remove(a.this.g);
                    return false;
                }

                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public boolean b(Bitmap bitmap, Object obj, glide.g_.a.n.h.j<Bitmap> jVar, DataSource dataSource, boolean z) {
                    return false;
                }
            }

            public C0205a(String str) {
                this.a = str;
            }

            public void a(File file) {
                glide.w_.a.m.e.C(BitmapFactory.decodeFile(file.getAbsolutePath()), file);
                d0.b c2 = d0.b.c("file", file.getName(), h0.c(o.c0.d("multipart/form-data"), file));
                glide.w_.a.m.a.b("aaat", "uploadImages_鲁班压缩成功，上传文件 picUrl：" + a.this.g);
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).M0(c2, glide.w_.a.b.b.i(), z.g(a.this.g)), new C0206a(false));
            }

            public void onError(Throwable th) {
                glide.w_.a.m.a.f("aaat", "压缩失败onerror");
                glide.g_.a.e i = glide.g_.a.b.u(a.this.e).i();
                i.G0(this.a);
                i.C0(new c());
                i.x0(new b());
            }

            public void onStart() {
            }
        }

        public a(String str, Context context, String str2, String str3, g gVar) {
            this.d = str;
            this.e = context;
            this.f395f = str2;
            this.g = str3;
            this.h = gVar;
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Bitmap bitmap, @Nullable glide.g_.a.n.i.b<? super Bitmap> bVar) {
            String str = this.d + "/" + System.currentTimeMillis() + ".jpg";
            glide.w_.a.m.c.M(bitmap, str);
            c.b i = t.a.a.c.i(this.e);
            i.h(str);
            i.j(this.f395f);
            i.i(new C0205a(str));
            i.g();
        }
    }

    /* compiled from: MyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b implements glide.g_.a.n.d<Bitmap> {
        public final /* synthetic */ String a;
        public final /* synthetic */ g b;
        public final /* synthetic */ String c;

        public b(String str, g gVar, String str2) {
            this.a = str;
            this.b = gVar;
            this.c = str2;
        }

        public boolean a(@Nullable GlideException glideException, Object obj, glide.g_.a.n.h.j<Bitmap> jVar, boolean z) {
            glide.w_.a.m.a.b("aaat", "uploadImages_glide加载失败_：" + this.a);
            g gVar = this.b;
            if (gVar != null) {
                gVar.a(glideException.getMessage());
            }
            z.b.remove(this.c);
            return false;
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean b(Bitmap bitmap, Object obj, glide.g_.a.n.h.j<Bitmap> jVar, DataSource dataSource, boolean z) {
            return false;
        }
    }

    /* compiled from: MyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class c extends TypeToken<List<BgBean>> {
    }

    /* compiled from: MyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class d extends TypeToken<List<BgBean>> {
    }

    /* compiled from: MyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class e implements g {
        public final /* synthetic */ int[] a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ HashMap c;
        public final /* synthetic */ TemplateEntity d;
        public final /* synthetic */ List e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ f f396f;

        public e(int[] iArr, Object obj, HashMap hashMap, TemplateEntity templateEntity, List list, f fVar) {
            this.a = iArr;
            this.b = obj;
            this.c = hashMap;
            this.d = templateEntity;
            this.e = list;
            this.f396f = fVar;
        }

        @Override // glide.r_.a.p.z.g
        public void a(String str) {
            this.a[0] = r4[0] - 1;
            this.c.put(this.b, "");
            if (this.a[0] <= 0) {
                this.d.setBgBeanJson(glide.w_.a.m.f.a(this.e));
                this.f396f.a(this.c);
            }
        }

        @Override // glide.r_.a.p.z.g
        public void onSuccess(String str) {
            this.a[0] = r0[0] - 1;
            Object obj = this.b;
            if (obj instanceof BgBean) {
                ((BgBean) obj).setBgThumbnailUrl(str);
            } else if (obj instanceof BgBean.RelevancePendantBean) {
                ((BgBean.RelevancePendantBean) obj).setThumbnailUrl(str);
            } else if (obj instanceof PendantCustomEntity) {
                ((PendantCustomEntity) obj).setThumbnailUrl(str);
                glide.r_.a.n.g.n.c().l((PendantCustomEntity) this.b);
            } else if (obj instanceof TemplateEntity) {
                ((TemplateEntity) obj).setTemplateThumbnailUrl(str);
            } else if (obj instanceof BgBean.ProductBean) {
                ((BgBean.ProductBean) obj).setForegroundThumbnailUrl(str);
            }
            this.c.put(this.b, str);
            if (this.a[0] <= 0) {
                this.d.setBgBeanJson(glide.w_.a.m.f.a(this.e));
                this.f396f.a(this.c);
            }
        }
    }

    /* compiled from: MyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
        void a(HashMap<Object, String> hashMap);
    }

    /* compiled from: MyUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface g {
        void a(String str);

        void onSuccess(String str);
    }

    public static synchronized void b(Context context, String str, g gVar) {
        synchronized (z.class) {
            if (!TextUtils.isEmpty(str) && str.toLowerCase().endsWith(".svga")) {
                if (gVar != null) {
                    gVar.a("svga无需上传缩略图");
                }
                return;
            }
            String str2 = context.getCacheDir() + "/pendant_thumbnail";
            if (!new File(str2).exists()) {
                new File(str2).mkdirs();
            }
            if (b.contains(str)) {
                if (gVar != null) {
                    gVar.a("正在上传...");
                }
                return;
            }
            b.add(str);
            glide.g_.a.e g2 = glide.g_.a.b.u(context).i().Y(360, 640).g(glide.g_.a.j.k.h.b);
            g2.G0(str);
            g2.C0(new b(str, gVar, str));
            g2.x0(new a(str2, context, str2, str, gVar));
        }
    }

    public static String c(BgBean bgBean) {
        if (bgBean == null) {
            return "此场景的设计者\n已启用原创保护\n不允许调整";
        }
        String userName = bgBean.getUserName();
        if (TextUtils.isEmpty(userName)) {
            return "此场景的设计者\n已启用原创保护\n不允许调整";
        }
        if (userName.length() > 6) {
            userName = userName.substring(0, 3) + ".." + userName.substring(userName.length() - 3);
        }
        return "此场景的设计者\n“" + userName + "”\n已启用原创保护\n不允许调整";
    }

    public static String d(BgBean bgBean) {
        if (bgBean != null) {
            String userName = bgBean.getUserName();
            if (!TextUtils.isEmpty(userName)) {
                if (userName.length() > 6) {
                    userName = userName.substring(0, 3) + ".." + userName.substring(userName.length() - 3);
                }
                return "投稿&&保护-" + userName;
            }
        }
        return "投稿&&保护";
    }

    public static String e(BgBean bgBean) {
        if (bgBean == null) {
            return "此场景的设计者已启用原创保护，不允许调整";
        }
        String userName = bgBean.getUserName();
        if (TextUtils.isEmpty(userName)) {
            return "此场景的设计者已启用原创保护，不允许调整";
        }
        if (userName.length() > 6) {
            userName = userName.substring(0, 3) + ".." + userName.substring(userName.length() - 3);
        }
        return "此场景的设计者“" + userName + "”已启用原创保护，不允许调整";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap f(android.graphics.Bitmap r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.p.z.f(android.graphics.Bitmap, int, int):android.graphics.Bitmap");
    }

    public static String g(String str) {
        return (TextUtils.isEmpty(str) || !str.contains("Android/data/com.luxin.yichuang/files/default_template")) ? (TextUtils.isEmpty(str) || !str.contains("Android/data/com.luxin.yichuang/files/live_theme")) ? (TextUtils.isEmpty(str) || !str.contains("Android/data/com.luxin.yichuang/files/material")) ? (TextUtils.isEmpty(str) || !str.contains("Android/data/com.luxin.yichuang/files/pendant")) ? "" : str : str : str : str;
    }

    public static void h(TemplateEntity templateEntity) {
        List<BgBean> list = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new c().getType());
        for (BgBean bgBean : list) {
            bgBean.setThemeId(templateEntity.getId().longValue());
            bgBean.setThemeName(templateEntity.getTemplateName());
            List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
            if (productBeanList != null && productBeanList.size() > 0) {
                Iterator<BgBean.ProductBean> it = productBeanList.iterator();
                while (it.hasNext()) {
                    it.next().setThemeId(templateEntity.getId().longValue());
                }
            }
        }
        templateEntity.setBgBeanJson(glide.w_.a.m.f.a(list));
        glide.r_.a.n.g.s.i().H(templateEntity);
    }

    public static void i(TemplateEntity templateEntity, f fVar) {
        List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new d().getType());
        HashMap<Object, String> hashMap = new HashMap<>();
        if (TextUtils.isEmpty(templateEntity.getTemplateThumbnailUrl())) {
            hashMap.put(templateEntity, ((BgBean) list.get(0)).getBgPath());
        }
        for (BgBean bgBean : list) {
            if (TextUtils.isEmpty(bgBean.getBgThumbnailUrl())) {
                hashMap.put(bgBean, bgBean.getBgPath());
            }
            List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
            if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
                for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                    if (TextUtils.isEmpty(relevancePendantBean.getThumbnailUrl())) {
                        hashMap.put(relevancePendantBean, relevancePendantBean.getPendantBgPath());
                    }
                    PendantCustomEntity i = glide.r_.a.n.g.n.c().i(relevancePendantBean.getId());
                    if (i != null && TextUtils.isEmpty(i.getThumbnailUrl())) {
                        hashMap.put(i, i.getPendantBgPath());
                    }
                }
            }
            List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
            if (productBeanList != null && productBeanList.size() > 0) {
                for (BgBean.ProductBean productBean : productBeanList) {
                    hashMap.put(productBean, productBean.getProductPath());
                }
            }
        }
        int[] iArr = {hashMap.size()};
        glide.w_.a.m.a.b("aaae", "需要上传的缩略图数量：" + hashMap.size());
        if (iArr[0] <= 0) {
            templateEntity.setBgBeanJson(glide.w_.a.m.f.a(list));
            fVar.a(hashMap);
        }
        for (Map.Entry<Object, String> entry : hashMap.entrySet()) {
            b(CommonApp.e(), entry.getValue(), new e(iArr, entry.getKey(), hashMap, templateEntity, list, fVar));
        }
    }
}
