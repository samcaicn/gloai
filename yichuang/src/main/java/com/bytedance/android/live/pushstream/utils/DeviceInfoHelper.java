package com.bytedance.android.live.pushstream.utils;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.Reader;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;

/* compiled from: DeviceInfoHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/pushstream/utils/DeviceInfoHelper;", "", "()V", "getCpuDevice", "", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DeviceInfoHelper {
    public final String a() {
        FileReader fileReader = new FileReader("/proc/cpuinfo");
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader((Reader) ZeusTransformUtils.preCheckCast(fileReader, Reader.class, "com.byted.broadcast.lite"));
                for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                    if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(readLine, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("Hardware", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                        List a = n.a((CharSequence) ZeusTransformUtils.preCheckCast(readLine.toString(), CharSequence.class, "com.byted.broadcast.lite"), new char[]{':'}, false, 0, 6, (Object) null);
                        if (a.size() > 1) {
                            String str = (String) ZeusTransformUtils.preCheckCast(a.get(1), String.class, "com.byted.broadcast.lite");
                            if (str != null) {
                                return n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).toString();
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                    }
                }
                fileReader.close();
                return "";
            } catch (Throwable th) {
                th.printStackTrace();
                return "";
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                fileReader.close();
                return "";
            } finally {
                try {
                    fileReader.close();
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
        }
    }
}
