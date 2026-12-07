package com.yunke.util;
public class YunkeLogTest {
    public static final String TAG = "YunkeLogTest";
    public static final String TEST_CASE_AES_ENCRYPT_DECRYPT = "TEST_CASE_AES_ENCRYPT_DECRYPT";
    public static final String TEST_CASE_TOKEN = ";";

    public YunkeLogTest()
    {
        return;
    }

    private static boolean TestAESEncryptDecrypt()
    {
        try {
            String v3_4 = com.yunke.util.AES.getInstance().encrypt("1234567890 ，。；‘【】！@#￥%……&*（）——+-=[]《》<>?/我大众所周知，芯片领域的“引擎”就是光刻机，但基于美国压力，当前ASML对中国限制出口的是最先进的EUV光刻机，该产品目前一共有两款，NXE3400B和NXE3400C。其中3400C是2019年量产的最先进EUV光刻机，主要生产7nm和5nm节点的EUV光刻机。根据ASML财报，2020年光刻机一共销售了258台，其中EUV系统31台，占销售总量的12%，但销售额占全年的43%。".getBytes("UTF8"));
        } catch (String v2_9) {
            android.util.Log.e("YunkeLogTest", "TestAESEncryptDecrypt: caught exception.", v2_9);
            return 0;
        }
        if (!android.text.TextUtils.isEmpty(v3_4)) {
            String v3_0 = com.yunke.util.AES.getInstance().decrypt(v3_4);
            if (!android.text.TextUtils.isEmpty(v3_0)) {
                if (v3_0.equals("1234567890 ，。；‘【】！@#￥%……&*（）——+-=[]《》<>?/我大众所周知，芯片领域的“引擎”就是光刻机，但基于美国压力，当前ASML对中国限制出口的是最先进的EUV光刻机，该产品目前一共有两款，NXE3400B和NXE3400C。其中3400C是2019年量产的最先进EUV光刻机，主要生产7nm和5nm节点的EUV光刻机。根据ASML财报，2020年光刻机一共销售了258台，其中EUV系统31台，占销售总量的12%，但销售额占全年的43%。")) {
                    return 1;
                } else {
                    android.util.Log.e("YunkeLogTest", new StringBuilder().append("TestAESEncryptDecrypt: decrypt string is not equal to src string. decrypt=").append(v3_0).toString());
                    return 0;
                }
            } else {
                android.util.Log.e("YunkeLogTest", "TestAESEncryptDecrypt: decrypt got empty string.");
                return 0;
            }
        } else {
            android.util.Log.e("YunkeLogTest", "TestAESEncryptDecrypt: encrypt got empty string.");
            return 0;
        }
    }

    public static void doTest(String p1)
    {
        android.util.Log.e("YunkeLogTest", "Yunke log test is disabled.");
        return;
    }
}
