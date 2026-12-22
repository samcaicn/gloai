package f.r_.a.h;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.luxin.yichuang.bean.PtVipBean;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseActivity;
import com.six.common.bean.VipInfoBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import f.w_.a.f.e_;
import f.w_.a.f.f_;

/* compiled from: RequestUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public static String a = "wanfa";
    public static String b = "shizhong";
    public static String c = "meiyan_android";
    public static String d = "guanjian";
    public static String e = "feixingguiji";

    /* renamed from: f, reason: collision with root package name */
    public static String f358f = "yinyueyinxiao";
    public static String g = "zimu";
    public static String h = "yunjing";
    public static String i = "fenshen";
    public static String j = "tiezhi";
    public static String k = "duojiwei";
    public static String l = "shezhi";
    public static String m = "tishen";
    public static String n = "guajianduiqi";

    /* compiled from: RequestUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public final /* synthetic */ BaseActivity d;

        public a(BaseActivity baseActivity) {
            this.d = baseActivity;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            f.w_.a.m.a.b("getConfigNew", "跳转教程_链接：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            WebViewActivity.d0(this.d, "使用教程", value123, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: RequestUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b extends BaseObserver<BaseObjectResponse<VipInfoBean>> {
        public final /* synthetic */ BaseActivity d;
        public final /* synthetic */ f.r_.a.f.b e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, BaseActivity baseActivity, f.r_.a.f.b bVar) {
            super(z);
            this.d = baseActivity;
            this.e = bVar;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            f.w_.a.m.a.c("onError");
            f.w_.a.m.b.f("网络不稳定，请重试");
            AppCompatActivity appCompatActivity = this.d;
            if (appCompatActivity != null) {
                appCompatActivity.isFinishing();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<VipInfoBean> baseObjectResponse) {
            AppCompatActivity appCompatActivity = this.d;
            if (appCompatActivity == null || appCompatActivity.isFinishing()) {
                return;
            }
            VipInfoBean data = baseObjectResponse.getData();
            this.e.a(data.getAudit() == 0 || data.getVipStatus() == 1);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            f.w_.a.m.a.c("onSuccessNoData");
            AppCompatActivity appCompatActivity = this.d;
            if (appCompatActivity == null || appCompatActivity.isFinishing()) {
                return;
            }
            this.e.a(false);
        }
    }

    public static void a(String str) {
        BaseActivity baseActivity = (BaseActivity) f.w_.a.b.c.i().j();
        if (baseActivity == null) {
            return;
        }
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123(str);
        f.a(((f.r_.a.h.d.a) f.r_.a.h.a.a().b(f.r_.a.h.d.a_.class)).h1(ptVipBean), new a(baseActivity));
    }

    public static void b(f.r_.a.f.b bVar) {
        if (f.w_.a.b.b.m()) {
            bVar.a(true);
            return;
        }
        BaseActivity baseActivity = (BaseActivity) f.w_.a.b.c.i().j();
        if (baseActivity == null) {
            bVar.a(false);
        } else {
            f.a(((f.w_.a.f.g_.a) e.a().b(f.w_.a.f.g_.a.class)).i().f(baseActivity.k()), new b(false, baseActivity, bVar));
        }
    }
}
