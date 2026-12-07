package com.yunke.enterprise.service.common.download;
public class FileDownloadManager {
    private static final int BUFFER_SIZE = 8192;
    private static final int DEFAULT_CONNECT_TIMEOUT_MS = 15000;
    private static final int DEFAULT_READ_TIMEOUT_MS = 20000;
    private final int connectTimeoutMs;
    private final int readTimeoutMs;

    public FileDownloadManager()
    {
        this(15000, 20000);
        return;
    }

    public FileDownloadManager(int p1, int p2)
    {
        this.connectTimeoutMs = p1;
        this.readTimeoutMs = p2;
        return;
    }

    private static void closeQuietly(java.io.Closeable p0)
    {
        try {
            if (p0 != null) {
                p0.close();
            }
        } catch (Throwable) {
        }
        return;
    }

    private static void fallbackCopy(java.io.File p3, java.io.File p4)
    {
        int v0_0 = 0;
        try {
            java.io.FileInputStream v1_1 = new java.io.FileInputStream(p3);
            try {
                int v3_1 = new java.io.FileOutputStream(p4);
                try {
                    java.io.FileDescriptor v4_1 = new byte[8192];
                } catch (java.io.FileDescriptor v4_3) {
                    v0_0 = v1_1;
                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v0_0);
                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v3_1);
                    throw v4_3;
                }
                while(true) {
                    int v0_1 = v1_1.read(v4_1);
                    if (v0_1 <= 0) {
                        break;
                    }
                    v3_1.write(v4_1, 0, v0_1);
                }
                v3_1.getFD().sync();
                com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v1_1);
                com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v3_1);
                return;
            } catch (java.io.FileDescriptor v4_3) {
                v3_1 = 0;
            }
        } catch (java.io.FileDescriptor v4_3) {
            v3_1 = 0;
        }
    }

    public boolean downloadSync(String p17, java.io.File p18, com.yunke.enterprise.service.common.download.FileDownloadManager$DownloadListener p19, java.util.concurrent.atomic.AtomicBoolean p20)
    {
        if ((p17 != null) && (!p17.isEmpty())) {
            if (p18 != null) {
                if ((p18.getParentFile() != null) && (!p18.getParentFile().exists())) {
                    p18.getParentFile().mkdirs();
                }
                long v11;
                long v8_5 = p18.getParentFile();
                long v9_3 = new StringBuilder();
                v9_3.append(p18.getName());
                v9_3.append(".download");
                String v7_7 = new java.io.File(v8_5, v9_3.toString());
                if (!v7_7.exists()) {
                    v11 = 0;
                } else {
                    v11 = v7_7.length();
                }
                try {
                    int v13_0 = ((java.net.HttpURLConnection) new java.net.URL(p17).openConnection());
                    try {
                        v13_0.setConnectTimeout(this.connectTimeoutMs);
                        v13_0.setReadTimeout(this.readTimeoutMs);
                        v13_0.setUseCaches(0);
                        int v0_21 = v11 cmp 0;
                        try {
                            if (v0_21 > 0) {
                                java.io.RandomAccessFile v15_3 = new StringBuilder("bytes=");
                                v15_3.append(v11);
                                v15_3.append("-");
                                v13_0.setRequestProperty("Range", v15_3.toString());
                            }
                        } catch (int v0_11) {
                            long v8_3 = v13_0;
                            int v2_3 = 0;
                            java.io.InputStream v14_0 = 0;
                            if (p19 != null) {
                                try {
                                    p19.onError(v0_11);
                                } catch (int v0_10) {
                                    v13_0 = v8_3;
                                    long v8_2 = v2_3;
                                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v8_2);
                                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v14_0);
                                    if (v13_0 != 0) {
                                        v13_0.disconnect();
                                    }
                                    throw v0_10;
                                }
                            }
                            com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v2_3);
                            com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v14_0);
                            if (v8_3 != 0) {
                                v8_3.disconnect();
                            }
                            return 0;
                        } catch (int v0_10) {
                            v8_2 = 0;
                            v14_0 = 0;
                        }
                        String v4_0;
                        int v5_3 = v13_0.getResponseCode();
                        if (v5_3 != 200) {
                            if (v5_3 != 206) {
                                v2_3 = 0;
                                try {
                                    String v7_9 = new StringBuilder("Unexpected HTTP response: ");
                                    v7_9.append(v5_3);
                                    throw new java.io.IOException(v7_9.toString());
                                } catch (int v0_11) {
                                    v14_0 = v2_3;
                                    v8_3 = v13_0;
                                } catch (int v0_10) {
                                    v8_2 = v2_3;
                                    v14_0 = v8_2;
                                }
                            } else {
                                String v4_3 = v13_0.getContentLengthLong();
                                if (v4_3 < 0) {
                                    v4_0 = -1;
                                } else {
                                    v4_0 = (v4_3 + v11);
                                }
                            }
                        } else {
                            if (v0_21 > 0) {
                                v7_7.delete();
                                v11 = 0;
                            }
                            v4_0 = v13_0.getContentLengthLong();
                        }
                        if (p19 != null) {
                            p19.onStart(v4_0, v11);
                        }
                        v14_0 = v13_0.getInputStream();
                        try {
                            java.io.RandomAccessFile v15_1 = new java.io.RandomAccessFile(v7_7, "rw");
                            try {
                                if (v11 <= 0) {
                                    v15_1.setLength(0);
                                } else {
                                    v15_1.seek(v11);
                                }
                            } catch (int v0_11) {
                                v8_3 = v13_0;
                                v2_3 = v15_1;
                            } catch (int v0_10) {
                                v8_2 = v15_1;
                            }
                            int v0_4 = new byte[8192];
                            while(true) {
                                long v8_0 = v14_0.read(v0_4);
                                if (v8_0 == -1) {
                                    if (v4_0 >= 0) {
                                        if (v11 != v4_0) {
                                            int v2_1 = new StringBuilder();
                                            v2_1.append("Downloaded size mismatch: ");
                                            v2_1.append(v11);
                                            v2_1.append(" != ");
                                            v2_1.append(v4_0);
                                            throw new java.io.IOException(v2_1.toString());
                                        } else {
                                        }
                                    }
                                    if (p18.exists()) {
                                        p18.delete();
                                    }
                                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v15_1);
                                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v14_0);
                                    if (!v7_7.renameTo(p18)) {
                                        com.yunke.enterprise.service.common.download.FileDownloadManager.fallbackCopy(v7_7, p18);
                                        v7_7.delete();
                                    }
                                    if (p19 != null) {
                                        p19.onComplete(p18);
                                    }
                                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(0);
                                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(0);
                                    v13_0.disconnect();
                                    return 1;
                                } else {
                                    if ((p20 != null) && (p20.get())) {
                                        break;
                                    }
                                    v15_1.write(v0_4, 0, v8_0);
                                    v11 += ((long) v8_0);
                                    if (p19 != null) {
                                        p19.onProgress(v11, v4_0);
                                    }
                                }
                            }
                            if (p19 != null) {
                                p19.onCanceled(v11, v4_0);
                            }
                            com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v15_1);
                            com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v14_0);
                            v13_0.disconnect();
                            return 0;
                        } catch (int v0_11) {
                            v2_3 = 0;
                        } catch (int v0_10) {
                            v2_3 = 0;
                        }
                    } catch (int v0_11) {
                        v2_3 = 0;
                    } catch (int v0_10) {
                        v2_3 = 0;
                    }
                } catch (int v0_11) {
                    v2_3 = 0;
                    v8_3 = 0;
                    v14_0 = 0;
                } catch (int v0_10) {
                    v8_2 = 0;
                    v13_0 = 0;
                    v14_0 = 0;
                }
            } else {
                if (p19 != null) {
                    p19.onError(new IllegalArgumentException("targetFile is null"));
                }
                return 0;
            }
        } else {
            if (p19 != null) {
                p19.onError(new IllegalArgumentException("url is empty"));
            }
            return 0;
        }
    }

    public boolean downloadSync(String p2, String p3, com.yunke.enterprise.service.common.download.FileDownloadManager$DownloadListener p4, java.util.concurrent.atomic.AtomicBoolean p5)
    {
        return this.downloadSync(p2, new java.io.File(p3), p4, p5);
    }
}
