package com.ss.ttm.player;

import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TTPlayerLibLoader {
    private static final int DEGRADED_VERSION = 2925;
    private static final String TAG = "TTPlayerLibLoader";
    private static ILibraryLoader mDebugLibraryLoader;
    private static ILibraryLoader mLibraryLoader;
    private static ILibraryLoader mDefaultLibLoader = new DefaultLibraryLoader();
    private static boolean mLibraryLoaded = false;
    private static boolean IsErrored = false;
    private static String mErrorInfo = null;
    private static int mVersion = 0;

    private static boolean loadPlayerlibrary(String str) {
        String str2;
        try {
            TTPlayerConfiger.setLibraryName("lib" + str + ".so");
            TTPlayerConfiger.checkDebugTTPlayerLib();
            str2 = TTPlayerConfiger.getPlayerLibraryPath();
            if (str2 != null && !new File(str2).exists()) {
                str2 = null;
            }
            if (str2 != null) {
                if (mDebugLibraryLoader != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str2);
                    Log.d(TAG, "load library path = " + str2);
                    mDebugLibraryLoader.onLoadNativeLibs(arrayList);
                } else {
                    System.load(str2);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            mErrorInfo = "load path library error." + th.toString();
            str2 = null;
        }
        if (str2 == null) {
            try {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str);
                loadLibs(arrayList2, true);
                mErrorInfo = null;
            } catch (Throwable unused) {
                Log.e(TAG, "load lib failed name = " + str);
                return false;
            }
        }
        return true;
    }

    public static final synchronized void loadLibrary() {
        synchronized (TTPlayerLibLoader.class) {
            try {
                if (mVersion == 0) {
                    mVersion = TTPlayerConfiger.getValue(13, 0) / 1000;
                }
                boolean z = mVersion == DEGRADED_VERSION;
                if (TTPlayerConfiger.getValue(3, false)) {
                    if (!z) {
                        if (!TTPlayerConfiger.getValue(30, false)) {
                            System.loadLibrary("c++_shared");
                        }
                        if (!TTPlayerConfiger.getValue(28, false)) {
                            loadPlayerlibrary("ttcrypto");
                            loadPlayerlibrary("ttboringssl");
                        }
                        loadPlayerlibrary("ttffmpeg");
                    }
                    if (TTPlayerConfiger.getValue(29, false)) {
                        if (!loadPlayerlibrary("ttmplayerbeta")) {
                            IsErrored = loadPlayerlibrary("ttmplayer") ? false : true;
                        }
                    } else if (!loadPlayerlibrary("ttmplayer")) {
                        IsErrored = true;
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (!z) {
                        if (!TTPlayerConfiger.getValue(30, false)) {
                            arrayList.add("c++_shared");
                        }
                        if (!TTPlayerConfiger.getValue(28, false)) {
                            arrayList.add("ttcrypto");
                            arrayList.add("ttboringssl");
                        }
                        arrayList.add("ttffmpeg");
                    }
                    if (TTPlayerConfiger.getValue(29, false)) {
                        boolean z2 = !loadLibs(arrayList, false);
                        IsErrored = z2;
                        if (!z2) {
                            arrayList.clear();
                            arrayList.add("ttmplayerbeta");
                            boolean z3 = !loadLibs(arrayList, true);
                            IsErrored = z3;
                            if (z3) {
                                arrayList.clear();
                                arrayList.add("ttmplayer");
                                IsErrored = loadLibs(arrayList, true) ? false : true;
                            }
                        }
                    } else {
                        arrayList.add("ttmplayer");
                        IsErrored = loadLibs(arrayList, false) ? false : true;
                    }
                }
            } catch (Throwable th) {
                IsErrored = true;
                th.printStackTrace();
                mErrorInfo = "load default library error." + th.toString();
            }
        }
    }

    public static boolean isError() {
        return IsErrored;
    }

    public static String getErrorInfo() {
        return mErrorInfo;
    }

    public static final void setLibraryLoader(ILibraryLoader iLibraryLoader) {
        mLibraryLoader = (ILibraryLoader) ZeusTransformUtils.wrapperContextForParams(iLibraryLoader, ILibraryLoader.class, "com.byted.broadcast.lite");
    }

    public static final void setDebugLibraryLoader(ILibraryLoader iLibraryLoader) {
        mDebugLibraryLoader = (ILibraryLoader) ZeusTransformUtils.wrapperContextForParams(iLibraryLoader, ILibraryLoader.class, "com.byted.broadcast.lite");
    }

    private static boolean loadLibs(List<String> list, boolean z) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        boolean z2 = mLibraryLoaded;
        if ((!z) && z2) {
            return z2;
        }
        ILibraryLoader iLibraryLoader = mLibraryLoader;
        if (iLibraryLoader != null) {
            try {
                mLibraryLoaded = iLibraryLoader.onLoadNativeLibs(list2);
            } catch (Throwable th) {
                mErrorInfo = th.getMessage();
            }
        } else {
            mLibraryLoaded = mDefaultLibLoader.onLoadNativeLibs(list2);
        }
        return mLibraryLoaded;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class DefaultLibraryLoader implements ILibraryLoader {
        private DefaultLibraryLoader() {
        }

        @Override // com.ss.ttm.player.ILibraryLoader
        public boolean onLoadNativeLibs(List<String> list) {
            Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                try {
                    System.loadLibrary(str);
                    Log.d(TTPlayerLibLoader.TAG, "load " + str + " done");
                } catch (Throwable th) {
                    String unused = TTPlayerLibLoader.mErrorInfo = th.getMessage();
                    Log.d(TTPlayerLibLoader.TAG, "load lib failed = " + str + ",error:" + TTPlayerLibLoader.mErrorInfo);
                    return false;
                }
            }
            return true;
        }
    }
}
