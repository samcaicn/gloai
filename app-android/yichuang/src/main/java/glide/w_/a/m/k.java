package glide.w_.a.m;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.bean.VersionBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.pop.VersionUpdatePop;
import java.io.File;

/* compiled from: UpdateApkUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class k {
    public BaseActivity a;
    public String b;
    public int c;
    public boolean d;
    public TipPop e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f419f;

    /* compiled from: UpdateApkUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.w_.a.i.b.a {
        public a() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            k.this.g(null, false);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* compiled from: UpdateApkUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<VersionBean>> {
        public final /* synthetic */ g d;
        public final /* synthetic */ boolean e;

        public b(g gVar, boolean z) {
            this.d = gVar;
            this.e = z;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            g gVar = this.d;
            if (gVar != null) {
                gVar.a(null);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<VersionBean> baseObjectResponse) {
            VersionBean data = baseObjectResponse.getData();
            k.this.c = data.getType();
            g gVar = this.d;
            if (gVar != null) {
                gVar.a(baseObjectResponse.getData());
            } else {
                k.this.q(data, false, null);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            if (this.e) {
                glide.w_.a.m.b.f("当前已是最新版本");
            }
            g gVar = this.d;
            if (gVar != null) {
                gVar.a(null);
            }
            q.a.a.c.c().l(new glide.w_.a.d.a(true));
        }
    }

    /* compiled from: UpdateApkUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<VersionBean>> {
        public final /* synthetic */ g d;
        public final /* synthetic */ boolean e;

        public c(g gVar, boolean z) {
            this.d = gVar;
            this.e = z;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            g gVar = this.d;
            if (gVar != null) {
                gVar.a(null);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<VersionBean> baseObjectResponse) {
            VersionBean data = baseObjectResponse.getData();
            k.this.c = data.getType();
            g gVar = this.d;
            if (gVar != null) {
                gVar.a(baseObjectResponse.getData());
            } else {
                k.this.q(data, false, null);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            if (this.e) {
                glide.w_.a.m.b.f("当前已是最新版本");
            }
            g gVar = this.d;
            if (gVar != null) {
                gVar.a(null);
            }
        }
    }

    /* compiled from: UpdateApkUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements VersionUpdatePop.f {
        public d() {
        }

        @Override // com.six.common.pop.VersionUpdatePop.f
        public void a() {
            k.this.b = glide.w_.a.b.a.e;
            k kVar = k.this;
            kVar.k(kVar.b);
        }
    }

    /* compiled from: UpdateApkUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.w_.a.i.b.a {
        public final /* synthetic */ TipPop a;

        public e(TipPop tipPop) {
            this.a = tipPop;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            k.this.k(glide.w_.a.b.a.e);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            if (k.this.c == 1) {
                glide.w_.a.m.b.f("该升级为强制升级，未安装新版本不能进入应用");
            } else {
                this.a.f();
            }
        }
    }

    /* compiled from: UpdateApkUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.w_.a.i.b.a {
        public final /* synthetic */ TipPop a;

        public f(TipPop tipPop) {
            this.a = tipPop;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            k.this.p();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            if (k.this.c == 1) {
                glide.w_.a.m.b.f("该升级为强制升级，请先安装新版本");
            } else {
                this.a.f();
            }
        }
    }

    /* compiled from: UpdateApkUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface g {
        void a(VersionBean versionBean);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(BaseActivity baseActivity) {
        this.a = baseActivity;
        TipPop tipPop = new TipPop(baseActivity);
        this.e = tipPop;
        tipPop.q0("温馨提示");
        tipPop.l0("服务器请求错误，请重试~");
        tipPop.j0("退出");
        tipPop.i0("重试");
        tipPop.p0(new a());
    }

    public void g(g gVar, boolean z) {
        this.f419f = z;
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).d().f(this.a.k()), new c(gVar, z));
    }

    public int h() {
        return this.c;
    }

    public final void i() {
        TipPop tipPop = new TipPop(this.a);
        tipPop.q0("温馨提示");
        tipPop.l0("已经为您准备好了升级安装包");
        tipPop.i0("去安装");
        tipPop.j0("取消");
        tipPop.p0(new e(tipPop));
        tipPop.a0();
    }

    public void j() {
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        k(this.b);
    }

    public final void k(String str) {
        File file = new File(str);
        if (!file.exists()) {
            glide.w_.a.m.b.f("未找到安装包");
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            m(file);
            return;
        }
        if (this.a.getPackageManager().canRequestPackageInstalls()) {
            m(file);
            return;
        }
        TipPop tipPop = new TipPop(this.a);
        tipPop.q0("温馨提示");
        tipPop.l0("正常安装需要开启允许安装来自此来源的应用");
        tipPop.i0("去开启");
        tipPop.j0("取消");
        tipPop.p0(new f(tipPop));
        tipPop.a0();
    }

    public void l() {
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        m(new File(this.b));
    }

    public void m(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        if (Build.VERSION.SDK_INT >= 24) {
            Uri uriForFile = FileProvider.getUriForFile(this.a, CommonApp.e().getPackageName() + ".fileProvider", file);
            intent.addFlags(1);
            intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
        } else {
            intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
        }
        this.a.startActivity(intent);
        this.d = true;
    }

    public boolean n() {
        return this.d;
    }

    public void o(g gVar, boolean z) {
        this.f419f = z;
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).d().f(this.a.k()), new b(gVar, z));
    }

    public final void p() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.a.startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + this.a.getPackageName())), 1001);
        }
    }

    public void q(VersionBean versionBean, boolean z, glide.w_.a.e.a aVar) {
        if (glide.w_.a.m.c.B().compareTo(versionBean.getVersion()) >= 0) {
            if (this.f419f) {
                glide.w_.a.m.b.f("当前已是最新版本");
                return;
            }
            return;
        }
        glide.t_.a.f.b(glide.w_.a.m.e.h());
        if (versionBean.getVersion().equals(glide.w_.a.m.e.h())) {
            i();
            return;
        }
        VersionUpdatePop versionUpdatePop = new VersionUpdatePop(this.a);
        versionUpdatePop.p0(this.f419f);
        versionUpdatePop.r0(versionBean.getDownloadUrl());
        versionUpdatePop.o0(versionBean.getIshidden());
        versionUpdatePop.u0(versionBean.getVersion());
        if (z) {
            versionUpdatePop.q0("温馨提示");
            versionUpdatePop.t0("检测到有新版本，为了确保软件稳定性，建议您升级到最新版本再使用哦。");
            versionUpdatePop.s0(versionBean.getType());
            versionUpdatePop.m0(aVar);
            versionUpdatePop.l0();
        } else {
            versionUpdatePop.t0(versionBean.getVersionDesc());
            versionUpdatePop.s0(versionBean.getType());
        }
        versionUpdatePop.n0(new d());
        versionUpdatePop.a0();
    }
}
