package com.yunke.auxiliary.speech.niu;
public class Utils {
    private static final String TAG = "DemoUtils";
    public static String ip = "";

    static Utils()
    {
        return;
    }

    public Utils()
    {
        return;
    }

    private static String capitalize(String p8)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v8_2 = p8.toCharArray();
            StringBuilder v0_2 = new StringBuilder();
            int v1 = v8_2.length;
            int v4 = 0;
            int v5_0 = 1;
            while (v4 < v1) {
                char v6 = v8_2[v4];
                if ((v5_0 == 0) || (!Character.isLetter(v6))) {
                    if (Character.isWhitespace(v6)) {
                        v5_0 = 1;
                    }
                    v0_2.append(v6);
                } else {
                    v0_2.append(Character.toUpperCase(v6));
                    v5_0 = 0;
                }
                v4++;
            }
            return v0_2.toString();
        } else {
            return p8;
        }
    }

    public static int createDir(String p3)
    {
        String v0_1 = new java.io.File(p3);
        if (!v0_1.exists()) {
            if (!p3.endsWith(java.io.File.separator)) {
                p3 = new StringBuilder().append(p3).append(java.io.File.separator).toString();
            }
            if (!v0_1.mkdirs()) {
                android.util.Log.e("DemoUtils", new StringBuilder("create directory [ ").append(p3).append(" ] failed").toString());
                return -1;
            } else {
                android.util.Log.d("DemoUtils", new StringBuilder("create directory [ ").append(p3).append(" ] success").toString());
                return 0;
            }
        } else {
            android.util.Log.w("DemoUtils", new StringBuilder("The directory [ ").append(p3).append(" ] has already exists").toString());
            return 1;
        }
    }

    public static String getDeviceId()
    {
        return android.os.Build.SERIAL;
    }

    public static String getDeviceName()
    {
        String v0_0 = android.os.Build.MANUFACTURER;
        String v1 = android.os.Build.MODEL;
        if (!v1.startsWith(v0_0)) {
            return new StringBuilder().append(com.yunke.auxiliary.speech.niu.Utils.capitalize(v0_0)).append(" ").append(v1).toString();
        } else {
            return com.yunke.auxiliary.speech.niu.Utils.capitalize(v1);
        }
    }

    public static String getMsgWithErrorCode(int p2, String p3)
    {
        String v0_3 = new StringBuilder("错误码:").append(p2).toString();
        switch (p2) {
            case 140001:
                return new StringBuilder().append(v0_3).append(" 错误信息: 引擎未创建, 请检查是否成功初始化, 详情可查看运行日志.").toString();
            case 140008:
                return new StringBuilder().append(v0_3).append(" 错误信息: 鉴权失败, 请关注日志中详细失败原因.").toString();
            case 140011:
                return new StringBuilder().append(v0_3).append(" 错误信息: 当前方法调用不符合当前状态, 比如在未初始化情况下调用pause接口.").toString();
            case 140013:
                return new StringBuilder().append(v0_3).append(" 错误信息: 当前方法调用不符合当前状态, 比如在未初始化情况下调用pause/release等接口.").toString();
            case 140900:
                return new StringBuilder().append(v0_3).append(" 错误信息: tts引擎初始化失败, 请检查资源路径和资源文件是否正确.").toString();
            case 140901:
                return new StringBuilder().append(v0_3).append(" 错误信息: tts引擎初始化失败, 请检查使用的SDK是否支持离线语音合成功能.").toString();
            case 140903:
                return new StringBuilder().append(v0_3).append(" 错误信息: tts引擎任务创建失败, 请检查资源路径和资源文件是否正确.").toString();
            case 140908:
                return new StringBuilder().append(v0_3).append(" 错误信息: 发音人资源无法获得正确采样率, 请检查发音人资源是否正确.").toString();
            case 140910:
                return new StringBuilder().append(v0_3).append(" 错误信息: 发音人资源路径无效, 请检查发音人资源文件路径是否正确.").toString();
            case 144002:
                return new StringBuilder().append(v0_3).append(" 错误信息: 若发生于语音合成, 可能为传入文本超过16KB. 可升级到最新版本, 具体查看日志确认.").toString();
            case 144003:
                return new StringBuilder().append(v0_3).append(" 错误信息: token过期或无效, 请检查token是否有效.").toString();
            case 144004:
                return new StringBuilder().append(v0_3).append(" 错误信息: 语音合成超时, 具体查看日志确认.").toString();
            case 144006:
                return new StringBuilder().append(v0_3).append(" 错误信息: 云端返回未分类错误, 请看详细的错误信息.").toString();
            case 144103:
                return new StringBuilder().append(v0_3).append(" 错误信息: 设置参数无效, 请参考接口文档检查参数是否正确, 也可通过task_id咨询客服.").toString();
            case 170008:
                return new StringBuilder().append(v0_3).append(" 错误信息: 鉴权成功, 但是存储鉴权信息的文件路径不存在或无权限.").toString();
            case 170806:
                return new StringBuilder().append(v0_3).append(" 错误信息: 请设置SecurityToken.").toString();
            case 170807:
                return new StringBuilder().append(v0_3).append(" 错误信息: SecurityToken过期或无效, 请检查SecurityToken是否有效.").toString();
            case 240005:
                if (p3 != "init") {
                    return new StringBuilder().append(v0_3).append(" 错误信息: 传入参数无效, 请检查参数正确性.").toString();
                } else {
                    return new StringBuilder().append(v0_3).append(" 错误信息: 请检查appkey、akId、akSecret等初始化参数是否无效或空.").toString();
                }
            case 240011:
                return new StringBuilder().append(v0_3).append(" 错误信息: SDK未成功初始化.").toString();
            case 240040:
                return new StringBuilder().append(v0_3).append(" 错误信息: 本地引擎初始化失败，可能是资源文件(如kws.bin)损坏.").toString();
            case 240052:
                return new StringBuilder().append(v0_3).append(" 错误信息: 2s未传入音频数据，请检查录音相关代码、权限或录音模块是否被其他应用占用.").toString();
            case 240063:
                return new StringBuilder().append(v0_3).append(" 错误信息: SSL错误，可能为SSL建连失败。比如token无效或者过期，或SSL证书校验失败(可升级到最新版)等等，具体查日志确认.").toString();
            case 240068:
                return new StringBuilder().append(v0_3).append(" 错误信息: 403 Forbidden, token无效或者过期.").toString();
            case 240070:
                return new StringBuilder().append(v0_3).append(" 错误信息: 鉴权失败, 请查看日志确定具体问题, 特别是关注日志 E/iDST::ErrMgr: errcode=.").toString();
            case 999999:
                return new StringBuilder().append(v0_3).append(" 错误信息: 库加载失败, 可能是库不支持当前activity, 或库加载时崩溃, 可详细查看日志判断.").toString();
            case 41010105:
                return new StringBuilder().append(v0_3).append(" 错误信息: 长时间未收到人声，触发静音超时.").toString();
            default:
                return new StringBuilder().append(v0_3).append(" 未知错误信息, 请查看官网错误码和运行日志确认问题.").toString();
        }
    }

    public static boolean isExist(String p2)
    {
        if (new java.io.File(p2).exists()) {
            return 1;
        } else {
            android.util.Log.e("DemoUtils", new StringBuilder("打不开：").append(p2).toString());
            return 0;
        }
    }
}
