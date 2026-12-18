package com.bytedance.android.livesdk.performance;

import android.content.Context;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.s;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: PerformanceCacheData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u0002\n\u0002\ba\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 Â\u00012\u00020\u0001:\u0002Â\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010T\u001a\u00020UJ\u0006\u0010V\u001a\u00020\u001cJ\u0006\u0010W\u001a\u00020\u0004J\u0006\u0010X\u001a\u00020\u0006J\u0006\u0010Y\u001a\u00020\u0006J\u0006\u0010Z\u001a\u00020\u0004J\u0006\u0010[\u001a\u00020\u0004J\u0006\u0010\\u001a\u00020\u0006J\u0006\u0010]\u001a\u00020\u0006J\u0006\u0010^\u001a\u00020\u0006J\u0006\u0010_\u001a\u00020\u0006J\u0006\u0010`\u001a\u00020\u001cJ\u0006\u0010a\u001a\u00020\u0004J\u0006\u0010b\u001a\u00020\u0004J\u0006\u0010c\u001a\u00020\u0013J\u0014\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015J\u0006\u0010e\u001a\u00020\u0013J\u0006\u0010f\u001a\u00020\u0004J\u0006\u0010g\u001a\u00020\u001cJ\u0006\u0010h\u001a\u00020\u001cJ\u0006\u0010i\u001a\u00020\u001cJ\u0006\u0010j\u001a\u00020\u001cJ\u0006\u0010k\u001a\u00020\u001cJ\u0006\u0010l\u001a\u00020\u001cJ\u0006\u0010m\u001a\u00020\u001cJ\b\u0010n\u001a\u0004\u0018\u00010\u0016J\u0006\u0010o\u001a\u00020\u001cJ\u0006\u0010p\u001a\u00020\u001cJ\u0006\u0010q\u001a\u00020\u0006J\u0006\u0010r\u001a\u00020\u001cJ\u0006\u0010s\u001a\u00020\u001cJ\u0006\u0010t\u001a\u00020\u001cJ\u0006\u0010u\u001a\u00020\u001cJ\u0006\u0010v\u001a\u00020\u001cJ\u0006\u0010w\u001a\u00020\u001cJ\u0006\u0010x\u001a\u00020\u001cJ\u0006\u0010y\u001a\u00020\u0016J\u0006\u0010z\u001a\u00020\u001cJ\u0006\u0010{\u001a\u00020\u0016J\u0006\u0010|\u001a\u00020\u0004J\u0006\u0010}\u001a\u00020\u0016J\u0006\u0010~\u001a\u00020\u0004J\u0006\u0010\u007f\u001a\u00020\u0016J\u0007\u0010\u0080\u0001\u001a\u00020\u0004J\u0007\u0010\u0081\u0001\u001a\u00020\u0004J\u0007\u0010\u0082\u0001\u001a\u00020\u0016J\u0007\u0010\u0083\u0001\u001a\u00020\u001cJ\u0007\u0010\u0084\u0001\u001a\u00020\u0013J\u0007\u0010\u0085\u0001\u001a\u00020\u0013J\u0007\u0010\u0086\u0001\u001a\u00020\u0013J\u0007\u0010\u0087\u0001\u001a\u00020\u0013J\u0007\u0010\u0088\u0001\u001a\u00020\u0013J\u0007\u0010\u0089\u0001\u001a\u00020\u001cJ\u0007\u0010\u008a\u0001\u001a\u00020\u0013J\u0007\u0010\u008b\u0001\u001a\u00020\u0013J\u0007\u0010\u008c\u0001\u001a\u00020\u001cJ\u0007\u0010\u008d\u0001\u001a\u00020\u0013J\u0007\u0010\u008e\u0001\u001a\u00020\u0013J\u0007\u0010\u008f\u0001\u001a\u00020\u001cJ\u0006\u0010\u0019\u001a\u00020\rJ\u0007\u0010\u0090\u0001\u001a\u00020\rJ\u0007\u0010\u0091\u0001\u001a\u00020\rJ\u0007\u0010\u0092\u0001\u001a\u00020\rJ\u0006\u0010\u001a\u001a\u00020\rJ\u0007\u0010\u0093\u0001\u001a\u00020\rJ\u0007\u0010\u0094\u0001\u001a\u00020UJ\u0007\u0010\u0095\u0001\u001a\u00020UJ\u0007\u0010\u0096\u0001\u001a\u00020UJ\u0010\u0010\u0097\u0001\u001a\u00020U2\u0007\u0010\u0098\u0001\u001a\u00020\u001cJ\u0010\u0010\u0099\u0001\u001a\u00020U2\u0007\u0010\u0090\u0001\u001a\u00020\rJ\u0010\u0010\u009a\u0001\u001a\u00020U2\u0007\u0010\u0092\u0001\u001a\u00020\rJ\u0012\u0010\u009b\u0001\u001a\u00020U2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u009d\u0001\u001a\u00020U2\u0007\u0010\u009e\u0001\u001a\u00020\u001cJ\u0010\u0010\u009f\u0001\u001a\u00020U2\u0007\u0010 \u0001\u001a\u00020\u001cJ\u001e\u0010¡\u0001\u001a\u00020U2\u0015\u0010¢\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0015J\u0007\u0010£\u0001\u001a\u00020UJ\u001e\u0010¤\u0001\u001a\u00020U2\u0015\u0010¥\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0015J\u001e\u0010¦\u0001\u001a\u00020U2\u0015\u0010¢\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0015J\u001e\u0010§\u0001\u001a\u00020U2\u0015\u0010¨\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015J\u000f\u0010©\u0001\u001a\u00020U2\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010ª\u0001\u001a\u00020U2\u0007\u0010«\u0001\u001a\u00020\u0004J\u001e\u0010¬\u0001\u001a\u00020U2\u0015\u0010\u00ad\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015J\u001e\u0010®\u0001\u001a\u00020U2\u0015\u0010¯\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0015J\"\u0010°\u0001\u001a\u00020U2\u0007\u0010±\u0001\u001a\u00020\u00042\u0007\u0010²\u0001\u001a\u00020\u00042\u0007\u0010³\u0001\u001a\u00020\u0004J\u0010\u0010´\u0001\u001a\u00020U2\u0007\u0010 \u0001\u001a\u00020\u001cJ\u0013\u0010µ\u0001\u001a\u00020U2\n\u0010¶\u0001\u001a\u0005\u0018\u00010·\u0001J\u0013\u0010¸\u0001\u001a\u00020U2\n\u0010¹\u0001\u001a\u0005\u0018\u00010º\u0001J\u0010\u0010¸\u0001\u001a\u00020U2\u0007\u0010¹\u0001\u001a\u00020\u0006J\u0010\u0010»\u0001\u001a\u00020U2\u0007\u0010¼\u0001\u001a\u00020\rJ\u0010\u0010½\u0001\u001a\u00020U2\u0007\u0010¾\u0001\u001a\u00020\u0013J\u001c\u0010¿\u0001\u001a\u00020U2\u0007\u0010À\u0001\u001a\u00020\u00042\n\u0010Á\u0001\u001a\u0005\u0018\u00010·\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Ã\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/performance/PerformanceCacheData;", "", "()V", "batteryAverage", "", "batteryChargePlugged", "", "batteryChargeStatus", "batteryCurrent", "batteryEnergy", "batteryHealth", "batteryLevel", "batteryPresent", "", "batteryScale", "batteryVoltage", "cpuRate", "cpuSpeed", IPerformanceManager.Stall.fps, "", "frescoCacheInfo", "", "", "gameRenderFps", "gpuUsage", "hasStall", "isSurfaceViewRender", "mAudienceCount", "", "mIsAnchor", "mIsLive", "mMonitorCount", "Ljava/util/concurrent/atomic/AtomicLong;", "mMonitorTrigger", "mRoomId", "mRoomStayDuration", "mStreamType", "memJavaFree", "memJavaLave", "memJavaTotal", "memJavaUsed", "memNativeLave", "memPssDalvik", "memPssNative", "memPssTotal", "memSumCode", "memSumGraphics", "memSumJava", "memSumNative", "memSumOther", "memSumStack", "memSumSystem", "memVMSize", "netQuality", "stallDropFrame", "stallMonitorDuration", "stallStreamAudioCount", "stallStreamAudioDuration", "stallStreamNetCount", "stallStreamNetDuration", "stallUICount", "stallUIDuration", "stallUIMediumCount", "stallUIMediumDuration", "stallUIMediumRate", "stallUIRate", "stallUISeriousCount", "stallUISeriousDuration", "stallUISeriousRate", "stallUISlightCount", "stallUISlightDuration", "stallUISlightRate", "stallVideoRate", "stallVideoRenderCount", "stallVideoRenderDuration", "stallVideoUIRate", "streamHost", "streamInCapFps", "streamPulDownSpeed", "streamPullCdnIP", "streamPullPlayUrl", "streamRealFps", "streamRenderFps", "temperature", "addMonitorCount", "", "getAudienceCount", "getBatteryAverage", "getBatteryChargePlugged", "getBatteryChargeStatus", "getBatteryCurrent", "getBatteryEnergy", "getBatteryHealth", "getBatteryLevel", "getBatteryScale", "getBatteryVoltage", "getCodeSum", "getCpuRate", "getCpuSpeed", "getFps", "getFrescoCache", "getGameRenderFps", "getGpuUsage", "getGraphics", "getJavaFree", "getJavaLave", "getJavaSum", "getJavaTotal", "getJavaUsed", "getMonitorCount", "getMonitorTrigger", "getNativeLave", "getNativeSum", "getNetQuality", "getOtherSum", "getPssDalvik", "getPssNative", "getPssTotal", "getRoomId", "getRoomStayDuration", "getStackSum", "getStallDropFrame", "getStallMonitorDuration", "getStreamHost", "getStreamInCapFps", "getStreamPullCdnIp", "getStreamPullDownSpeed", "getStreamPullPlayUrl", "getStreamRealFps", "getStreamRenderFps", "getStreamType", "getSystemSum", "getTemperature", "getTotalStallRate", "getUIMediumStallRate", "getUISeriousStallRate", "getUISlightStallRate", "getUIStallCount", "getUIStallDuration", "getUIStallRate", "getVideoRenderStallCount", "getVideoRenderStallDuration", "getVideoStallRate", "getVmSize", "isAnchor", "isBatteryPresent", "isLive", "isVSEpisode", "resetGameRenderFps", "resetStreamInfo", "resetStreamType", "setAudienceCount", "count", "setIsAnchor", "setIsLive", "setMonitorTrigger", "trigger", "setRoomId", "roomId", "setRoomStayDuration", Api.KEY_DURATION, "updateBaseMem", "mem", "updateBatteryInfo", "updateCPU", "cpu", "updateDetailMem", "updateFrescoCacheInfo", "cacheInfo", "updateGameRenderFps", "updateGpu", "gpu", "updateNetInfo", "netInfo", "updatePlayerStall", "stallInfo", "updatePushStream", "videoCaptureFps", "streamFps", "previewFps", "updateStallRate", "updateStream", AppConstants.API_HOST_LOG_PREFIX, "Lorg/json/JSONObject;", "updateStreamType", "type", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "updateSurfaceViewRender", "isSurfaceView", "updateTemperature", "temp", "updateUIStallInfo", "fpsAvg", "dropFrame", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.performance.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PerformanceCacheData {
    public static final a a = new a(null);
    private boolean D;
    private Map<String, String> L;
    private boolean Q;
    private boolean al;
    private boolean b;
    private boolean c;
    private String e;
    private String d = "";
    private long f = -1;
    private long g = -1;
    private long h = -1;
    private volatile AtomicLong i = new AtomicLong(0);
    private double j = -1.0d;
    private double k = -1.0d;
    private double l = -1.0d;
    private long m = -1;
    private long n = -1;
    private long o = -1;
    private long p = -1;
    private long q = -1;
    private long r = -1;
    private long s = -1;
    private long t = -1;
    private long u = -1;
    private long v = -1;
    private long w = -1;
    private long x = -1;
    private long y = -1;
    private long z = -1;
    private long A = -1;
    private long B = -1;
    private float C = -1.0f;
    private double E = -1.0d;
    private double F = -1.0d;
    private String G = "";
    private String H = "";
    private String I = "";
    private double J = -1.0d;
    private double K = -1.0d;
    private int M = -1;
    private int N = -1;
    private int O = -1;
    private int P = -1;
    private int R = -1;
    private int S = -1;
    private double T = -1.0d;
    private double U = -1.0d;
    private double V = -1.0d;
    private float W = -1.0f;
    private int X = -1;
    private float Y = -1.0f;
    private float Z = -1.0f;
    private float aa = -1.0f;
    private float ab = -1.0f;
    private float ac = -1.0f;
    private long ad = -1;
    private float ae = -1.0f;
    private float af = -1.0f;
    private long ag = -1;
    private float ah = -1.0f;
    private float ai = -1.0f;
    private long aj = -1;
    private float ak = -1.0f;
    private String am = "";
    private long an = -1;
    private float ao = -1.0f;
    private long ap = -1;
    private long aq = -1;
    private float ar = -1.0f;
    private long as = -1;
    private float at = -1.0f;
    private long au = -1;
    private float av = -1.0f;

    public final void a(Map<String, Double> map) {
        Double d;
        Double d2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        double d3 = -1.0d;
        this.j = (map2 == null || (d2 = (Double) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.CPU.cpu_rate), Double.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1.0d : d2.doubleValue();
        if (map2 != null && (d = (Double) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.CPU.cpu_speed), Double.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            d3 = d.doubleValue();
        }
        this.k = d3;
    }

    public final void a(double d) {
        this.l = d;
    }

    public final void b(Map<String, Long> map) {
        Long l;
        Long l2;
        Long l3;
        Long l4;
        Long l5;
        Long l6;
        Long l7;
        Long l8;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long j = -1;
        this.m = (map2 == null || (l8 = (Long) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.MEM.mem_pss_total), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l8.longValue();
        this.n = (map2 == null || (l7 = (Long) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.MEM.mem_pss_dalvik), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l7.longValue();
        this.o = (map2 == null || (l6 = (Long) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.MEM.mem_pss_native), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l6.longValue();
        this.p = (map2 == null || (l5 = (Long) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.MEM.mem_vmsize), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l5.longValue();
        this.q = (map2 == null || (l4 = (Long) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.MEM.mem_java_total), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l4.longValue();
        this.r = (map2 == null || (l3 = (Long) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.MEM.mem_java_free), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l3.longValue();
        this.s = (map2 == null || (l2 = (Long) ZeusTransformUtils.preCheckCast(map2.get(IPerformanceManager.MEM.mem_java_used), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l2.longValue();
        if (map2 != null && (l = (Long) ZeusTransformUtils.preCheckCast(map2.get("mem_graphics"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            j = l.longValue();
        }
        this.x = j;
        this.t = com.bytedance.android.live.core.performance.a.b();
        this.u = com.bytedance.android.live.core.performance.a.c();
    }

    public final void c(Map<String, Long> map) {
        Long l;
        Long l2;
        Long l3;
        Long l4;
        Long l5;
        Long l6;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long j = -1;
        this.v = (map2 == null || (l6 = (Long) ZeusTransformUtils.preCheckCast(map2.get("mem_summary_java_heap"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l6.longValue();
        this.w = (map2 == null || (l5 = (Long) ZeusTransformUtils.preCheckCast(map2.get("mem_summary_native_heap"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l5.longValue();
        this.y = (map2 == null || (l4 = (Long) ZeusTransformUtils.preCheckCast(map2.get("mem_summary_code"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l4.longValue();
        this.z = (map2 == null || (l3 = (Long) ZeusTransformUtils.preCheckCast(map2.get("mem_summary_stack"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l3.longValue();
        this.A = (map2 == null || (l2 = (Long) ZeusTransformUtils.preCheckCast(map2.get("mem_summary_system"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l2.longValue();
        if (map2 != null && (l = (Long) ZeusTransformUtils.preCheckCast(map2.get("mem_summary_private_other"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            j = l.longValue();
        }
        this.B = j;
    }

    public final void a(float f) {
        this.C = f;
    }

    public final void a(double d, double d2, double d3) {
        this.E = d3;
        this.F = d2;
        this.K = d;
    }

    public final void a() {
        this.E = -1.0d;
        this.F = -1.0d;
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = -1.0d;
        this.K = -1.0d;
        this.D = false;
    }

    public final void d(Map<String, String> map) {
        this.L = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void b() {
        c a2 = c.a();
        kotlin.jvm.internal.l.b(a2, "LiveBatteryManager.getInstance()");
        this.M = a2.d();
        c a3 = c.a();
        kotlin.jvm.internal.l.b(a3, "LiveBatteryManager.getInstance()");
        this.N = a3.j();
        c a4 = c.a();
        kotlin.jvm.internal.l.b(a4, "LiveBatteryManager.getInstance()");
        this.O = a4.e();
        c a5 = c.a();
        kotlin.jvm.internal.l.b(a5, "LiveBatteryManager.getInstance()");
        this.P = a5.g();
        c a6 = c.a();
        kotlin.jvm.internal.l.b(a6, "LiveBatteryManager.getInstance()");
        this.Q = a6.h();
        c a7 = c.a();
        kotlin.jvm.internal.l.b(a7, "LiveBatteryManager.getInstance()");
        this.R = a7.f();
        c a8 = c.a();
        kotlin.jvm.internal.l.b(a8, "LiveBatteryManager.getInstance()");
        this.S = a8.i();
        this.T = com.bytedance.android.livesdk.performance.a_.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.U = com.bytedance.android.livesdk.performance.a_.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.V = com.bytedance.android.livesdk.performance.a_.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void c() {
        this.W = -1.0f;
    }

    public final void e(Map<String, String> map) {
        String str;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.X = (map2 == null || (str = (String) ZeusTransformUtils.preCheckCast(map2.get("net_effective_connection_type"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1 : Integer.parseInt(str);
    }

    public final void a(double d, JSONObject jSONObject) {
        String str;
        long j;
        long j2;
        long j3;
        float f;
        float f2;
        float f3;
        Iterator<String> it;
        this.Y = (float) d;
        if (jSONObject == null || (str = jSONObject.toString()) == null) {
            str = "";
        }
        this.am = str;
        float f4 = 0.0f;
        if (jSONObject != null) {
            float b = s.b();
            Iterator<String> keys = jSONObject.keys();
            kotlin.jvm.internal.l.b(keys, "keys");
            j = 0;
            j2 = 0;
            j3 = 0;
            f2 = 0.0f;
            float f5 = 0.0f;
            while (keys.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(str2, Api.KEY_ENCRYPT_RESP_KEY);
                int parseInt = Integer.parseInt(str2);
                int optInt = jSONObject.optInt(str2);
                if (3 <= parseInt && 6 >= parseInt) {
                    f3 = f5;
                    it = keys;
                    j += optInt;
                    f4 += parseInt * optInt * b;
                } else {
                    f3 = f5;
                    it = keys;
                    if (7 <= parseInt && 13 >= parseInt) {
                        j2 += optInt;
                        f2 += parseInt * optInt * b;
                    } else if (parseInt >= 14) {
                        j3 += optInt;
                        f5 = f3 + (parseInt * optInt * b);
                        keys = it;
                    }
                }
                f5 = f3;
                keys = it;
            }
            f = f5;
        } else {
            j = 0;
            j2 = 0;
            j3 = 0;
            f = 0.0f;
            f2 = 0.0f;
        }
        this.ad = j;
        this.ae = f4;
        this.ag = j2;
        this.ah = f2;
        this.aj = j3;
        this.ak = f;
        this.ap = j + j2 + j3;
        this.ao = f4 + f2 + f;
    }

    public final void f(Map<String, Long> map) {
        Long l;
        Long l2;
        Long l3;
        Long l4;
        Long l5;
        Long l6;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long j = -1;
        this.aq = (map2 == null || (l6 = (Long) ZeusTransformUtils.preCheckCast(map2.get("video_render_stall_count"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l6.longValue();
        float f = -1.0f;
        this.ar = (map2 == null || (l5 = (Long) ZeusTransformUtils.preCheckCast(map2.get("video_render_stall_duration"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1.0f : (float) l5.longValue();
        this.as = (map2 == null || (l4 = (Long) ZeusTransformUtils.preCheckCast(map2.get("net_stall_count"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1L : l4.longValue();
        this.at = (map2 == null || (l3 = (Long) ZeusTransformUtils.preCheckCast(map2.get("net_stall_duration"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? -1.0f : (float) l3.longValue();
        if (map2 != null && (l2 = (Long) ZeusTransformUtils.preCheckCast(map2.get("audio_stall_count"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            j = l2.longValue();
        }
        this.au = j;
        if (map2 != null && (l = (Long) ZeusTransformUtils.preCheckCast(map2.get("audio_stall_duration"), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            f = (float) l.longValue();
        }
        this.av = f;
    }

    public final void a(long j) {
        float f = this.ar;
        float f2 = this.ao;
        float f3 = (float) j;
        float f4 = (f + f2) / f3;
        this.Z = f4;
        this.aa = f2 / f3;
        this.ab = f / f3;
        this.ac = this.ae / f3;
        this.af = this.ah / f3;
        this.ai = this.ak / f3;
        this.al = f4 > ((float) 0);
        this.an = j;
    }

    /* renamed from: d, reason: from getter */
    public final double getJ() {
        return this.j;
    }

    /* renamed from: e, reason: from getter */
    public final double getK() {
        return this.k;
    }

    /* renamed from: f, reason: from getter */
    public final double getL() {
        return this.l;
    }

    /* renamed from: g, reason: from getter */
    public final long getQ() {
        return this.q;
    }

    /* renamed from: h, reason: from getter */
    public final long getR() {
        return this.r;
    }

    /* renamed from: i, reason: from getter */
    public final long getS() {
        return this.s;
    }

    /* renamed from: j, reason: from getter */
    public final long getM() {
        return this.m;
    }

    /* renamed from: k, reason: from getter */
    public final long getN() {
        return this.n;
    }

    /* renamed from: l, reason: from getter */
    public final long getO() {
        return this.o;
    }

    /* renamed from: m, reason: from getter */
    public final long getP() {
        return this.p;
    }

    /* renamed from: n, reason: from getter */
    public final long getT() {
        return this.t;
    }

    /* renamed from: o, reason: from getter */
    public final long getU() {
        return this.u;
    }

    /* renamed from: p, reason: from getter */
    public final long getV() {
        return this.v;
    }

    /* renamed from: q, reason: from getter */
    public final long getW() {
        return this.w;
    }

    /* renamed from: r, reason: from getter */
    public final long getX() {
        return this.x;
    }

    /* renamed from: s, reason: from getter */
    public final long getY() {
        return this.y;
    }

    /* renamed from: t, reason: from getter */
    public final long getZ() {
        return this.z;
    }

    /* renamed from: u, reason: from getter */
    public final long getA() {
        return this.A;
    }

    /* renamed from: v, reason: from getter */
    public final long getB() {
        return this.B;
    }

    /* renamed from: w, reason: from getter */
    public final double getF() {
        return this.F;
    }

    /* renamed from: x, reason: from getter */
    public final double getK() {
        return this.K;
    }

    /* renamed from: y, reason: from getter */
    public final double getE() {
        return this.E;
    }

    /* renamed from: z, reason: from getter */
    public final String getG() {
        return this.G;
    }

    /* renamed from: A, reason: from getter */
    public final String getH() {
        return this.H;
    }

    /* renamed from: B, reason: from getter */
    public final double getJ() {
        return this.J;
    }

    /* renamed from: C, reason: from getter */
    public final String getI() {
        return this.I;
    }

    /* renamed from: D, reason: from getter */
    public final boolean getD() {
        return this.D;
    }

    /* renamed from: E, reason: from getter */
    public final float getC() {
        return this.C;
    }

    /* renamed from: F, reason: from getter */
    public final int getM() {
        return this.M;
    }

    /* renamed from: G, reason: from getter */
    public final double getT() {
        return this.T;
    }

    /* renamed from: H, reason: from getter */
    public final int getN() {
        return this.N;
    }

    /* renamed from: I, reason: from getter */
    public final int getO() {
        return this.O;
    }

    /* renamed from: J, reason: from getter */
    public final int getP() {
        return this.P;
    }

    /* renamed from: K, reason: from getter */
    public final boolean getQ() {
        return this.Q;
    }

    /* renamed from: L, reason: from getter */
    public final int getR() {
        return this.R;
    }

    /* renamed from: M, reason: from getter */
    public final int getS() {
        return this.S;
    }

    /* renamed from: N, reason: from getter */
    public final double getU() {
        return this.U;
    }

    /* renamed from: O, reason: from getter */
    public final double getV() {
        return this.V;
    }

    /* renamed from: P, reason: from getter */
    public final float getY() {
        return this.Y;
    }

    /* renamed from: Q, reason: from getter */
    public final float getZ() {
        return this.Z;
    }

    /* renamed from: R, reason: from getter */
    public final float getAa() {
        return this.aa;
    }

    /* renamed from: S, reason: from getter */
    public final float getAb() {
        return this.ab;
    }

    /* renamed from: T, reason: from getter */
    public final float getAc() {
        return this.ac;
    }

    /* renamed from: U, reason: from getter */
    public final float getAf() {
        return this.af;
    }

    /* renamed from: V, reason: from getter */
    public final float getAi() {
        return this.ai;
    }

    /* renamed from: W, reason: from getter */
    public final boolean getAl() {
        return this.al;
    }

    /* renamed from: X, reason: from getter */
    public final String getAm() {
        return this.am;
    }

    /* renamed from: Y, reason: from getter */
    public final long getAn() {
        return this.an;
    }

    /* renamed from: Z, reason: from getter */
    public final long getAq() {
        return this.aq;
    }

    /* renamed from: aa, reason: from getter */
    public final float getAr() {
        return this.ar;
    }

    /* renamed from: ab, reason: from getter */
    public final long getAp() {
        return this.ap;
    }

    /* renamed from: ac, reason: from getter */
    public final float getAo() {
        return this.ao;
    }

    /* renamed from: ad, reason: from getter */
    public final int getX() {
        return this.X;
    }

    public final Map<String, String> ae() {
        return this.L;
    }

    /* renamed from: af, reason: from getter */
    public final float getW() {
        return this.W;
    }

    public final void a(String str) {
        this.e = str;
    }

    /* renamed from: ag, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void a(boolean z) {
        this.b = z;
    }

    /* renamed from: ah, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    public final void b(long j) {
        this.g = j;
    }

    /* renamed from: ai, reason: from getter */
    public final long getG() {
        return this.g;
    }

    public final void c(long j) {
        this.h = j;
    }

    /* renamed from: aj, reason: from getter */
    public final long getH() {
        return this.h;
    }

    public final void b(boolean z) {
        this.c = z;
    }

    public final void d(long j) {
        this.f = j;
    }

    /* renamed from: ak, reason: from getter */
    public final long getF() {
        return this.f;
    }

    /* renamed from: al, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    public final void a(int i) {
        this.d = a.a(i);
    }

    public final void a(LiveMode liveMode) {
        this.d = a.a(liveMode);
    }

    public final void am() {
        this.d = "";
    }

    /* renamed from: an, reason: from getter */
    public final String getD() {
        return this.d;
    }

    public final boolean ao() {
        return kotlin.jvm.internal.l.a("vs_episode", this.d);
    }

    public final void ap() {
        this.i.getAndIncrement();
    }

    public final long aq() {
        return this.i.get();
    }

    /* compiled from: PerformanceCacheData.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/performance/PerformanceCacheData$Companion;", "", "()V", "convertRoomType", "", "type", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.performance.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        public final String a(int i) {
            return "video";
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a(LiveMode liveMode) {
            if (liveMode != null) {
                switch (k.a[liveMode.ordinal()]) {
                    case 1:
                        return "media";
                    case 2:
                        return "official";
                    case 3:
                        return LiveMode.SCENE_GAME;
                    case 4:
                        return LiveMode.SCENE_AUDIO;
                    case 5:
                        return "third_party";
                    case 6:
                        return "acquaintance";
                }
            }
            return "video";
        }
    }
}
