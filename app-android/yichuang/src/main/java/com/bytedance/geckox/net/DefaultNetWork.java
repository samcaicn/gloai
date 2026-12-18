package com.bytedance.geckox.net;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.utils.CloseableUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ab;
import glide.ac;
import glide.q_;
import glide.s_;
import glide.v_;
import glide.x_;
import java.io.BufferedInputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DefaultNetWork implements INetWork {
    protected x mApiClient = new x.a().a(10, TimeUnit.SECONDS).b(10, TimeUnit.SECONDS).c(10, TimeUnit.SECONDS).a();
    protected x mDownloadClient = new x.a().a(10, TimeUnit.SECONDS).b(30, TimeUnit.SECONDS).c(30, TimeUnit.SECONDS).a();

    @Override // com.bytedance.geckox.net.INetWork
    public Response doGet(String str) throws Exception {
        ac b = this.mApiClient.a(new aa.a().a().a(str).c()).b();
        return new Response(headers(b.g()), b.c() == 200 ? b.h().f() : null, b.c(), b.e());
    }

    @Override // com.bytedance.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        q.a aVar = new q.a();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                aVar.a((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        ac b = this.mApiClient.a(new aa.a().a(str).a(aVar.a()).c()).b();
        return new Response(headers(b.g()), b.c() == 200 ? b.h().f() : null, b.c(), b.e());
    }

    @Override // com.bytedance.geckox.net.INetWork
    public Response doPost(String str, String str2) throws Exception {
        ac b = this.mApiClient.a(new aa.a().a(str).a(ab.create(v.a("application/json; charset=utf-8"), str2)).c()).b();
        return new Response(headers(b.g()), b.c() == 200 ? b.h().f() : null, b.c(), b.e());
    }

    @Override // com.bytedance.geckox.net.INetWork
    public void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Exception {
        int i = 0;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                ac b = this.mDownloadClient.a(new aa.a().a().a(str).c()).b();
                int c = b.c();
                try {
                    if (c != 200) {
                        throw new RuntimeException("response code error: " + c);
                    }
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(b.h().d());
                    try {
                        byte[] bArr = new byte[Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O];
                        while (true) {
                            int read = bufferedInputStream2.read(bArr, 0, Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O);
                            if (read != -1) {
                                bufferOutputStream.write(bArr, 0, read);
                            } else {
                                CloseableUtils.close(bufferedInputStream2);
                                return;
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        i = c;
                        throw new RuntimeException("downloadFile failed, code: " + i + ", caused by:" + e.getMessage(), e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream = bufferedInputStream2;
                        CloseableUtils.close(bufferedInputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = c;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    private Map<String, String> headers(s sVar) {
        if (sVar == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator it = sVar.b().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            hashMap.put(str, sVar.a(str));
        }
        return hashMap;
    }
}
