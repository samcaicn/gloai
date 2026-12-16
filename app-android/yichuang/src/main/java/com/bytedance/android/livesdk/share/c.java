package com.bytedance.android.livesdk.share;

import android.app.Activity;
import com.bytedance.android.live.base.model.user.e;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.depend.share.IShareCallback;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.SimpleShareCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.subjects.SingleSubject;

/* compiled from: ShareCenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c implements a {
    private IHostShare a;
    private SingleSubject<Object> b;
    private SingleSubject<String> c;
    private IShareCallback d;
    private IHostShare.ValueCallback e;

    public static a a(IHostShare iHostShare) {
        return new c((IHostShare) ZeusTransformUtils.wrapperContextForParams(iHostShare, IHostShare.class, "com.byted.broadcast.lite"));
    }

    c(IHostShare iHostShare) {
        IHostShare iHostShare2 = (IHostShare) ZeusTransformUtils.wrapperContextForParams(iHostShare, IHostShare.class, "com.byted.broadcast.lite");
        this.d = new SimpleShareCallback() { // from class: com.bytedance.android.livesdk.an.c.1
            @Override // com.bytedance.android.livehostapi.business.depend.share.SimpleShareCallback, com.bytedance.android.livehostapi.business.depend.share.IShareCallback
            public void onSuccess(String str, String str2) {
                if (c.this.b != null) {
                    c.this.b.onSuccess(new Object());
                    c.this.b = null;
                }
            }

            @Override // com.bytedance.android.livehostapi.business.depend.share.SimpleShareCallback, com.bytedance.android.livehostapi.business.depend.share.IShareCallback
            public void onFail(Throwable th) {
                if (c.this.b != null) {
                    c.this.b.onError(th);
                    c.this.b = null;
                }
            }
        };
        this.e = new IHostShare.ValueCallback() { // from class: com.bytedance.android.livesdk.an.c.2
            @Override // com.bytedance.android.livehostapi.business.IHostShare.ValueCallback
            public void onSucceed(String str) {
                if (c.this.c != null) {
                    c.this.c.onSuccess(str);
                    c.this.c = null;
                }
            }

            @Override // com.bytedance.android.livehostapi.business.IHostShare.ValueCallback
            public void onFailed(Throwable th) {
                if (c.this.c != null) {
                    c.this.c.onError(th);
                    c.this.c = null;
                }
            }
        };
        this.a = iHostShare2;
    }

    @Override // com.bytedance.android.livesdk.share.a
    public boolean a(Activity activity, String str) {
        return this.a.isShareAvailable(str, (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.share.a
    public boolean a() {
        return this.a.isSupportLiveShare();
    }

    @Override // com.bytedance.android.livesdk.share.a
    public void a(Activity activity, ShareParams shareParams, IShareCallback iShareCallback) {
        this.a.showShareDialog((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), shareParams, (IShareCallback) ZeusTransformUtils.wrapperContextForParams(iShareCallback, IShareCallback.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.share.a
    public void b(Activity activity, ShareParams shareParams, IShareCallback iShareCallback) {
        this.a.showNativeShareDialog((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), shareParams, (IShareCallback) ZeusTransformUtils.wrapperContextForParams(iShareCallback, IShareCallback.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.share.a
    public Single<Object> a(Activity activity, ShareParams shareParams) {
        this.a.share((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), shareParams, this.d);
        SingleSubject<Object> create = SingleSubject.create();
        this.b = create;
        return create;
    }

    @Override // com.bytedance.android.livesdk.share.a
    public Single<Object> a(Activity activity, e eVar, ShareParams shareParams) {
        this.a.shareLive((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), eVar, shareParams, this.d);
        SingleSubject<Object> create = SingleSubject.create();
        this.b = create;
        return create;
    }

    @Override // com.bytedance.android.livesdk.share.a
    public String a(e eVar) {
        return this.a.getIMContactConversationId(eVar);
    }

    @Override // com.bytedance.android.livesdk.share.a
    public void a(Activity activity, ShareParams shareParams, String str) {
        this.a.showReportDialog((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), shareParams, str);
    }

    @Override // com.bytedance.android.livesdk.share.a
    public Single<String> a(String str) {
        this.a.getShortUrl(str, this.e);
        SingleSubject<String> create = SingleSubject.create();
        this.c = create;
        return create;
    }
}
