package com.yunke.shenlanvoice.recorderlib.recorder.mp3;
public class Mp3Utils {
    private static final String TAG = "Mp3Utils";

    static Mp3Utils()
    {
        return;
    }

    public Mp3Utils()
    {
        return;
    }

    public static long getDuration(String p9)
    {
        if (com.zlw.main.recorderlib.utils.FileUtils.isFileExists(p9)) {
            if (p9.endsWith(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.MP3.getExtension())) {
                String v0_1 = 0;
                try {
                    String v4_1 = new android.media.MediaExtractor();
                    try {
                        v4_1.setDataSource(p9);
                        String v5_1 = (v4_1.getTrackFormat(0).getLong("durationUs") / 1000);
                        v4_1.release();
                        return v5_1;
                    } catch (Throwable v9_1) {
                        v0_1 = v4_1;
                        Object[] v3_1 = new Object[0];
                        com.zlw.main.recorderlib.utils.Logger.e(v9_1, com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3Utils.TAG, v9_1.getMessage(), v3_1);
                        if (v0_1 != null) {
                            v0_1.release();
                        }
                        return 0;
                    } catch (Throwable v9_3) {
                        v0_1 = v4_1;
                        if (v0_1 != null) {
                            v0_1.release();
                        }
                        throw v9_3;
                    }
                } catch (Throwable v9_1) {
                } catch (Throwable v9_3) {
                }
                v4_1.setDataSource(p9);
                v5_1 = (v4_1.getTrackFormat(0).getLong("durationUs") / 1000);
                v4_1.release();
                return v5_1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
