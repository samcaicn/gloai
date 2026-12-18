package com.bytedance.android.live.saas.middleware.applog.pangle;

import com.bytedance.sdk.component.b.a_.a;
import com.bytedance.sdk.component.b.b_.b;
import com.bytedance.sdk.component.b.b_.c;
import com.bytedance.sdk.component.log.impl.d_.e;
import com.bytedance.sdk.component.log.impl.d_.g;
import com.bytedance.sdk.component.log.impl.d_.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
class PostExecutorWrapper implements h {
    private final c executor = TTNetClient.get().getNetClient().a();

    public void setUrl(String str) {
        this.executor.a(str);
    }

    public void setRequestBody(String str, byte[] bArr) {
        this.executor.a(str, bArr);
    }

    public void addHeader(String str, String str2) {
        this.executor.b(str, str2);
    }

    public void setJson(String str) {
        this.executor.c(str);
    }

    public g execute() {
        return new NetResponseWrapper(this.executor.a());
    }

    public void enqueue(e eVar) {
        this.executor.a(new a(this, (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.live.saas.middleware.applog.pangle.PostExecutorWrapper.1
            final /* synthetic */ PostExecutorWrapper this$0;
            final /* synthetic */ e val$callback;

            {
                e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(r4, e.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$callback = eVar2;
            }

            public void onResponse(b bVar, com.bytedance.sdk.component.b.b bVar2) {
                if (this.val$callback != null) {
                    this.val$callback.a(new NetExecutorWrapper(bVar), new NetResponseWrapper(bVar2));
                }
            }

            public void onFailure(b bVar, IOException iOException) {
                if (this.val$callback != null) {
                    this.val$callback.a(new NetExecutorWrapper(bVar), iOException);
                }
            }
        });
    }
}
