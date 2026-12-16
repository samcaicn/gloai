package com.bytedance.android.live.core.utils;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* compiled from: ImageMonitorHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    private static y f3699a = new y();
    private final Object d = new Object();

    /* renamed from: b, reason: collision with root package name */
    private ExecutorService f3700b = PThreadExecutorsUtils.newFixedThreadPool(1, new DefaultThreadFactory("ImageMonitorHelper"));

    /* renamed from: c, reason: collision with root package name */
    private List<String> f3701c = new LinkedList();

    private y() {
    }

    public static y a() {
        return f3699a;
    }

    public boolean a(ImageModel imageModel) {
        if (imageModel == null || Lists.isEmpty(imageModel.getUrls())) {
            return false;
        }
        synchronized (this.d) {
            Iterator<String> it = imageModel.getUrls().iterator();
            while (it.hasNext()) {
                if (this.f3701c.contains((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                    return true;
                }
            }
            return false;
        }
    }

    public void b(ImageModel imageModel) {
        List<String> urls;
        if (imageModel == null || (urls = imageModel.getUrls()) == null || urls.isEmpty()) {
            return;
        }
        this.f3700b.execute(new Runnable(this, urls) { // from class: com.bytedance.android.live.core.utils.y.1

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f3702a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ y f3703b;

            {
                List list = (List) ZeusTransformUtils.wrapperContextForParams(urls, List.class, "com.byted.broadcast.lite");
                this.f3703b = this;
                this.f3702a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (this.f3703b.d) {
                    this.f3703b.f3701c.removeAll(this.f3702a);
                }
            }
        });
    }
}
