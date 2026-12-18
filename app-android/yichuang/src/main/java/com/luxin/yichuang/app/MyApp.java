package com.luxin.yichuang.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.multidex.MultiDex;
import com.bytedance.android.dy.sdk.DouYinSDK;
import com.bytedance.android.dy.sdk.api.InitializeListener;
import com.bytedance.android.dy.sdk.api.SdkInitConfig;
import com.bytedance.android.dy.sdk.api.auth.IAuthInjection;
import com.bytedance.android.dy.sdk.api.privacy.DYPrivacyConfig;
import com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils;
import com.faceunity.FURenderer;
import com.faceunity.utils.FileUtils;
import com.kwai.auth.KwaiAuthAPI;
import com.lansosdk.box.LanSoEditor;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.ui.act.MainActivity;
import com.mob.MobSDK;
import com.mob.OperationCallback;
import com.six.common.app.CommonApp;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.rtmp.TXLiveBase;
import com.tencent.rtmp.TXLivePushConfig;
import glide.k_.a.f;
import glide.w_.a.m.i;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyApp extends CommonApp {
    public static MyApp h;
    public ControllerService e;

    /* renamed from: f, reason: collision with root package name */
    public ServiceConnection f26f;
    public f g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FileUtils.copyAssetsChangeFaceTemplate(MyApp.this.getApplicationContext());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MyApp.this.e = ((ControllerService.g) iBinder).a();
            glide.w_.a.m.a.c("bindControllerService");
            glide.r_.a.m.d.e().q(MyApp.this.e);
            q.a.a.c.c().l(MyApp.this.e);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MyApp.this.e = ((ControllerService.g) iBinder).a();
            glide.w_.a.m.a.c("bindControllerService");
            glide.r_.a.m.d.e().q(MyApp.this.e);
            MyApp.this.e.A();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<List<PtVipBean>>> {
        public d(MyApp myApp) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PtVipBean>> baseObjectResponse) {
            try {
                String str2 = "";
                String str3 = "";
                for (PtVipBean ptVipBean : baseObjectResponse.getData()) {
                    if (TextUtils.equals("License1502URL", ptVipBean.getKey123())) {
                        str2 = ptVipBean.getValue123();
                    }
                    if (TextUtils.equals("License1502Key", ptVipBean.getKey123())) {
                        str3 = ptVipBean.getValue123();
                    }
                }
                glide.w_.a.m.a.b("aaau", "licenceURL:" + str2);
                glide.w_.a.m.a.b("aaau", "licenceKey:" + str3);
                TXLiveBase.getInstance().setLicence(MyApp.h, str2, str3);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements InitializeListener {
        public e(MyApp myApp) {
        }

        public void onInitializeFail(int i) {
            glide.w_.a.m.a.b("aaax", "onInitializeFail: " + i);
        }

        public void onInitializeSuccess() {
            glide.w_.a.m.a.b("aaax", "onInitializeSuccess: ");
        }
    }

    public static MyApp q() {
        return h;
    }

    public static f r() {
        MyApp myApp = (MyApp) CommonApp.e();
        f fVar = myApp.g;
        if (fVar != null) {
            return fVar;
        }
        f v = myApp.v();
        myApp.g = v;
        return v;
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.install(this);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        Configuration configuration = new Configuration();
        configuration.setToDefaults();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return resources;
    }

    @Override // com.six.common.app.CommonApp
    public void h(Activity activity) {
        super.h(activity);
        if (activity instanceof MainActivity) {
            q.a.a.c.c().l(new glide.r_.a.d.a());
        }
    }

    @Override // com.six.common.app.CommonApp
    public void i() {
        super.i();
        if (t()) {
            i.a("is_show_skip_dy");
        }
    }

    @Override // com.six.common.app.CommonApp
    public void j() {
        super.j();
        glide.r_.a.q.t.a.a().b();
    }

    public void n() {
        this.f26f = new b();
        bindService(new Intent(getApplicationContext(), (Class<?>) ControllerService.class), this.f26f, 1);
    }

    public void o() {
        this.f26f = new c();
        bindService(new Intent(getApplicationContext(), (Class<?>) ControllerService.class), this.f26f, 1);
    }

    @Override // com.six.common.app.CommonApp, android.app.Application
    public void onCreate() {
        super.onCreate();
        h = this;
        u(false);
    }

    public final void p() {
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("License1502");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q(ptVipBean), new d(this));
    }

    public ControllerService s() {
        glide.w_.a.m.a.c("service:" + this.e);
        return this.e;
    }

    public final boolean t() {
        if (Build.VERSION.SDK_INT >= 23) {
            return Settings.canDrawOverlays(q());
        }
        return true;
    }

    // 移植裁剪：仅保留开播链路真正需要的最小初始化（LanSong 编辑 SDK + 相芯美颜），
    // 其余第三方（Mob/快手/字节抖音直播/腾讯直播配置/Zeus/Bugly 等）因依赖缺失或隐私合规原因移除。
    public void u(boolean z) {
        if (glide.w_.a.b.b.l() && !TextUtils.isEmpty(this.b) && this.b.equals(getPackageName())) {
            if (Build.VERSION.SDK_INT >= 23) {
                LanSoEditor.initSDK(getApplicationContext(), "luxin_LanSongSDK_androidv2.key");
            }
            FURenderer.initFURenderer(this);
        }
    }

    public final f v() {
        return new f(this);
    }

    // 抖音直播 SDK 初始化已随移植裁剪禁用（缺依赖且非本 App 场景）。
    public final void w() {
    }

    public void x() {
        ServiceConnection serviceConnection;
        if (this.e == null || (serviceConnection = this.f26f) == null) {
            return;
        }
        unbindService(serviceConnection);
        this.e = null;
        this.f26f = null;
    }
}
