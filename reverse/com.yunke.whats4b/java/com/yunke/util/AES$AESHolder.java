package com.yunke.util;
final class AES$AESHolder {
    private static com.yunke.util.AES instance;

    static AES$AESHolder()
    {
        com.yunke.util.AES$AESHolder.instance = new com.yunke.util.AES(0);
        return;
    }

    private AES$AESHolder()
    {
        return;
    }

    static synthetic com.yunke.util.AES access$000()
    {
        return com.yunke.util.AES$AESHolder.instance;
    }
}
