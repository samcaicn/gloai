package com.lynx.devtoolwrapper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.Toast;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxDevtoolGlobalHelper {
    private static final String TAG = "LynxDevtoolGlobalHelper";
    private Object bridge;
    private Method enableTelemetryDebug;
    private Map<String, String> mAppInfo;
    private Context mContext;
    private Method prepareRemoteDebug;
    private Method recordCommonResource;
    private Method recordDrawableResource;
    private Method recordImageResource;
    private Method registerCardListener;
    private boolean remoteDebugAvailable;
    private Method setAppInfo;
    private Method setContext;
    private Method shouldPrepareRemoteDebug;
    private Method showDebugView;
    private boolean telemetryAvailable;

    public static LynxDevtoolGlobalHelper getInstance() {
        return a.a;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a {
        private static final LynxDevtoolGlobalHelper a = new LynxDevtoolGlobalHelper();
    }

    private LynxDevtoolGlobalHelper() {
        this.remoteDebugAvailable = false;
        this.bridge = null;
        this.shouldPrepareRemoteDebug = null;
        this.prepareRemoteDebug = null;
        this.setContext = null;
        this.showDebugView = null;
        this.registerCardListener = null;
        this.setAppInfo = null;
        this.recordCommonResource = null;
        this.recordImageResource = null;
        this.recordDrawableResource = null;
        this.telemetryAvailable = false;
        this.enableTelemetryDebug = null;
        HashMap hashMap = new HashMap();
        this.mAppInfo = hashMap;
        hashMap.put("sdkVersion", LynxEnv.e().y());
        initTelemetry();
    }

    private boolean initRemoteDebugIfNecessary() {
        if (!LynxEnv.e().u()) {
            Context context = this.mContext;
            if (context != null) {
                Toast.makeText(context, "Lynx initialization not finished!", 0).show();
            }
            LLog.d(TAG, "liblynx.so not loaded!");
            return false;
        }
        if (this.remoteDebugAvailable) {
            return true;
        }
        try {
            Class forName = ZeusTransformUtils.forName("com.lynx.devtool.LynxGlobalDebugBridge", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Method method = forName.getMethod("getInstance", new Class[0]);
            this.shouldPrepareRemoteDebug = forName.getMethod("shouldPrepareRemoteDebug", String.class);
            this.prepareRemoteDebug = forName.getMethod("prepareRemoteDebug", String.class);
            this.setContext = forName.getMethod("setContext", Context.class);
            this.showDebugView = forName.getDeclaredMethod("showDebugView", ViewGroup.class);
            this.registerCardListener = forName.getDeclaredMethod("registerCardListener", glide.class);
            this.setAppInfo = forName.getDeclaredMethod("setAppInfo", Context.class, Map.class);
            this.recordCommonResource = forName.getDeclaredMethod("recordCommonResource", String.class, String.class);
            this.recordImageResource = forName.getDeclaredMethod("recordImageResource", String.class, Bitmap.class);
            this.recordDrawableResource = forName.getDeclaredMethod("recordDrawableResource", String.class, Drawable.class);
            this.bridge = method.invoke(null, new Object[0]);
            this.remoteDebugAvailable = true;
        } catch (ClassNotFoundException unused) {
            LLog.d(TAG, "Could not find LynxGlobalDebugBridge. Shall ignore this exception if expected.");
        } catch (IllegalAccessException e) {
            LLog.d(TAG, e.toString());
        } catch (NoSuchMethodException e2) {
            LLog.d(TAG, e2.toString());
        } catch (InvocationTargetException e3) {
            LLog.d(TAG, e3.toString());
        }
        return this.remoteDebugAvailable;
    }

    private void initTelemetry() {
        try {
            this.enableTelemetryDebug = ZeusTransformUtils.forName("com.lynx.devtool.helper.TelemetryConnector", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("enableTelemetryDebug", new Class[0]);
            this.telemetryAvailable = true;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        }
    }

    public void setAppInfo(Context context, Map<String, String> map) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<? extends String, ? extends String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 != null) {
            this.mAppInfo.putAll(map2);
        }
        if (initRemoteDebugIfNecessary()) {
            try {
                this.setAppInfo.invoke(this.bridge, context2, this.mAppInfo);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void setAppInfo(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        hashMap.put("App", str);
        hashMap.put("AppVersion", str2);
        setAppInfo(context2, hashMap);
    }

    @Deprecated
    public void setAppInfo(String str, String str2) {
        setAppInfo(null, str, str2);
    }

    public boolean isRemoteDebugAvailable() {
        return this.remoteDebugAvailable;
    }

    public boolean shouldPrepareRemoteDebug(String str) {
        if (!initRemoteDebugIfNecessary()) {
            return false;
        }
        try {
            return ((Boolean) ZeusTransformUtils.preCheckCast(this.shouldPrepareRemoteDebug.invoke(this.bridge, str), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return false;
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public boolean prepareRemoteDebug(String str) {
        if (!initRemoteDebugIfNecessary()) {
            return false;
        }
        if (!LynxEnv.e().l()) {
            Context context = this.mContext;
            if (context != null) {
                Toast.makeText(context, "Debugging not supported in this package", 0).show();
            }
            LLog.d(TAG, "Debugging not supported in this package");
            return false;
        }
        if (!LynxEnv.e().m()) {
            Context context2 = this.mContext;
            if (context2 != null) {
                Toast.makeText(context2, "Devtool not enabled, turn on the switch!", 0).show();
            }
            LLog.d(TAG, "Devtool not enabled, turn on the switch!");
            return false;
        }
        setAppInfo(this.mContext, (Map<String, String>) null);
        try {
            return ((Boolean) ZeusTransformUtils.preCheckCast(this.prepareRemoteDebug.invoke(this.bridge, str), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return false;
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public void setContext(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mContext = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (initRemoteDebugIfNecessary()) {
            try {
                this.setContext.invoke(this.bridge, context2);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void showDebugView(ViewGroup viewGroup) {
        if (initRemoteDebugIfNecessary()) {
            try {
                this.showDebugView.invoke(this.bridge, viewGroup);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void registerCardListener(f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (initRemoteDebugIfNecessary()) {
            try {
                this.registerCardListener.invoke(this.bridge, fVar2);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        }
    }

    public boolean isTelemetryAvailable() {
        return this.telemetryAvailable;
    }

    public void enableTelemetryDebug() {
        if (this.telemetryAvailable) {
            try {
                this.enableTelemetryDebug.invoke(null, new Object[0]);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void recordCommonResource(String str, String str2) {
        if (!LynxEnv.e().r() || str2 == null) {
            return;
        }
        try {
            this.recordCommonResource.invoke(this.bridge, str, str2);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }

    public void recordResourceWithImage(String str, Bitmap bitmap) {
        if (!LynxEnv.e().r() || bitmap == null) {
            return;
        }
        try {
            this.recordImageResource.invoke(this.bridge, str, bitmap);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }

    public void recordResourceWithDrawable(String str, Drawable drawable) {
        if (!LynxEnv.e().r() || drawable == null) {
            return;
        }
        try {
            this.recordDrawableResource.invoke(this.bridge, str, drawable);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }
}
