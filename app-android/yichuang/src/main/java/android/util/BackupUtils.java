package android.util;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class BackupUtils {
    public static final int NOT_NULL = 1;
    public static final int NULL = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static class BadVersionException extends Exception {
        public BadVersionException(String message) {
            super(message);
        }

        public BadVersionException(String message, Throwable throwable) {
            super(message, throwable);
        }
    }

    public static String readString(DataInputStream in) throws IOException {
        if (in.readByte() == 1) {
            return in.readUTF();
        }
        return null;
    }

    public static void writeString(DataOutputStream out, String val) throws IOException {
        if (val != null) {
            out.writeByte(1);
            out.writeUTF(val);
        } else {
            out.writeByte(0);
        }
    }
}
