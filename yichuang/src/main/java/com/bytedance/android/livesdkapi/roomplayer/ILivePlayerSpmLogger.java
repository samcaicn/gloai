package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: ILivePlayerSpmLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&JD\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052(\b\u0002\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&JN\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052(\b\u0002\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\f2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0005H&JD\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052(\b\u0002\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&JD\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052(\b\u0002\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&JD\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052(\b\u0002\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&JD\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052(\b\u0002\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&JD\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052(\b\u0002\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;", "", "logAudio", "", "msg", "", "simple", "", "logCallStack", "logLifeCycle", "extras", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "logPlayerClient", "subTag", "logPlayerClientEventHub", "logPlayerException", "logPlayerMonitor", "logPlayerView", "logPlayerWidget", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerSpmLogger {
    void logAudio(String msg, boolean simple);

    void logCallStack(String msg);

    void logLifeCycle(String msg, HashMap<String, Object> extras, boolean simple);

    void logPlayerClient(String msg, HashMap<String, Object> extras, boolean simple, String subTag);

    void logPlayerClientEventHub(String msg, HashMap<String, Object> extras, boolean simple);

    void logPlayerException(String msg, HashMap<String, Object> extras, boolean simple);

    void logPlayerMonitor(String msg, HashMap<String, Object> extras, boolean simple);

    void logPlayerView(String msg, HashMap<String, Object> extras, boolean simple);

    void logPlayerWidget(String msg, HashMap<String, Object> extras, boolean simple);

    /* compiled from: ILivePlayerSpmLogger.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logPlayerClient$default(ILivePlayerSpmLogger iLivePlayerSpmLogger, String str, HashMap hashMap, boolean z, String str2, int i, Object obj) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logPlayerClient");
            }
            if ((i & 2) != 0) {
                hashMap = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                str2 = "";
            }
            iLivePlayerSpmLogger2.logPlayerClient(str, hashMap, z, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logLifeCycle$default(ILivePlayerSpmLogger iLivePlayerSpmLogger, String str, HashMap hashMap, boolean z, int i, Object obj) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logLifeCycle");
            }
            if ((i & 2) != 0) {
                hashMap = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if ((i & 4) != 0) {
                z = false;
            }
            iLivePlayerSpmLogger2.logLifeCycle(str, hashMap, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logPlayerClientEventHub$default(ILivePlayerSpmLogger iLivePlayerSpmLogger, String str, HashMap hashMap, boolean z, int i, Object obj) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logPlayerClientEventHub");
            }
            if ((i & 2) != 0) {
                hashMap = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if ((i & 4) != 0) {
                z = false;
            }
            iLivePlayerSpmLogger2.logPlayerClientEventHub(str, hashMap, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logPlayerView$default(ILivePlayerSpmLogger iLivePlayerSpmLogger, String str, HashMap hashMap, boolean z, int i, Object obj) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logPlayerView");
            }
            if ((i & 2) != 0) {
                hashMap = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if ((i & 4) != 0) {
                z = false;
            }
            iLivePlayerSpmLogger2.logPlayerView(str, hashMap, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logPlayerWidget$default(ILivePlayerSpmLogger iLivePlayerSpmLogger, String str, HashMap hashMap, boolean z, int i, Object obj) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logPlayerWidget");
            }
            if ((i & 2) != 0) {
                hashMap = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if ((i & 4) != 0) {
                z = false;
            }
            iLivePlayerSpmLogger2.logPlayerWidget(str, hashMap, z);
        }

        public static /* synthetic */ void logAudio$default(ILivePlayerSpmLogger iLivePlayerSpmLogger, String str, boolean z, int i, Object obj) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logAudio");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            iLivePlayerSpmLogger2.logAudio(str, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logPlayerMonitor$default(ILivePlayerSpmLogger iLivePlayerSpmLogger, String str, HashMap hashMap, boolean z, int i, Object obj) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logPlayerMonitor");
            }
            if ((i & 2) != 0) {
                hashMap = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if ((i & 4) != 0) {
                z = false;
            }
            iLivePlayerSpmLogger2.logPlayerMonitor(str, hashMap, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logPlayerException$default(ILivePlayerSpmLogger iLivePlayerSpmLogger, String str, HashMap hashMap, boolean z, int i, Object obj) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logPlayerException");
            }
            if ((i & 2) != 0) {
                hashMap = (HashMap) ZeusTransformUtils.preCheckCast((Object) null, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if ((i & 4) != 0) {
                z = false;
            }
            iLivePlayerSpmLogger2.logPlayerException(str, hashMap, z);
        }

        public static /* synthetic */ void logCallStack$default(ILivePlayerSpmLogger iLivePlayerSpmLogger, String str, int i, Object obj) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logCallStack");
            }
            if ((i & 1) != 0) {
                str = "";
            }
            iLivePlayerSpmLogger2.logCallStack(str);
        }
    }
}
