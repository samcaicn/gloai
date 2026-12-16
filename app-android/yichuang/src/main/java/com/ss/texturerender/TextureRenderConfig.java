package com.ss.texturerender;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TextureRenderConfig {
    private static final String TAG = "TR_TextureRenderConfig";
    private static ITextureRenderPluginLoader gPluginLoader;

    public static String getValue(int i) {
        return i != 24 ? "" : BuildConfig.VERSION_NAME;
    }

    public static void setClassLoaderCallback(ITextureRenderPluginLoader iTextureRenderPluginLoader) {
        ITextureRenderPluginLoader iTextureRenderPluginLoader2 = (ITextureRenderPluginLoader) ZeusTransformUtils.wrapperContextForParams(iTextureRenderPluginLoader, ITextureRenderPluginLoader.class, "com.byted.broadcast.lite");
        TextureRenderLog.d(TAG, "setClassLoaderCallback");
        gPluginLoader = iTextureRenderPluginLoader2;
    }

    public static ClassLoader getClassLoader(int i) {
        ITextureRenderPluginLoader iTextureRenderPluginLoader = gPluginLoader;
        if (iTextureRenderPluginLoader != null) {
            return iTextureRenderPluginLoader.loadPlugin(i);
        }
        return null;
    }
}
