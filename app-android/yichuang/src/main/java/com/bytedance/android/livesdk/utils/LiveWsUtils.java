package com.bytedance.android.livesdk.utils;

import com.bytedance.android.livesdkapi.ws.LiveWsConstants;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: LiveWsUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007J\u0014\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\u0012\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/utils/LiveWsUtils;", "", "()V", "decompressWithGzipIfNecessary", "", "payloadItem", "Lcom/ss/ugc/live/sdk/message/data/PayloadItem;", "getBaseWsUrl", "", "getCompressType", "liveWsMessage", "Lcom/bytedance/android/livesdkapi/ws/LiveWsMessage;", "getServerTime", "", "supportWs", "", "uploadWsDecodePacket", "", "packet", "Lcom/ss/ugc/live/sdk/message/data/ProtoApiResult;", "livemessage-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.LiveWsUtils, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveWsUtils {
    public static final LiveWsUtils a = new LiveWsUtils();

    @JvmStatic
    public static final boolean a() {
        return true;
    }

    @JvmStatic
    public static final String b() {
        return LiveWsConstants.WS_BASE_URL_DOUYIN;
    }

    private LiveWsUtils() {
    }

    @JvmStatic
    public static final String a(LiveWsMessage liveWsMessage) {
        List<LiveWsMessage.MsgHeader> msgHeaders;
        Object obj;
        if (liveWsMessage == null || (msgHeaders = liveWsMessage.getMsgHeaders()) == null) {
            return null;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(msgHeaders, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            LiveWsMessage.MsgHeader msgHeader = (LiveWsMessage.MsgHeader) ZeusTransformUtils.preCheckCast(obj, LiveWsMessage.MsgHeader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(msgHeader, Api.KEY_HEADER);
            if (kotlin.jvm.internal.l.a(msgHeader.getKey(), "compress_type")) {
                break;
            }
        }
        LiveWsMessage.MsgHeader msgHeader2 = (LiveWsMessage.MsgHeader) ZeusTransformUtils.preCheckCast(obj, LiveWsMessage.MsgHeader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (msgHeader2 != null) {
            return msgHeader2.getValue();
        }
        return null;
    }

    @JvmStatic
    public static final long b(LiveWsMessage liveWsMessage) {
        List<LiveWsMessage.MsgHeader> msgHeaders;
        Object obj;
        String value;
        Long d;
        if (liveWsMessage != null && (msgHeaders = liveWsMessage.getMsgHeaders()) != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(msgHeaders, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                LiveWsMessage.MsgHeader msgHeader = (LiveWsMessage.MsgHeader) ZeusTransformUtils.preCheckCast(obj, LiveWsMessage.MsgHeader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(msgHeader, Api.KEY_HEADER);
                if (kotlin.jvm.internal.l.a(msgHeader.getKey(), "server_time")) {
                    break;
                }
            }
            LiveWsMessage.MsgHeader msgHeader2 = (LiveWsMessage.MsgHeader) ZeusTransformUtils.preCheckCast(obj, LiveWsMessage.MsgHeader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (msgHeader2 != null && (value = msgHeader2.getValue()) != null && (d = kotlin.e.n.d(value)) != null) {
                return d.longValue();
            }
        }
        return 0L;
    }

    @JvmStatic
    public static final byte[] a(com.ss.ugc.live.b.a.a_.d dVar) {
        if (dVar == null) {
            return new byte[1];
        }
        byte[] b = dVar.b();
        if (kotlin.jvm.internal.l.a(dVar.c(), "gzip")) {
            byte[] a2 = z.a(b);
            kotlin.jvm.internal.l.b(a2, "GzipUtils.decompress(originPayload)");
            return a2;
        }
        kotlin.jvm.internal.l.b(b, "originPayload");
        return b;
    }
}
