package com.faceunity;

import java.security.MessageDigest;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class authpack {
    /*  JADX ERROR: StackOverflowError in pass: BlockProcessor
        java.lang.StackOverflowError
        	at jadx.core.dex.attributes.AttributeStorage.add(AttributeStorage.java:60)
        	at jadx.core.dex.attributes.AttrNode.addAttr(AttrNode.java:43)
        	at jadx.core.dex.visitors.blocks.FixMultiEntryLoops.colorDFS(FixMultiEntryLoops.java:116)
        	at jadx.core.dex.visitors.blocks.FixMultiEntryLoops.colorDFS(FixMultiEntryLoops.java:113)
        */
    public static byte[] A() {
        /*
            Method dump skipped, instructions count: 29777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.faceunity.authpack.A():byte[]");
    }

    public static int sha1_32(byte[] bArr) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(bArr);
            return ((digest[0] & 255) << 24) + ((digest[1] & 255) << 16) + ((digest[2] & 255) << 8) + ((digest[3] & 255) << 0);
        } catch (Exception unused) {
            return 0;
        }
    }
}
