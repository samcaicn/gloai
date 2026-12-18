package glide.r_.a.n;

import android.media.MediaPlayer;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import glide.r_.a.d.b0;
import glide.r_.a.n.g.n;
import glide.r_.a.n.g.s;
import glide.r_.a.p.z;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: AddDefaultTemplateUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public final List<BgBean> a = new ArrayList();
    public String b;
    public String c;
    public boolean d;
    public String e;

    /* compiled from: AddDefaultTemplateUtil.java */
    /* renamed from: glide.r_.a.n.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class C0195a extends TypeToken<List<BgBean>> {
        public C0195a(a aVar) {
        }
    }

    /* compiled from: AddDefaultTemplateUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(a aVar) {
        }
    }

    /* compiled from: AddDefaultTemplateUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<BgBean>> {
        public c(a aVar) {
        }
    }

    /* compiled from: AddDefaultTemplateUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<BgBean>> {
        public d(a aVar) {
        }
    }

    /* compiled from: AddDefaultTemplateUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Comparator<PendantCustomEntity> {
        public e(a aVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(PendantCustomEntity pendantCustomEntity, PendantCustomEntity pendantCustomEntity2) {
            int pendantOrder = pendantCustomEntity.getPendantOrder();
            int pendantOrder2 = pendantCustomEntity2.getPendantOrder();
            if (pendantOrder > pendantOrder2) {
                return 1;
            }
            return pendantOrder == pendantOrder2 ? 0 : -1;
        }
    }

    /* compiled from: AddDefaultTemplateUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class f implements Comparator<PendantCustomEntity> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(PendantCustomEntity pendantCustomEntity, PendantCustomEntity pendantCustomEntity2) {
            int pendantOrder = pendantCustomEntity.getPendantOrder();
            int pendantOrder2 = pendantCustomEntity2.getPendantOrder();
            if (pendantOrder > pendantOrder2) {
                return 1;
            }
            return pendantOrder == pendantOrder2 ? 0 : -1;
        }
    }

    public static PendantCustomEntity c(PendantCustomEntity pendantCustomEntity, boolean z) {
        return d(pendantCustomEntity, z, false);
    }

    public static PendantCustomEntity d(PendantCustomEntity pendantCustomEntity, boolean z, boolean z2) {
        PendantCustomEntity h = z2 ? n.c().h(pendantCustomEntity.getCreateTime()) : n.c().j(pendantCustomEntity.getPendantId());
        if (h != null) {
            return h;
        }
        List<PendantCustomEntity> f2 = n.c().f();
        for (PendantCustomEntity pendantCustomEntity2 : f2) {
            if (glide.w_.a.m.e.u(pendantCustomEntity.getPendantBgPath(), pendantCustomEntity2.getPendantBgPath())) {
                if (new File(pendantCustomEntity.getPendantBgPath()).length() == new File(pendantCustomEntity2.getPendantBgPath()).length()) {
                    return pendantCustomEntity2;
                }
            }
        }
        f fVar = new f();
        if (f2 == null) {
            return pendantCustomEntity;
        }
        Collections.sort(f2, fVar);
        int i = 0;
        f2.add(0, pendantCustomEntity);
        Iterator<PendantCustomEntity> it = f2.iterator();
        while (it.hasNext()) {
            i++;
            it.next().setPendantOrder(i);
        }
        n.c().e(f2);
        return pendantCustomEntity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0072  */
    /* JADX WARN: Type inference failed for: r3v72, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h(com.luxin.yichuang.template.db.entity.BgBean r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 891
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.n.a.h(com.luxin.yichuang.template.db.entity.BgBean, java.lang.String):void");
    }

    public TemplateEntity a(boolean z) {
        TemplateEntity r = s.i().r();
        if (r != null) {
            return r;
        }
        j("default_template_bg", "", 0);
        TemplateEntity templateEntity = new TemplateEntity();
        templateEntity.setTemplateOrder(1);
        templateEntity.setTemplateName(k("默认场景组"));
        templateEntity.setUserId(glide.w_.a.b.b.i());
        templateEntity.setCreateTime(System.currentTimeMillis());
        templateEntity.setTemplateIsDefault(true);
        templateEntity.setTemplateIsSel(z);
        templateEntity.setTemplateCoverPath(this.a.get(0).getBgPath());
        String a = glide.w_.a.m.f.a(this.a);
        glide.t_.a.f.b("AddDefaultTemplateUtil_json:" + a);
        templateEntity.setBgBeanJson(a);
        s.i().k(templateEntity);
        z.h(templateEntity);
        return templateEntity;
    }

    public final PendantCustomEntity b(MaterialHotListBean.HotListBean.Pendant pendant, String str, boolean z) {
        PendantCustomEntity j = n.c().j(pendant.getId());
        if (j == null) {
            for (PendantCustomEntity pendantCustomEntity : n.c().f()) {
                if (glide.w_.a.m.e.u(str, pendantCustomEntity.getPendantBgPath())) {
                    if (new File(str).length() == new File(pendantCustomEntity.getPendantBgPath()).length()) {
                        return pendantCustomEntity;
                    }
                }
            }
            j = new PendantCustomEntity();
            j.setUserId(glide.w_.a.b.b.i());
            j.setCreateTime(System.currentTimeMillis());
            j.setPendantId(pendant.getId());
            j.setPendantName(pendant.getPendantName());
            j.setPendantBgPath(str);
            int i = 0;
            if (glide.w_.a.m.e.v(str)) {
                MediaPlayer mediaPlayer = new MediaPlayer();
                try {
                    mediaPlayer.setDataSource(str);
                    mediaPlayer.prepare();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                long duration = mediaPlayer.getDuration();
                j.setIsVideo(true);
                j.setVideoTime(duration > 0 ? duration : 1L);
                j.setIsOpenVoice(true);
            } else {
                j.setVideoTime(1L);
                j.setIsVideo(false);
                j.setIsOpenVoice(false);
            }
            j.setIsAutoPlay(true);
            j.setPlayType(1);
            j.setIsCustom(false);
            if (pendant.getQpType() == 1) {
                j.setIsFullScreen(false);
            } else if (pendant.getQpType() == 2) {
                j.setIsFullScreen(true);
            }
            if (pendant.getQlType() == 1) {
                j.setIsPickGreen(true);
                if (pendant.getKlType() == 1) {
                    j.setKtColorType(1);
                }
            } else if (pendant.getQlType() == 2) {
                j.setIsPickGreen(false);
            }
            j.setThumbnailUrl(pendant.getCoverUrl());
            List<PendantCustomEntity> f2 = n.c().f();
            e eVar = new e(this);
            if (f2 != null) {
                Collections.sort(f2, eVar);
                f2.add(0, j);
                Iterator<PendantCustomEntity> it = f2.iterator();
                while (it.hasNext()) {
                    i++;
                    it.next().setPendantOrder(i);
                }
                n.c().e(f2);
            }
            if (z) {
                b0 b0Var = new b0(1);
                b0Var.c(j);
                q.a.a.c.c().l(b0Var);
            }
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x023b  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.luxin.yichuang.template.db.entity.TemplateEntity e(com.luxin.yichuang.bean.LiveThemeBean r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 1206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.n.a.e(com.luxin.yichuang.bean.LiveThemeBean, boolean):com.luxin.yichuang.template.db.entity.TemplateEntity");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02a8  */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.luxin.yichuang.template.db.entity.TemplateEntity f(com.luxin.yichuang.bean.LiveThemeBean r38, boolean r39) {
        /*
            Method dump skipped, instructions count: 1543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.n.a.f(com.luxin.yichuang.bean.LiveThemeBean, boolean):com.luxin.yichuang.template.db.entity.TemplateEntity");
    }

    public final void g(String str, List<TemplateEntity> list) {
        this.b = str;
        if (TextUtils.isEmpty(str)) {
            this.b = "默认场景组";
        }
        Iterator<TemplateEntity> it = list.iterator();
        while (it.hasNext()) {
            if (this.b.equals(it.next().getTemplateName())) {
                char[] charArray = this.b.toCharArray();
                StringBuilder sb = new StringBuilder();
                for (int length = charArray.length - 1; length >= 0; length--) {
                    char c2 = charArray[length];
                    if (!l(String.valueOf(c2))) {
                        break;
                    }
                    sb.append(c2);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    this.b += "1";
                } else {
                    String sb2 = sb.reverse().toString();
                    this.b = this.b.replace(sb2, "") + (Integer.parseInt(sb2) + 1);
                }
                g(this.b, list);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x05b7 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.luxin.yichuang.template.db.entity.TemplateEntity i(com.luxin.yichuang.template.db.entity.TemplateEntity r31, com.luxin.yichuang.bean.LiveThemeBean r32) {
        /*
            Method dump skipped, instructions count: 1501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.n.a.i(com.luxin.yichuang.template.db.entity.TemplateEntity, com.luxin.yichuang.bean.LiveThemeBean):com.luxin.yichuang.template.db.entity.TemplateEntity");
    }

    public final void j(String str, String str2, int i) {
        try {
            String[] list = CommonApp.e().getAssets().list(str);
            if (list != null && list.length > 0) {
                int i2 = 0;
                for (String str3 : list) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    String str4 = File.separator;
                    sb.append(str4);
                    sb.append(str3);
                    j(sb.toString(), str4 + "bg_" + i2 + str3, i2);
                }
                return;
            }
            File file = new File(CommonApp.e().getExternalFilesDir("default_template").getAbsoluteFile() + str2);
            InputStream open = CommonApp.e().getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[4096];
            while (true) {
                int read = open.read(bArr);
                if (read == -1) {
                    fileOutputStream.flush();
                    open.close();
                    fileOutputStream.close();
                    BgBean bgBean = new BgBean();
                    bgBean.setBgOrder(i);
                    bgBean.setBgName("背景" + i);
                    bgBean.setUpdGjAutoShow(2);
                    bgBean.setBgPath(file.getAbsolutePath());
                    bgBean.setCreteTime(System.currentTimeMillis());
                    bgBean.setPromptContent(glide.w_.a.b.a.u);
                    glide.w_.a.m.a.b("aaat", "aaac");
                    this.a.add(bgBean);
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final String k(String str) {
        this.c = str;
        g(str, s.i().m());
        return this.b;
    }

    public boolean l(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public String m() {
        return TextUtils.equals(this.c, this.b) ? "" : this.b;
    }

    public void n(boolean z) {
        this.d = z;
    }

    public void o(String str) {
        this.e = str;
    }
}
