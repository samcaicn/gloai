package com.bytedance.android.livesdk.share;

import android.app.Activity;
import com.bytedance.android.live.base.model.user.e;
import com.bytedance.android.livehostapi.business.depend.share.IShareCallback;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import io.reactivex.Single;

/* compiled from: IShareCenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface a {
    Single<Object> a(Activity activity, e eVar, ShareParams shareParams);

    Single<Object> a(Activity activity, ShareParams shareParams);

    Single<String> a(String str);

    String a(e eVar);

    void a(Activity activity, ShareParams shareParams, IShareCallback iShareCallback);

    void a(Activity activity, ShareParams shareParams, String str);

    boolean a();

    boolean a(Activity activity, String str);

    void b(Activity activity, ShareParams shareParams, IShareCallback iShareCallback);
}
