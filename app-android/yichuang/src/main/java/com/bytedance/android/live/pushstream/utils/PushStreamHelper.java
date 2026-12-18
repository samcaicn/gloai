package com.bytedance.android.live.pushstream.utils;

import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.ss.avframework.utils.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PushStreamHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/pushstream/utils/PushStreamHelper;", "", "()V", "LIVE_PUSH_STREAM_LIBRARY", "", "", "[Ljava/lang/String;", "TAG", "initStream", "", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.f.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PushStreamHelper {
    public static final PushStreamHelper a = new PushStreamHelper();
    private static final String[] b = {"yuv", "ttffmpeg", "avframework"};

    private PushStreamHelper() {
    }

    public static final /* synthetic */ String[] a(PushStreamHelper pushStreamHelper) {
        return b;
    }

    /* compiled from: PushStreamHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/pushstream/utils/PushStreamHelper$initStream$1", "Lcom/ss/avframework/utils/LibraryLoader$Loader;", "loadLibrary", "", "s", "", "loadLibraryFromPath", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.pushstream.f.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements d.a {
        a() {
        }

        public boolean a(String str) throws Exception {
            l.d(str, "s");
            com.bytedance.android.live.core.b_.a.e("PushStreamHelper", "start sdk load library name:" + str);
            try {
                if (!j.a(PushStreamHelper.a(PushStreamHelper.a), str)) {
                    return true;
                }
                System.loadLibrary(str);
                return true;
            } catch (Throwable th) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("library", str);
                glide.b("ttlive_broadcast_so_load_error", 0, jSONObject);
                th.printStackTrace();
                return false;
            }
        }
    }

    public final void a() {
        d.a((d.a) ZeusTransformUtils.preCheckCast(new a(), d.a_.class, "com.byted.broadcast.lite"));
        int length = b.length;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            try {
                System.loadLibrary(b[i]);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
