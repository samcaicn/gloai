package com.yunke.shenlanvoice.recorderlib.recorder.wav;
public class WavUtils {
    private static final String TAG = "WavUtils";

    static WavUtils()
    {
        return;
    }

    public WavUtils()
    {
        return;
    }

    public static byte[] generateWavFileHeader(int p1, int p2, int p3, int p4)
    {
        return new com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils$WavHeader(p1, p2, ((short) p3), ((short) p4)).getHeader();
    }

    private static byte[] getHeader(String p8)
    {
        byte[] v1_1 = 0;
        if (new java.io.File(p8).isFile()) {
            try {
                String v2_0 = new java.io.FileInputStream(new java.io.File(p8));
                try {
                    java.io.IOException v0_3 = new java.io.ByteArrayOutputStream(44);
                    try {
                        String v4_0 = new byte[44];
                        Integer v5_0 = v2_0.read(v4_0);
                    } catch (String v3_0) {
                        Object[] v6_2 = new Object[0];
                        com.zlw.main.recorderlib.utils.Logger.e(v3_0, com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.TAG, v3_0.getMessage(), v6_2);
                        if (v2_0 != null) {
                            v2_0.close();
                        }
                        if (v0_3 == null) {
                            return v1_1;
                        } else {
                            v0_3.close();
                            return v1_1;
                        }
                    }
                    if (v5_0 == 44) {
                        v0_3.write(v4_0, 0, v5_0);
                        v1_1 = v0_3.toByteArray();
                        try {
                            v2_0.close();
                            v0_3.close();
                        } catch (java.io.IOException v0_7) {
                            Object[] v8_1 = new Object[0];
                            com.zlw.main.recorderlib.utils.Logger.e(v0_7, com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.TAG, v0_7.getMessage(), v8_1);
                        }
                        return v1_1;
                    } else {
                        Object[] v6_1 = new Object[1];
                        v6_1[0] = Integer.valueOf(v5_0);
                        com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.TAG, "读取失败 len: %s", v6_1);
                        try {
                            v2_0.close();
                            v0_3.close();
                        } catch (java.io.IOException v0_12) {
                            Object[] v8_5 = new Object[0];
                            com.zlw.main.recorderlib.utils.Logger.e(v0_12, com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.TAG, v0_12.getMessage(), v8_5);
                        }
                        return 0;
                    }
                } catch (String v3_0) {
                    v0_3 = 0;
                } catch (java.io.IOException v0_5) {
                    byte[] v1_0 = v0_5;
                    v0_3 = 0;
                    if (v2_0 == null) {
                        if (v0_3 != null) {
                            v0_3.close();
                        }
                    } else {
                        v2_0.close();
                    }
                    throw v1_0;
                }
            } catch (String v3_0) {
                v0_3 = 0;
                v2_0 = 0;
            } catch (java.io.IOException v0_2) {
                v2_0 = 0;
                v1_0 = v0_2;
                v0_3 = 0;
            } catch (byte[] v1_0) {
            }
        } else {
            return 0;
        }
    }

    public static long getWavDuration(String p2)
    {
        if (p2.endsWith(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.WAV.getExtension())) {
            return com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.getWavDuration(com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.getHeader(p2));
        } else {
            return -1;
        }
    }

    public static long getWavDuration(byte[] p5)
    {
        if ((p5 != 0) && (p5.length >= 44)) {
            return ((((long) com.zlw.main.recorderlib.utils.ByteUtils.toInt(p5, 40)) * 1000) / ((long) com.zlw.main.recorderlib.utils.ByteUtils.toInt(p5, 28)));
        } else {
            int v0_2 = new Object[0];
            com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.TAG, "header size有误", v0_2);
            return -1;
        }
    }

    public static String headerToString(byte[] p4)
    {
        if ((p4 != null) && (p4.length >= 44)) {
            StringBuilder v0_2 = new StringBuilder();
            String v1_1 = 0;
            while (v1_1 < 4) {
                v0_2.append(((char) p4[v1_1]));
                v1_1++;
            }
            v0_2.append(",");
            v0_2.append(com.zlw.main.recorderlib.utils.ByteUtils.toInt(p4, 4));
            v0_2.append(",");
            char v2_1 = 8;
            while(true) {
                int v3_0 = 16;
                if (v2_1 >= 16) {
                    break;
                }
                v0_2.append(((char) p4[v2_1]));
                v2_1++;
            }
            v0_2.append(",");
            while (v3_0 < 24) {
                v0_2.append(p4[v3_0]);
                v3_0++;
            }
            v0_2.append(",");
            v0_2.append(com.zlw.main.recorderlib.utils.ByteUtils.toInt(p4, 24));
            v0_2.append(",");
            v0_2.append(com.zlw.main.recorderlib.utils.ByteUtils.toInt(p4, 28));
            v0_2.append(",");
            char v2_6 = 32;
            while(true) {
                int v3_1 = 36;
                if (v2_6 >= 36) {
                    break;
                }
                v0_2.append(p4[v2_6]);
                v2_6++;
            }
            v0_2.append(",");
            while (v3_1 < 40) {
                v0_2.append(((char) p4[v3_1]));
                v3_1++;
            }
            v0_2.append(",");
            v0_2.append(com.zlw.main.recorderlib.utils.ByteUtils.toInt(p4, 40));
            return v0_2.toString();
        } else {
            return 0;
        }
    }

    public static void pcmToWav(java.io.File p3, byte[] p4)
    {
        if (com.zlw.main.recorderlib.utils.FileUtils.isFile(p3)) {
            String v3_5 = p3.getAbsolutePath();
            com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.writeHeader(new java.io.File(new StringBuilder().append(v3_5.substring(0, (v3_5.length() - 4))).append(".wav").toString()), p4);
            return;
        } else {
            return;
        }
    }

    public static void writeHeader(java.io.File p5, byte[] p6)
    {
        if (com.zlw.main.recorderlib.utils.FileUtils.isFile(p5)) {
            String v0_1 = 0;
            try {
                String v2_3 = new java.io.RandomAccessFile(p5, "rw");
                try {
                    v2_3.seek(0);
                    v2_3.write(p6);
                    v2_3.close();
                    try {
                        v2_3.close();
                    } catch (java.io.IOException v5_4) {
                        Object[] v1_3 = new Object[0];
                        com.zlw.main.recorderlib.utils.Logger.e(v5_4, com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.TAG, v5_4.getMessage(), v1_3);
                    }
                    return;
                } catch (java.io.IOException v5_2) {
                    v0_1 = v2_3;
                    Object[] v3_0 = new Object[0];
                    com.zlw.main.recorderlib.utils.Logger.e(v5_2, com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.TAG, v5_2.getMessage(), v3_0);
                    if (v0_1 == null) {
                        return;
                    } else {
                        try {
                            v0_1.close();
                        } catch (java.io.IOException v5_3) {
                            Object[] v1_1 = new Object[0];
                            com.zlw.main.recorderlib.utils.Logger.e(v5_3, com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.TAG, v5_3.getMessage(), v1_1);
                        }
                        return;
                    }
                } catch (java.io.IOException v5_1) {
                    v0_1 = v2_3;
                    if (v0_1 != null) {
                        try {
                            v0_1.close();
                        } catch (java.io.IOException v6_2) {
                            Object[] v1_0 = new Object[0];
                            com.zlw.main.recorderlib.utils.Logger.e(v6_2, com.yunke.shenlanvoice.recorderlib.recorder.wav.WavUtils.TAG, v6_2.getMessage(), v1_0);
                        }
                    }
                    throw v5_1;
                }
            } catch (java.io.IOException v5_2) {
            } catch (java.io.IOException v5_1) {
            }
        } else {
            return;
        }
    }
}
