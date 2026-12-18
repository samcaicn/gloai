package com.bytedance.android.live.core.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: ImageDownloader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class w implements WeakHandler.IHandler {

    /* renamed from: a, reason: collision with root package name */
    private int f3684a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3685b = false;

    /* renamed from: c, reason: collision with root package name */
    private Handler f3686c = new WeakHandler(Looper.getMainLooper(), this);
    private a d;

    /* compiled from: ImageDownloader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a();

        void b();

        void c();
    }

    static /* synthetic */ int b(w wVar) {
        int i = wVar.f3684a;
        wVar.f3684a = i + 1;
        return i;
    }

    public void a(List<ImageModel> list, a aVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            return;
        }
        this.d = aVar2;
        this.f3684a = 0;
        this.f3686c.sendEmptyMessageDelayed(1, PushUIConfigWrapper.dismissTime);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(it.next(), ImageModel.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).getImageFilePath(imageModel))) {
                int i = this.f3684a + 1;
                this.f3684a = i;
                if (i == list2.size() && aVar2 != null) {
                    this.f3686c.removeMessages(1);
                    this.f3686c.sendEmptyMessage(2);
                }
            } else if (imageModel != null && !Lists.isEmpty(imageModel.getUrls()) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(imageModel.getUrls().get(0), CharSequence.class, "com.byted.broadcast.lite"))) {
                ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).tryDownloadImage((String) ZeusTransformUtils.preCheckCast(imageModel.getUrls().get(0), String.class, "com.byted.broadcast.lite"), new IHostFrescoHelper.DownloadImageCallBack(this, list2, imageModel) { // from class: com.bytedance.android.live.core.utils.w.1

                    /* renamed from: a, reason: collision with root package name */
                    final /* synthetic */ List f3687a;

                    /* renamed from: b, reason: collision with root package name */
                    final /* synthetic */ ImageModel f3688b;

                    /* renamed from: c, reason: collision with root package name */
                    final /* synthetic */ w f3689c;

                    {
                        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
                        this.f3689c = this;
                        this.f3687a = list3;
                        this.f3688b = imageModel;
                    }

                    public void onNewResultImpl() {
                        if (this.f3689c.f3685b) {
                            return;
                        }
                        w.b(this.f3689c);
                        if (this.f3689c.f3684a == this.f3687a.size()) {
                            this.f3689c.f3686c.removeMessages(1);
                            this.f3689c.f3686c.sendEmptyMessage(2);
                        }
                    }

                    public void onFailureImpl() {
                        if (this.f3689c.f3685b) {
                            return;
                        }
                        this.f3689c.f3685b = true;
                        com.bytedance.android.live.core.b_.a.e("ImageDownloader", "download image failed, model=" + this.f3688b);
                        this.f3689c.f3686c.removeMessages(1);
                        this.f3689c.f3686c.sendEmptyMessage(3);
                    }
                });
            }
        }
    }

    public void handleMsg(Message message) {
        if (message != null) {
            int i = message.what;
            if (i == 1) {
                a aVar = this.d;
                if (aVar != null && !this.f3685b) {
                    aVar.c();
                }
                this.f3685b = true;
                return;
            }
            if (i == 2) {
                a aVar2 = this.d;
                if (aVar2 != null) {
                    aVar2.a();
                }
                this.f3685b = false;
                return;
            }
            if (i != 3) {
                return;
            }
            a aVar3 = this.d;
            if (aVar3 != null) {
                aVar3.b();
            }
            this.f3685b = true;
        }
    }
}
