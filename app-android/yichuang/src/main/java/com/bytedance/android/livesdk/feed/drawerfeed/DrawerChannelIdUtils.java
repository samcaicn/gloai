package com.bytedance.android.livesdk.feed.drawerfeed;

import android.net.Uri;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: DrawerChannelIdUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawerfeed/DrawerChannelIdUtils;", "", "()V", "replaceChannelId", "", IHostAction.BUNDLE_URL, "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.drawerfeed.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawerChannelIdUtils {
    public static final DrawerChannelIdUtils a = new DrawerChannelIdUtils();

    private DrawerChannelIdUtils() {
    }

    @JvmStatic
    public static final String a(String str) {
        l.d(str, IHostAction.BUNDLE_URL);
        try {
            Uri parse = Uri.parse(str);
            l.b(parse, "uri");
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            boolean z = false;
            Iterator<String> it = queryParameterNames.iterator();
            while (true) {
                String str2 = "165001";
                if (!it.hasNext()) {
                    break;
                }
                String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (l.a(str3, "channel_id")) {
                    z = true;
                }
                if (!l.a(str3, "channel_id")) {
                    str2 = parse.getQueryParameter(str3);
                }
                clearQuery.appendQueryParameter(str3, str2);
            }
            if (!z) {
                clearQuery.appendQueryParameter("channel_id", "165001");
            }
            String uri = clearQuery.build().toString();
            l.b(uri, "newUri.build().toString()");
            return uri;
        } catch (Exception unused) {
            return str;
        }
    }
}
