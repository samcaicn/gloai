package com.cdv.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Path;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.util.Log;
import cn.sharesdk.framework.InnerShareParams;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.faceunity.param.MakeupParamHelper;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvAndroidUtils {
    private static final String TAG = "Meicam";

    public static int GetLevelSupportedFromProfile(String str, MediaCodecInfo mediaCodecInfo, int i) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        int i2;
        if (mediaCodecInfo == null) {
            return -1;
        }
        try {
            capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (capabilitiesForType == null) {
            return -1;
        }
        int i3 = 0;
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
            if (codecProfileLevel.profile == i && (i2 = codecProfileLevel.level) > i3) {
                i3 = i2;
            }
        }
        MediaCodecInfo.CodecCapabilities createFromProfileLevel = Build.VERSION.SDK_INT >= 21 ? MediaCodecInfo.CodecCapabilities.createFromProfileLevel(str, i, i3) : null;
        if (createFromProfileLevel == null) {
            return -1;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = createFromProfileLevel.profileLevels;
        if (codecProfileLevelArr.length > 0) {
            return codecProfileLevelArr[0].level;
        }
        return -1;
    }

    public static Path createGraphicsPathFromByteBuffers(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i) {
        try {
            byteBuffer2.position(0);
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
            Path path = new Path();
            for (int i2 = 0; i2 < i; i2++) {
                byte b = byteBuffer.get(i2);
                if (b == 0) {
                    path.moveTo(byteBuffer2.getFloat(), byteBuffer2.getFloat());
                } else if (b == 1) {
                    path.lineTo(byteBuffer2.getFloat(), byteBuffer2.getFloat());
                } else if (b == 2) {
                    path.quadTo(byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat());
                } else if (b == 3) {
                    path.cubicTo(byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat(), byteBuffer2.getFloat());
                }
            }
            return path;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static MediaExtractor createMediaExtractorFromMediaFilePath(Context context, String str) {
        MediaExtractor mediaExtractor;
        try {
            mediaExtractor = new MediaExtractor();
        } catch (Exception e2) {
            e = e2;
            mediaExtractor = null;
        }
        try {
            if (str.startsWith("content://")) {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(str), "r");
                mediaExtractor.setDataSource(openFileDescriptor.getFileDescriptor());
                openFileDescriptor.close();
            } else if (str.startsWith("assets:/")) {
                AssetFileDescriptor openFd = context.getAssets().openFd(str.substring(8));
                mediaExtractor.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
                openFd.close();
            } else {
                mediaExtractor.setDataSource(str);
            }
            return mediaExtractor;
        } catch (Exception e3) {
            e = e3;
            Log.e(TAG, BuildConfig.FLAVOR + e.getMessage());
            e.printStackTrace();
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
            return null;
        }
    }

    public static MediaMuxer createMediaMuxerFromContentUrl(Context context, String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(str), "rwt");
            MediaMuxer mediaMuxer = new MediaMuxer(openFileDescriptor.getFileDescriptor(), 0);
            openFileDescriptor.close();
            return mediaMuxer;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static boolean displayIsSupportHDR(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        try {
            int[] supportedHdrTypes = ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0).getHdrCapabilities().getSupportedHdrTypes();
            if (supportedHdrTypes.length == 0) {
                return false;
            }
            for (int i : supportedHdrTypes) {
                Log.d(TAG, "Display support HDR Type:" + i);
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static float getDisplayHDRMaxLuminance(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return 0.0f;
        }
        try {
            return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0).getHdrCapabilities().getDesiredMaxLuminance();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0f;
        }
    }

    public static float getDisplayHDRMinLuminance(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return 0.0f;
        }
        try {
            return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0).getHdrCapabilities().getDesiredMinLuminance();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0f;
        }
    }

    public static double getMaxFPSOfVideoResolution(String str, boolean z, int i, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        try {
            int codecCount = MediaCodecList.getCodecCount();
            for (int i4 = 0; i4 < codecCount; i4++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i4);
                if (codecInfoAt.isEncoder() == z) {
                    if (i3 < 18) {
                        return MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW;
                    }
                    codecInfoAt.getName();
                    for (String str2 : codecInfoAt.getSupportedTypes()) {
                        if (!str2.startsWith("audio/")) {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str2);
                            if (i3 >= 21) {
                                return capabilitiesForType.getVideoCapabilities().getSupportedFrameRatesFor(i, i2).getUpper().doubleValue();
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW;
    }

    public static String getMimeTypeFromContentUrl(Context context, String str) {
        try {
            return context.getContentResolver().getType(Uri.parse(str));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static long getSystemMemorySizeInBytes(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(InnerShareParams.ACTIVITY);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    public static int openFdForContentUrl(Context context, String str, String str2) {
        try {
            return context.getContentResolver().openFileDescriptor(Uri.parse(str), str2).detachFd();
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public static AssetFileDescriptor openFileDescriptorFromAsset(Context context, String str) {
        try {
            return context.getAssets().openFd(str.substring(8));
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            return null;
        }
    }

    public static ParcelFileDescriptor openFileDescriptorFromContentUri(Context context, String str, String str2) {
        try {
            return context.getContentResolver().openFileDescriptor(Uri.parse(str), str2);
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            return null;
        }
    }

    public static boolean setCurrentThreadPriority(int i) {
        try {
            Process.setThreadPriority(i);
            return true;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return false;
        }
    }

    public static void setThreadPriority() {
        Process.setThreadPriority(-2);
    }
}
