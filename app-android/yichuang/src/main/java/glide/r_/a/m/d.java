package glide.r_.a.m;

import android.media.MediaPlayer;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.event.ControlThemeInfoEvent;
import com.luxin.yichuang.pop.PromptQrcodeTipPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.MainActivity;
import com.six.common.base.BaseActivity;
import glide.r_.a.n.g.s;
import glide.r_.a.p.n;
import glide.w_.a.m.i;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* compiled from: ControlServiceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    public static d l;
    public ControllerService a;
    public boolean c;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f371f;
    public PromptQrcodeTipPop g;
    public InterfaceC0193d h;
    public ControlThemeInfoEvent j;
    public BaseActivity k;
    public int b = -1;
    public int d = 0;
    public boolean i = true;

    /* compiled from: ControlServiceManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(d dVar) {
        }
    }

    /* compiled from: ControlServiceManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(d dVar) {
        }
    }

    /* compiled from: ControlServiceManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.o_.a.a {
        public c() {
        }

        @Override // glide.o_.a.a
        public void a(List<String> list, boolean z) {
            glide.w_.a.m.a.c("never:" + z);
            glide.w_.a.m.b.f("请先开启悬浮窗权限");
            if (z) {
                glide.o_.a.e.e(d.this.d(), list);
            }
        }

        @Override // glide.o_.a.a
        public void b(List<String> list, boolean z) {
            glide.w_.a.m.a.c("isAll:" + z);
            n.W().O0();
            boolean unused = d.this.c;
        }
    }

    /* compiled from: ControlServiceManager.java */
    /* renamed from: glide.r_.a.m.d$d, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface InterfaceC0193d {
        void a(int i);
    }

    public d() {
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    public static d e() {
        if (l == null) {
            l = new d();
        }
        return l;
    }

    @l(threadMode = ThreadMode.MAIN)
    public void bindServiceSuccess(ControllerService controllerService) {
        this.a = controllerService;
        int i = this.b;
        if (i != 1) {
            if (i == 2) {
                controllerService.z();
            }
        } else {
            controllerService.A();
            glide.w_.a.m.a.c("bindServiceSuccess:");
            if (this.i) {
                u();
            }
            this.i = true;
        }
    }

    public void c() {
        ControllerService controllerService = this.a;
        if (controllerService != null) {
            controllerService.s();
        }
    }

    public final BaseActivity d() {
        BaseActivity baseActivity = (BaseActivity) glide.w_.a.b.c.i().j();
        return baseActivity == null ? (BaseActivity) glide.w_.a.b.c.i().h(MainActivity.class) : baseActivity;
    }

    public int f() {
        return this.b;
    }

    public ControllerService g() {
        if (this.a == null) {
            this.a = MyApp.q().s();
        }
        return this.a;
    }

    public int h() {
        return this.d;
    }

    public final void i() {
    }

    public synchronized void j(@Nullable TemplateEntity templateEntity, List<BgBean> list, int i, BgBean bgBean) {
        if (this.d != 3) {
            return;
        }
        this.j = new ControlThemeInfoEvent();
        if (bgBean != null) {
            if (bgBean.getLayerWidth() != 0.0f && bgBean.getLayerWidth2() == 0.0f) {
                this.j.setBgSaveLocationType(1);
            } else if (bgBean.getLayerWidth() == 0.0f && bgBean.getLayerWidth2() != 0.0f) {
                this.j.setBgSaveLocationType(4);
            } else if (bgBean.getLayerWidth() == 0.0f || bgBean.getLayerWidth2() == 0.0f) {
                this.j.setBgSaveLocationType(2);
            } else {
                this.j.setBgSaveLocationType(3);
            }
        }
        if (templateEntity == null) {
            String a2 = glide.w_.a.m.f.a(this.j);
            glide.w_.a.m.a.c("json:" + a2);
            k(8 + a2);
            return;
        }
        if (templateEntity != null) {
            this.j.setThemeLoop(templateEntity.getTemplateCarouselSwitch());
        }
        if (templateEntity.getId() == null) {
            return;
        }
        if (!TextUtils.equals(templateEntity.getTemplateName(), this.j.getCurrentThemeName())) {
            this.j.setCurrentThemeName(templateEntity.getTemplateName());
            TemplateEntity s = s.i().s(templateEntity.getId().longValue(), false);
            if (s != null) {
                this.j.setPrevThemeName(s.getTemplateName());
                List list2 = (List) glide.w_.a.m.f.c().fromJson(s.getBgBeanJson(), new a(this).getType());
                if (list2 != null) {
                    this.j.setPrevThemeBgNum(list2.size());
                }
            }
            TemplateEntity s2 = s.i().s(templateEntity.getId().longValue(), true);
            if (s2 != null) {
                this.j.setNextThemeName(s2.getTemplateName());
                List list3 = (List) glide.w_.a.m.f.c().fromJson(s2.getBgBeanJson(), new b(this).getType());
                if (list3 != null) {
                    this.j.setNextThemeBgNum(list3.size());
                }
            }
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (list.size() <= i2) {
                    return;
                }
                if (TextUtils.isEmpty(list.get(i2).getBgName())) {
                    list.get(i2).setBgName("背景" + (i2 + 1));
                }
                arrayList.add(list.get(i2).getBgName());
                hashMap.put(list.get(i2).getBgName(), Integer.valueOf(list.get(i2).getProductBeanList().size()));
            }
            this.j.setBgNames(arrayList);
            this.j.setTemplateMap(hashMap);
        }
        if (list.size() <= i) {
            return;
        }
        this.j.setCurrentBgName(list.get(i).getBgName());
        if (list.get(i).getBgType() == 2) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(new File(list.get(i).getBgPath()).getPath());
                mediaPlayer.prepare();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.j.setVideoTime(mediaPlayer.getDuration());
        } else {
            this.j.setVideoTime(0L);
        }
        String a3 = glide.w_.a.m.f.a(this.j);
        glide.w_.a.m.a.c("json:" + a3);
        k(8 + a3);
    }

    public synchronized void k(String str) {
        ControllerService controllerService = this.a;
        if (controllerService != null) {
            controllerService.D(str);
        }
    }

    public synchronized void l(int i) {
        ControllerService controllerService = this.a;
        if (controllerService != null) {
            controllerService.E(i);
        }
    }

    public void m(BaseActivity baseActivity) {
        this.k = baseActivity;
    }

    public void n(InterfaceC0193d interfaceC0193d) {
        this.h = interfaceC0193d;
    }

    public void o(boolean z) {
        this.c = z;
    }

    public void p(int i) {
        this.b = i;
        if (i == 2) {
            i();
        }
    }

    public void q(ControllerService controllerService) {
        this.a = controllerService;
    }

    public void r(boolean z) {
        this.i = z;
    }

    public void s(int i, int i2) {
        this.e = i;
        this.f371f = i2;
    }

    @l(threadMode = ThreadMode.MAIN)
    public void soketConnectState(glide.r_.a.d.l lVar) {
        this.d = lVar.a();
        int a2 = lVar.a();
        if (a2 == 0) {
            InterfaceC0193d interfaceC0193d = this.h;
            if (interfaceC0193d != null) {
                interfaceC0193d.a(0);
            }
            int i = this.b;
            if (i != 1 && i == 2) {
                n.W();
                ControllerService controllerService = this.a;
                if (controllerService == null || controllerService.u() == null) {
                    return;
                }
                this.a.u().m();
                return;
            }
            return;
        }
        if (a2 == 1) {
            InterfaceC0193d interfaceC0193d2 = this.h;
            if (interfaceC0193d2 != null) {
                interfaceC0193d2.a(1);
                return;
            }
            return;
        }
        if (a2 == 2) {
            InterfaceC0193d interfaceC0193d3 = this.h;
            if (interfaceC0193d3 != null) {
                interfaceC0193d3.a(2);
                return;
            }
            return;
        }
        if (a2 != 3) {
            return;
        }
        InterfaceC0193d interfaceC0193d4 = this.h;
        if (interfaceC0193d4 != null) {
            interfaceC0193d4.a(3);
        }
        int i2 = this.b;
        if (i2 != 1) {
            if (i2 == 2) {
                t();
            }
        } else {
            PromptQrcodeTipPop promptQrcodeTipPop = this.g;
            if (promptQrcodeTipPop != null) {
                promptQrcodeTipPop.f();
                this.g = null;
            }
        }
    }

    public final void t() {
        glide.o_.a.e g = glide.o_.a.e.g(this.k);
        g.c("android.permission.SYSTEM_ALERT_WINDOW");
        g.d(new c());
    }

    public void u() {
        glide.w_.a.m.a.c("taibenType:" + this.e);
        glide.w_.a.m.a.c("taibenId:" + this.f371f);
        if (this.f371f == 1) {
            this.f371f = i.d("taiben_recently_edit_id", 1);
        }
        if (this.c) {
            this.g = new PromptQrcodeTipPop(d(), 2, this.e, this.f371f);
        } else {
            this.g = new PromptQrcodeTipPop(d(), 1, this.e, this.f371f);
        }
        this.g.a0();
    }
}
