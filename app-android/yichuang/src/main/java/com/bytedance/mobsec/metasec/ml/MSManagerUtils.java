package com.bytedance.mobsec.metasec.ml;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.b;
import ms.bd.c.c3;
import ms.bd.c.d2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MSManagerUtils {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class MSBusinessHelper {
        private byte[] data;
        private int event;
        private int type;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static class MSBpEvent {
            public static final int _1f137e7ca8e2b6875b5ff7e05434a31c = 1;
            public static final int _e4589bc87b7549ba5e7875168dd20ddd = 0;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static class MSBpType {
            public static final int _196e216d4eb8fae8f995f75bc16112c2 = 0;
            public static final int _bd7fe0e9fad446f93311fad566672b69 = 1;
        }

        public MSBusinessHelper(int i, int i2, byte[] bArr) {
            a(i, i2, bArr);
        }

        private void a(int i, int i2, byte[] bArr) {
            this.type = i;
            this.event = i2;
            this.data = bArr;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ScenePageNameCallback {
        int getScenePageName();
    }

    private MSManagerUtils() {
    }

    public static synchronized MSManager get(String str) {
        MSManager mSManager;
        synchronized (MSManagerUtils.class) {
            d2.a a = d2.a(str);
            mSManager = a != null ? new MSManager(a) : null;
        }
        return mSManager;
    }

    public static synchronized boolean init(Context context, MSConfig mSConfig) {
        boolean a;
        synchronized (MSManagerUtils.class) {
            a = d2.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), mSConfig.a(), "metasec_ml", (String) null);
        }
        return a;
    }

    public static void pause() {
        int i = d2.a;
        b.a(67108868);
    }

    public static int registerScenePageNameCallback(int i, ScenePageNameCallback scenePageNameCallback) {
        return c3.a(i, (ScenePageNameCallback) ZeusTransformUtils.wrapperContextForParams(scenePageNameCallback, ScenePageNameCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void resume() {
        int i = d2.a;
        b.a(67108869);
    }

    public static String versionInfo() {
        int i = d2.a;
        return (String) ZeusTransformUtils.preCheckCast(b.a(67108867), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
