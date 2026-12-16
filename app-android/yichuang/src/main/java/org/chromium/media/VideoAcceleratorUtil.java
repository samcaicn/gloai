package org.chromium.media;

import WV.AbstractC0341Ne;
import WV.C0906dY;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class VideoAcceleratorUtil {
    public static final String[] a = {"video/x-vnd.on2.vp8", "video/x-vnd.on2.vp9", "video/av01", "video/avc", "video/hevc"};
    public static final String[] b = {"video/x-vnd.on2.vp8", "video/x-vnd.on2.vp9", "video/av01", "video/avc", "video/hevc", "video/dolby-vision"};
    public static final Set c;
    public static final C0906dY[] d;

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public final class SupportedProfileAdapter {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public boolean i;
        public boolean j;
        public String k;
        public boolean l;
        public boolean m;
        public boolean n;
        public int o;

        public final int getLevel() {
            return this.b;
        }

        public final int getMaxFramerateDenominator() {
            return this.h;
        }

        public final int getMaxFramerateNumerator() {
            return this.g;
        }

        public final int getMaxHeight() {
            return this.d;
        }

        public final int getMaxNumberOfTemporalLayers() {
            return this.o;
        }

        public final int getMaxWidth() {
            return this.c;
        }

        public final int getMinHeight() {
            return this.f;
        }

        public final int getMinWidth() {
            return this.e;
        }

        public final String getName() {
            return this.k;
        }

        public final int getProfile() {
            return this.a;
        }

        public final boolean isSoftwareCodec() {
            return this.l;
        }

        public final boolean requiresSecurePlayback() {
            return this.n;
        }

        public final boolean supportsCbr() {
            return this.i;
        }

        public final boolean supportsSecurePlayback() {
            return this.m;
        }

        public final boolean supportsVbr() {
            return this.j;
        }
    }

    static {
        Object[] objArr = {"c2.qti.avc.encoder", "c2.exynos.h264.encoder"};
        HashSet hashSet = new HashSet(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            if (!hashSet.add(obj)) {
                throw new IllegalArgumentException("duplicate element: " + obj);
            }
        }
        c = Collections.unmodifiableSet(hashSet);
        d = new C0906dY[]{new C0906dY(320, 180), new C0906dY(640, 360), new C0906dY(1280, 720), new C0906dY(1920, 1080), new C0906dY(2560, 1440), new C0906dY(3840, 2160), new C0906dY(5120, 2880), new C0906dY(7680, 4320)};
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0260  */
    /* JADX WARN: Type inference failed for: r9v3, types: [org.chromium.media.VideoAcceleratorUtil$SupportedProfileAdapter, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4, types: [org.chromium.media.VideoAcceleratorUtil$SupportedProfileAdapter, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.chromium.media.VideoAcceleratorUtil.SupportedProfileAdapter[] getSupportedDecoderProfiles() {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.media.VideoAcceleratorUtil.getSupportedDecoderProfiles():org.chromium.media.VideoAcceleratorUtil$SupportedProfileAdapter[]");
    }

    /* JADX WARN: Type inference failed for: r7v5, types: [org.chromium.media.VideoAcceleratorUtil$SupportedProfileAdapter, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [org.chromium.media.VideoAcceleratorUtil$SupportedProfileAdapter, java.lang.Object] */
    public static SupportedProfileAdapter[] getSupportedEncoderProfiles() {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        int[] iArr;
        int length;
        int i;
        MediaCodecInfo[] mediaCodecInfoArr;
        String[] strArr;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i5;
        ArrayList arrayList3;
        String str;
        int i6;
        int i7;
        try {
            int i8 = 0;
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            String[] strArr2 = a;
            int i9 = 0;
            while (i9 < 5) {
                String str2 = strArr2[i9];
                int length2 = codecInfos.length;
                int i10 = i8;
                while (i10 < length2) {
                    MediaCodecInfo mediaCodecInfo = codecInfos[i10];
                    if (!mediaCodecInfo.isAlias() && mediaCodecInfo.isEncoder() && (mediaCodecInfo.isHardwareAccelerated() || str2.equalsIgnoreCase("video/avc"))) {
                        try {
                            capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                            iArr = capabilitiesForType.colorFormats;
                            length = iArr.length;
                        } catch (IllegalArgumentException unused) {
                        }
                        for (i = i8; i < length; i++) {
                            if (iArr[i] == 21) {
                                MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
                                boolean isBitrateModeSupported = encoderCapabilities.isBitrateModeSupported(2);
                                boolean isBitrateModeSupported2 = encoderCapabilities.isBitrateModeSupported(1);
                                MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                                Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                                int i11 = 1;
                                Range<Integer> supportedHeightsFor = videoCapabilities.getSupportedHeightsFor(supportedWidths.getUpper().intValue());
                                mediaCodecInfoArr = codecInfos;
                                int intValue = supportedWidths.getLower().intValue();
                                strArr = strArr2;
                                int intValue2 = supportedHeightsFor.getLower().intValue();
                                i2 = i9;
                                i3 = length2;
                                ArrayList arrayList6 = new ArrayList(Arrays.asList(d));
                                arrayList6.add(new C0906dY(supportedWidths.getUpper().intValue(), supportedHeightsFor.getUpper().intValue()));
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                int widthAlignment = videoCapabilities.getWidthAlignment();
                                int heightAlignment = videoCapabilities.getHeightAlignment();
                                i4 = i10;
                                int size = arrayList6.size();
                                int i12 = 0;
                                while (i12 < size) {
                                    Object obj = arrayList6.get(i12);
                                    i12++;
                                    ArrayList arrayList7 = arrayList6;
                                    C0906dY c0906dY = (C0906dY) obj;
                                    int i13 = size;
                                    int i14 = ((c0906dY.a + widthAlignment) - 1) & (~(widthAlignment - 1));
                                    int i15 = ((c0906dY.b + heightAlignment) - 1) & (~(heightAlignment - 1));
                                    if (!videoCapabilities.isSizeSupported(i14, i15)) {
                                        size = i13;
                                        arrayList6 = arrayList7;
                                    } else {
                                        ArrayList arrayList8 = arrayList4;
                                        ArrayList arrayList9 = arrayList5;
                                        int floor = (int) Math.floor(videoCapabilities.getSupportedFrameRatesFor(i14, i15).getUpper().doubleValue());
                                        if (!linkedHashMap.containsKey(Integer.valueOf(floor))) {
                                            linkedHashMap.put(Integer.valueOf(floor), new C0906dY(i14, i15));
                                        } else {
                                            C0906dY c0906dY2 = (C0906dY) linkedHashMap.get(Integer.valueOf(floor));
                                            if (i14 >= c0906dY2.a && i15 >= c0906dY2.b) {
                                                linkedHashMap.put(Integer.valueOf(floor), new C0906dY(i14, i15));
                                            }
                                        }
                                        size = i13;
                                        arrayList6 = arrayList7;
                                        arrayList4 = arrayList8;
                                        arrayList5 = arrayList9;
                                    }
                                }
                                arrayList = arrayList4;
                                arrayList2 = arrayList5;
                                HashSet hashSet = new HashSet();
                                int a2 = AbstractC0341Ne.a(str2);
                                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                    try {
                                        hashSet.add(Integer.valueOf(AbstractC0341Ne.c(a2, codecProfileLevel.profile)));
                                    } catch (RuntimeException unused2) {
                                        Log.w("cr_VAUtil", "Unknown profile: " + codecProfileLevel.profile + " for codec " + str2);
                                    }
                                }
                                String name = mediaCodecInfo.getName();
                                boolean isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
                                String lowerCase = name.toLowerCase(Locale.getDefault());
                                if (Build.VERSION.SDK_INT < 30 || !c.contains(lowerCase)) {
                                    i5 = 1;
                                } else {
                                    i5 = 3;
                                }
                                if (mediaCodecInfo.isHardwareAccelerated()) {
                                    arrayList3 = arrayList;
                                } else {
                                    arrayList3 = arrayList2;
                                }
                                Iterator it = linkedHashMap.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    int intValue3 = ((Integer) entry.getKey()).intValue();
                                    int i16 = ((C0906dY) entry.getValue()).a;
                                    int i17 = ((C0906dY) entry.getValue()).b;
                                    if (i17 != i16 && videoCapabilities.isSizeSupported(i17, i16)) {
                                        i6 = i11;
                                    } else {
                                        i6 = 0;
                                    }
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        HashSet hashSet2 = hashSet;
                                        int intValue4 = ((Integer) it2.next()).intValue();
                                        String str3 = str2;
                                        ?? obj2 = new Object();
                                        obj2.a = intValue4;
                                        obj2.e = intValue;
                                        obj2.f = intValue2;
                                        obj2.c = i16;
                                        obj2.d = i17;
                                        obj2.g = intValue3;
                                        Iterator it3 = it;
                                        obj2.h = i11;
                                        obj2.i = isBitrateModeSupported;
                                        obj2.j = isBitrateModeSupported2;
                                        obj2.k = name;
                                        obj2.l = isSoftwareOnly;
                                        obj2.o = i5;
                                        arrayList3.add(obj2);
                                        if (i6 != 0) {
                                            ?? obj3 = new Object();
                                            obj3.a = intValue4;
                                            obj3.e = intValue2;
                                            obj3.f = intValue;
                                            obj3.c = i17;
                                            obj3.d = i16;
                                            obj3.g = intValue3;
                                            i7 = 1;
                                            obj3.h = 1;
                                            obj3.i = isBitrateModeSupported;
                                            obj3.j = isBitrateModeSupported2;
                                            obj3.k = name;
                                            obj3.l = isSoftwareOnly;
                                            obj3.o = i5;
                                            arrayList3.add(obj3);
                                        } else {
                                            i7 = 1;
                                        }
                                        i11 = i7;
                                        str2 = str3;
                                        hashSet = hashSet2;
                                        it = it3;
                                    }
                                }
                                str = str2;
                                i10 = i4 + 1;
                                i9 = i2;
                                codecInfos = mediaCodecInfoArr;
                                strArr2 = strArr;
                                length2 = i3;
                                str2 = str;
                                arrayList4 = arrayList;
                                arrayList5 = arrayList2;
                                i8 = 0;
                            }
                        }
                    }
                    mediaCodecInfoArr = codecInfos;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strArr = strArr2;
                    i2 = i9;
                    str = str2;
                    i3 = length2;
                    i4 = i10;
                    i10 = i4 + 1;
                    i9 = i2;
                    codecInfos = mediaCodecInfoArr;
                    strArr2 = strArr;
                    length2 = i3;
                    str2 = str;
                    arrayList4 = arrayList;
                    arrayList5 = arrayList2;
                    i8 = 0;
                }
                i9++;
                i8 = 0;
            }
            ArrayList arrayList10 = arrayList4;
            arrayList10.addAll(arrayList5);
            SupportedProfileAdapter[] supportedProfileAdapterArr = new SupportedProfileAdapter[arrayList10.size()];
            arrayList10.toArray(supportedProfileAdapterArr);
            return supportedProfileAdapterArr;
        } catch (Throwable th) {
            Log.e("cr_VAUtil", "Unable to retrieve MediaCodecInfo: ", th);
            return null;
        }
    }
}
