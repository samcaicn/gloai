package com.bytedance.android.livesdk.chatroom.utils;

import android.net.Uri;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: ChannelIdUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/ChannelIdUtils;", "", "()V", "replaceChannelId", "", IHostAction.BUNDLE_URL, "channelId", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.n.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ChannelIdUtils {
    public static final ChannelIdUtils a = new ChannelIdUtils();

    private ChannelIdUtils() {
    }

    @JvmStatic
    public static final String a(String str, String str2) {
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(str2, "channelId");
        try {
            Uri parse = Uri.parse(str);
            l.b(parse, "uri");
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            boolean z = false;
            Iterator<String> it = queryParameterNames.iterator();
            while (it.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (l.a(str3, "channel_id")) {
                    z = true;
                }
                clearQuery.appendQueryParameter(str3, l.a(str3, "channel_id") ? str2 : parse.getQueryParameter(str3));
            }
            if (!z) {
                clearQuery.appendQueryParameter("channel_id", str2);
            }
            String uri = clearQuery.build().toString();
            l.b(uri, "newUri.build().toString()");
            return uri;
        } catch (Exception unused) {
            return str;
        }
    }
}
