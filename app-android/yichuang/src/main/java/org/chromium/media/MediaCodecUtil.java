package org.chromium.media;

import J.N;
import WV.AbstractC0341Ne;
import WV.PB;
import WV.RB;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Locale;
import java.util.NoSuchElementException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MediaCodecUtil {
    public static boolean a(MediaCodec mediaCodec, String str) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        if (mediaCodec == null) {
            return false;
        }
        try {
            MediaCodecInfo codecInfo = mediaCodec.getCodecInfo();
            if (!codecInfo.isEncoder() && (capabilitiesForType = codecInfo.getCapabilitiesForType(str)) != null) {
                if (capabilitiesForType.isFeatureSupported("adaptive-playback")) {
                    return true;
                }
            }
            return false;
        } catch (IllegalArgumentException e) {
            Log.e("cr_MediaCodecUtil", "Cannot retrieve codec information", e);
            return false;
        }
    }

    public static PB b(String str, int i, MediaCrypto mediaCrypto) {
        PB pb = new PB();
        if (!N.ZO(11, str)) {
            Log.e("cr_MediaCodecUtil", "Decoder for type " + str + " is not supported on this device");
            return pb;
        }
        try {
        } catch (Exception e) {
            Log.e("cr_MediaCodecUtil", "Failed to create MediaCodec: " + str + ", codecType: " + i, e);
            pb.a = null;
        }
        if ((str.startsWith("video") && i == 1) || (str.startsWith("audio") && mediaCrypto != null && mediaCrypto.requiresSecureDecoderComponent(str))) {
            String defaultCodecName = getDefaultCodecName(str, 0, false, false);
            if (!defaultCodecName.equals("")) {
                MediaCodec createByCodecName = MediaCodec.createByCodecName(defaultCodecName);
                pb.b = a(createByCodecName, str);
                createByCodecName.release();
                pb.a = MediaCodec.createByCodecName(defaultCodecName.concat(".secure"));
                return pb;
            }
            return pb;
        }
        if (i == 2) {
            pb.a = MediaCodec.createByCodecName(getDefaultCodecName(str, 0, true, false));
        } else if (str.equals("audio/raw")) {
            pb.a = MediaCodec.createByCodecName("OMX.google.raw.decoder");
        } else {
            pb.a = MediaCodec.createDecoderByType(str);
        }
        pb.b = a(pb.a, str);
        return pb;
    }

    public static PB c(String str) {
        PB pb = new PB();
        Integer d = d(str);
        if (d != null) {
            try {
                pb.a = MediaCodec.createEncoderByType(str);
                int i = 0;
                pb.b = false;
                int intValue = d.intValue();
                if (intValue != 0 && intValue != 1 && intValue != 2) {
                    if (intValue != 4 && intValue != 5 && intValue != 6 && intValue != 7) {
                        throw new IllegalArgumentException("Invalid HWEncoder decoder parameter.");
                    }
                    i = 1;
                }
                pb.c = i;
                return pb;
            } catch (Exception e) {
                Log.e("cr_MediaCodecUtil", "Failed to create MediaCodec: " + str, e);
            }
        }
        return pb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean canDecode(String str, boolean z) {
        int i;
        Object[] objArr;
        int i2;
        MediaCodecInfo codecInfoAt;
        if (!N.ZO(11, str)) {
            Log.e("cr_MediaCodecUtil", "Decoder for type " + str + " is not supported on this device");
            return false;
        }
        RB rb = new RB();
        if (rb.a != null) {
            int i3 = 0;
            while (true) {
                MediaCodecInfo[] mediaCodecInfoArr = rb.a;
                if (mediaCodecInfoArr != null) {
                    i = mediaCodecInfoArr.length;
                } else {
                    try {
                        i = MediaCodecList.getCodecCount();
                    } catch (RuntimeException unused) {
                        i = 0;
                    }
                }
                if (i3 < i) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (objArr != true) {
                    break;
                }
                MediaCodecInfo[] mediaCodecInfoArr2 = rb.a;
                if (mediaCodecInfoArr2 != null) {
                    i2 = mediaCodecInfoArr2.length;
                } else {
                    try {
                        i2 = MediaCodecList.getCodecCount();
                    } catch (RuntimeException unused2) {
                        i2 = 0;
                    }
                }
                if (i3 != i2) {
                    int i4 = i3 + 1;
                    MediaCodecInfo[] mediaCodecInfoArr3 = rb.a;
                    if (mediaCodecInfoArr3 != null) {
                        codecInfoAt = mediaCodecInfoArr3[i3];
                    } else {
                        codecInfoAt = MediaCodecList.getCodecInfoAt(i3);
                    }
                    if (!codecInfoAt.isEncoder()) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                            if (capabilitiesForType != null) {
                                if (z) {
                                    if (capabilitiesForType.isFeatureSupported("secure-playback")) {
                                        break;
                                    }
                                }
                                if (!z && !capabilitiesForType.isFeatureRequired("secure-playback")) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        } catch (IllegalArgumentException unused3) {
                            continue;
                        }
                    }
                    i3 = i4;
                } else {
                    throw new NoSuchElementException();
                }
            }
        } else {
            MediaCodec mediaCodec = b(str, z ? 1 : 0, null).a;
            if (mediaCodec != null) {
                try {
                    mediaCodec.release();
                    return true;
                } catch (IllegalStateException e) {
                    Log.e("cr_MediaCodecUtil", "Cannot release media codec", e);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ae, code lost:
    
        if (r5.startsWith("omx." + r6 + ".") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c5, code lost:
    
        if (r5.startsWith("c2." + r6 + ".") == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f1, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c7, code lost:
    
        r6 = android.os.Build.VERSION.SDK_INT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c9, code lost:
    
        switch(r2) {
            case 0: goto L66;
            case 1: goto L66;
            case 2: goto L66;
            case 3: goto L66;
            case 4: goto L66;
            case 5: goto L65;
            case 6: goto L66;
            case 7: goto L64;
            default: goto L63;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00cc, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d6, code lost:
    
        if (r6 >= r7) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d8, code lost:
    
        android.util.Log.w("cr_MediaCodecUtil", "Codec " + r5 + " is disabled due to SDK version " + r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f9, code lost:
    
        return java.lang.Integer.valueOf(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ce, code lost:
    
        r7 = 30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d1, code lost:
    
        r7 = 27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d4, code lost:
    
        r7 = 24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer d(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.media.MediaCodecUtil.d(java.lang.String):java.lang.Integer");
    }

    public static boolean e(MediaCodecInfo mediaCodecInfo) {
        if (mediaCodecInfo.isHardwareAccelerated() && !mediaCodecInfo.isSoftwareOnly()) {
            String lowerCase = mediaCodecInfo.getName().toLowerCase(Locale.ROOT);
            if (!lowerCase.startsWith("omx.google.") && !lowerCase.startsWith("c2.android.") && !lowerCase.contains(".sw.dec") && !lowerCase.contains(".sw.enc")) {
                return false;
            }
        }
        return true;
    }

    public static String getDefaultCodecName(String str, int i, boolean z, boolean z2) {
        int i2;
        boolean z3;
        String str2;
        int i3;
        MediaCodecInfo codecInfoAt;
        RB rb = new RB();
        int i4 = 0;
        while (true) {
            MediaCodecInfo[] mediaCodecInfoArr = rb.a;
            if (mediaCodecInfoArr != null) {
                i2 = mediaCodecInfoArr.length;
            } else {
                try {
                    i2 = MediaCodecList.getCodecCount();
                } catch (RuntimeException unused) {
                    i2 = 0;
                }
            }
            if (i4 < i2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                MediaCodecInfo[] mediaCodecInfoArr2 = rb.a;
                if (mediaCodecInfoArr2 != null) {
                    i3 = mediaCodecInfoArr2.length;
                } else {
                    try {
                        i3 = MediaCodecList.getCodecCount();
                    } catch (RuntimeException unused2) {
                        i3 = 0;
                    }
                }
                if (i4 != i3) {
                    int i5 = i4 + 1;
                    MediaCodecInfo[] mediaCodecInfoArr3 = rb.a;
                    if (mediaCodecInfoArr3 != null) {
                        codecInfoAt = mediaCodecInfoArr3[i4];
                    } else {
                        codecInfoAt = MediaCodecList.getCodecInfoAt(i4);
                    }
                    if (codecInfoAt.isEncoder() == i) {
                        boolean e = e(codecInfoAt);
                        if ((!z || e) && (!z2 || !e)) {
                            for (String str3 : codecInfoAt.getSupportedTypes()) {
                                if (str3.equalsIgnoreCase(str)) {
                                    return codecInfoAt.getName();
                                }
                            }
                        }
                    }
                    i4 = i5;
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                if (i == 1) {
                    str2 = "Encoder";
                } else {
                    str2 = "Decoder";
                }
                Log.e("cr_MediaCodecUtil", str2 + " for type " + str + " is not supported on this device [requireSoftware=" + z + ", requireHardware=" + z2 + "].");
                return "";
            }
        }
    }

    public static int[] getEncoderColorFormatsForMime(String str) {
        int i;
        boolean z;
        int i2;
        MediaCodecInfo codecInfoAt;
        RB rb = new RB();
        int i3 = 0;
        while (true) {
            MediaCodecInfo[] mediaCodecInfoArr = rb.a;
            if (mediaCodecInfoArr != null) {
                i = mediaCodecInfoArr.length;
            } else {
                try {
                    i = MediaCodecList.getCodecCount();
                } catch (RuntimeException unused) {
                    i = 0;
                }
            }
            if (i3 < i) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                MediaCodecInfo[] mediaCodecInfoArr2 = rb.a;
                if (mediaCodecInfoArr2 != null) {
                    i2 = mediaCodecInfoArr2.length;
                } else {
                    try {
                        i2 = MediaCodecList.getCodecCount();
                    } catch (RuntimeException unused2) {
                        i2 = 0;
                    }
                }
                if (i3 != i2) {
                    int i4 = i3 + 1;
                    MediaCodecInfo[] mediaCodecInfoArr3 = rb.a;
                    if (mediaCodecInfoArr3 != null) {
                        codecInfoAt = mediaCodecInfoArr3[i3];
                    } else {
                        codecInfoAt = MediaCodecList.getCodecInfoAt(i3);
                    }
                    if (codecInfoAt.isEncoder()) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(str)) {
                                try {
                                    return codecInfoAt.getCapabilitiesForType(str2).colorFormats;
                                } catch (IllegalArgumentException unused3) {
                                    continue;
                                }
                            }
                        }
                    }
                    i3 = i4;
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                return null;
            }
        }
    }

    public static Object[] getSupportedCodecProfileLevels() {
        int i;
        boolean z;
        int i2;
        MediaCodecInfo codecInfoAt;
        ArrayList arrayList = new ArrayList();
        RB rb = new RB();
        int i3 = 0;
        while (true) {
            MediaCodecInfo[] mediaCodecInfoArr = rb.a;
            if (mediaCodecInfoArr != null) {
                i = mediaCodecInfoArr.length;
            } else {
                try {
                    i = MediaCodecList.getCodecCount();
                } catch (RuntimeException unused) {
                    i = 0;
                }
            }
            if (i3 < i) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                MediaCodecInfo[] mediaCodecInfoArr2 = rb.a;
                if (mediaCodecInfoArr2 != null) {
                    i2 = mediaCodecInfoArr2.length;
                } else {
                    try {
                        i2 = MediaCodecList.getCodecCount();
                    } catch (RuntimeException unused2) {
                        i2 = 0;
                    }
                }
                if (i3 != i2) {
                    int i4 = i3 + 1;
                    MediaCodecInfo[] mediaCodecInfoArr3 = rb.a;
                    if (mediaCodecInfoArr3 != null) {
                        codecInfoAt = mediaCodecInfoArr3[i3];
                    } else {
                        codecInfoAt = MediaCodecList.getCodecInfoAt(i3);
                    }
                    for (String str : codecInfoAt.getSupportedTypes()) {
                        if (!N.ZO(11, str)) {
                            Log.w("cr_MediaCodecUtil", "Decoder for type " + str + " disabled on this device");
                        } else {
                            try {
                                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecInfoAt.getCapabilitiesForType(str).profileLevels) {
                                    try {
                                        final int a = AbstractC0341Ne.a(str);
                                        final int c = AbstractC0341Ne.c(a, codecProfileLevel.profile);
                                        final int b = AbstractC0341Ne.b(a, codecProfileLevel.level);
                                        arrayList.add(new Object(a, c, b) { // from class: org.chromium.media.CodecProfileLevelList$CodecProfileLevelAdapter
                                            public final int a;
                                            public final int b;
                                            public final int c;

                                            {
                                                this.a = a;
                                                this.b = c;
                                                this.c = b;
                                            }

                                            public final int getCodec() {
                                                return this.a;
                                            }

                                            public final int getLevel() {
                                                return this.c;
                                            }

                                            public final int getProfile() {
                                                return this.b;
                                            }
                                        });
                                    } catch (CodecProfileLevelList$UnsupportedCodecProfileException unused3) {
                                    }
                                }
                            } catch (IllegalArgumentException unused4) {
                            }
                        }
                    }
                    i3 = i4;
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                return arrayList.toArray();
            }
        }
    }

    public static boolean isEncoderSupportedByDevice(String str) {
        if (d(str) != null) {
            return true;
        }
        return false;
    }

    public static boolean isSetOutputSurfaceSupported() {
        String str = Build.HARDWARE;
        if (!str.equalsIgnoreCase("hi6210sft") && !str.equalsIgnoreCase("hi6250")) {
            return true;
        }
        return false;
    }
}
