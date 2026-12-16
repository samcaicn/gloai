package gov.nist.javax.sip;

import android.text.format.DateFormat;
import gov.nist.core.Separators;
import gov.nist.javax.sip.message.SIPResponse;
import io.netty.util.internal.StringUtil;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Random;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class Utils implements UtilsExt {
    private static int callIDCounter;
    private static MessageDigest digester;
    private static Random rand;
    private static String signature;
    private static long counter = 0;
    private static Utils instance = new Utils();
    private static final char[] toHex = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', DateFormat.AM_PM, 'b', 'c', DateFormat.DATE, 'e', 'f'};

    static {
        try {
            digester = MessageDigest.getInstance("MD5");
            rand = new Random();
            signature = toHexString(Integer.toString(Math.abs(rand.nextInt() % 1000)).getBytes());
        } catch (Exception e2) {
            throw new RuntimeException("Could not intialize Digester ", e2);
        }
    }

    public static Utils getInstance() {
        return instance;
    }

    public static String getQuotedString(String str) {
        return StringUtil.DOUBLE_QUOTE + str.replace(Separators.DOUBLE_QUOTE, "\\\"") + StringUtil.DOUBLE_QUOTE;
    }

    public static String getSignature() {
        return signature;
    }

    public static void main(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < 100000; i2++) {
            String generateBranchId = getInstance().generateBranchId();
            if (hashSet.contains(generateBranchId)) {
                throw new RuntimeException("Duplicate Branch ID");
            }
            hashSet.add(generateBranchId);
        }
        System.out.println("Done!!");
    }

    protected static String reduceString(String str) {
        String lowerCase = str.toLowerCase();
        int length = lowerCase.length();
        String str2 = "";
        for (int i2 = 0; i2 < length; i2++) {
            if (lowerCase.charAt(i2) != ' ' && lowerCase.charAt(i2) != '\t') {
                str2 = str2 + lowerCase.charAt(i2);
            }
        }
        return str2;
    }

    public static String toHexString(byte[] bArr) {
        int i2 = 0;
        char[] cArr = new char[bArr.length * 2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            int i4 = i2 + 1;
            cArr[i2] = toHex[(bArr[i3] >> 4) & 15];
            i2 = i4 + 1;
            cArr[i4] = toHex[bArr[i3] & 15];
        }
        return new String(cArr);
    }

    @Override // gov.nist.javax.sip.UtilsExt
    public synchronized String generateBranchId() {
        long nextLong;
        long j2;
        nextLong = rand.nextLong();
        j2 = counter;
        counter = 1 + j2;
        return SIPConstants.BRANCH_MAGIC_COOKIE + toHexString(digester.digest(Long.toString(nextLong + j2 + System.currentTimeMillis()).getBytes())) + signature;
    }

    @Override // gov.nist.javax.sip.UtilsExt
    public synchronized String generateCallIdentifier(String str) {
        long currentTimeMillis;
        int i2;
        currentTimeMillis = System.currentTimeMillis();
        i2 = callIDCounter;
        callIDCounter = i2 + 1;
        return toHexString(digester.digest(Long.toString(currentTimeMillis + i2 + rand.nextLong()).getBytes())) + Separators.AT + str;
    }

    @Override // gov.nist.javax.sip.UtilsExt
    public synchronized String generateTag() {
        return Integer.toHexString(rand.nextInt());
    }

    public boolean responseBelongsToUs(SIPResponse sIPResponse) {
        String branch = sIPResponse.getTopmostVia().getBranch();
        return branch != null && branch.endsWith(signature);
    }
}
