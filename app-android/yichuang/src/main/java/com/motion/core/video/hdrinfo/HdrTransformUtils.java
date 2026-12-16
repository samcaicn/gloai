package com.motion.core.video.hdrinfo;

import com.motion.core.utils.ByteOrderedDataInputStream;
import java.io.ByteArrayInputStream;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class HdrTransformUtils {
    private static final int LUT_AXIS_STRIDE = 4;
    private static final int LUT_COUNT = 1024;
    private static final int LUT_MAX_VALUE = 1023;
    private static final int LUT_MIN_VALUE = 0;

    public static HdrTransformData parseHDRTransformData(byte[] data) {
        try {
            ByteOrderedDataInputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(new ByteArrayInputStream(data), ByteOrder.LITTLE_ENDIAN);
            HdrTransformData hdrTransformData = new HdrTransformData();
            hdrTransformData.version = byteOrderedDataInputStream.readFloat();
            hdrTransformData.tmcMode = byteOrderedDataInputStream.readInt();
            hdrTransformData.cameraMode = byteOrderedDataInputStream.readInt();
            hdrTransformData.luxIndex = byteOrderedDataInputStream.readInt();
            hdrTransformData.faceLumaRatio = byteOrderedDataInputStream.readFloat();
            hdrTransformData.faceNum = byteOrderedDataInputStream.readInt();
            hdrTransformData.zoomFactor = byteOrderedDataInputStream.readFloat();
            hdrTransformData.gammaEnable = byteOrderedDataInputStream.readInt();
            hdrTransformData.hlgDstGammaTable = new int[257];
            for (int i = 0; i < 257; i++) {
                hdrTransformData.hlgDstGammaTable[i] = byteOrderedDataInputStream.readInt();
            }
            hdrTransformData.srgbDstGammaTable = new int[257];
            for (int i2 = 0; i2 < 257; i2++) {
                hdrTransformData.srgbDstGammaTable[i2] = byteOrderedDataInputStream.readInt();
            }
            hdrTransformData.sharpenEnable = byteOrderedDataInputStream.readInt();
            hdrTransformData.sharpenRadius = byteOrderedDataInputStream.readInt();
            hdrTransformData.sharpenSigma = byteOrderedDataInputStream.readFloat();
            hdrTransformData.lutEnable = byteOrderedDataInputStream.readInt();
            if (hdrTransformData.version >= 1.1f) {
                hdrTransformData.ccmData = new float[9];
                for (int i3 = 0; i3 < 9; i3++) {
                    hdrTransformData.ccmData[i3] = byteOrderedDataInputStream.readFloat();
                }
            }
            return hdrTransformData;
        } catch (Exception e) {
            return null;
        }
    }

    public static short[] genTransLut(int[] gamArr, int[] sdrGamArr) {
        double[] range;
        if (gamArr == null || sdrGamArr == null || gamArr.length != sdrGamArr.length) {
            return null;
        }
        int maxV = 0;
        int minV = 1023;
        for (int val : gamArr) {
            if (val > maxV) {
                maxV = val;
            }
            if (val < minV) {
                minV = val;
            }
        }
        int maxV2 = Math.min(maxV, 1023);
        short[] x = convertToShortArray(gamArr);
        List<Double> yList = new ArrayList<>();
        for (int i = 0; i < 1024; i += 4) {
            yList.add(Double.valueOf(i));
        }
        yList.add(Double.valueOf(1023.0d));
        double[] y = new double[yList.size()];
        for (int i2 = 0; i2 < yList.size(); i2++) {
            y[i2] = yList.get(i2).doubleValue();
        }
        if (maxV2 == 1023) {
            double[] range2 = new double[1024];
            for (int i3 = 0; i3 < 1024; i3++) {
                range2[i3] = i3;
            }
            range = interpolateMultiple(x, convertToShortArray(y), range2);
        } else {
            double[] deCurve = new double[maxV2];
            for (int i4 = 0; i4 < maxV2; i4++) {
                deCurve[i4] = i4;
            }
            double[] deCurve1 = interpolateMultiple(x, convertToShortArray(y), deCurve);
            double tmpV = interpolate(x, convertToShortArray(y), maxV2);
            double[] deCurve2 = new double[1024 - maxV2];
            for (int i5 = 0; i5 < deCurve2.length; i5++) {
                deCurve2[i5] = tmpV;
            }
            double[] deCurve3 = new double[1024];
            System.arraycopy(deCurve1, 0, deCurve3, 0, deCurve1.length);
            System.arraycopy(deCurve2, 0, deCurve3, deCurve1.length, deCurve2.length);
            range = deCurve3;
        }
        List<Double> xList = new ArrayList<>();
        for (int i6 = 0; i6 < 1024; i6 += 4) {
            xList.add(Double.valueOf(i6));
        }
        xList.add(Double.valueOf(1023.0d));
        short[] newX = convertToShortArray(convertToDoubleArray(xList));
        short[] newY = convertToShortArray(sdrGamArr);
        double[] transLut = interpolateMultiple(newX, newY, range);
        return convertToShortArray(transLut);
    }

    private static double interpolate(short[] x, short[] y, double newX) {
        if (x.length != y.length) {
            throw new IllegalArgumentException("Input x y length must equal");
        }
        int index = 0;
        while (index < x.length - 1 && newX > x[index + 1]) {
            index++;
        }
        if (newX <= x[0]) {
            return y[0];
        }
        if (newX >= x[x.length - 1]) {
            return y[y.length - 1];
        }
        double x1 = x[index];
        double y1 = y[index];
        double x2 = x[index + 1];
        double y2 = y[index + 1];
        return (((y2 - y1) * (newX - x1)) / (x2 - x1)) + y1;
    }

    private static double[] interpolateMultiple(short[] x, short[] y, double[] newXs) {
        double[] result = new double[newXs.length];
        for (int i = 0; i < newXs.length; i++) {
            result[i] = interpolate(x, y, newXs[i]);
        }
        return result;
    }

    private static double[] convertToDoubleArray(List<Double> doubleList) {
        double[] array = new double[doubleList.size()];
        for (int i = 0; i < doubleList.size(); i++) {
            array[i] = doubleList.get(i).doubleValue();
        }
        return array;
    }

    private static short[] convertToShortArray(double[] arr) {
        short[] result = new short[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = (short) arr[i];
        }
        return result;
    }

    private static short[] convertToShortArray(int[] arr) {
        short[] result = new short[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = (short) arr[i];
        }
        return result;
    }
}
