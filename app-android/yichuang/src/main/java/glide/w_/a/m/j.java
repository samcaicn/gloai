package glide.w_.a.m;

import android.text.TextUtils;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: TimeUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class j {
    public static String a(String str) {
        return str == null ? "" : new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format((Date) new Timestamp(Long.parseLong(str)));
    }

    public static String b(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format((Date) new Timestamp(j));
    }

    public static String c(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format((Date) new Timestamp(j));
    }

    public static String d(long j) {
        return new SimpleDateFormat("yyyy/MM/dd HH:mm").format((Date) new Timestamp(j));
    }

    public static String e(long j) {
        return new SimpleDateFormat("yyyy年MM月dd日").format((Date) new Timestamp(j));
    }

    public static String f(long j) {
        return new SimpleDateFormat("yyyyMMdd-HHmmss").format((Date) new Timestamp(j));
    }

    public static String g(long j) {
        return new SimpleDateFormat("yyyy").format((Date) new Timestamp(j));
    }

    public static String h(long j) {
        return new SimpleDateFormat("yyyy-MM-dd").format((Date) new Timestamp(j));
    }

    public static String i(long j) {
        return new SimpleDateFormat("yyMMdd").format((Date) new Timestamp(j));
    }

    public static String j(long j) {
        String str;
        String str2;
        String str3;
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        if (j3 <= 0) {
            str = "";
        } else if (j3 < 10) {
            str = "0" + j3 + ":";
        } else {
            str = j3 + ":";
        }
        long j4 = (j2 % 3600) / 60;
        if (j4 <= 0) {
            str2 = "00:";
        } else if (j4 < 10) {
            str2 = "0" + j4 + ":";
        } else {
            str2 = j4 + ":";
        }
        long j5 = j2 % 60;
        if (j5 <= 0) {
            str3 = "00";
        } else if (j5 < 10) {
            str3 = "0" + j5;
        } else {
            str3 = j5 + "";
        }
        return str + str2 + str3;
    }

    public static String k(long j) {
        String str;
        String str2;
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        String str3 = "00:";
        if (j3 <= 0) {
            str = "00:";
        } else if (j3 < 10) {
            str = "0" + j3 + ":";
        } else {
            str = j3 + ":";
        }
        long j4 = (j2 % 3600) / 60;
        if (j4 > 0) {
            if (j4 < 10) {
                str3 = "0" + j4 + ":";
            } else {
                str3 = j4 + ":";
            }
        }
        long j5 = j2 % 60;
        if (j5 <= 0) {
            str2 = "00";
        } else if (j5 < 10) {
            str2 = "0" + j5;
        } else {
            str2 = j5 + "";
        }
        return str + str3 + str2;
    }

    public static String l(long j) {
        String str;
        String str2;
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        String str3 = "";
        if (j3 <= 0) {
            str = "";
        } else if (j3 < 10) {
            str = j3 + "时";
        } else {
            str = j3 + "时";
        }
        long j4 = (j2 % 3600) / 60;
        if (j4 <= 0) {
            str2 = "";
        } else if (j4 < 10) {
            str2 = j4 + "分钟";
        } else {
            str2 = j4 + "分钟";
        }
        long j5 = j2 % 60;
        if (j5 > 0) {
            if (j5 < 10) {
                str3 = j5 + "秒";
            } else {
                str3 = j5 + "秒";
            }
        }
        return str + str2 + str3;
    }

    public static String m(long j) {
        String str;
        String str2;
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        String str3 = "";
        if (j3 <= 0) {
            str = "";
        } else if (j3 < 10) {
            str = j3 + "时";
        } else {
            str = j3 + "时";
        }
        long j4 = (j2 % 3600) / 60;
        if (j4 <= 0) {
            str2 = "";
        } else if (j4 < 10) {
            str2 = j4 + "分";
        } else {
            str2 = j4 + "分";
        }
        long j5 = j2 % 60;
        if (j5 > 0) {
            if (j5 < 10) {
                str3 = j5 + "秒";
            } else {
                str3 = j5 + "秒";
            }
        }
        String str4 = str + str2 + str3;
        return TextUtils.isEmpty(str4) ? "1秒" : str4;
    }

    public static String n(long j) {
        return (j / 1000) + "秒";
    }

    public static String o(long j) {
        String str;
        String str2;
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        String str3 = "00:";
        if (j3 <= 0) {
            str = "00:";
        } else if (j3 < 10) {
            str = "0" + j3 + ":";
        } else {
            str = j3 + ":";
        }
        long j4 = (j2 % 3600) / 60;
        if (j4 > 0) {
            if (j4 < 10) {
                str3 = "0" + j4 + ":";
            } else {
                str3 = j4 + ":";
            }
        }
        long j5 = j2 % 60;
        if (j5 <= 0) {
            str2 = "00";
        } else if (j5 < 10) {
            str2 = "0" + j5;
        } else {
            str2 = j5 + "";
        }
        return str + str3 + str2;
    }

    public static String p(long j) {
        String str;
        String str2;
        String str3;
        if (j == 0) {
            return "0.0";
        }
        long j2 = j / 1000;
        long j3 = j % 1000;
        long j4 = j2 / 3600;
        String str4 = "00:";
        if (j4 <= 0) {
            str = "00:";
        } else if (j4 < 10) {
            str = "0" + j4 + ":";
        } else {
            str = j4 + ":";
        }
        long j5 = (j2 % 3600) / 60;
        if (j5 <= 0) {
            str2 = "00:";
        } else if (j5 < 10) {
            str2 = "0" + j5 + ":";
        } else {
            str2 = j5 + ":";
        }
        long j6 = j2 % 60;
        if (j6 > 0) {
            if (j6 < 10) {
                str4 = "0" + j6 + ":";
            } else {
                str4 = j6 + ":";
            }
        }
        int i = (int) (j3 / 16.66d);
        if (i <= 0) {
            str3 = "00";
        } else if (i < 10) {
            str3 = "0" + i;
        } else {
            str3 = i + "";
        }
        return str + str2 + str4 + str3;
    }
}
