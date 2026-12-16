package f.r.a.e;

import android.content.Context;
import android.os.Environment;
import com.luxin.yichuang.R;
import java.io.File;
import java.math.BigDecimal;

/* compiled from: FileUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    public static String a(Context context) {
        if ("mounted".equals(Environment.getExternalStorageState())) {
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir != null) {
                return externalCacheDir.getPath();
            }
            return context.getCacheDir().getPath();
        }
        return context.getCacheDir().getPath();
    }

    public static String b(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(a(context));
        String str = File.separator;
        sb.append(str);
        sb.append("53H5");
        sb.append(str);
        sb.append("files");
        return sb.toString();
    }

    public static int c(String str) {
        int i;
        g.b("path: " + str);
        String lowerCase = str.toLowerCase();
        if (lowerCase.endsWith(".txt")) {
            i = R.mipmap.type_txt;
        } else if (lowerCase.endsWith(".doc") || lowerCase.endsWith(".docx")) {
            i = R.mipmap.type_doc;
        } else if (lowerCase.endsWith(".xls") || lowerCase.endsWith(".xlsx")) {
            i = R.mipmap.type_xls;
        } else if (lowerCase.endsWith(".ppt") || lowerCase.endsWith(".pptx")) {
            i = R.mipmap.type_ppt;
        } else if (lowerCase.endsWith(".pdf") || lowerCase.endsWith(".pdfx")) {
            i = R.mipmap.type_pdf;
        } else if (lowerCase.endsWith(".zip") || lowerCase.endsWith(".zipx")) {
            i = R.mipmap.compressed;
        } else if (lowerCase.endsWith(".amr") || lowerCase.endsWith(".mp3") || lowerCase.endsWith(".wav")) {
            i = R.mipmap.type_voice;
        } else {
            i = (lowerCase.endsWith(".mp4") || lowerCase.endsWith(".avi") || lowerCase.endsWith(".rmvb") || lowerCase.endsWith(".asf") || lowerCase.endsWith(".wmv") || lowerCase.endsWith(".flv") || lowerCase.endsWith(".mov")) ? R.mipmap.type_video : R.mipmap.fileunknown;
        }
        g.b("iconId: " + i);
        return i;
    }

    public static String d(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return d + "B";
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return new BigDecimal(Double.toString(d2)).setScale(2, 4).toPlainString() + "K";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            return new BigDecimal(Double.toString(d3)).setScale(2, 4).toPlainString() + "M";
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            return new BigDecimal(Double.toString(d4)).setScale(2, 4).toPlainString() + "G";
        }
        return new BigDecimal(d5).setScale(2, 4).toPlainString() + "T";
    }

    public static String e(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(a(context));
        String str = File.separator;
        sb.append(str);
        sb.append("53H5");
        sb.append(str);
        sb.append("images");
        return sb.toString();
    }
}
