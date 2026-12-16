package com.cdv.utils;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.Xml;
import com.faceunity.param.BodySlimParam;
import com.faceunity.utils.MiscUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.Hashtable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvAndroidBitmap {
    public static final int ASPECT_RATIO_MODE_IGNORE = 0;
    public static final int ASPECT_RATIO_MODE_KEEP = 1;
    public static final int ASPECT_RATIO_MODE_KEEP_EXPANDING = 2;
    public static final int EXTEND_DATA_INFO_TYPE_VIDEO = 1;
    private static final String TAG = "NvAndroidBitmap";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class ExtendDataInfo {
        public long length;
        public long offset;
        public int type;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class ImageInfo {
        public ExtendDataInfo extendDataInfo;
        public int height;
        public String mimeType;
        public int orientation;
        public int width;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class Size {
        private int m_height;
        private int m_width;

        public Size(int i, int i2) {
            this.m_width = i;
            this.m_height = i2;
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Size)) {
                return false;
            }
            Size size = (Size) obj;
            return this.m_width == size.m_width && this.m_height == size.m_height;
        }

        public int getHeight() {
            return this.m_height;
        }

        public int getWidth() {
            return this.m_width;
        }
    }

    public static byte[] compressBitmapToByteBuffer(Bitmap bitmap, int i, String str) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (str.endsWith("png")) {
                compressFormat = Bitmap.CompressFormat.PNG;
                i = 100;
            }
            if (bitmap.compress(compressFormat, i, byteArrayOutputStream)) {
                return byteArrayOutputStream.toByteArray();
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap convertBitmapToRGBA(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2) {
            return bitmap;
        }
        try {
            return bitmap.copy(config2, false);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap createBitmap(Context context, String str, Size size, int i, boolean z) {
        ImageInfo imageInfo = getImageInfo(context, str);
        if (imageInfo == null) {
            return null;
        }
        try {
            Size size2 = new Size(imageInfo.width, imageInfo.height);
            InputStream tryCreateInputStreamFromImageFilePath = tryCreateInputStreamFromImageFilePath(context, str);
            if (tryCreateInputStreamFromImageFilePath == null) {
                return createBitmap(str, null, size2, size, i, z);
            }
            Bitmap createBitmap = createBitmap(null, tryCreateInputStreamFromImageFilePath, size2, size, i, z);
            tryCreateInputStreamFromImageFilePath.close();
            return createBitmap;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d9, code lost:
    
        return android.graphics.BitmapFactory.decodeFile(r9, r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Bitmap createBitmap(java.lang.String r9, java.io.InputStream r10, com.cdv.utils.NvAndroidBitmap.Size r11, com.cdv.utils.NvAndroidBitmap.Size r12, int r13, boolean r14) {
        /*
            r0 = 0
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Exception -> Ldf
            r1.<init>()     // Catch: java.lang.Exception -> Ldf
            if (r12 == 0) goto Ld3
            boolean r2 = r12.equals(r11)     // Catch: java.lang.Exception -> Ldf
            if (r2 == 0) goto L10
            goto Ld3
        L10:
            if (r13 == 0) goto L7f
            int r2 = r11.getWidth()     // Catch: java.lang.Exception -> Ldf
            double r2 = (double) r2     // Catch: java.lang.Exception -> Ldf
            int r4 = r11.getHeight()     // Catch: java.lang.Exception -> Ldf
            double r4 = (double) r4     // Catch: java.lang.Exception -> Ldf
            double r2 = r2 / r4
            int r4 = r12.getWidth()     // Catch: java.lang.Exception -> Ldf
            double r4 = (double) r4     // Catch: java.lang.Exception -> Ldf
            int r6 = r12.getHeight()     // Catch: java.lang.Exception -> Ldf
            double r6 = (double) r6     // Catch: java.lang.Exception -> Ldf
            double r4 = r4 / r6
            r6 = 1
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            if (r13 != r6) goto L56
            int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r13 < 0) goto L43
            com.cdv.utils.NvAndroidBitmap$Size r13 = new com.cdv.utils.NvAndroidBitmap$Size     // Catch: java.lang.Exception -> Ldf
            int r4 = r12.getWidth()     // Catch: java.lang.Exception -> Ldf
            int r12 = r12.getWidth()     // Catch: java.lang.Exception -> Ldf
            double r5 = (double) r12     // Catch: java.lang.Exception -> Ldf
            double r5 = r5 / r2
            double r5 = r5 + r7
            int r12 = (int) r5     // Catch: java.lang.Exception -> Ldf
            r13.<init>(r4, r12)     // Catch: java.lang.Exception -> Ldf
            goto L7e
        L43:
            com.cdv.utils.NvAndroidBitmap$Size r13 = new com.cdv.utils.NvAndroidBitmap$Size     // Catch: java.lang.Exception -> Ldf
            int r4 = r12.getHeight()     // Catch: java.lang.Exception -> Ldf
            double r4 = (double) r4     // Catch: java.lang.Exception -> Ldf
            double r4 = r4 * r2
            double r4 = r4 + r7
            int r2 = (int) r4     // Catch: java.lang.Exception -> Ldf
            int r12 = r12.getHeight()     // Catch: java.lang.Exception -> Ldf
            r13.<init>(r2, r12)     // Catch: java.lang.Exception -> Ldf
            goto L7e
        L56:
            int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r13 < 0) goto L6d
            com.cdv.utils.NvAndroidBitmap$Size r13 = new com.cdv.utils.NvAndroidBitmap$Size     // Catch: java.lang.Exception -> Ldf
            int r4 = r12.getHeight()     // Catch: java.lang.Exception -> Ldf
            double r4 = (double) r4     // Catch: java.lang.Exception -> Ldf
            double r4 = r4 * r2
            double r4 = r4 + r7
            int r2 = (int) r4     // Catch: java.lang.Exception -> Ldf
            int r12 = r12.getHeight()     // Catch: java.lang.Exception -> Ldf
            r13.<init>(r2, r12)     // Catch: java.lang.Exception -> Ldf
            goto L7e
        L6d:
            com.cdv.utils.NvAndroidBitmap$Size r13 = new com.cdv.utils.NvAndroidBitmap$Size     // Catch: java.lang.Exception -> Ldf
            int r4 = r12.getWidth()     // Catch: java.lang.Exception -> Ldf
            int r12 = r12.getWidth()     // Catch: java.lang.Exception -> Ldf
            double r5 = (double) r12     // Catch: java.lang.Exception -> Ldf
            double r5 = r5 / r2
            double r5 = r5 + r7
            int r12 = (int) r5     // Catch: java.lang.Exception -> Ldf
            r13.<init>(r4, r12)     // Catch: java.lang.Exception -> Ldf
        L7e:
            r12 = r13
        L7f:
            int r13 = r12.getWidth()     // Catch: java.lang.Exception -> Ldf
            float r13 = (float) r13     // Catch: java.lang.Exception -> Ldf
            int r2 = r11.getWidth()     // Catch: java.lang.Exception -> Ldf
            float r2 = (float) r2     // Catch: java.lang.Exception -> Ldf
            float r13 = r13 / r2
            int r2 = r12.getHeight()     // Catch: java.lang.Exception -> Ldf
            float r2 = (float) r2     // Catch: java.lang.Exception -> Ldf
            int r11 = r11.getHeight()     // Catch: java.lang.Exception -> Ldf
            float r11 = (float) r11     // Catch: java.lang.Exception -> Ldf
            float r2 = r2 / r11
            float r11 = java.lang.Math.max(r13, r2)     // Catch: java.lang.Exception -> Ldf
            r13 = 1065353216(0x3f800000, float:1.0)
            float r11 = java.lang.Math.min(r11, r13)     // Catch: java.lang.Exception -> Ldf
            float r13 = r13 / r11
            int r11 = (int) r13     // Catch: java.lang.Exception -> Ldf
            r1.inSampleSize = r11     // Catch: java.lang.Exception -> Ldf
            if (r9 == 0) goto Laa
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeFile(r9, r1)     // Catch: java.lang.Exception -> Ldf
            goto Lae
        Laa:
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeStream(r10, r0, r1)     // Catch: java.lang.Exception -> Ldf
        Lae:
            if (r9 != 0) goto Lb1
            return r0
        Lb1:
            int r10 = r9.getWidth()     // Catch: java.lang.Exception -> Ldf
            int r11 = r12.getWidth()     // Catch: java.lang.Exception -> Ldf
            if (r10 > r11) goto Lc6
            int r10 = r9.getHeight()     // Catch: java.lang.Exception -> Ldf
            int r11 = r12.getHeight()     // Catch: java.lang.Exception -> Ldf
            if (r10 > r11) goto Lc6
            return r9
        Lc6:
            int r10 = r12.getWidth()     // Catch: java.lang.Exception -> Ldf
            int r11 = r12.getHeight()     // Catch: java.lang.Exception -> Ldf
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createScaledBitmap(r9, r10, r11, r14)     // Catch: java.lang.Exception -> Ldf
            return r9
        Ld3:
            if (r9 == 0) goto Lda
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeFile(r9, r1)     // Catch: java.lang.Exception -> Ldf
            return r9
        Lda:
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeStream(r10, r0, r1)     // Catch: java.lang.Exception -> Ldf
            return r9
        Ldf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.utils.NvAndroidBitmap.createBitmap(java.lang.String, java.io.InputStream, com.cdv.utils.NvAndroidBitmap$Size, com.cdv.utils.NvAndroidBitmap$Size, int, boolean):android.graphics.Bitmap");
    }

    public static Bitmap createBitmap(byte[] bArr, Size size, int i, boolean z) {
        ImageInfo imageInfo = getImageInfo(bArr);
        if (imageInfo == null) {
            return null;
        }
        try {
            return createBitmap(null, new ByteArrayInputStream(bArr), new Size(imageInfo.width, imageInfo.height), size, i, z);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap createBitmapRegion(Context context, String str, Rect rect) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            InputStream tryCreateInputStreamFromImageFilePath = tryCreateInputStreamFromImageFilePath(context, str);
            if (tryCreateInputStreamFromImageFilePath == null) {
                return BitmapRegionDecoder.newInstance(str, false).decodeRegion(rect, options);
            }
            Bitmap decodeRegion = BitmapRegionDecoder.newInstance(tryCreateInputStreamFromImageFilePath, false).decodeRegion(rect, options);
            tryCreateInputStreamFromImageFilePath.close();
            return decodeRegion;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap createBitmapRegion(byte[] bArr, Rect rect) {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap createRgbaBitmap(int i, int i2) {
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap createRgbaBitmap(int i, int i2, String str, String str2) {
        try {
            Bitmap.Config valueOf = Bitmap.Config.valueOf(str);
            return Build.VERSION.SDK_INT > 26 ? Bitmap.createBitmap(i, i2, valueOf, true, ColorSpace.get(ColorSpace.Named.valueOf(str2))) : Bitmap.createBitmap(i, i2, valueOf);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap createRotatedBitmap(Context context, String str, Size size, int i, boolean z) {
        Bitmap createBitmap;
        ImageInfo imageInfo = getImageInfo(context, str);
        if (imageInfo == null) {
            return null;
        }
        try {
            Size size2 = new Size(imageInfo.width, imageInfo.height);
            InputStream tryCreateInputStreamFromImageFilePath = tryCreateInputStreamFromImageFilePath(context, str);
            if (tryCreateInputStreamFromImageFilePath != null) {
                createBitmap = createBitmap(null, tryCreateInputStreamFromImageFilePath, size2, size, i, z);
                tryCreateInputStreamFromImageFilePath.close();
            } else {
                createBitmap = createBitmap(str, null, size2, size, i, z);
            }
            if (createBitmap == null) {
                return null;
            }
            int i2 = imageInfo.orientation;
            return i2 == 1 ? createBitmap : transformBitmap(createBitmap, i2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap createRotatedBitmap(byte[] bArr, Size size, int i, boolean z) {
        ImageInfo imageInfo = getImageInfo(bArr);
        if (imageInfo == null) {
            return null;
        }
        try {
            Bitmap createBitmap = createBitmap(null, new ByteArrayInputStream(bArr), new Size(imageInfo.width, imageInfo.height), size, i, z);
            if (createBitmap == null) {
                return null;
            }
            int i2 = imageInfo.orientation;
            return i2 == 1 ? createBitmap : transformBitmap(createBitmap, i2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static ExtendDataInfo getImageExendDataInfo(ExifInterface exifInterface) {
        String attribute;
        if (exifInterface == null || (attribute = exifInterface.getAttribute("Xmp")) == null || attribute.isEmpty() || attribute.indexOf("http://ns.google.com/photos/1.0/camera/") < 0) {
            return null;
        }
        XmlPullParser newPullParser = Xml.newPullParser();
        try {
            newPullParser.setInput(new StringReader(attribute));
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                if (eventType == 2) {
                    String name = newPullParser.getName();
                    if ("Container".equals(newPullParser.getPrefix()) && "Item".equals(name)) {
                        String attributeValue = newPullParser.getAttributeValue(null, "Semantic");
                        String attributeValue2 = newPullParser.getAttributeValue(null, "Length");
                        if ("MotionPhoto".equals(attributeValue) && attributeValue2 != null) {
                            ExtendDataInfo extendDataInfo = new ExtendDataInfo();
                            extendDataInfo.offset = -1L;
                            extendDataInfo.type = 1;
                            extendDataInfo.length = Long.parseLong(attributeValue2);
                            return extendDataInfo;
                        }
                    }
                }
            }
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    private static long getImageFileSizeInBytes(Context context, String str) {
        try {
            if (str.startsWith("assets:/")) {
                if (context == null) {
                    return 0L;
                }
                AssetManager assets = context.getAssets();
                Log.d(TAG, " " + str.substring(8));
                AssetFileDescriptor openFd = assets.openFd(str.substring(8));
                long length = openFd.getLength();
                openFd.close();
                return length;
            }
            if (!str.startsWith("content://")) {
                FileInputStream fileInputStream = new FileInputStream(str);
                long size = fileInputStream.getChannel().size();
                fileInputStream.close();
                return size;
            }
            if (context == null) {
                return 0L;
            }
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse(str), "r");
            long statSize = openFileDescriptor.getStatSize();
            openFileDescriptor.close();
            return statSize;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
    
        r4 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.cdv.utils.NvAndroidBitmap.ImageInfo getImageInfo(android.content.Context r7, java.lang.String r8) {
        /*
            r0 = 0
            if (r8 == 0) goto Lcf
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto Lb
            goto Lcf
        Lb:
            java.io.InputStream r1 = tryCreateInputStreamFromImageFilePath(r7, r8)     // Catch: java.lang.Exception -> Lcb
            r2 = 1
            if (r1 == 0) goto L1c
            com.cdv.utils.NvAndroidBitmap$ImageInfo r3 = getImageInfo(r1)     // Catch: java.lang.Exception -> Lcb
            r1.close()     // Catch: java.lang.Exception -> Lcb
            if (r3 != 0) goto L47
            return r0
        L1c:
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Exception -> Lcb
            r1.<init>()     // Catch: java.lang.Exception -> Lcb
            r1.inJustDecodeBounds = r2     // Catch: java.lang.Exception -> Lcb
            android.graphics.BitmapFactory.decodeFile(r8, r1)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r3 = r1.outMimeType     // Catch: java.lang.Exception -> Lcb
            if (r3 == 0) goto Lb4
            int r3 = r1.outWidth     // Catch: java.lang.Exception -> Lcb
            if (r3 < 0) goto Lb4
            int r3 = r1.outHeight     // Catch: java.lang.Exception -> Lcb
            if (r3 >= 0) goto L34
            goto Lb4
        L34:
            com.cdv.utils.NvAndroidBitmap$ImageInfo r3 = new com.cdv.utils.NvAndroidBitmap$ImageInfo     // Catch: java.lang.Exception -> Lcb
            r3.<init>()     // Catch: java.lang.Exception -> Lcb
            java.lang.String r4 = r1.outMimeType     // Catch: java.lang.Exception -> Lcb
            r3.mimeType = r4     // Catch: java.lang.Exception -> Lcb
            int r4 = r1.outWidth     // Catch: java.lang.Exception -> Lcb
            r3.width = r4     // Catch: java.lang.Exception -> Lcb
            int r1 = r1.outHeight     // Catch: java.lang.Exception -> Lcb
            r3.height = r1     // Catch: java.lang.Exception -> Lcb
            r3.orientation = r2     // Catch: java.lang.Exception -> Lcb
        L47:
            java.lang.String r1 = r3.mimeType     // Catch: java.lang.Exception -> Lcb
            java.lang.String r4 = "image/jpeg"
            boolean r1 = r1.equals(r4)     // Catch: java.lang.Exception -> Lcb
            if (r1 != 0) goto L6f
            java.lang.String r1 = r3.mimeType     // Catch: java.lang.Exception -> Lcb
            java.lang.String r4 = "image/x-adobe-dng"
            boolean r1 = r1.equals(r4)     // Catch: java.lang.Exception -> Lcb
            if (r1 != 0) goto L6f
            java.lang.String r1 = r3.mimeType     // Catch: java.lang.Exception -> Lcb
            java.lang.String r4 = "image/heif"
            boolean r1 = r1.equals(r4)     // Catch: java.lang.Exception -> Lcb
            if (r1 != 0) goto L6f
            java.lang.String r1 = r3.mimeType     // Catch: java.lang.Exception -> Lcb
            java.lang.String r4 = "image/png"
            boolean r1 = r1.equals(r4)     // Catch: java.lang.Exception -> Lcb
            if (r1 == 0) goto Lb2
        L6f:
            java.io.InputStream r1 = tryCreateInputStreamFromImageFilePath(r7, r8)     // Catch: java.lang.Exception -> Lcb
            if (r1 == 0) goto L81
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            r5 = 24
            if (r4 < r5) goto L8d
            android.media.ExifInterface r4 = new android.media.ExifInterface     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            goto L8e
        L81:
            android.media.ExifInterface r4 = new android.media.ExifInterface     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L89
            goto L8e
        L87:
            r7 = move-exception
            goto Lb3
        L89:
            r4 = move-exception
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L87
        L8d:
            r4 = r0
        L8e:
            int r5 = getImageRotation(r4)     // Catch: java.lang.Exception -> Lcb
            r3.orientation = r5     // Catch: java.lang.Exception -> Lcb
            com.cdv.utils.NvAndroidBitmap$ExtendDataInfo r4 = getImageExendDataInfo(r4)     // Catch: java.lang.Exception -> Lcb
            if (r4 == 0) goto Lab
            int r5 = r4.type     // Catch: java.lang.Exception -> Lcb
            if (r5 != r2) goto Lab
            long r7 = getImageFileSizeInBytes(r7, r8)     // Catch: java.lang.Exception -> Lcb
            long r5 = r4.length     // Catch: java.lang.Exception -> Lcb
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 <= 0) goto Lab
            long r7 = r7 - r5
            r4.offset = r7     // Catch: java.lang.Exception -> Lcb
        Lab:
            r3.extendDataInfo = r4     // Catch: java.lang.Exception -> Lcb
            if (r1 == 0) goto Lb2
            r1.close()     // Catch: java.lang.Exception -> Lcb
        Lb2:
            return r3
        Lb3:
            throw r7     // Catch: java.lang.Exception -> Lcb
        Lb4:
            java.lang.String r7 = "NvAndroidBitmap"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lcb
            r1.<init>()     // Catch: java.lang.Exception -> Lcb
            java.lang.String r2 = "Failed to get image information for "
            r1.append(r2)     // Catch: java.lang.Exception -> Lcb
            r1.append(r8)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r8 = r1.toString()     // Catch: java.lang.Exception -> Lcb
            android.util.Log.e(r7, r8)     // Catch: java.lang.Exception -> Lcb
            return r0
        Lcb:
            r7 = move-exception
            r7.printStackTrace()
        Lcf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.utils.NvAndroidBitmap.getImageInfo(android.content.Context, java.lang.String):com.cdv.utils.NvAndroidBitmap$ImageInfo");
    }

    private static ImageInfo getImageInfo(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStream, null, options);
            if (options.outMimeType != null && options.outWidth >= 0 && options.outHeight >= 0) {
                ImageInfo imageInfo = new ImageInfo();
                imageInfo.mimeType = options.outMimeType;
                imageInfo.width = options.outWidth;
                imageInfo.height = options.outHeight;
                imageInfo.orientation = 1;
                return imageInfo;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static ImageInfo getImageInfo(byte[] bArr) {
        ImageInfo imageInfo;
        ExifInterface exifInterface = null;
        if (bArr == null || (imageInfo = getImageInfo(new ByteArrayInputStream(bArr))) == null) {
            return null;
        }
        if (imageInfo.mimeType.equals("image/jpeg") || imageInfo.mimeType.equals("image/x-adobe-dng")) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    exifInterface = new ExifInterface(byteArrayInputStream);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            imageInfo.orientation = getImageRotation(exifInterface);
            ExtendDataInfo imageExendDataInfo = getImageExendDataInfo(exifInterface);
            if (imageExendDataInfo != null && imageExendDataInfo.type == 1) {
                long length = bArr.length;
                long j = imageExendDataInfo.length;
                if (length > j) {
                    imageExendDataInfo.offset = length - j;
                }
            }
            imageInfo.extendDataInfo = imageExendDataInfo;
        }
        return imageInfo;
    }

    private static int getImageRotation(ExifInterface exifInterface) {
        if (exifInterface == null) {
            return 1;
        }
        try {
            return exifInterface.getAttributeInt(BodySlimParam.ORIENTATION, 1);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int i) {
        try {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static boolean saveBitmapToFile(Bitmap bitmap, int i, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            if (str.endsWith(MiscUtil.IMAGE_FORMAT_PNG)) {
                compressFormat = Bitmap.CompressFormat.PNG;
            }
            return bitmap.compress(compressFormat, i, fileOutputStream);
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean saveExifToFile(String str, Hashtable<String, Object> hashtable) {
        try {
            ExifInterface exifInterface = new ExifInterface(str);
            if (hashtable.containsKey("exif-user-comment")) {
                exifInterface.setAttribute("UserComment", (String) hashtable.get("exif-user-comment"));
            }
            if (hashtable.containsKey("xmp")) {
                exifInterface.setAttribute("Xmp", (String) hashtable.get("xmp"));
            }
            Log.d(TAG, " saveExifToFile:" + str);
            exifInterface.saveAttributes();
            return true;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
    public static Bitmap transformBitmap(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        switch (i) {
            case 2:
                matrix.postScale(-1.0f, 1.0f);
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            case 3:
                matrix.postRotate(180.0f);
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            case 4:
                matrix.postScale(1.0f, -1.0f);
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            case 5:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(270.0f);
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            case 6:
                matrix.postRotate(90.0f);
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            case 7:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(90.0f);
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            case 8:
                matrix.postRotate(270.0f);
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            default:
                return bitmap;
        }
    }

    private static InputStream tryCreateInputStreamFromImageFilePath(Context context, String str) {
        try {
            if (str.startsWith("assets:/")) {
                if (context == null) {
                    return null;
                }
                return context.getAssets().open(str.substring(8));
            }
            if (!str.startsWith("content://") || context == null) {
                return null;
            }
            return context.getContentResolver().openInputStream(Uri.parse(str));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
