package com.bytedance.android.live.core.verify.b;

import android.content.Context;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OcrPicVerifyParam.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends com.bytedance.android.live.core.verify.b.a {

    /* renamed from: a, reason: collision with root package name */
    private String f3713a;

    /* renamed from: b, reason: collision with root package name */
    private int f3714b;

    /* renamed from: c, reason: collision with root package name */
    private IHostOCRApiProxy.OCRProxyCallback f3715c;

    private c(a aVar) {
        a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.f3716a, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        a(aVar.f3717b);
        c(aVar.f);
        b(aVar.e);
        d(aVar.f3718c);
        a(aVar.d);
        a(aVar.g);
    }

    public String d() {
        return this.f3713a;
    }

    public void d(String str) {
        this.f3713a = str;
    }

    public int e() {
        return this.f3714b;
    }

    public void a(int i) {
        this.f3714b = i;
    }

    public void a(IHostOCRApiProxy.OCRProxyCallback oCRProxyCallback) {
        this.f3715c = (IHostOCRApiProxy.OCRProxyCallback) ZeusTransformUtils.wrapperContextForParams(oCRProxyCallback, IHostOCRApiProxy.OCRProxyCallback.class, "com.byted.broadcast.lite");
    }

    public IHostOCRApiProxy.OCRProxyCallback f() {
        return this.f3715c;
    }

    /* compiled from: OcrPicVerifyParam.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Context f3716a;

        /* renamed from: b, reason: collision with root package name */
        private String f3717b;

        /* renamed from: c, reason: collision with root package name */
        private String f3718c;
        private int d;
        private String e;
        private String f;
        private IHostOCRApiProxy.OCRProxyCallback g;

        public a a(Context context) {
            this.f3716a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            return this;
        }

        public a a(String str) {
            this.f3717b = str;
            return this;
        }

        public a b(String str) {
            this.f3718c = str;
            return this;
        }

        public a a(int i) {
            this.d = i;
            return this;
        }

        public a c(String str) {
            this.e = str;
            return this;
        }

        public a d(String str) {
            this.f = str;
            return this;
        }

        public a a(IHostOCRApiProxy.OCRProxyCallback oCRProxyCallback) {
            this.g = (IHostOCRApiProxy.OCRProxyCallback) ZeusTransformUtils.wrapperContextForParams(oCRProxyCallback, IHostOCRApiProxy.OCRProxyCallback.class, "com.byted.broadcast.lite");
            return this;
        }

        public c a() {
            return new c(this);
        }
    }
}
